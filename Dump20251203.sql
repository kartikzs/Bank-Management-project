-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: bankmanagementsystem
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `bank`
--

DROP TABLE IF EXISTS `bank`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bank` (
  `pin` varchar(10) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  `amount` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bank`
--

LOCK TABLES `bank` WRITE;
/*!40000 ALTER TABLE `bank` DISABLE KEYS */;
INSERT INTO `bank` VALUES ('8163','Thu Nov 20 20:38:38 IST 2025','Deposit','10000'),(' ','Thu Nov 20 20:49:50 IST 2025','Withdrawl','500'),('1335','Thu Nov 20 20:54:27 IST 2025','Withdrawl','500'),('8163','Thu Nov 20 22:35:03 IST 2025','Withdrawl','1000'),('8163','Wed Nov 26 16:57:09 IST 2025','Deposit','5000'),('8163','Wed Nov 26 16:57:23 IST 2025','Withdrawl','5000'),('8163','Wed Nov 26 16:57:44 IST 2025','Withdrawl','100'),('8163','Fri Nov 28 16:41:53 IST 2025','Deposit','5000'),('8163','Fri Nov 28 16:42:51 IST 2025','Withdrawl','5000'),('8163','Mon Dec 01 18:04:02 IST 2025','Deposit','3000'),('8163','Mon Dec 01 18:04:45 IST 2025','Withdrawl','1000'),('8163','Wed Dec 03 10:43:10 IST 2025','Deposit','5000');
/*!40000 ALTER TABLE `bank` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login` (
  `formno` varchar(20) DEFAULT NULL,
  `cardnumber` varchar(30) DEFAULT NULL,
  `pin` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login`
--

LOCK TABLES `login` WRITE;
/*!40000 ALTER TABLE `login` DISABLE KEYS */;
INSERT INTO `login` VALUES ('','766458855040936000000000','6409'),('','5040936032760230','7694'),('','5040935970092296','8163'),('','5040936074571921','1335');
/*!40000 ALTER TABLE `login` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signup`
--

DROP TABLE IF EXISTS `signup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signup` (
  `formno` varchar(20) DEFAULT NULL,
  `name` varchar(20) DEFAULT NULL,
  `fname` varchar(20) DEFAULT NULL,
  `dob` varchar(20) DEFAULT NULL,
  `Gender` varchar(20) DEFAULT NULL,
  `Email` varchar(20) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `Address` varchar(20) DEFAULT NULL,
  `City` varchar(20) DEFAULT NULL,
  `State` varchar(20) DEFAULT NULL,
  `Pincode` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signup`
--

LOCK TABLES `signup` WRITE;
/*!40000 ALTER TABLE `signup` DISABLE KEYS */;
INSERT INTO `signup` VALUES ('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','k062005@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik ','sunil','6 Dec 2005','Male','kartik@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','dd','d','','FeMale','','UnMarried','','','',''),('','dd','d','','FeMale','','UnMarried','','','',''),('','kartik','sunil','6 Dec 2005','Male','ky@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','kartik','sunil','6 Dec 2005','Male','ky@gmail.com','UnMarried','fazilpur','farrukhnagar','haryana','122506'),('','ugvduc','hvvcidc','6 Nov 2025','Male','hcdbhbdyigiycbIHFBVI','Married','DCJDIUC','IYADBIDC','IYDBCIY','IHDBIBqd');
/*!40000 ALTER TABLE `signup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signupthree`
--

DROP TABLE IF EXISTS `signupthree`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signupthree` (
  `formno` varchar(20) DEFAULT NULL,
  `accountType` varchar(40) DEFAULT NULL,
  `cardnumber` varchar(30) DEFAULT NULL,
  `pin` varchar(10) DEFAULT NULL,
  `facility` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signupthree`
--

LOCK TABLES `signupthree` WRITE;
/*!40000 ALTER TABLE `signupthree` DISABLE KEYS */;
INSERT INTO `signupthree` VALUES ('','Saving Account','884688545040936000000000','319','ATM Card'),('','Saving Account','766458855040936000000000','6409','Internet Banking'),('','Current Account','5040936032760230','7694','Mobile Banking'),('','Fixed Deposit Account','5040935970092296','8163','ATM Card'),('','Fixed Deposit Account','5040936074571921','1335','ATM Card');
/*!40000 ALTER TABLE `signupthree` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `signuptwo`
--

DROP TABLE IF EXISTS `signuptwo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `signuptwo` (
  `formno` varchar(20) DEFAULT NULL,
  `religion` varchar(20) DEFAULT NULL,
  `category` varchar(20) DEFAULT NULL,
  `income` varchar(20) DEFAULT NULL,
  `education` varchar(20) DEFAULT NULL,
  `occupation` varchar(20) DEFAULT NULL,
  `pan` varchar(20) DEFAULT NULL,
  `aadhar` varchar(20) DEFAULT NULL,
  `seniorcitizen` varchar(20) DEFAULT NULL,
  `existingaccount` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `signuptwo`
--

LOCK TABLES `signuptwo` WRITE;
/*!40000 ALTER TABLE `signuptwo` DISABLE KEYS */;
INSERT INTO `signuptwo` VALUES ('','Hindu','General','NULL','Graduate','Salaried','45542211366','225511443366','No','No'),('','Hindu','General','<3,00,000','NON-Graduate','Self-Employed','hbfvooaefnv','ivboaeobh','Yes','Yes');
/*!40000 ALTER TABLE `signuptwo` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-03 10:55:27
