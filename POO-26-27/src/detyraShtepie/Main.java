package detyraShtepie;

public class Main {
    public static void main(String[]args) {

        // Oferta e pare
        Pajisja[] oferta1 = {
                new Kamera(),
                new RegjistruesiAudio(),
                new Drita()
        };

        int oret = 3;
        int totali = 0;

        if (oret > 0) {
            for (int i = 0; i < oferta1.length; i++) {
                int cmimi = oferta1[i].llogaritCmimin(oret);
                System.out.println(oferta1[i].getEmri() + " - " + cmimi + " euro");
                totali += cmimi;
            }
            System.out.println("Gjithsej - " + totali + " euro");
        } else {
            System.out.println("Numri i oreve duhet te jete pozitiv!");
        }

        System.out.println();

        // Oferta e dyte
        Pajisja[] oferta2 = {
                new Mikrofoni(),
                new Kamera(),
                new RegjistruesiAudio()
        };

        oret = 4;
        totali = 0;

        if (oret > 0) {
            for (int i = 0; i < oferta2.length; i++) {
                int cmimi = oferta2[i].llogaritCmimin(oret);
                System.out.println(oferta2[i].getEmri() + " - " + cmimi + " euro");
                totali += cmimi;
            }
            System.out.println("Gjithsej - " + totali + " euro");
        } else {
            System.out.println("Numri i oreve duhet te jete pozitiv!");
        }
    }
}

class Pajisja {
    private String emri;

    public Pajisja(String emri) {
        this.emri = emri;
    }

    public String getEmri() {
        return emri;
    }

    public int llogaritCmimin(int oret) {
        return 0;
    }
}

class Kamera extends Pajisja {

    public Kamera() {
        super("Kamera");
    }

    @Override
    public int llogaritCmimin(int oret) {
        return 5 * oret;
    }
}

class RegjistruesiAudio extends Pajisja {

    public RegjistruesiAudio() {
        super("Regjistruesi i audios");
    }

    @Override
    public int llogaritCmimin(int oret) {
        return 6;
    }
}

class Drita extends Pajisja {

    public Drita() {
        super("Drita e studios");
    }

    @Override
    public int llogaritCmimin(int oret) {
        if (oret <= 2) {
            return 4 * oret;
        } else {
            return 8 + (oret - 2) * 2;
        }
    }
}

class Mikrofoni extends Pajisja {

    public Mikrofoni() {
        super("Mikrofoni");
    }

    @Override
    public int llogaritCmimin(int oret) {
        return 10 * oret;
    }
}
/*
Krahasimi:
Totali i pritur per oferten e pare eshte 31 euro
dhe programi shfaq 31 euro.

Totali i pritur per oferten e dyte eshte 66 euro
dhe programi shfaq 66 euro.

Shpjegimi:
Rregullat e cmimeve i kam vendosur ne metoden
llogaritCmimin() brenda seciles klase te pajisjeve.
Nese studioja shton nje pajisje te re, duhet te krijohet
nje klase e re qe trashegon klasen Pajisja dhe te
percaktohet cmimi i saj duke mbishkruar metoden
llogaritCmimin().
 */