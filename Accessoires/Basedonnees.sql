-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema GestionTransport
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema GestionTransport
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `GestionTransport` DEFAULT CHARACTER SET utf8 ;
-- -----------------------------------------------------
-- Schema new_schema1
-- -----------------------------------------------------
USE `GestionTransport` ;

-- -----------------------------------------------------
-- Table `GestionTransport`.`user`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`user` (
  `username` VARCHAR(16) NOT NULL,
  `email` VARCHAR(255) NULL,
  `password` VARCHAR(32) NOT NULL,
  `create_time` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP);


-- -----------------------------------------------------
-- Table `GestionTransport`.`Inscription`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`Inscription` (
  `Id_Chauffeur` TIMESTAMP GENERATED ALWAYS AS () VIRTUAL,
  `NumeroInscription` FLOAT NOT NULL,
  `Nom` VARCHAR(25) NOT NULL,
  `Prenoms` VARCHAR(30) NOT NULL,
  `Telephone` FLOAT NOT NULL,
  `NumeroIdentitenationale` FLOAT NOT NULL,
  `Adresse` VARCHAR(60) NOT NULL,
  `Quatrier` VARCHAR(30) NOT NULL,
  `NumeroMotos` FLOAT NOT NULL,
  `Num_immatriculation` VARCHAR(20) NOT NULL,
  `Photo` VARCHAR(45) NOT NULL,
  `Date_Inscription` DATE NOT NULL,
  `Statut` VARCHAR(5) BINARY NOT NULL,
  PRIMARY KEY (`Id_Chauffeur`),
  UNIQUE INDEX `NumeroInscription_UNIQUE` (`NumeroInscription` ASC) VISIBLE);


-- -----------------------------------------------------
-- Table `GestionTransport`.`Connexion`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`Connexion` (
  `IdConnexion` FLOAT GENERATED ALWAYS AS () VIRTUAL,
  `email` VARCHAR(30) NOT NULL,
  `MotPasse` VARCHAR(20) NOT NULL,
  UNIQUE INDEX `email_UNIQUE` (`email` ASC) VISIBLE,
  PRIMARY KEY (`IdConnexion`));


-- -----------------------------------------------------
-- Table `GestionTransport`.`Moto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`Moto` (
  `IdMoto` FLOAT GENERATED ALWAYS AS () VIRTUAL,
  `NumImatriculation` VARCHAR(20) NOT NULL,
  `Marque` VARCHAR(20) NOT NULL,
  `Modele` VARCHAR(20) NOT NULL,
  `DateMutation` DATE NOT NULL,
  `NumeroChassis` VARCHAR(30) NULL,
  PRIMARY KEY (`IdMoto`),
  UNIQUE INDEX `NumeroChassis_UNIQUE` (`NumeroChassis` ASC) VISIBLE);


-- -----------------------------------------------------
-- Table `GestionTransport`.`Payement`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`Payement` (
  `NumeroPayement` VARCHAR(15) NOT NULL,
  `DatePayement` VARCHAR(45) NOT NULL,
  `PrenomTransporteur` VARCHAR(30) NOT NULL,
  `NomTransporteur` VARCHAR(45) NULL,
  `PrenomAgent` VARCHAR(30) NOT NULL,
  `     NomAgent` VARCHAR(30) NOT NULL,
  `DatePayement` DATE NOT NULL,
  UNIQUE INDEX `NumeroPayement_UNIQUE` (`NumeroPayement` ASC));


-- -----------------------------------------------------
-- Table `GestionTransport`.`Transporteur`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `GestionTransport`.`Transporteur` (
  `NomUtilisateur` VARCHAR(20) GENERATED ALWAYS AS () VIRTUAL,
  `email` VARCHAR(25) NULL,
  `password` VARCHAR(25) NOT NULL,
  `NumIdentification` FLOAT NOT NULL,
  `Connexion_IdConnexion` FLOAT NOT NULL,
  `Inscription_Id_Chauffeur` TIMESTAMP NOT NULL,
  INDEX `fk_Transporteur_Moto_idx` (`NumIdentification` ASC) VISIBLE,
  INDEX `fk_Transporteur_Connexion1_idx` (`Connexion_IdConnexion` ASC) VISIBLE,
  INDEX `fk_Transporteur_Inscription1_idx` (`Inscription_Id_Chauffeur` ASC) VISIBLE,
  CONSTRAINT `fk_Transporteur_Moto`
    FOREIGN KEY (`NumIdentification`)
    REFERENCES `GestionTransport`.`Moto` (`IdMoto`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Transporteur_Connexion1`
    FOREIGN KEY (`Connexion_IdConnexion`)
    REFERENCES `GestionTransport`.`Connexion` (`IdConnexion`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Transporteur_Payement1`
    FOREIGN KEY (`Connexion_IdConnexion`)
    REFERENCES `GestionTransport`.`Payement` (`DatePayement`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Transporteur_Inscription1`
    FOREIGN KEY (`Inscription_Id_Chauffeur`)
    REFERENCES `GestionTransport`.`Inscription` (`Id_Chauffeur`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION);


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
