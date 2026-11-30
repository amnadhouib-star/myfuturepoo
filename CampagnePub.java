
public class CampagnePub {

    // 1. Attributs privés
    private String id;
    private String nomClient;
    private double budgetBase;
    private String typeMedia;
    private boolean estActive;

    // 2. Getters et Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public double getBudgetBase() {
        return budgetBase;
    }

    public void setBudgetBase(double budgetBase) {
        if (budgetBase > 0) {
            this.budgetBase = budgetBase;
        } else {
            System.out.println("Attention : budget invalide !");
            this.budgetBase = 100.0;
        }
    }

    public String getTypeMedia() {
        return typeMedia;
    }

    public void setTypeMedia(String typeMedia) {
        this.typeMedia = typeMedia;
    }

    public boolean isEstActive() {
        return estActive;
    }

    public void setEstActive(boolean estActive) {
        this.estActive = estActive;
    }

    // 3. Constructeur complet

    public CampagnePub(String id, String nomClient,
                       double budgetBase, String typeMedia) {

        this.id = id;
        this.nomClient = nomClient;
        setBudgetBase(budgetBase);
        this.typeMedia = typeMedia;
        this.estActive = true;
    }

    // 4. Constructeur raccourci avec chaînage

    public CampagnePub(String id, String nomClient) {
        this(id, nomClient, 200.0, "Social");
    }

    // 5. Calculer le coût total

    public double calculerCoutTotal() {

        double coutTotal;

        switch (typeMedia) {

            case "Social":
                coutTotal = budgetBase * 1.15;
                break;

            case "Search":
                coutTotal = budgetBase * 1.20;
                break;

            case "Display":
                coutTotal = budgetBase * 1.10;
                break;

            default:
                coutTotal = budgetBase * 1.05;
        }

        return coutTotal;
    }

    // 6. Afficher les informations

    public void afficher() {

        System.out.println(
            id + " | " +
            nomClient + " | " +
            typeMedia + " | " +
            budgetBase + " DT | " +
            calculerCoutTotal() + " DT | " +
            estActive
        );
    }
}


