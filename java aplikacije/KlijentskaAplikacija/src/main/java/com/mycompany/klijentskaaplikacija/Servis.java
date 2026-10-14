/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.klijentskaaplikacija;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Field;
import retrofit2.http.Path;

/**
 *
 * @author milic
 */
public interface Servis {
    
    @GET("korisnik")
    Call<String> dohvatiKorisnike();
    
    @FormUrlEncoded
    @PUT("korisnik/email")
    Call<String> promeniEmail( @Field("id") int id,@Field("email") String email);
    
    @FormUrlEncoded
    @PUT("korisnik/mesto")
    Call<String> promeniMesto(@Field("id") int id, @Field("mesto") String mesto);
    
    @FormUrlEncoded
    @POST("korisnik")
    Call<String> napraviKorisnika(@Field("ime") String ime, @Field("email") String email, @Field ("godiste") int godiste, @Field("pol") String pol, @Field("mesto") String mesto);
    
    @GET("mesto")
    Call<String> dohvatiSvaMesta();
    
    @FormUrlEncoded
    @POST("mesto")
    Call<String> napraviMesto(@Field ("naziv") String naziv);
    
    @GET("kategorija")
    Call<String> dohvatiKategorije();
    
    @FormUrlEncoded
    @POST("kategorija")
    Call<String> napraviKategoriju(@Field("naziv") String naziv);
    
    @GET("audiosnimak")
    Call<String> dohvatiSnimke();
    
    @GET("audiosnimak/kategorija/{id}")
    Call<String> dohvatiKategorijeSnimka(@Path("id") int id);
    
    @FormUrlEncoded
    @PUT("audiosnimak/naziv")
    Call<String> promeniNaziv(@Field ("id") int id, @Field("naziv") String naziv, @Field ("idK") int idK);
    
    @FormUrlEncoded
    @PUT("audiosnimak/kategorija")
    Call<String> dodajKategoriju(@Field ("id") int id, @Field ("kategorija") String kategorija, @Field("idK") int idK);
    
    @FormUrlEncoded
    @POST("audiosnimak")
    Call<String> napraviSnimak(@Field ("naziv") String naziv, @Field ("trajanje") int trajanje, @Field("id") int idVlasnik, @Field ("datum") String datum);
    
    @DELETE("audiosnimak/{id}/{idK}")
    Call<String> izbrisiSnimak(@Path("id") int id, @Path ("idK") int idK);
    
    @GET("omiljeno/{idK}")
    Call<String> dohvatiOmiljene(@Path("idK") int idK);

    @FormUrlEncoded
    @POST("omiljeno")
    Call<String> dodajOmiljeno(@Field("idKorisnika") int idK, @Field("idAudioSnimka") int idA);
    
    @GET("ocena/{id}")
    Call<String> dohvatiOcene(@Path("id") int idA);
    
    @FormUrlEncoded
    @PUT("ocena/promena")
    Call<String> promeniOcenu(@Field("idAudioSnimka") int idA, @Field("idKorisnika") int idK, @Field("ocena") int ocena);

    @FormUrlEncoded
    @POST("ocena")
    Call<String> postaviOcenu(@Field("idAudioSnimka") int idA, @Field("idKorisnika") int idK, @Field("ocena") int ocena, @Field("datumVreme") String datumVreme);

    @DELETE("ocena/{idK}/{idA}")
    Call<String> obrisiOcenu(@Path("idK") int idK, @Path("idA") int idA);
    
    @GET("paket")
    Call<String> dohvatiPakete();
    
    @FormUrlEncoded
    @PUT("paket/cena")
    Call<String> promeniCenu(@Field("id") int id, @Field("cena") int cena);
    
    @FormUrlEncoded
    @POST("paket")
    Call<String> napraviPaket(@Field ("cena") int cena);
    
    @GET("slusanje/{idA}")
    Call<String> dohvatiSlusanja(@Path("idA") int idA);
    
    @FormUrlEncoded
    @POST("slusanje")
    Call<String> postaviSlusanje(@Field("idKorisnika") int idK, @Field("idAudioSnimka") int idA, @Field("datum") String datum, @Field("pocetak") int pocetak, @Field("kraj") int kraj);

    @GET("pretplata/{idK}")
    Call<String> dohvatiPretplate(@Path("idK") int idK);
    
    @FormUrlEncoded
    @POST("pretplata")
    Call<String> postaviPretplatu(@Field("idK") int idK, @Field("idP") int idP, @Field("datum") String datum);

}
