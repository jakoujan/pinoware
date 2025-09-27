/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.helper;

import com.ispc.goliath.data.dto.CameraImage;
import com.ispc.goliath.data.entity.ImageTicket;
import com.ispc.goliath.data.entity.StockMovementImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import org.apache.commons.io.FileUtils;

/**
 *
 * @author edgar
 */
public class ImageHelper {

    public static void saveImage(ImageTicket image, String path) throws IOException {
        byte[] decodedImg = Base64.getDecoder()
                .decode(image.getB64Image().getBytes(StandardCharsets.UTF_8));
        image.setName(image.getTicket().getHash().concat("-").concat(image.getName()).concat(".jpg"));
        Path destinationFile = Paths.get(path, image.getName());
        image.setPath(path.concat("/").concat(destinationFile.getFileName().toString()));
        Files.write(destinationFile, decodedImg);
    }

    public static String getb64Image(ImageTicket image) throws IOException {
        byte[] fileContent = FileUtils.readFileToByteArray(new File(image.getPath()));
        return Base64.getEncoder().encodeToString(fileContent);

    }

    public static void saveImage(CameraImage cameraImage, String path, String name) throws IOException {
        byte[] decodedImg = Base64.getDecoder()
                .decode(cameraImage.getBase64Code().getBytes(StandardCharsets.UTF_8));
        Path destinationFile = Paths.get(path, name);
        Files.write(destinationFile, decodedImg);
    }

    public static String getb64Image(StockMovementImage image) throws IOException {
        byte[] fileContent = FileUtils.readFileToByteArray(new File(image.getPath() + "/" + image.getName()));
        return Base64.getEncoder().encodeToString(fileContent);
    }

}
