package Memoriajatek;

public class Jatek {
    private char[][] tabla;
    private boolean jatekVege;

    public Jatek(char[][] tabla) {
        jatekVege = false;
        if (tabla.length == 2 && tabla[0].length == 4) {
            this.tabla = tabla;
            int a = 0;
            int b = 0;
            int c = 0;
            int d = 0;
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 4; j++) {
                    if (tabla[i][j] == 'a') {
                        a++;
                    } else if (tabla[i][j] == 'b') {
                        b++;
                    } else if (tabla[i][j] == 'c') {
                        c++;
                    } else if (tabla[i][j] == 'd') {
                        d++;
                    }

                }
            }

            if (a == 2 && b == 2 && c == 2 && d == 2) {
                System.out.println("Megfelelő tábla!");
            } else {
                throw new MemoriaException("Hibás tábla!");
            }
        }
    }


    public String megnez(int x1, int y1, int x2, int y2) {
        if (jatekVege) {
            return "A jatek mar veget ert!";
        }
        if (x1 < 0 || x1 >= 2 || y1 < 0 || y1 >= 4 ||
                x2 < 0 || x2 >= 2 || y2 < 0 || y2 >= 4) {

            return "Ervenytelen koordinatak!";
        }

        if (x1 == x2 && y1 == y2) {
            return "Ugyanazt a lapot valasztottad!";
        }

        if (tabla[x1][y1] == '*' || tabla[x2][y2] == '*') {
            return "Ez a lap mar fel van forditva!";
        }
        else if (tabla[x1][y1] == tabla[x2][y2]) {

            tabla[x1][y1] = '*';
            tabla[x2][y2] = '*';

            int csillag = 0;

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 4; j++) {
                    if (tabla[i][j] == '*') {
                        csillag++;
                    }
                }
            }

            if (csillag == 8) {
                jatekVege = true;
                throw new MemoriaException("Nyert!");
            }

            return "A ket betu megegyezik!";
        }
        else {
            return "A ket betu kulonbozik!" +
                    tabla[x1][y1] + " " + tabla[x2][y2];
        }
    }
}
