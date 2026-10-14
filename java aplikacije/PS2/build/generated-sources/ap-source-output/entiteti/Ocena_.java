package entiteti;

import entiteti.Audiosnimak;
import entiteti.Korisnik;
import entiteti.OcenaPK;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-07-16T22:36:07")
@StaticMetamodel(Ocena.class)
public class Ocena_ { 

    public static volatile SingularAttribute<Ocena, Audiosnimak> audiosnimak;
    public static volatile SingularAttribute<Ocena, Date> datumVreme;
    public static volatile SingularAttribute<Ocena, OcenaPK> ocenaPK;
    public static volatile SingularAttribute<Ocena, Integer> ocena;
    public static volatile SingularAttribute<Ocena, Korisnik> korisnik;

}