package entiteti;

import entiteti.Audiosnimak;
import entiteti.Korisnik;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-07-16T22:36:07")
@StaticMetamodel(Slusanje.class)
public class Slusanje_ { 

    public static volatile SingularAttribute<Slusanje, Integer> prviOdslusaniSekund;
    public static volatile SingularAttribute<Slusanje, Audiosnimak> idSni;
    public static volatile SingularAttribute<Slusanje, Korisnik> idKor;
    public static volatile SingularAttribute<Slusanje, Integer> id;
    public static volatile SingularAttribute<Slusanje, Integer> zadnjiOdslusaniSekund;
    public static volatile SingularAttribute<Slusanje, Date> datumVremePocetka;

}