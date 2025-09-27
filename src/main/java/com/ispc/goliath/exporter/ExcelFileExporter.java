/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.exporter;

import com.ispc.goliath.data.dto.PaymentRowReport;
import com.ispc.goliath.data.dto.TicketAmount;
import com.ispc.goliath.data.entity.PaymentMethod;
import com.ispc.goliath.data.entity.Stock;
import com.ispc.goliath.data.entity.Ticket;
import com.ispc.goliath.data.entity.TicketPayment;
import com.ispc.goliath.data.entity.WeightTicket;
import com.ispc.goliath.data.filter.CashMovementFilter;
import com.ispc.goliath.data.view.CashMovementView;
import com.ispc.goliath.data.view.CurrentStock;
import com.ispc.goliath.data.view.StockMovementDetail;
import com.ispc.goliath.helper.HelperPipe;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author edgar
 */
public class ExcelFileExporter {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExcelFileExporter.class);

    public static String exportB64File(Iterable<Ticket> records) throws IOException {
        Map<PaymentMethod, PaymentRowReport> payments = new HashMap<PaymentMethod, PaymentRowReport>();
        String b64 = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Reporte generado");
        String[] titles = {"Folio", "Bascula", "Compañia", "Transportista", "Usuario", "Fecha", "Orden de compra",
            "Fecha y hora de entrada", "Fecha y hora de salida", "Producto", "Precio producto", "Peso tara", "Peso bruto", "Peso neto", "Ajuste", "Tipo de ajuste",
            "Placas", "Conductor", "Licencia de conductor", "Identificador de remolque", "Origen", "Destino", "Observaciones",
            "Precio pesaje", "Pagado", "Importe carga"};

        Row row = sheet.createRow(0);
        int cells = 0;
        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        for (String title : titles) {
            Cell cell = row.createCell(cells);
            cell.setCellValue(title);
            cell.setCellStyle(cellStyle);
            cells++;
        }
        int rows = 1;
        Iterator<Ticket> iterator = records.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            row = sheet.createRow(rows);
            Cell cell = row.createCell(0);
            cell.setCellValue(ticket.getId());
            cell = row.createCell(1);
            cell.setCellValue(ticket.getPort().getDescription());
            cell = row.createCell(2);
            cell.setCellValue(ticket.getCompany().getName());
            cell = row.createCell(3);
            cell.setCellValue(ticket.getHauler().getName());
            cell = row.createCell(4);
            cell.setCellValue(ticket.getUser().getName());
            cell = row.createCell(5);
            cellStyle = workbook.createCellStyle();
            DataFormat format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getDate());
            cell = row.createCell(6);
            cell.setCellValue(ticket.getPurchaseOrder());
            cell = row.createCell(7);
            cellStyle = workbook.createCellStyle();
            format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getInputDate());
            cell = row.createCell(8);
            cellStyle = workbook.createCellStyle();
            format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getOutputDate());
            cell = row.createCell(9);
            cell.setCellValue(ticket.getProduct().getShortDescription());
            cell = row.createCell(10);
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat((short) 8);
            cell.setCellStyle(cellStyle);
            cell.setCellValue(parseBigDecimal(ticket.getProductPrice()));
            cell = row.createCell(11);
            cell.setCellValue(parseBigDecimal(ticket.getTareWeight() != null ? ticket.getTareWeight() : BigDecimal.ZERO));
            cell = row.createCell(12);
            cell.setCellValue(parseBigDecimal(ticket.getGrossWeight() != null ? ticket.getGrossWeight() : BigDecimal.ZERO));
            cell = row.createCell(13);
            cell.setCellValue(parseBigDecimal(ticket.getNetWeight() != null ? ticket.getNetWeight() : BigDecimal.ZERO));
            cell = row.createCell(14);
            cell.setCellValue(parseBigDecimal(ticket.getAdjust() != null ? ticket.getAdjust() : BigDecimal.ZERO));
            cell = row.createCell(15);
            cell.setCellValue(ticket.isApplyAdjust() ? ticket.getAdjustType() == 1 ? "Porcentaje" : "Cantidad (Kg)" : "");
            cell = row.createCell(16);
            cell.setCellValue(ticket.getTruckId());
            cell = row.createCell(17);
            cell.setCellValue(ticket.getOperator());
            cell = row.createCell(18);
            cell.setCellValue(ticket.getDriverLicenseCode());
            cell = row.createCell(19);
            cell.setCellValue(ticket.getTrailerCode());
            cell = row.createCell(20);
            cell.setCellValue(ticket.getSource());
            cell = row.createCell(21);
            cell.setCellValue(ticket.getDestination());
            cell = row.createCell(22);
            cell.setCellValue(ticket.getObservation());
            cell = row.createCell(23);
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat((short) 8);
            cell.setCellStyle(cellStyle);
            if (ticket.isPublicScale()) {
                cell.setCellValue(parseBigDecimal(ticket.getPrice()));
            } else {
                cell.setCellValue(0);
            }
            cell = row.createCell(24);
            cell.setCellValue(ticket.isCharged() ? "Si" : "No");
            cell = row.createCell(25);
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat((short) 8);
            cell.setCellStyle(cellStyle);
            if (ticket.getNetWeight() != null && !ticket.getNetWeight().equals(BigDecimal.ZERO)) {
                cell.setCellValue(parseBigDecimal(ticket.getNetWeight().multiply(ticket.getProductPrice())));
            } else {
                cell.setCellValue(0D);
            }

            for (TicketPayment tp : ticket.getPayments()) {
                rows++;
                row = sheet.createRow(rows);
                cell = row.createCell(26);
                cell.setCellValue(tp.getPaymentMethod().getPaymentMethod());
                cell = row.createCell(27);
                cellStyle = workbook.createCellStyle();
                cellStyle.setDataFormat((short) 8);
                cell.setCellStyle(cellStyle);
                if (ticket.getNetWeight() != null && !ticket.getNetWeight().equals(BigDecimal.ZERO)) {
                    cell.setCellValue(parseBigDecimal(tp.getAmount()));
                } else {
                    cell.setCellValue(0D);
                }

                if (payments.containsKey(tp.getPaymentMethod())) {
                    PaymentRowReport prr = payments.get(tp.getPaymentMethod());
                    prr.add(ticket, tp.getAmount());
                    payments.replace(tp.getPaymentMethod(), prr);
                } else {
                    BigDecimal amount = tp.getAmount();
                    PaymentRowReport prr = new PaymentRowReport();
                    prr.add(ticket, amount);
                    payments.put(tp.getPaymentMethod(), prr);
                }
            }
            rows++;
        }

        rows += 2;

        Iterator<Map.Entry<PaymentMethod, PaymentRowReport>> it = payments.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<PaymentMethod, PaymentRowReport> p = it.next();
            row = sheet.createRow(rows);
            cellStyle = workbook.createCellStyle();
            cellStyle.setFillBackgroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            Cell cell = row.createCell(0);
            cell.setCellStyle(cellStyle);
            cell.setCellValue(p.getKey().getPaymentMethod());
            sheet.addMergedRegion(new CellRangeAddress(rows, rows, 0, 5));
            cell = row.createCell(6);
            cellStyle = workbook.createCellStyle();
            cellStyle.setFillBackgroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cellStyle.setDataFormat((short) 8);
            cell.setCellStyle(cellStyle);
            cell.setCellValue(parseBigDecimal(p.getValue().getAmount()));
            rows++;
            String[] PaymentTitles = {"Folio", "Compañia", "Fecha", "Producto", "Precio producto", "Importe carga", "Monto del pago"};
            row = sheet.createRow(rows);
            cells = 0;
            cellStyle = workbook.createCellStyle();
            cellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
            cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            for (String title : PaymentTitles) {
                cell = row.createCell(cells);
                cell.setCellValue(title);
                cell.setCellStyle(cellStyle);
                cells++;
            }
            rows++;
            Iterator<TicketAmount> ti = p.getValue().getTickets().iterator();
            while (ti.hasNext()) {
                TicketAmount ticketAmount = ti.next();
                Ticket ticket = ticketAmount.getTicket();
                row = sheet.createRow(rows);
                cell = row.createCell(0);
                cell.setCellValue(ticket.getId());
                cell = row.createCell(1);
                cell.setCellValue(ticket.getCompany().getName());
                cell = row.createCell(2);
                cellStyle = workbook.createCellStyle();
                DataFormat format = workbook.createDataFormat();
                cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy;@"));
                cell.setCellStyle(cellStyle);
                cell.setCellValue(ticket.getDate());
                cell = row.createCell(3);
                cell.setCellValue(ticket.getProduct().getShortDescription());
                cell = row.createCell(4);
                cellStyle = workbook.createCellStyle();
                cellStyle.setDataFormat((short) 8);
                cell.setCellStyle(cellStyle);
                cell.setCellValue(parseBigDecimal(ticket.getProductPrice()));
                cell = row.createCell(5);
                cellStyle = workbook.createCellStyle();
                cellStyle.setDataFormat((short) 8);
                cell.setCellStyle(cellStyle);
                if (ticket.getNetWeight() != null && !ticket.getNetWeight().equals(BigDecimal.ZERO)) {
                    cell.setCellValue(parseBigDecimal(ticket.getNetWeight().multiply(ticket.getProductPrice())));
                } else {
                    cell.setCellValue(0D);
                }
                cell = row.createCell(6);
                cellStyle = workbook.createCellStyle();
                cellStyle.setDataFormat((short) 8);
                cell.setCellStyle(cellStyle);
                cell.setCellValue(parseBigDecimal(ticketAmount.getAmount()));
                rows++;
            }
            rows++;
        }

        for (int i = 0; i < titles.length; i++) {
            sheet.autoSizeColumn(i);
        }
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            workbook.write(bos);
            b64 = Base64.getEncoder().encodeToString(bos.toByteArray());
        }
        return b64;
    }

    public static String exportB64FileMultiple(List<Ticket> records) throws IOException {
        String b64 = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Reporte generado");
        String[] titles = {"Folio", "Bascula", "Compañia", "Producto", "Usuario", "Fecha", "Orden de compra",
            "Fecha y hora de entrada", "Fecha y hora de salida", "Peso tara", "Peso bruto", "Peso neto", "Ajuste", "Tipo de ajuste",
            "Placas", "Conductor", "Licencia de conductor", "Identificador de remolque", "Origen", "Destino", "Observaciones",
            "Precio", "Pagado"};
        Row row = sheet.createRow(0);
        int cells = 0;
        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        for (String title : titles) {
            Cell cell = row.createCell(cells);
            cell.setCellValue(title);
            cell.setCellStyle(cellStyle);
            cells++;
        }
        int rows = 1;
        Iterator<Ticket> iterator = records.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            row = sheet.createRow(rows);
            Cell cell = row.createCell(0);
            cell.setCellValue(ticket.getId());
            cell = row.createCell(1);
            cell.setCellValue(ticket.getPort().getDescription());
            cell = row.createCell(2);
            cell.setCellValue(ticket.getCompany().getName());
            cell = row.createCell(3);
            cell.setCellValue(ticket.getProduct().getShortDescription());
            cell = row.createCell(4);
            cell.setCellValue(ticket.getUser().getName());
            cell = row.createCell(5);
            cellStyle = workbook.createCellStyle();
            DataFormat format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getDate());
            cell = row.createCell(6);
            cell.setCellValue(ticket.getPurchaseOrder());
            cell = row.createCell(7);
            cellStyle = workbook.createCellStyle();
            format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getInputDate());
            cell = row.createCell(8);
            cellStyle = workbook.createCellStyle();
            format = workbook.createDataFormat();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(ticket.getOutputDate());
            cell = row.createCell(9);
            cell.setCellValue(parseBigDecimal(ticket.getTareWeight() != null ? ticket.getTareWeight() : BigDecimal.ZERO));
            cell = row.createCell(10);
            cell.setCellValue(parseBigDecimal(ticket.getGrossWeight() != null ? ticket.getGrossWeight() : BigDecimal.ZERO));
            cell = row.createCell(11);
            cell.setCellValue(parseBigDecimal(ticket.getNetWeight() != null ? ticket.getNetWeight() : BigDecimal.ZERO));
            cell = row.createCell(12);
            cell.setCellValue(parseBigDecimal(ticket.getAdjust() != null ? ticket.getAdjust() : BigDecimal.ZERO));
            cell = row.createCell(13);
            cell.setCellValue(ticket.isApplyAdjust() ? ticket.getAdjustType() == 1 ? "Porcentaje" : "Cantidad (Kg)" : "");
            cell = row.createCell(14);
            cell.setCellValue(ticket.getTruckId());
            cell = row.createCell(15);
            cell.setCellValue(ticket.getOperator());
            cell = row.createCell(16);
            cell.setCellValue(ticket.getDriverLicenseCode());
            cell = row.createCell(17);
            cell.setCellValue(ticket.getTrailerCode());
            cell = row.createCell(18);
            cell.setCellValue(ticket.getSource());
            cell = row.createCell(19);
            cell.setCellValue(ticket.getDestination());
            cell = row.createCell(20);
            cell.setCellValue(ticket.getObservation());
            cell = row.createCell(21);
            cell.setCellValue(parseBigDecimal(ticket.getPrice()));
            cell = row.createCell(22);
            cell.setCellValue(ticket.isCharged() ? "Si" : "No");
            rows++;
            if (ticket.getWeights().size() >= 1) {
                List<WeightTicket> collect = ticket.getWeights().stream().sorted((WeightTicket o1, WeightTicket o2) -> o1.getPosition().compareTo(o2.getPosition())).collect(Collectors.toList());
                WeightTicket[] weights = new WeightTicket[collect.size()];
                collect.toArray(weights);
                for (int p = 0; p < weights.length; p++) {
                    WeightTicket weight = weights[p];
                    row = sheet.createRow(rows);
                    cell = row.createCell(7);
                    cellStyle = workbook.createCellStyle();
                    format = workbook.createDataFormat();
                    cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
                    cell.setCellStyle(cellStyle);
                    cell.setCellValue(weight.getDate());
                    cell = row.createCell(8);
                    cell.setCellValue(weight.getType().getType());
                    cell = row.createCell(10);
                    cell.setCellValue(parseBigDecimal(weight.getWeight() != null ? weight.getWeight() : BigDecimal.ZERO));
                    cell = row.createCell(11);
                    cell.setCellValue(weight.getProduct().getShortDescription());
                    rows++;
                }

            }
            for (int i = 0; i < titles.length; i++) {
                sheet.autoSizeColumn(i);
            }
            try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
                workbook.write(bos);
                b64 = Base64.getEncoder().encodeToString(bos.toByteArray());
            }

        }
        return b64;
    }

    public static String exportStockB64File(Iterable<CurrentStock> records) throws IOException {
        String b64 = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Inventario");
        String[] titles = {"Descripción", "Existencias"};

        Row row = sheet.createRow(0);
        int cells = 0;
        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        for (String title : titles) {
            Cell cell = row.createCell(cells);
            cell.setCellValue(title);
            cell.setCellStyle(cellStyle);
            cells++;
        }
        int rows = 1;
        Iterator<CurrentStock> iterator = records.iterator();
        while (iterator.hasNext()) {
            CurrentStock stock = iterator.next();
            if (stock.getCurrentStock() != null) {
                row = sheet.createRow(rows);
                Cell cell = row.createCell(0);
                cell.setCellValue(stock.getShortDescription());
                cell = row.createCell(1);
                cell.setCellValue(stock.getCurrentStock().toString());
                rows++;
            }
        }
        for (int i = 0; i < titles.length; i++) {
            sheet.autoSizeColumn(i);
        }
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            workbook.write(bos);
            b64 = Base64.getEncoder().encodeToString(bos.toByteArray());
        }
        return b64;
    }

    public static String exportStockDetailB64File(Iterable<StockMovementDetail> records, Stock currentStock) throws IOException {
        String b64 = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Detalle de movimientos por producto");
        String[] titles = {"Fecha", "Ticket", "Inventario actual", "Cantidad", "Transacción", "Usuario"};

        Row row = sheet.createRow(0);
        CellStyle titleCellStyle = workbook.createCellStyle();
        titleCellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        titleCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        Cell cell = row.createCell(0);
        cell.setCellValue("Producto");
        cell.setCellStyle(titleCellStyle);
        cell = row.createCell(1);
        CellStyle cellStyle = workbook.createCellStyle();
        cell.setCellValue(currentStock.getProduct().getShortDescription());
        cell.setCellStyle(cellStyle);
        cell = row.createCell(2);
        cell.setCellValue("Inventario actual");
        cell.setCellStyle(titleCellStyle);
        cell = row.createCell(3);
        cellStyle = workbook.createCellStyle();
        cell.setCellValue(currentStock.getCurrentStock().doubleValue());
        cell.setCellStyle(cellStyle);

        int cells = 0;
        row = sheet.createRow(3);
        for (String title : titles) {
            cell = row.createCell(cells);
            cell.setCellValue(title);
            cell.setCellStyle(titleCellStyle);
            cells++;
        }
        int rows = 4;
        Iterator<StockMovementDetail> iterator = records.iterator();
        while (iterator.hasNext()) {
            StockMovementDetail movement = iterator.next();
            row = sheet.createRow(rows);
            cell = row.createCell(0);
            DataFormat format = workbook.createDataFormat();
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(movement.getMovementDate());
            cell = row.createCell(1);
            Integer tid = movement.getTicketId() != null ? movement.getTicketId() : 0;
            cell.setCellValue(HelperPipe.folio(tid));
            cell = row.createCell(2);
            cell.setCellValue(movement.getCurrentStock().doubleValue());
            cell = row.createCell(3);
            cell.setCellValue(movement.getQuantity().doubleValue());
            cell = row.createCell(4);
            cell.setCellValue(HelperPipe.transactionTypePipe(movement.getMovementType()));
            cell = row.createCell(5);
            cell.setCellValue(movement.getName());
            rows++;
        }
        for (int i = 0; i < titles.length; i++) {
            sheet.autoSizeColumn(i);
        }
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            workbook.write(bos);
            b64 = Base64.getEncoder().encodeToString(bos.toByteArray());
        }
        return b64;
    }

    public static String exportCashMovementsB64File(Iterable<CashMovementView> records, CashMovementFilter filter) throws IOException {
        String b64 = "";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Detalle de movimientos de caja");
        String[] titles = {"Folio", "Fecha y hora", "Usuario", "Tipo de movimiento", "Método de pago", "Concepto", "Importe"};

        Row row = sheet.createRow(0);
        CellStyle titleCellStyle = workbook.createCellStyle();
        titleCellStyle.setFillBackgroundColor(IndexedColors.DARK_BLUE.getIndex());
        titleCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        Cell cell = row.createCell(0);
        cell.setCellValue("Fecha inicial");
        cell.setCellStyle(titleCellStyle);
        cell = row.createCell(1);
        CellStyle cellStyle = workbook.createCellStyle();
        DataFormat format = workbook.createDataFormat();
        cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy;@"));
        cell.setCellValue(filter.getStartDate());
        cell.setCellStyle(cellStyle);
        cell = row.createCell(2);
        cell.setCellValue("Fecha final");
        cell.setCellStyle(titleCellStyle);
        cell = row.createCell(3);
        cellStyle = workbook.createCellStyle();
        cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy;@"));
        cell.setCellValue(filter.getStartDate());
        cell.setCellStyle(cellStyle);

        int cells = 0;
        row = sheet.createRow(3);
        for (String title : titles) {
            cell = row.createCell(cells);
            cell.setCellValue(title);
            cell.setCellStyle(titleCellStyle);
            cells++;
        }
        int rows = 4;
        Iterator<CashMovementView> iterator = records.iterator();
        while (iterator.hasNext()) {
            CashMovementView movement = iterator.next();
            row = sheet.createRow(rows);
            cell = row.createCell(0);
            cell.setCellValue(HelperPipe.folio(movement.getId()));
            cell = row.createCell(1);
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat(format.getFormat("[$-809]dd/MM/yyyy HH:mm;@"));
            cell.setCellStyle(cellStyle);
            cell.setCellValue(movement.getMovementDate());
            cell = row.createCell(2);
            cell.setCellValue(movement.getUser());
            cell = row.createCell(3);
            cell.setCellValue(movement.getMovementType());
            cell = row.createCell(4);
            cell.setCellValue(movement.getPaymentMethod());
            cell = row.createCell(5);
            cell.setCellValue(movement.getConcept());
            cell = row.createCell(6);
            cellStyle = workbook.createCellStyle();
            cellStyle.setDataFormat((short) 8);
            cell.setCellStyle(cellStyle);
            cell.setCellValue(movement.getAmount().doubleValue());
            rows++;
        }
        for (int i = 0; i < titles.length; i++) {
            sheet.autoSizeColumn(i);
        }
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            workbook.write(bos);
            b64 = Base64.getEncoder().encodeToString(bos.toByteArray());
        }
        return b64;
    }

    private static Double parseBigDecimal(BigDecimal value) {
        return Double.parseDouble(value.toString());
    }

}
