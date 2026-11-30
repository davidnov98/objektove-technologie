-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hostiteľ: 127.0.0.1
-- Čas generovania: Út 02.Dec 2025, 18:44
-- Verzia serveru: 10.4.28-MariaDB
-- Verzia PHP: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Databáza: `course`
--

-- --------------------------------------------------------

--
-- Štruktúra tabuľky pre tabuľku `course`
--

CREATE TABLE `course` (
                          `id` int(11) NOT NULL,
                          `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Sťahujem dáta pre tabuľku `course`
--

INSERT INTO `course` (`id`, `name`) VALUES
                                        (1, 'Programming'),
                                        (2, 'Databases'),
                                        (3, 'English'),
                                        (4, 'German');

-- --------------------------------------------------------

--
-- Štruktúra tabuľky pre tabuľku `enrollment`
--

CREATE TABLE `enrollment` (
                              `id` int(11) NOT NULL,
                              `name` varchar(255) NOT NULL,
                              `surname` varchar(255) NOT NULL,
                              `date` varchar(255) NOT NULL,
                              `course_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Sťahujem dáta pre tabuľku `enrollment`
--

INSERT INTO `enrollment` (`id`, `name`, `surname`, `date`, `course_id`) VALUES
    (1, 'Janko', 'Mrkvicka', '2. 12. 2025', 1);

--
-- Kľúče pre exportované tabuľky
--

--
-- Indexy pre tabuľku `course`
--
ALTER TABLE `course`
    ADD PRIMARY KEY (`id`);

--
-- Indexy pre tabuľku `enrollment`
--
ALTER TABLE `enrollment`
    ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT pre exportované tabuľky
--

--
-- AUTO_INCREMENT pre tabuľku `course`
--
ALTER TABLE `course`
    MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT pre tabuľku `enrollment`
--
ALTER TABLE `enrollment`
    MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
