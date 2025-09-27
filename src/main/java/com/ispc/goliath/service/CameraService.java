package com.ispc.goliath.service;

import com.ispc.goliath.Constants;
import com.ispc.goliath.configuration.CameraConfiguration;
import com.ispc.goliath.data.dto.CameraImage;
import com.ispc.goliath.data.entity.Camera;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import javax.imageio.ImageIO;
import org.apache.commons.io.FileUtils;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.impl.auth.DigestScheme;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CameraService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CameraService.class);

    @Autowired
    CameraConfiguration camConfig;

    public CameraImage base64ImageDigestAuthentication(Camera camera) throws IOException {
        if (LOGGER.isInfoEnabled()) {
            File mockFile = new File("/opt/spc/goliath/img/test.png");
            byte[] image = FileUtils.readFileToByteArray(mockFile);
            return new CameraImage(camera.getDescription(), Base64.getEncoder().encodeToString(image));
        }
        HttpHost target = new HttpHost(camera.getHost(), 80, "http");
        CredentialsProvider credsProvider = new BasicCredentialsProvider();
        credsProvider.setCredentials(
                new AuthScope(target.getHostName(), target.getPort()),
                new UsernamePasswordCredentials(camera.getUsername(), camera.getPassword()));
        try (CloseableHttpClient httpclient = HttpClients.custom()
                .setDefaultCredentialsProvider(credsProvider)
                .build()) {
            AuthCache authCache = new BasicAuthCache();
            DigestScheme digestAuth = new DigestScheme();
            digestAuth.overrideParamter("realm", "some realm");
            digestAuth.overrideParamter("nonce", "whatever");
            authCache.put(target, digestAuth);
            HttpClientContext localContext = HttpClientContext.create();
            localContext.setAuthCache(authCache);
            HttpGet httpget = new HttpGet(camera.getUrl());
            CloseableHttpResponse response = httpclient.execute(target, httpget, localContext);
            final ByteArrayOutputStream os = new ByteArrayOutputStream();
            try (InputStream is = response.getEntity().getContent()) {
                BufferedImage inputImage = ImageIO.read(is);
                BufferedImage outputImage = new BufferedImage(camConfig.getWidth(), camConfig.getHeight(), inputImage.getType());
                Graphics2D g2d = outputImage.createGraphics();
                g2d.drawImage(inputImage, 0, 0, camConfig.getWidth(), camConfig.getHeight(), null);
                g2d.dispose();
                ImageIO.write(outputImage, Constants.JPG_FORMAT_EXTENSION, os);
            }
            return new CameraImage(camera.getDescription(), Base64.getEncoder().encodeToString(os.toByteArray()));
        }
    }
}
