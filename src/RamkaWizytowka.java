import javax.swing.*;
import java.awt.*;

/**
 * Zadanie 1: RamkaWizytowka.
 * Utwórz aplikację, która otwiera ramkę z tytułem Twoje imię i nazwisko. Ustaw jej
 * rozmiar na 600x150. Kolor tła ramki ustaw na kolor ciemnoszary lub ciemnozielony
 * (Color.DARK_GRAY) lub użyj klasy Color i jej konstruktora RGB np. new Color(50, 100,
 * 50)).
 */

public class RamkaWizytowka {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Kostiantyn Pivnyk - Wizytówka");
        // Tworzenie obiektu okna JFrame z podanym tytułem

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Ustawienie domyślnej operacji po kliknięciu przycisku zamknięcia

        frame.setSize(600, 150);
        // Ustawienie określonych wymiarów ramki


        Color color = new Color(50, 100, 50);
        frame.getContentPane().setBackground(color);
        // Ustawienie ciemnozielonego koloru tła za pomocą Content Pane i RGB

        frame.setLocationRelativeTo(null);
        // Automatyczne pozycjonowanie okna dokładnie na środku ekranu

        frame.setResizable(true);
        // Włączanie zmianę rozmiaru okna

        frame.setVisible(true);
        // Wyświetlenie ramki na ekranie
    }
}
