
public class StudentService {

    public String chargerProfil() {

        long debut = System.currentTimeMillis();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Chargement interrompu";
        }

        long duree = System.currentTimeMillis() - debut;

        return "Nom : Oumaima\n"
                + "Filiere : Genie Informatique\n"
                + "Niveau : GI2\n"
                + "Thread : " + Thread.currentThread().getName()
                + "\nDuree : " + duree + " ms";
    }

    public String chargerNotes() {

        long debut = System.currentTimeMillis();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Chargement interrompu";
        }

        long duree = System.currentTimeMillis() - debut;

        return "Java : 16\n"
                + "Python : 17\n"
                + "Bases de donnees : 15\n"
                + "Moyenne : 16\n"
                + "Thread : " + Thread.currentThread().getName()
                + "\nDuree : " + duree + " ms";
    }

    public String chargerPlanning() {

        long debut = System.currentTimeMillis();

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Chargement interrompu";
        }

        long duree = System.currentTimeMillis() - debut;

        return "Lundi : Java\n"
                + "Mardi : Python\n"
                + "Mercredi : Reseaux\n"
                + "Jeudi : Bases de donnees\n"
                + "Thread : " + Thread.currentThread().getName()
                + "\nDuree : " + duree + " ms";
    }
}

