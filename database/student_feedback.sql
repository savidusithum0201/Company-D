-- MySQL dump 10.13  Distrib 8.4.13, for Win64 (x86_64)
--
-- Host: localhost    Database: student_feedback
-- ------------------------------------------------------
-- Server version	8.4.13

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `student_feedback`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `student_feedback` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `student_feedback`;

--
-- Table structure for table `email_deliveries`
--

DROP TABLE IF EXISTS `email_deliveries`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `email_deliveries` (
  `delivery_id` bigint NOT NULL AUTO_INCREMENT,
  `report_id` bigint NOT NULL,
  `recipient_id` bigint NOT NULL,
  `recipient_email` varchar(255) NOT NULL,
  `subject` varchar(255) NOT NULL,
  `status` enum('PENDING','SENT','FAILED') NOT NULL DEFAULT 'PENDING',
  `error_message` text,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `sent_at` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`delivery_id`),
  KEY `fk_delivery_report` (`report_id`),
  KEY `fk_delivery_recipient` (`recipient_id`),
  CONSTRAINT `fk_delivery_recipient` FOREIGN KEY (`recipient_id`) REFERENCES `users` (`user_id`),
  CONSTRAINT `fk_delivery_report` FOREIGN KEY (`report_id`) REFERENCES `reports` (`report_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `email_deliveries`
--

LOCK TABLES `email_deliveries` WRITE;
/*!40000 ALTER TABLE `email_deliveries` DISABLE KEYS */;
INSERT INTO `email_deliveries` VALUES (1,1,2,'lecturer1@example.com','OOP Student Feedback Report','PENDING',NULL,'2026-12-17 18:00:19',NULL);
/*!40000 ALTER TABLE `email_deliveries` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `feedback_answers`
--

DROP TABLE IF EXISTS `feedback_answers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `feedback_answers` (
  `answer_id` bigint NOT NULL AUTO_INCREMENT,
  `submission_id` bigint NOT NULL,
  `question_id` bigint NOT NULL,
  `rating_value` int DEFAULT NULL,
  `text_answer` text,
  PRIMARY KEY (`answer_id`),
  UNIQUE KEY `uq_submission_question` (`submission_id`,`question_id`),
  KEY `fk_answer_question` (`question_id`),
  CONSTRAINT `fk_answer_question` FOREIGN KEY (`question_id`) REFERENCES `questions` (`question_id`),
  CONSTRAINT `fk_answer_submission` FOREIGN KEY (`submission_id`) REFERENCES `feedback_submissions` (`submission_id`),
  CONSTRAINT `chk_answer_type` CHECK ((((`rating_value` is not null) and (`text_answer` is null)) or ((`rating_value` is null) and (`text_answer` is not null)))),
  CONSTRAINT `chk_rating_value` CHECK ((`rating_value` between 1 and 5))
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedback_answers`
--

LOCK TABLES `feedback_answers` WRITE;
/*!40000 ALTER TABLE `feedback_answers` DISABLE KEYS */;
INSERT INTO `feedback_answers` VALUES (1,1,1,5,NULL),(2,1,2,4,NULL),(3,1,3,5,NULL),(4,1,4,NULL,'More practical sessions would be useful.'),(5,2,1,4,NULL),(6,2,2,5,NULL),(7,2,3,4,NULL),(8,2,4,NULL,'Provide more programming examples.'),(9,3,5,5,NULL),(10,3,6,5,NULL),(11,3,7,4,NULL),(12,3,8,NULL,'More SQL exercises are needed.'),(13,4,5,4,NULL),(14,4,6,4,NULL),(15,4,7,5,NULL),(16,4,8,NULL,'Include more database projects.');
/*!40000 ALTER TABLE `feedback_answers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `feedback_sessions`
--

DROP TABLE IF EXISTS `feedback_sessions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `feedback_sessions` (
  `session_id` bigint NOT NULL AUTO_INCREMENT,
  `module_id` bigint NOT NULL,
  `session_name` varchar(150) NOT NULL,
  `start_time` datetime NOT NULL,
  `end_time` datetime NOT NULL,
  `status` enum('SCHEDULED','OPEN','CLOSED') NOT NULL DEFAULT 'SCHEDULED',
  PRIMARY KEY (`session_id`),
  KEY `fk_session_module` (`module_id`),
  CONSTRAINT `fk_session_module` FOREIGN KEY (`module_id`) REFERENCES `modules` (`module_id`),
  CONSTRAINT `chk_session_time` CHECK ((`end_time` > `start_time`))
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedback_sessions`
--

LOCK TABLES `feedback_sessions` WRITE;
/*!40000 ALTER TABLE `feedback_sessions` DISABLE KEYS */;
INSERT INTO `feedback_sessions` VALUES (1,1,'OOP Semester Feedback','2026-12-17 08:00:00','2026-12-31 23:59:59','OPEN'),(2,2,'DBMS Semester Feedback','2026-12-17 08:00:00','2026-12-31 23:59:59','OPEN'),(3,3,'Digital Logic Semester Feedback','2027-01-01 08:00:00','2027-01-10 23:59:59','SCHEDULED'),(4,4,'Microprocessor Semester Feedback','2026-12-01 08:00:00','2026-12-15 23:59:59','CLOSED');
/*!40000 ALTER TABLE `feedback_sessions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `feedback_submissions`
--

DROP TABLE IF EXISTS `feedback_submissions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `feedback_submissions` (
  `submission_id` bigint NOT NULL AUTO_INCREMENT,
  `session_id` bigint NOT NULL,
  `submitted_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`submission_id`),
  KEY `fk_submission_session` (`session_id`),
  CONSTRAINT `fk_submission_session` FOREIGN KEY (`session_id`) REFERENCES `feedback_sessions` (`session_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedback_submissions`
--

LOCK TABLES `feedback_submissions` WRITE;
/*!40000 ALTER TABLE `feedback_submissions` DISABLE KEYS */;
INSERT INTO `feedback_submissions` VALUES (1,1,'2026-12-17 17:30:03'),(2,1,'2026-12-17 17:30:03'),(3,2,'2026-12-17 17:30:03'),(4,2,'2026-12-17 17:30:03');
/*!40000 ALTER TABLE `feedback_submissions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `module_staff`
--

DROP TABLE IF EXISTS `module_staff`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `module_staff` (
  `module_id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  `assigned_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`module_id`,`user_id`),
  KEY `fk_module_staff_user` (`user_id`),
  CONSTRAINT `fk_module_staff_module` FOREIGN KEY (`module_id`) REFERENCES `modules` (`module_id`),
  CONSTRAINT `fk_module_staff_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `module_staff`
--

LOCK TABLES `module_staff` WRITE;
/*!40000 ALTER TABLE `module_staff` DISABLE KEYS */;
INSERT INTO `module_staff` VALUES (1,2,'2026-12-17 17:21:27'),(2,2,'2026-12-17 17:21:27'),(3,3,'2026-12-17 17:21:27'),(4,4,'2026-12-17 17:21:27');
/*!40000 ALTER TABLE `module_staff` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `modules`
--

DROP TABLE IF EXISTS `modules`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `modules` (
  `module_id` bigint NOT NULL AUTO_INCREMENT,
  `module_code` varchar(20) NOT NULL,
  `module_name` varchar(150) NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`module_id`),
  UNIQUE KEY `module_code` (`module_code`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `modules`
--

LOCK TABLES `modules` WRITE;
/*!40000 ALTER TABLE `modules` DISABLE KEYS */;
INSERT INTO `modules` VALUES (1,'OOP101','Object Oriented Programming','2026-12-17 17:15:19'),(2,'DBMS101','Database Management Systems','2026-12-17 17:15:19'),(3,'DL101','Digital Logic','2026-12-17 17:15:19'),(4,'MP101','Microprocessor Systems','2026-12-17 17:15:19');
/*!40000 ALTER TABLE `modules` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `questions`
--

DROP TABLE IF EXISTS `questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questions` (
  `question_id` bigint NOT NULL AUTO_INCREMENT,
  `session_id` bigint NOT NULL,
  `question_text` text NOT NULL,
  `question_type` enum('RATING','TEXT') NOT NULL,
  `is_required` tinyint(1) NOT NULL DEFAULT '1',
  `question_order` int NOT NULL DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`question_id`),
  KEY `fk_question_session` (`session_id`),
  CONSTRAINT `fk_question_session` FOREIGN KEY (`session_id`) REFERENCES `feedback_sessions` (`session_id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `questions`
--

LOCK TABLES `questions` WRITE;
/*!40000 ALTER TABLE `questions` DISABLE KEYS */;
INSERT INTO `questions` VALUES (1,1,'How clear were the lectures?','RATING',1,1,'2026-12-17 17:28:12'),(2,1,'How useful were the practical sessions?','RATING',1,2,'2026-12-17 17:28:12'),(3,1,'How satisfied are you with the module?','RATING',1,3,'2026-12-17 17:28:12'),(4,1,'What improvements do you suggest?','TEXT',0,4,'2026-12-17 17:28:12'),(5,2,'How clear were the lectures?','RATING',1,1,'2026-12-17 17:28:12'),(6,2,'How useful were the database practicals?','RATING',1,2,'2026-12-17 17:28:12'),(7,2,'How satisfied are you with the module?','RATING',1,3,'2026-12-17 17:28:12'),(8,2,'What improvements do you suggest?','TEXT',0,4,'2026-12-17 17:28:12'),(9,3,'How clear were the lectures?','RATING',1,1,'2026-12-17 17:28:12'),(10,3,'How useful were the laboratory sessions?','RATING',1,2,'2026-12-17 17:28:12'),(11,3,'How satisfied are you with the module?','RATING',1,3,'2026-12-17 17:28:12'),(12,3,'What improvements do you suggest?','TEXT',0,4,'2026-12-17 17:28:12'),(13,4,'How clear were the lectures?','RATING',1,1,'2026-12-17 17:28:12'),(14,4,'How useful were the programming practicals?','RATING',1,2,'2026-12-17 17:28:12'),(15,4,'How satisfied are you with the module?','RATING',1,3,'2026-12-17 17:28:12'),(16,4,'What improvements do you suggest?','TEXT',0,4,'2026-12-17 17:28:12');
/*!40000 ALTER TABLE `questions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `report_approvals`
--

DROP TABLE IF EXISTS `report_approvals`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `report_approvals` (
  `approval_id` bigint NOT NULL AUTO_INCREMENT,
  `report_id` bigint NOT NULL,
  `reviewed_by` bigint NOT NULL,
  `decision` enum('APPROVED','REJECTED') NOT NULL,
  `remarks` text,
  `reviewed_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`approval_id`),
  KEY `fk_approval_report` (`report_id`),
  KEY `fk_approval_user` (`reviewed_by`),
  CONSTRAINT `fk_approval_report` FOREIGN KEY (`report_id`) REFERENCES `reports` (`report_id`),
  CONSTRAINT `fk_approval_user` FOREIGN KEY (`reviewed_by`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `report_approvals`
--

LOCK TABLES `report_approvals` WRITE;
/*!40000 ALTER TABLE `report_approvals` DISABLE KEYS */;
INSERT INTO `report_approvals` VALUES (1,1,1,'APPROVED','Report reviewed and approved.','2026-12-17 18:00:19'),(2,2,1,'REJECTED','Further analysis is required.','2026-12-17 18:00:19');
/*!40000 ALTER TABLE `report_approvals` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reports`
--

DROP TABLE IF EXISTS `reports`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reports` (
  `report_id` bigint NOT NULL AUTO_INCREMENT,
  `session_id` bigint NOT NULL,
  `report_title` varchar(200) NOT NULL,
  `total_responses` int NOT NULL DEFAULT '0',
  `average_rating` decimal(4,2) DEFAULT NULL,
  `report_content` longtext NOT NULL,
  `generated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `status` enum('DRAFT','APPROVED','REJECTED') NOT NULL DEFAULT 'DRAFT',
  PRIMARY KEY (`report_id`),
  KEY `fk_report_session` (`session_id`),
  CONSTRAINT `fk_report_session` FOREIGN KEY (`session_id`) REFERENCES `feedback_sessions` (`session_id`),
  CONSTRAINT `chk_average_rating` CHECK ((`average_rating` between 1 and 5)),
  CONSTRAINT `chk_total_responses` CHECK ((`total_responses` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reports`
--

LOCK TABLES `reports` WRITE;
/*!40000 ALTER TABLE `reports` DISABLE KEYS */;
INSERT INTO `reports` VALUES (1,1,'OOP Semester Feedback Report',2,4.50,'Sample student feedback analysis report.','2026-12-17 18:00:19','APPROVED'),(2,2,'DBMS Semester Feedback Report',2,4.50,'Sample student feedback analysis report.','2026-12-17 18:00:19','REJECTED');
/*!40000 ALTER TABLE `reports` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `full_name` varchar(150) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `role` enum('ADMIN','STAFF') NOT NULL,
  `is_active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'System Administrator','admin@example.com','TEST_HASH_ONLY','ADMIN',1,'2026-12-17 17:20:00'),(2,'Lecturer One','lecturer1@example.com','TEST_HASH_ONLY','STAFF',1,'2026-12-17 17:20:00'),(3,'Lecturer Two','lecturer2@example.com','TEST_HASH_ONLY','STAFF',1,'2026-12-17 17:20:00'),(4,'Lecturer Three','lecturer3@example.com','TEST_HASH_ONLY','STAFF',1,'2026-12-17 17:20:00');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-17 23:42:08
