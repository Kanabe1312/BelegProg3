package services;

import domainLogic.VerwaltbarerKuchen;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.util.Map;
import java.util.Set;

public interface CLIQueryService {
    VerwaltbarerKuchen[] getKuchen();
    Set<Allergen> getAllergeneVorhanden();
    Set<Allergen> getAllergeneAbwesend();
}
