
package services;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;
import kuchen.Allergen;

import java.util.Set;

public class CLIQueryServiceImpl implements CLIQueryService {

    private final KuchenOperation kuchenOperation;

    public CLIQueryServiceImpl(KuchenOperation kuchenOperation) {
        this.kuchenOperation = kuchenOperation;
    }

    @Override
    public VerwaltbarerKuchen[] getKuchen() {
        return kuchenOperation.auflisten();
    }

    @Override
    public Set<Allergen> getAllergeneVorhanden() {
        return kuchenOperation.allergeneVorhanden();
    }

    @Override
    public Set<Allergen> getAllergeneAbwesend() {
        return kuchenOperation.allergeneAbwesend();
    }
}
