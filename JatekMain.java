package Memoriajatek;

public class JatekMain {
    static void main(String[] args) {
        char[][] joTabla = {
                {'a', 'b', 'c', 'd'},
                {'c', 'a', 'd', 'b'}
        };
        char[][] rosszTabla = {
                {'a', 'b', 'c', 'd'},
                {'c', 'a', 'a', 'b','a'}
        };
        try {
            Jatek j = new Jatek(rosszTabla);

            System.out.println(j.megnez(0, 0, 1, 1));
            System.out.println(j.megnez(1, 0, 0, 2));
            System.out.println(j.megnez(0, 1, 1, 3));
            System.out.println(j.megnez(0, 3, 1, 2));

        } catch (MemoriaException e) {
            System.out.println(e.getMessage());
        }
    }
}
