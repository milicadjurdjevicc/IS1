package entiteti;

import entiteti.Korisnik;
import entiteti.Paket;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-07-15T20:31:24")
@StaticMetamodel(Pretplata.class)
public class Pretplata_ { 

    public static volatile SingularAttribute<Pretplata, Date> datum;
    public static volatile SingularAttribute<Pretplata, Korisnik> idKor;
    public static volatile SingularAttribute<Pretplata, Paket> idPak;
    public static volatile SingularAttribute<Pretplata, Integer> id;
    public static volatile SingularAttribute<Pretplata, Integer> cena;

}