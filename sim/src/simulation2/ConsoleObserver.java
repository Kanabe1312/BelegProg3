package simulation2;

import domainLogic.GLObserver;
import domainLogic.VerwaltbarerKuchen;

public class ConsoleObserver implements GLObserver {

    @Override
    public void onKuchenEingefuegt(VerwaltbarerKuchen kuchen) {
        System.out.println("[Observer] Kuchen mit Fachnummer " + kuchen.getFachnummer() + " wurde eingefuegt.");
    }

    @Override
    public void onKuchenGeloescht(VerwaltbarerKuchen kuchen) {
        System.out.println("[Observer] Kuchen mit Fachnummer " + kuchen.getFachnummer() + " wurde geloescht.");
    }
}
