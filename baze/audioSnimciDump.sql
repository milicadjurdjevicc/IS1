CREATE DATABASE  IF NOT EXISTS `audiosnimci` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `audiosnimci`;
-- MySQL dump 10.13  Distrib 8.0.40, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: audiosnimci
-- ------------------------------------------------------
-- Server version	8.0.40

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `audiosnimak`
--

DROP TABLE IF EXISTS `audiosnimak`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audiosnimak` (
  `id` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(45) NOT NULL,
  `trajanje` int NOT NULL,
  `idKor` int NOT NULL,
  `datumPostavljanja` datetime NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_audioSnimak_idKor_idx` (`idKor`),
  CONSTRAINT `FK_audioSnimak_idKor` FOREIGN KEY (`idKor`) REFERENCES `korisnik` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audiosnimak`
--

LOCK TABLES `audiosnimak` WRITE;
/*!40000 ALTER TABLE `audiosnimak` DISABLE KEYS */;
INSERT INTO `audiosnimak` VALUES (2,'Zlocin i kazna',36000,8,'2023-05-08 18:00:00'),(4,'Novosti dana 5.4.2020.',2000,3,'2020-05-04 23:30:36'),(5,'Rabits in wilderness',4000,12,'2021-10-17 17:00:01'),(6,'Mirni zvukovi',3500,10,'2024-04-08 08:08:51'),(7,'MR podkast sa specijalnim gostom',5000,3,'2020-10-02 20:30:50'),(8,'Crime and punishment',35000,8,'2023-05-09 14:32:00'),(9,'Sinusna i kosinusna teorema',2628,2,'2022-03-03 13:03:33'),(10,'Uvod u anatomiju',2500,11,'2019-09-14 14:09:19'),(11,'MR novogodisnji podkast',2000,3,'2020-01-01 08:00:45'),(12,'Alisa u zemlji cuda',9000,14,'2025-05-05 05:05:05'),(13,'Maza i Lunja',8000,14,'2025-05-06 05:05:05'),(14,'Weightless',250,15,'2021-03-21 12:35:02'),(15,'Ljubavna pesma',150,6,'2023-04-04 16:04:40'),(16,'La-la-la',130,14,'2020-11-24 11:13:56'),(17,'Kako se pravi kormilo',2000,2,'2024-06-30 08:10:15'),(23,'novi snimak',5000,1,'2025-05-05 00:00:00'),(24,'Specijalno gostovanje poznate licnosti',6000,20,'2022-05-05 00:00:00');
/*!40000 ALTER TABLE `audiosnimak` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kategorija`
--

DROP TABLE IF EXISTS `kategorija`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `kategorija` (
  `id` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kategorija`
--

LOCK TABLES `kategorija` WRITE;
/*!40000 ALTER TABLE `kategorija` DISABLE KEYS */;
INSERT INTO `kategorija` VALUES (1,'audio knjiga'),(2,'kurs'),(3,'muzika'),(4,'podkast'),(5,'intervju'),(6,'dokumentarac'),(8,'meditacija'),(9,'na srpskom'),(10,'na engleskom'),(11,'vesti'),(12,'nastup');
/*!40000 ALTER TABLE `kategorija` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `korisnik`
--

DROP TABLE IF EXISTS `korisnik`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `korisnik` (
  `id` int NOT NULL AUTO_INCREMENT,
  `ime` varchar(45) NOT NULL,
  `email` varchar(45) NOT NULL,
  `godiste` int NOT NULL,
  `pol` varchar(1) NOT NULL,
  `idMes` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_korisnik_idMes_idx` (`idMes`),
  CONSTRAINT `FK_korisnik_idMes` FOREIGN KEY (`idMes`) REFERENCES `mesto` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `korisnik`
--

LOCK TABLES `korisnik` WRITE;
/*!40000 ALTER TABLE `korisnik` DISABLE KEYS */;
INSERT INTO `korisnik` VALUES (1,'Milica Djurdjevic','milicadjurdjevicc@gmail.com',2003,'Z',1),(2,'Dusan Milanovic','dulem@gmail.com',2004,'M',4),(3,'Marija Radivojevic','majaaa003@gmail.com',2003,'Z',3),(4,'Iva Milenkovic','ivka.milenkovic2@gmail.com',2002,'Z',1),(5,'Iva Popovic','kivkica@gmail.com',2003,'Z',1),(6,'Dusan Djurdjevic','dukidule@gmail.com',2005,'M',1),(7,'Andjela Mladenovic','djandja@gmail.com',2005,'Z',1),(8,'Ruza Bogdanovic','ruzaabogdanovic@gmail.com',2003,'Z',3),(9,'Minja Krivokapic','minjakrc@gmail.com',2003,'Z',4),(10,'Teodora Lazarevic','tlazarevic@gmail.com',2003,'Z',5),(11,'Stevan Vugdelija','stekii@gmail.com',2003,'M',6),(12,'Sofija Joksimovic','joksimovicsofija@gmail.com',2003,'Z',7),(13,'Luka Stojanic','luka03@gmail.com',2003,'M',8),(14,'Milinko Miletic','mmiillee@gmail.com',2003,'M',8),(15,'Mateja Ristanovic','matejarista@gmail.com',2003,'M',9),(16,'Nikolina Glisic','ninanikolina@gmail.com',2003,'Z',2),(17,'Lea Irt','leairt@gmail.com',2003,'Z',2),(18,'Roksanda Djurdjevic','roksanda@gmail.com',1971,'Z',10),(19,'Ana Popovic','annap@gmail.com',2004,'Z',3),(20,'Matija Stanimirovic','maki@gmail.com',2002,'M',10),(21,'Radomir Djurdjevic','rade@gmail.com',1964,'M',16),(22,'Vera Miletic','verica@gmail.com',1990,'Z',15);
/*!40000 ALTER TABLE `korisnik` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mesto`
--

DROP TABLE IF EXISTS `mesto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mesto` (
  `id` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mesto`
--

LOCK TABLES `mesto` WRITE;
/*!40000 ALTER TABLE `mesto` DISABLE KEYS */;
INSERT INTO `mesto` VALUES (1,'Cuprija'),(2,'Beograd'),(3,'Jagodina'),(4,'Pozarevac'),(5,'Boljevac'),(6,'Zajecar'),(7,'Arandjelovac'),(8,'Kosjeric'),(9,'Pozega'),(10,'Isakovo'),(11,'Paracin'),(12,'mesto'),(13,'Krusar'),(14,'Kragujevac'),(15,'Senje'),(16,'Sisevac');
/*!40000 ALTER TABLE `mesto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ocena`
--

DROP TABLE IF EXISTS `ocena`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ocena` (
  `idKor` int NOT NULL,
  `idSni` int NOT NULL,
  `ocena` int NOT NULL,
  `datumVreme` datetime NOT NULL,
  PRIMARY KEY (`idKor`,`idSni`),
  KEY `FK_ocena_idSni_idx` (`idSni`),
  CONSTRAINT `FK_ocena_idKor` FOREIGN KEY (`idKor`) REFERENCES `korisnik` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `FK_ocena_idSni` FOREIGN KEY (`idSni`) REFERENCES `audiosnimak` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ocena`
--

LOCK TABLES `ocena` WRITE;
/*!40000 ALTER TABLE `ocena` DISABLE KEYS */;
INSERT INTO `ocena` VALUES (1,14,5,'2021-01-06 18:54:19'),(1,15,5,'2021-01-05 00:00:00'),(5,17,5,'2024-07-06 06:47:43'),(10,17,3,'2024-07-30 09:36:58'),(16,9,4,'2022-03-05 15:00:38'),(17,5,1,'2023-03-06 14:29:33');
/*!40000 ALTER TABLE `ocena` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `omiljeni`
--

DROP TABLE IF EXISTS `omiljeni`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `omiljeni` (
  `idKor` int NOT NULL,
  `idSni` int NOT NULL,
  PRIMARY KEY (`idKor`,`idSni`),
  KEY `FK_omiljeni_idSni_idx` (`idSni`),
  CONSTRAINT `FK_omiljeni_idKor` FOREIGN KEY (`idKor`) REFERENCES `korisnik` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `FK_omiljeni_idSni` FOREIGN KEY (`idSni`) REFERENCES `audiosnimak` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `omiljeni`
--

LOCK TABLES `omiljeni` WRITE;
/*!40000 ALTER TABLE `omiljeni` DISABLE KEYS */;
INSERT INTO `omiljeni` VALUES (17,5),(9,6),(1,10),(11,10),(4,12),(2,13),(4,13),(1,14);
/*!40000 ALTER TABLE `omiljeni` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paket`
--

DROP TABLE IF EXISTS `paket`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paket` (
  `id` int NOT NULL AUTO_INCREMENT,
  `cena` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paket`
--

LOCK TABLES `paket` WRITE;
/*!40000 ALTER TABLE `paket` DISABLE KEYS */;
INSERT INTO `paket` VALUES (1,150),(2,300),(3,400);
/*!40000 ALTER TABLE `paket` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pretplata`
--

DROP TABLE IF EXISTS `pretplata`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pretplata` (
  `id` int NOT NULL AUTO_INCREMENT,
  `idKor` int NOT NULL,
  `idPak` int NOT NULL,
  `datum` datetime NOT NULL,
  `cena` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_pretplata_idKor_idx` (`idKor`),
  KEY `FK_pretplata_idPak_idx` (`idPak`),
  CONSTRAINT `FK_pretplata_idKor` FOREIGN KEY (`idKor`) REFERENCES `korisnik` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `FK_pretplata_idPak` FOREIGN KEY (`idPak`) REFERENCES `paket` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pretplata`
--

LOCK TABLES `pretplata` WRITE;
/*!40000 ALTER TABLE `pretplata` DISABLE KEYS */;
INSERT INTO `pretplata` VALUES (1,15,3,'2020-11-01 00:00:00',400),(2,15,3,'2021-03-01 00:00:00',400),(3,8,3,'2023-05-01 00:00:00',400),(4,2,3,'2022-02-01 00:00:00',400),(5,2,3,'2022-03-01 00:00:00',400),(6,3,3,'2020-05-01 00:00:00',400),(7,3,3,'2020-10-01 00:00:00',400),(8,3,3,'2020-01-01 00:00:00',400),(9,2,3,'2024-06-01 00:00:00',400),(10,12,3,'2021-10-01 00:00:00',400),(11,10,3,'2024-04-01 00:00:00',400),(12,11,3,'2019-09-01 00:00:00',400),(13,14,3,'2025-05-01 00:00:00',400),(14,14,3,'2020-11-01 00:00:00',400),(15,6,3,'2023-04-01 00:00:00',400),(16,2,1,'2025-06-01 00:00:00',150),(17,4,1,'2025-07-01 00:00:00',150),(18,7,1,'2025-04-01 00:00:00',150),(19,8,1,'2021-05-01 00:00:00',150),(20,8,1,'2023-12-01 00:00:00',150),(21,9,1,'2024-12-01 00:00:00',150),(22,1,2,'2021-01-01 00:00:00',300),(23,1,1,'2022-02-01 00:00:00',150),(24,5,2,'2025-07-01 00:00:00',300),(25,5,2,'2025-05-01 00:00:00',300),(26,5,2,'2025-06-01 00:00:00',300),(27,10,3,'2024-05-01 00:00:00',400),(28,10,3,'2024-06-01 00:00:00',400),(29,10,3,'2024-07-01 00:00:00',400),(32,13,2,'2020-04-01 00:00:00',300),(33,16,2,'2022-03-01 00:00:00',300),(34,17,2,'2023-03-01 00:00:00',300),(41,1,3,'2025-05-01 00:00:00',400),(42,20,3,'2022-05-01 00:00:00',400),(43,20,3,'2022-05-01 00:00:00',400);
/*!40000 ALTER TABLE `pretplata` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pripada`
--

DROP TABLE IF EXISTS `pripada`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pripada` (
  `idSni` int NOT NULL,
  `idKat` int NOT NULL,
  PRIMARY KEY (`idSni`,`idKat`),
  KEY `FK_pripada_idKat_idx` (`idKat`),
  CONSTRAINT `FK_pripada_idKat` FOREIGN KEY (`idKat`) REFERENCES `kategorija` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `FK_pripada_idSni` FOREIGN KEY (`idSni`) REFERENCES `audiosnimak` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pripada`
--

LOCK TABLES `pripada` WRITE;
/*!40000 ALTER TABLE `pripada` DISABLE KEYS */;
INSERT INTO `pripada` VALUES (2,1),(8,1),(12,1),(13,1),(9,2),(10,2),(14,3),(15,3),(16,3),(7,4),(11,4),(7,5),(24,5),(5,6),(17,6),(6,8),(2,9),(4,9),(7,9),(9,9),(10,9),(11,9),(12,9),(13,9),(15,9),(16,9),(17,9),(24,9),(5,10),(8,10),(14,10),(4,11);
/*!40000 ALTER TABLE `pripada` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `slusanje`
--

DROP TABLE IF EXISTS `slusanje`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `slusanje` (
  `id` int NOT NULL AUTO_INCREMENT,
  `datumVremePocetka` datetime NOT NULL,
  `prviOdslusaniSekund` int NOT NULL,
  `zadnjiOdslusaniSekund` int NOT NULL,
  `idKor` int NOT NULL,
  `idSni` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_slusanje_idKor_idx` (`idKor`),
  KEY `FK_slusanje_idKor_idx1` (`idSni`),
  CONSTRAINT `FK_slusanje_idKor` FOREIGN KEY (`idKor`) REFERENCES `korisnik` (`id`) ON UPDATE CASCADE,
  CONSTRAINT `FK_slusanje_idSni` FOREIGN KEY (`idSni`) REFERENCES `audiosnimak` (`id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `slusanje`
--

LOCK TABLES `slusanje` WRITE;
/*!40000 ALTER TABLE `slusanje` DISABLE KEYS */;
INSERT INTO `slusanje` VALUES (2,'2021-01-06 18:53:00',1,250,1,14),(4,'2025-06-30 12:20:35',1,7990,2,13),(5,'2025-07-01 20:24:33',10,8900,4,12),(6,'2025-07-02 20:02:54',10,8000,4,13),(9,'2024-07-06 06:45:39',1,1999,5,17),(10,'2024-12-15 09:05:06',2,1500,9,6),(11,'2024-07-30 09:00:46',1,1800,10,17),(12,'2023-03-30 15:14:49',50,2450,11,10),(13,'2020-04-06 19:45:44',3,1874,13,4),(14,'2022-03-05 14:30:36',1,2600,16,9),(16,'2023-03-06 20:08:49',50,4000,17,5),(17,'2024-04-10 19:25:31',1,35000,14,2),(18,'2021-05-29 14:27:53',20,120,8,16),(19,'2023-12-05 18:44:30',60,90,8,16),(20,'2025-04-03 19:01:24',1,1950,7,4),(21,'2025-04-06 07:35:55',2,4999,7,7),(22,'2025-04-06 15:48:42',3,2000,7,11),(23,'2025-05-24 20:08:43',1,7000,5,13),(24,'2024-06-10 08:59:03',1,18000,10,2),(25,'2024-06-13 09:08:31',18001,24000,10,2),(26,'2021-01-05 00:00:00',0,10,1,15),(27,'2025-05-05 00:00:00',1,50,1,8);
/*!40000 ALTER TABLE `slusanje` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-15 12:00:11
