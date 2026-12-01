import java.util.Scanner;

public class Sortowanie {
    private int[] liczby = new int[10];

    public void wczytajLiczby() {
        Scanner skaner = new Scanner(System.in);
        System.out.println("Podaj 10 liczb całkowitych:");
        for (int i = 0; i < liczby.length; i++) {
            System.out.print("Podaj liczbę " + (i + 1) + ": ");
            liczby[i] = skaner.nextInt();
        }
    }

    public void sortujMalejaco() {
        int n = liczby.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (liczby[j] < liczby[j + 1]) {
                    int tymczasowa = liczby[j];
                    liczby[j] = liczby[j + 1];
                    liczby[j + 1] = tymczasowa;
                }
            }
        }
    }

    public void wyswietlLiczby() {
        System.out.println("\nPosortowana tablica malejąco:");
        for (int i = 0; i < liczby.length; i++) {
            System.out.print(liczby[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Sortowanie sortowanie = new Sortowanie();
        sortowanie.wczytajLiczby();
        sortowanie.sortujMalejaco();
        sortowanie.wyswietlLiczby();
    }
}
