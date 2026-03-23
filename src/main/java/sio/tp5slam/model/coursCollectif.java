package sio.tp5slam.model;

public class CoursCollectif extends Cours {
    private String nomCours;
    private int nbPlacesMaxi;
    private int ageMini;

    public CoursCollectif(int idCours, double prixCours, String nomCours, int ageMini, int nbPlacesMaxi) {
        (idCours, prixCours);
        this.nomCours = nomCours;
        this.ageMini = ageMini;
        this.nbPlacesMaxi = nbPlacesMaxi;
    }

  // pas fini ici

    @Override
    public String getInfos() {
        return super.getInfos() + " Nom : " + nomCours + " Age mini : " + ageMini + " Nb Places : " + nbPlacesMaxi;
    }
}