/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.klijentskaaplikacija;

import java.io.IOException;
import java.util.Scanner;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/**
 *
 * @author milic
 */
public class KlijentskaAplikacija {


    public static void main(String[] args) {
        
        Retrofit retrofit = new Retrofit.Builder().baseUrl("http://localhost:8080/CentralniSistem/resources/").addConverterFactory(ScalarsConverterFactory.create()).build();
        Servis servis = retrofit.create(Servis.class);
        int korisnik = 0;
        
        System.out.println("Dobrodosli u sistem audio snimaka!\n");
        Scanner scanner = new Scanner(System.in);
        Call<String> call;
        
        try {
            while (true){
                if (korisnik>0){
                    System.out.println("Trenutno se zahtevi izvrsavaju u ime korisnika sa id=" + korisnik);
                }
                else{
                    System.out.println("\nTrenutno se zahtevi ne izvrsavaju u ime nekog od korisnika");
                }
                System.out.println("ODABERITE ZAHTEV ZA IZVRSAVANJE:");
                System.out.println("-1:\tIzlaz");
                System.out.println(" 0:\tOdabir korisnika za izvrsavanje");
                System.out.println(" 1:\tKreiranje mesta");
                System.out.println(" 2:\tKreiranje korisnika");
                System.out.println(" 3:\tPromena email adrese korisnika");
                System.out.println(" 4:\tPromena mesta korisnika");
                System.out.println(" 5:\tKreiranje kategorije");
                System.out.println(" 6:\tKreiranje audio snimka");
                System.out.println(" 7:\tPromena naziva audio snimka");
                System.out.println(" 8:\tDodavanje kategorije audio snimku");
                System.out.println(" 9:\tKreiranje paketa");
                System.out.println(" 10:\tPromena mesecne cene za paket");
                System.out.println(" 11:\tKreiranje pretplate korisnika na paket");
                System.out.println(" 12:\tKreiranje slusanja audio snimka od strane korisnika");
                System.out.println(" 13:\tDodavanje audio snimka u omiljene od strane korisnika");
                System.out.println(" 14:\tKreiranje ocene korisnika za audio snimak");
                System.out.println(" 15:\tMenjanje ocene korisnika za audio snimak");
                System.out.println(" 16:\tBrisanje ocene korisnika za audio snimak");
                System.out.println(" 17:\tBrisanje audio snimka od strane korisnika koji ga je kreirao");
                System.out.println(" 18:\tDohvatanje svih mesta");
                System.out.println(" 19:\tDohvatanje svih korisnika");
                System.out.println(" 20:\tDohvatanje svih kategorija");
                System.out.println(" 21:\tDohvatanje svih audio snimaka");
                System.out.println(" 22:\tDohvatanje kategorija za odredjeni audio snimak");
                System.out.println(" 23:\tDohvatanje svih paketa");
                System.out.println(" 24:\tDohvatanje svih pretplata za korisnika");
                System.out.println(" 25:\tDohvatanje svih slusanja za audio snimak");
                System.out.println(" 26:\tDohvatanje svihb ocena za audio snimak");
                System.out.println(" 27:\tDohvatanje liste omiljenih audio snimaka za korisnika\n:");
                
                int zahtev = scanner.nextInt();
                scanner.nextLine();
                
                if (zahtev == -1){
                    break;
                }
                
                switch(zahtev){
                    case(0):{
                        call = servis.dohvatiKorisnike();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        System.out.println("Odaberite id korisnika: ");
                        //mozda odmah proveri da li je okej
                        korisnik = scanner.nextInt();
                        System.out.println("");
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nId korisnika mora biti pozitivan broj");
                        }
                        break;
                    }
                    case(1):{
                        System.out.println("Unesite ime mesta za kreiranje: ");
                        String ime = scanner.nextLine();
//                        System.out.println("");
                        call = servis.napraviMesto(ime);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(2):{
                        System.out.println("Unesite ime i prezime novog korisnika:");
                        String ime = scanner.nextLine();
                        System.out.println("Unesite email novog korisnika:");
                        String email = scanner.nextLine();
                        System.out.println("Unesite pol novog korisnika:");
                        String pol = scanner.nextLine();
                        System.out.println("Unesite mesto novog korisnka:");
                        String mesto = scanner.nextLine();
                        System.out.println("Unesite godiste novog korisnika:");
                        int godiste = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.napraviKorisnika(ime, email, godiste, pol, mesto);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(3):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite novi email za korisnika:");
                        String email = scanner.nextLine();
                        call = servis.promeniEmail(korisnik, email);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(4):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite novo mesto za korisnika:");
                        String mesto = scanner.nextLine();
                        call = servis.promeniMesto(korisnik, mesto);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(5):{
                        System.out.println("Unesite ime nove kategorije:");
                        String naziv = scanner.nextLine();
                        call = servis.napraviKategoriju(naziv);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(6):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite naziv novog audio snimka:");
                        String naziv = scanner.nextLine();
                        System.out.println("Unesite trajanje (u sekundama) novog audio snimka:");
                        int trajanje = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite datum postavljanja novog audio snimka (YYYY-MM-DD):");
                        String datum = scanner.nextLine();
                        call = servis.napraviSnimak(naziv, trajanje, korisnik, datum);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(7):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj snimka kome zelite da promenite naziv: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite novi naziv audio snimka:");
                        String naziv = scanner.nextLine();
                        call = servis.promeniNaziv(id, naziv, korisnik);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(8):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite id snimka kome zelite da dodate kategoriju: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite naziv nove kategorije audio snimka:");
                        String naziv = scanner.nextLine();
                        call = servis.dodajKategoriju(id, naziv, korisnik);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(9):{
                        System.out.println("Unesite cenu novog paketa:");
                        int cena = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.napraviPaket(cena);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(10):{
                        System.out.println("Unesite broj paketa ciju cenu zelite da promenite:");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite novu cenu paketa:");
                        int cena = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.promeniCenu(id, cena);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(11):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj paketa za pretplatu:");
                        int paket = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite datum pretplate (YYYY-MM-DD):");
                        String datum = scanner.nextLine();
                        call = servis.postaviPretplatu(korisnik, paket, datum);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(12):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka koji korisnik slusa:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite datum kada korisnik slusa audio snimak:");
                        String datum = scanner.nextLine();
                        System.out.println("Unesite prvi sekund audio snimka koji je korisnik odlusao:");
                        int pocetak = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite zadnji sekund audio snimka koji je korisnik odslusao:");
                        int kraj = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.postaviSlusanje(korisnik, snimak, datum, pocetak, kraj);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(13):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka koji korisnik dodaje u listu omiljenih:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.dodajOmiljeno(korisnik, snimak);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(14):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka koji korisnik ocenjuje:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite datum kada korisnik ocenjuje audio snimak:");
                        String datum = scanner.nextLine();
                        System.out.println("Unesite ocenu koju korisnik daje snimku:");
                        int ocena = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.postaviOcenu(snimak, korisnik, ocena, datum);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(15):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka za koji korisnik menja ocenu:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Unesite novu ocenu:");
                        int ocena = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.promeniOcenu(snimak, korisnik, ocena);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(16):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka za koji se ocena brise:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.obrisiOcenu(korisnik, snimak);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(17):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        System.out.println("Unesite broj audio snimka koji korisnik brise:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.izbrisiSnimak(snimak, korisnik);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(18):{
                        call = servis.dohvatiSvaMesta();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(19):{
                        call = servis.dohvatiKorisnike();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(20):{
                        call = servis.dohvatiKategorije();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(21):{
                        call = servis.dohvatiSnimke();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(22):{
                        System.out.println("Unesite broj audio snimka za koji dohvatate kategorije:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.dohvatiKategorijeSnimka(snimak);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(23):{
                        call = servis.dohvatiPakete();
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(24):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        call = servis.dohvatiPretplate(korisnik);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(25):{
                        System.out.println("Unesite broj audio snimka za koji dohvatate slusanja:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.dohvatiSlusanja(snimak);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(26):{
                        System.out.println("Unesite broj audio snimka za koji dohvatate ocene:");
                        int snimak = scanner.nextInt();
                        scanner.nextLine();
                        call = servis.dohvatiOcene(snimak);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    case(27):{
                        if (korisnik<=0){
                            System.out.println("GRESKA:\nOvaj zahtev se ne moze izvrsiti bez prethodnog odabira korisnika");
                            break;
                        }
                        call = servis.dohvatiOmiljene(korisnik);
                        retrofit2.Response<String> rezultat = call.execute();
                        String odgovor = "GRESKA";
                        if (rezultat.isSuccessful()) {
                            odgovor = rezultat.body();
                        }
                        System.out.println(odgovor);
                        break;
                    }
                    default:
                        System.out.println("Odabrali ste broj zahteva koji nije u ponudi. \n");
                }
            }
            
            System.out.println("\nKRAJ RADA");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
