// Änderungen: Claude Opus 5.5, 10.12.2026 (@Serial, ObjectInputFilter, catch zusammengefasst)
package streams;
import domainLogic.HerstellerImpl;
import domainLogic.KuchenOperation;
import domainLogic.ObstkuchenImpl;
import verwaltung.Hersteller;

import java.io.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


public class SerializableItem {

    public SerializableItem reference;
    public transient String transientString;

    public static void serialize(String filename, Collection<SerializableItem> items){
        try (ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(filename))){
            serialize(oos,items);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void serialize(ObjectOutput objectOutput, Collection<SerializableItem> items) throws IOException {

        objectOutput.writeObject(items);
    }



    public static Collection<SerializableItem> deserialize(String filename){
        try (ObjectInputStream ois=new ObjectInputStream(new FileInputStream(filename))){

            return deserialize(ois);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
    @SuppressWarnings("unchecked")
    public static Collection<SerializableItem> deserialize(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return (Collection<SerializableItem>)objectInput.readObject();
    }
    public static void main(String[] args) {
        int cnt=2;
        ArrayList<SerializableItem> items=new ArrayList<>(cnt);
        KuchenOperation op = new KuchenOperation(10);
        HerstellerImpl hersteller = new HerstellerImpl("TesteHersteller");
        op.herstellerEinfuegen(hersteller);

        op.einfugen(new ObstkuchenImpl(hersteller, List.of(),200, Duration.ofDays(5),new BigDecimal(10.50)
                ,"Apfel",null));
        op.einfugen(new ObstkuchenImpl(hersteller, List.of(),125, Duration.ofDays(5),new BigDecimal(12.50)
                ,"Kirsche",null));
        op.einfugen(new ObstkuchenImpl(hersteller, List.of(),225, Duration.ofDays(5),new BigDecimal(11.50)
                ,"Birne",null));
        items.add(op);

        System.out.println("Vor dem speichern:" + op.auflisten().length);
        serialize("automat.ser",items);
        System.out.println("------------");
        Collection<SerializableItem> loaded = deserialize("automat.ser");


       
    }

}
