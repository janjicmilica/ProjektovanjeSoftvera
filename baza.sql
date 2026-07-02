/*
SQLyog Community v13.3.1 (64 bit)
MySQL - 8.0.45 : Database - studentskasluzba
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`studentskasluzba` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `studentskasluzba`;

/*Table structure for table `nastavnik` */

DROP TABLE IF EXISTS `nastavnik`;

CREATE TABLE `nastavnik` (
  `nastavnikID` int NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  `zvanjeID` int NOT NULL,
  PRIMARY KEY (`nastavnikID`),
  KEY `zvanjeID` (`zvanjeID`),
  CONSTRAINT `zvanjeID` FOREIGN KEY (`zvanjeID`) REFERENCES `zvanje` (`zvanjeID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `nastavnik` */

insert  into `nastavnik`(`nastavnikID`,`ime`,`prezime`,`zvanjeID`) values 
(1,'Milica','Janjic-Novo',2),
(2,'Damjan','Djuric',1),
(3,'Petar','Petrovic',3);

/*Table structure for table `nastavnik_predmet` */

DROP TABLE IF EXISTS `nastavnik_predmet`;

CREATE TABLE `nastavnik_predmet` (
  `nastavnikID` int NOT NULL,
  `predmetID` int NOT NULL,
  `tip` varchar(50) NOT NULL,
  `oblikPredavanja` varchar(50) NOT NULL,
  PRIMARY KEY (`nastavnikID`,`predmetID`),
  KEY `predmetID` (`predmetID`),
  CONSTRAINT `nastavnik_predmet_ibfk_1` FOREIGN KEY (`nastavnikID`) REFERENCES `nastavnik` (`nastavnikID`),
  CONSTRAINT `nastavnik_predmet_ibfk_2` FOREIGN KEY (`predmetID`) REFERENCES `predmet` (`predmetID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `nastavnik_predmet` */

insert  into `nastavnik_predmet`(`nastavnikID`,`predmetID`,`tip`,`oblikPredavanja`) values 
(1,2,'redovno','vezbe'),
(1,4,'redovno','predavanja'),
(2,1,'vanredno','vezbe');

/*Table structure for table `predmet` */

DROP TABLE IF EXISTS `predmet`;

CREATE TABLE `predmet` (
  `predmetID` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(50) NOT NULL,
  PRIMARY KEY (`predmetID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `predmet` */

insert  into `predmet`(`predmetID`,`naziv`) values 
(1,'Projektovanje Softvera'),
(2,'Uvod u informacione sisteme'),
(3,'Internet tehnologije'),
(4,'Korporativne komunikacije');

/*Table structure for table `radnik` */

DROP TABLE IF EXISTS `radnik`;

CREATE TABLE `radnik` (
  `radnikID` int NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  PRIMARY KEY (`radnikID`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `radnik` */

insert  into `radnik`(`radnikID`,`ime`,`prezime`) values 
(1,'Marko','Markovic'),
(2,'Janko','Jankovic');

/*Table structure for table `rok` */

DROP TABLE IF EXISTS `rok`;

CREATE TABLE `rok` (
  `rokID` int NOT NULL AUTO_INCREMENT,
  `datumOd` date NOT NULL,
  `datumDo` date NOT NULL,
  `radnikID` int NOT NULL,
  PRIMARY KEY (`rokID`),
  KEY `radnikID` (`radnikID`),
  CONSTRAINT `radnikID` FOREIGN KEY (`radnikID`) REFERENCES `radnik` (`radnikID`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `rok` */

insert  into `rok`(`rokID`,`datumOd`,`datumDo`,`radnikID`) values 
(1,'2026-06-13','2026-06-27',1),
(2,'2026-06-28','2026-07-12',2);

/*Table structure for table `rok_predmet` */

DROP TABLE IF EXISTS `rok_predmet`;

CREATE TABLE `rok_predmet` (
  `rokID` int NOT NULL,
  `predmetID` int NOT NULL,
  `termin` date NOT NULL,
  `oblik` varchar(50) NOT NULL,
  `tip` varchar(50) NOT NULL,
  PRIMARY KEY (`rokID`,`predmetID`),
  KEY `predmetID` (`predmetID`),
  CONSTRAINT `rok_predmet_ibfk_1` FOREIGN KEY (`rokID`) REFERENCES `rok` (`rokID`),
  CONSTRAINT `rok_predmet_ibfk_2` FOREIGN KEY (`predmetID`) REFERENCES `predmet` (`predmetID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `rok_predmet` */

insert  into `rok_predmet`(`rokID`,`predmetID`,`termin`,`oblik`,`tip`) values 
(1,1,'2026-06-19','usmeni','usmeni');

/*Table structure for table `zvanje` */

DROP TABLE IF EXISTS `zvanje`;

CREATE TABLE `zvanje` (
  `zvanjeID` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(100) NOT NULL,
  PRIMARY KEY (`zvanjeID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `zvanje` */

insert  into `zvanje`(`zvanjeID`,`naziv`) values 
(1,'asistent'),
(2,'redovni profesor'),
(3,'vanredni profesor');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
