package domainLogic;

import verwaltung.Hersteller;

public class HerstellerImpl implements Hersteller, java.io.Serializable {
    private static final long serialVersionUID=1L;

    private final String name;

    public HerstellerImpl(String name){
        this.name = name;
    }

    @Override
    public String getName(){
        return name;
    }
}
