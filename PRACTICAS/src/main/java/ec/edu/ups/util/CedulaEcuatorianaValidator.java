package ec.edu.ups.util;

public final class CedulaEcuatorianaValidator {
    private static final String MENSAJE_CEDULA_VALIDA = "La cédula es válida.";

    private CedulaEcuatorianaValidator() {
    }

    public static boolean esCedulaValida(String cedula) {
        return MENSAJE_CEDULA_VALIDA.equals(obtenerMensajeCedula(cedula));
    }

    public static String obtenerMensajeCedula(String cedula) {
        if (cedula == null || cedula.trim().isEmpty()) {
            return "La cédula es obligatoria.";
        }

        if (!cedula.matches("\\d+")) {
            return "La cédula solo debe contener números.";
        }

        if (cedula.length() != 10) {
            return "La cédula debe tener exactamente 10 dígitos.";
        }

        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) {
            return "Los dos primeros dígitos no corresponden a una provincia válida del Ecuador.";
        }

        int tercerDigito = Character.digit(cedula.charAt(2), 10);
        if (tercerDigito >= 6) {
            return "El tercer dígito no corresponde a una cédula ecuatoriana válida.";
        }

        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;

        for (int i = 0; i < 9; i++) {
            int valor = Character.digit(cedula.charAt(i), 10) * coeficientes[i];

            if (valor > 9) {
                valor -= 9;
            }

            suma += valor;
        }

        int digitoVerificador = suma % 10 == 0 ? 0 : 10 - (suma % 10);
        int ultimoDigito = Character.digit(cedula.charAt(9), 10);

        if (digitoVerificador != ultimoDigito) {
            return "La cédula ingresada no es válida.";
        }

        return MENSAJE_CEDULA_VALIDA;
    }
}
