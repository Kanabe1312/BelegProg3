
package domainLogic;

public interface GLObserver {

    void onKuchenEingefuegt(VerwaltbarerKuchen kuchen);

    void onKuchenGeloescht(VerwaltbarerKuchen kuchen);
}
