package domainLogic;

abstract class VerwaltbarerKuchenBasis implements VerwaltbarerKuchen {

    private int fachnummer;

    @Override
    public int getFachnummer() {
        return fachnummer;
    }

    void setFachnummer(int fachnummer) {
        this.fachnummer = fachnummer;
    }
}