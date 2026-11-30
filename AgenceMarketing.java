public class AgenceMarketing {
    private String nomAgence;
    private CampagnePub[] catalogue;
    private int nbCamp;

    public AgenceMarketing(String nomAgence, int capaciteMax) {
        this.nomAgence = nomAgence;
        catalogue = new CampagnePub[capaciteMax];
        nbCamp = 0;
    }

    public boolean ajouterCampagne(CampagnePub c) {
        if (nbCamp < catalogue.length) {
            catalogue[nbCamp] = c;
            nbCamp++;
            return true;
        }
        System.out.println(" plus de place dans le catalogue");
        return false;
    }

    public CampagnePub rechercherPremiereInactive() {
        int i = 0;
        while (i < nbCamp) {
            if (catalogue[i].isEstActive() == false) {
                return catalogue[i];
            }
            i++;
        }
        return null;
    }

    public int compterCampagnesJusquauPlafond(double plafondTotal) {
        double cumul = 0;
        int nb = 0;
        int i = 0;
        if (nbCamp == 0) {
            return 0;
        }
        do {
            cumul = cumul + catalogue[i].calculerCoutTotal();
            if (cumul <= plafondTotal) {
                nb++;
            }
            i++;
        } while (cumul <= plafondTotal && i < nbCamp);
        return nb;
    }

    public void afficherToutesLesCampagnes() {
        for (int i = 0; i < nbCamp; i++) {
            catalogue[i].afficher();
        }
    }

    public static void main(String[] args) {
        AgenceMarketing agence = new AgenceMarketing("tunis", 3);

        CampagnePub c1 = new CampagnePub("C11", "abc", 1000, "aaa");
        CampagnePub c2 = new CampagnePub("C12", "cbd", 500, "nbvcg");
        c2.setEstActive(false);

        agence.ajouterCampagne(c1);
        agence.ajouterCampagne(c2);
        

        agence.afficherToutesLesCampagnes();

        CampagnePub inactive = agence.rechercherPremiereInactive();
        if (inactive != null) {
            System.out.println("Premiere inactive : " + inactive.getId());
        } else {
            System.out.println(" la campagne inactive n'existe pas");
        }

        int nb = agence.compterCampagnesJusquauPlafond(1800);
        System.out.println("Campagnes retenues : " + nb);
    }
}