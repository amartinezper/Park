package util;

import net.sourceforge.tess4j.Tesseract;
import java.io.File;

public class LectorPlacas {

    private final Tesseract tesseract;

    public LectorPlacas() {
        tesseract = new Tesseract();

        // Ruta ABSOLUTA del proyecto + /tessdata
        String rutaTessdata = System.getProperty("user.dir") + File.separator + "tessdata";

        tesseract.setDatapath(rutaTessdata);
        tesseract.setLanguage("eng");

        // DEBUG
        System.out.println("Ruta tessdata: " + rutaTessdata);
        System.out.println("eng existe: " + new File(rutaTessdata + File.separator + "eng.traineddata").exists());
    }
    public String leerPlaca(String rutaImagen) {
        try {
            String texto = tesseract.doOCR(new File(rutaImagen));

            System.out.println("OCR RAW: " + texto);

            // Limpiar caracteres no permitidos
            String placa = texto.toUpperCase().replaceAll("[^A-Z0-9]", "").trim();

            // Validar longitud entre 5 y 7 caracteres
            if (placa.length() >= 5 && placa.length() <= 7) {
                return placa;  // ✔ Placa válida
            } else {
                System.out.println("Placa detectada inválida: " + placa);
                return "";  // ❌ No retorna nada si no cumple
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }}