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
        JFrame frame = new JFrame("Kostiantyn Pivnyk");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 150);
        frame.setResizable(true);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        Color color = new Color(50, 100, 50);
        frame.getContentPane().setBackground(color);
    }
}
