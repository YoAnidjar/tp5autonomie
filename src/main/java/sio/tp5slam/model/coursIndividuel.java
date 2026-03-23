package sio.tp5slam.model;

import javax.sound.midi.Instrument;

public class CoursIndividuel extends Cours {
    private Instrument lInstrument;

    public CoursIndividuel(int idCours, double prixCours, Instrument lInstrument) {
        super(idCours, prixCours);
        this.lInstrument = lInstrument;
    }



    @Override
    public String getInfos() {
        return super.getInfos() + " Instrument : " + lInstrument.getNomInstrument();
    }
}