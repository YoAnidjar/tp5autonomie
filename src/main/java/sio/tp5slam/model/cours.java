package sio.tp5slam.model;

public class cours implements iCalcul, Comparable<cours> {
    protected int idCours;
    protected double prixCours;

    public cours(int idCours, double prixCours) {
        this.idCours = idCours;
        this.prixCours = prixCours;
    }

    @Override
    public double getPrix() {
        return prixCours; // Le prix total d'un cours simple correspond à son prix de base [cite: 15]
    }

    public String getInfos() {
        return "Numéro : " + idCours;
    }

    @Override
    public int compareTo(cours autre) {
        // Permet de trier les objets sur le prix total
        return Double.compare(this.getPrix(), autre.getPrix());
    }
}