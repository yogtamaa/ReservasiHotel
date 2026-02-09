/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.excel;

/**
 *
 * @author ASUS
 */

import entity.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.List;

public class HotelExcelReportExporter {
    private final XSSFWorkbook wb;
    private final CellStyle header;
    private final CellStyle money;
    private final CellStyle title;

    public HotelExcelReportExporter() {
        wb = new XSSFWorkbook();

        title = wb.createCellStyle();
        Font tf = wb.createFont();
        tf.setBold(true);
        tf.setFontHeightInPoints((short) 18);
        title.setFont(tf);

        header = wb.createCellStyle();
        header.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        header.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        Font hf = wb.createFont();
        hf.setBold(true);
        hf.setColor(IndexedColors.WHITE.getIndex());
        header.setFont(hf);

        money = wb.createCellStyle();
        money.setDataFormat(wb.createDataFormat().getFormat("#,##0"));
    }

public void export(String path, LocalDate start, LocalDate end,
                   HotelSummaryDTO summary,
                   List<ReservationReportDTO> reservasi,
                   List<ReservationDetailReportDTO> detail) throws Exception {

    createDashboard(start, end, summary);
    createReservasiSheet(reservasi);
    createDetailSheet(detail);

    try (FileOutputStream out = new FileOutputStream(path)) {
        wb.write(out);
    }
    wb.close();
}

private void createDashboard(LocalDate start, LocalDate end, HotelSummaryDTO s) {
    Sheet sh = wb.createSheet("Dashboard");

    Row r = sh.createRow(1);
    Cell c = r.createCell(1);
    c.setCellValue("HOTEL RESERVATION REPORT");
    c.setCellStyle(title);

    String[][] data = {
        {"Periode Laporan", start + " s/d " + end},   // ⬅️ INI YANG KURANG
        {"Total Reservasi", String.valueOf(s.getTotalReservasi())},
        {"Kamar Terjual", String.valueOf(s.getTotalKamar())},
        {"Total Malam", String.valueOf(s.getTotalMalam())},
        {"Pendapatan", "Rp " + String.format("%,.0f", s.getTotalPendapatan())},
        {"Tipe Terlaris", s.getTipeTerlaris()}
    };

    for (int i = 0; i < data.length; i++) {
        Row row = sh.createRow(i + 3);
        row.createCell(1).setCellValue(data[i][0]);
        row.createCell(2).setCellValue(data[i][1]);
    }
}

    private void createReservasiSheet(List<ReservationReportDTO> list) {
        Sheet sh = wb.createSheet("Reservasi");
        String[] h = {"ID", "Tanggal", "Tamu", "Kamar", "Malam", "Total", "Status"};

        Row hr = sh.createRow(0);
        for (int i = 0; i < h.length; i++) {
            Cell c = hr.createCell(i);
            c.setCellValue(h[i]);
            c.setCellStyle(header);
        }

        int row = 1;
        for (ReservationReportDTO r : list) {
            Row rr = sh.createRow(row++);
            rr.createCell(0).setCellValue(r.getIdReservasi());
            rr.createCell(1).setCellValue(r.getTanggal());
            rr.createCell(2).setCellValue(r.getNamaTamu());
            rr.createCell(3).setCellValue(r.getTotalKamar());
            rr.createCell(4).setCellValue(r.getTotalMalam());
            Cell c = rr.createCell(5);
            c.setCellValue(r.getTotalBayar());
            c.setCellStyle(money);
            rr.createCell(6).setCellValue(r.getStatus());
        }
    }

    private void createDetailSheet(List<ReservationDetailReportDTO> list) {
        Sheet sh = wb.createSheet("Detail");
        String[] h = {"ID", "Kamar", "Tipe", "Harga", "Subtotal"};

        Row hr = sh.createRow(0);
        for (int i = 0; i < h.length; i++) {
            Cell c = hr.createCell(i);
            c.setCellValue(h[i]);
            c.setCellStyle(header);
        }

        int row = 1;
        for (ReservationDetailReportDTO d : list) {
            Row rr = sh.createRow(row++);
            rr.createCell(0).setCellValue(d.getIdReservasi());
            rr.createCell(1).setCellValue(d.getNoKamar());
            rr.createCell(2).setCellValue(d.getTipeKamar());
            Cell hrg = rr.createCell(3);
            hrg.setCellValue(d.getHarga());
            hrg.setCellStyle(money);
            Cell sub = rr.createCell(4);
            sub.setCellValue(d.getSubtotal());
            sub.setCellStyle(money);
        }
    }
}
