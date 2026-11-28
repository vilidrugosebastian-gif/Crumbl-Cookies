package src;

import util.Initializer;
import vista.FrmPrincipal;

import javax.swing.*;

/**
 * Punto de entrada principal del sistema CrumbCookiesPOS.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Inicializar la base de datos
        boolean bdLista = Initializer.inicializar();

        if (!bdLista) {
            // Si falla la BD, mostramos una ventana de error (NO la consola)
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos.\n"
                            + "Por favor, verifica que:\n"
                            + "1. MySQL (XAMPP) esté encendido.\n"
                            + "2. Las credenciales en ConexionBD sean correctas.\n"
                            + "3. Las tablas se hayan creado.",
                    "Error Crítico de Base de Datos",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1); // Cerramos la aplicación con código de error
        }

        // 2. Configurar el Look and Feel (apariencia)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, no es un error crítico, pero lo mostramos por si acaso
            JOptionPane.showMessageDialog(null,
                    "Advertencia: No se pudo cargar el tema visual del sistema.\n"
                            + "La aplicación se abrirá con el tema por defecto de Java.",
                    "Advertencia de Interfaz",
                    JOptionPane.WARNING_MESSAGE);
        }

        // 3. Abrir la ventana principal en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            FrmPrincipal ventana = new FrmPrincipal();
            ventana.setVisible(true);
        });
    }
}