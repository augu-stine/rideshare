-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 10, 2025 at 08:44 AM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `rideshare`
--

-- --------------------------------------------------------

--
-- Table structure for table `auth_group`
--

CREATE TABLE `auth_group` (
  `id` int(11) NOT NULL,
  `name` varchar(150) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `auth_group_permissions`
--

CREATE TABLE `auth_group_permissions` (
  `id` bigint(20) NOT NULL,
  `group_id` int(11) NOT NULL,
  `permission_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `auth_permission`
--

CREATE TABLE `auth_permission` (
  `id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `content_type_id` int(11) NOT NULL,
  `codename` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `auth_permission`
--

INSERT INTO `auth_permission` (`id`, `name`, `content_type_id`, `codename`) VALUES
(1, 'Can add log entry', 1, 'add_logentry'),
(2, 'Can change log entry', 1, 'change_logentry'),
(3, 'Can delete log entry', 1, 'delete_logentry'),
(4, 'Can view log entry', 1, 'view_logentry'),
(5, 'Can add permission', 2, 'add_permission'),
(6, 'Can change permission', 2, 'change_permission'),
(7, 'Can delete permission', 2, 'delete_permission'),
(8, 'Can view permission', 2, 'view_permission'),
(9, 'Can add group', 3, 'add_group'),
(10, 'Can change group', 3, 'change_group'),
(11, 'Can delete group', 3, 'delete_group'),
(12, 'Can view group', 3, 'view_group'),
(13, 'Can add content type', 4, 'add_contenttype'),
(14, 'Can change content type', 4, 'change_contenttype'),
(15, 'Can delete content type', 4, 'delete_contenttype'),
(16, 'Can view content type', 4, 'view_contenttype'),
(17, 'Can add session', 5, 'add_session'),
(18, 'Can change session', 5, 'change_session'),
(19, 'Can delete session', 5, 'delete_session'),
(20, 'Can view session', 5, 'view_session'),
(21, 'Can add user', 6, 'add_user'),
(22, 'Can change user', 6, 'change_user'),
(23, 'Can delete user', 6, 'delete_user'),
(24, 'Can view user', 6, 'view_user'),
(25, 'Can add driver', 7, 'add_driver'),
(26, 'Can change driver', 7, 'change_driver'),
(27, 'Can delete driver', 7, 'delete_driver'),
(28, 'Can view driver', 7, 'view_driver'),
(29, 'Can add driver ride request', 8, 'add_driverriderequest'),
(30, 'Can change driver ride request', 8, 'change_driverriderequest'),
(31, 'Can delete driver ride request', 8, 'delete_driverriderequest'),
(32, 'Can view driver ride request', 8, 'view_driverriderequest'),
(33, 'Can add family', 9, 'add_family'),
(34, 'Can change family', 9, 'change_family'),
(35, 'Can delete family', 9, 'delete_family'),
(36, 'Can view family', 9, 'view_family'),
(37, 'Can add family ride', 10, 'add_familyride'),
(38, 'Can change family ride', 10, 'change_familyride'),
(39, 'Can delete family ride', 10, 'delete_familyride'),
(40, 'Can view family ride', 10, 'view_familyride'),
(41, 'Can add rider', 11, 'add_rider'),
(42, 'Can change rider', 11, 'change_rider'),
(43, 'Can delete rider', 11, 'delete_rider'),
(44, 'Can view rider', 11, 'view_rider'),
(45, 'Can add ride request', 12, 'add_riderequest'),
(46, 'Can change ride request', 12, 'change_riderequest'),
(47, 'Can delete ride request', 12, 'delete_riderequest'),
(48, 'Can view ride request', 12, 'view_riderequest'),
(49, 'Can add riders', 13, 'add_riders'),
(50, 'Can change riders', 13, 'change_riders'),
(51, 'Can delete riders', 13, 'delete_riders'),
(52, 'Can view riders', 13, 'view_riders'),
(53, 'Can add route', 14, 'add_route'),
(54, 'Can change route', 14, 'change_route'),
(55, 'Can delete route', 14, 'delete_route'),
(56, 'Can view route', 14, 'view_route'),
(57, 'Can add seeker', 15, 'add_seeker'),
(58, 'Can change seeker', 15, 'change_seeker'),
(59, 'Can delete seeker', 15, 'delete_seeker'),
(60, 'Can view seeker', 15, 'view_seeker'),
(61, 'Can add vehicles', 16, 'add_vehicles'),
(62, 'Can change vehicles', 16, 'change_vehicles'),
(63, 'Can delete vehicles', 16, 'delete_vehicles'),
(64, 'Can view vehicles', 16, 'view_vehicles'),
(65, 'Can add complaints', 17, 'add_complaints'),
(66, 'Can change complaints', 17, 'change_complaints'),
(67, 'Can delete complaints', 17, 'delete_complaints'),
(68, 'Can view complaints', 17, 'view_complaints'),
(69, 'Can add feedback', 18, 'add_feedback'),
(70, 'Can change feedback', 18, 'change_feedback'),
(71, 'Can delete feedback', 18, 'delete_feedback'),
(72, 'Can view feedback', 18, 'view_feedback');

-- --------------------------------------------------------

--
-- Table structure for table `django_admin_log`
--

CREATE TABLE `django_admin_log` (
  `id` int(11) NOT NULL,
  `action_time` datetime(6) NOT NULL,
  `object_id` longtext DEFAULT NULL,
  `object_repr` varchar(200) NOT NULL,
  `action_flag` smallint(5) UNSIGNED NOT NULL,
  `change_message` longtext NOT NULL,
  `content_type_id` int(11) DEFAULT NULL,
  `user_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `django_content_type`
--

CREATE TABLE `django_content_type` (
  `id` int(11) NOT NULL,
  `app_label` varchar(100) NOT NULL,
  `model` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `django_content_type`
--

INSERT INTO `django_content_type` (`id`, `app_label`, `model`) VALUES
(1, 'admin', 'logentry'),
(3, 'auth', 'group'),
(2, 'auth', 'permission'),
(4, 'contenttypes', 'contenttype'),
(17, 'login', 'complaints'),
(7, 'login', 'driver'),
(8, 'login', 'driverriderequest'),
(9, 'login', 'family'),
(10, 'login', 'familyride'),
(18, 'login', 'feedback'),
(11, 'login', 'rider'),
(12, 'login', 'riderequest'),
(13, 'login', 'riders'),
(14, 'login', 'route'),
(15, 'login', 'seeker'),
(6, 'login', 'user'),
(16, 'login', 'vehicles'),
(5, 'sessions', 'session');

-- --------------------------------------------------------

--
-- Table structure for table `django_migrations`
--

CREATE TABLE `django_migrations` (
  `id` bigint(20) NOT NULL,
  `app` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `applied` datetime(6) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `django_migrations`
--

INSERT INTO `django_migrations` (`id`, `app`, `name`, `applied`) VALUES
(1, 'contenttypes', '0001_initial', '2025-06-12 10:03:53.216029'),
(2, 'contenttypes', '0002_remove_content_type_name', '2025-06-12 10:03:53.473939'),
(3, 'auth', '0001_initial', '2025-06-12 10:03:54.805605'),
(4, 'auth', '0002_alter_permission_name_max_length', '2025-06-12 10:03:54.944242'),
(5, 'auth', '0003_alter_user_email_max_length', '2025-06-12 10:03:54.958717'),
(6, 'auth', '0004_alter_user_username_opts', '2025-06-12 10:03:55.012479'),
(7, 'auth', '0005_alter_user_last_login_null', '2025-06-12 10:03:55.034900'),
(8, 'auth', '0006_require_contenttypes_0002', '2025-06-12 10:03:55.047403'),
(9, 'auth', '0007_alter_validators_add_error_messages', '2025-06-12 10:03:55.061791'),
(10, 'auth', '0008_alter_user_username_max_length', '2025-06-12 10:03:55.077217'),
(11, 'auth', '0009_alter_user_last_name_max_length', '2025-06-12 10:03:55.093805'),
(12, 'auth', '0010_alter_group_name_max_length', '2025-06-12 10:03:55.232021'),
(13, 'auth', '0011_update_proxy_permissions', '2025-06-12 10:03:55.249057'),
(14, 'auth', '0012_alter_user_first_name_max_length', '2025-06-12 10:03:55.268193'),
(15, 'login', '0001_initial', '2025-06-12 10:03:56.431270'),
(16, 'admin', '0001_initial', '2025-06-12 10:03:57.039724'),
(17, 'admin', '0002_logentry_remove_auto_add', '2025-06-12 10:03:57.124572'),
(18, 'admin', '0003_logentry_add_action_flag_choices', '2025-06-12 10:03:57.144424'),
(19, 'sessions', '0001_initial', '2025-06-12 10:03:57.432874'),
(20, 'login', '0002_driver_driverriderequest_family_familyride_rider_riderequest_riders_route_seeker_vehicles', '2025-06-12 11:12:49.717593'),
(21, 'login', '0003_complaints_feedback', '2025-07-01 09:47:38.322200');

-- --------------------------------------------------------

--
-- Table structure for table `django_session`
--

CREATE TABLE `django_session` (
  `session_key` varchar(40) NOT NULL,
  `session_data` longtext NOT NULL,
  `expire_date` datetime(6) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `django_session`
--

INSERT INTO `django_session` (`session_key`, `session_data`, `expire_date`) VALUES
('4iowew65xghg2n2uq8bo15r70r3bmp2s', '.eJxVjMEOwiAQRP-FsyGUAgsevfcbyC67StW0SWlPxn_XJj3oHOe9mZfKuK01b02WPLI6q06dfjvC8pBpB3zH6TbrMk_rMpLeFX3QpoeZ5Xk53L-Diq1-1wa9KVQkIgAHyy56Bwl9tNEFgkh7CnWCyfI12dAbI0CWoQMXe1TvD-7QOAE:1uZ2xe:oa6yI8lMENbmdIlK6-wzDY0MlvnOxZbbL42b835Km_M', '2025-07-22 07:41:54.564600'),
('g4zv17b3qxs4xnnzywpaabd2ulgswiun', '.eJxVjMEOwiAQRP-FsyGUAgsevfcbyC67StW0SWlPxn_XJj3oHOe9mZfKuK01b02WPLI6q06dfjvC8pBpB3zH6TbrMk_rMpLeFX3QpoeZ5Xk53L-Diq1-1wa9KVQkIgAHyy56Bwl9tNEFgkh7CnWCyfI12dAbI0CWoQMXe1TvD-7QOAE:1uPet3:GXlBIsJgiHB2xi6WVICRkX6fY7711ZARY0EkKHBAGE8', '2025-06-26 10:10:21.879393'),
('rjty5slu4liqkrxq4ktbuvj0ao4u3v6x', '.eJxVjMEOwiAQRP-FsyGUAgsevfcbyC67StW0SWlPxn_XJj3oHOe9mZfKuK01b02WPLI6q06dfjvC8pBpB3zH6TbrMk_rMpLeFX3QpoeZ5Xk53L-Diq1-1wa9KVQkIgAHyy56Bwl9tNEFgkh7CnWCyfI12dAbI0CWoQMXe1TvD-7QOAE:1uPvNK:d7CAbuJOR54VSUoynJG9lKB7HNZ74OmBZ3zpwFYj46k', '2025-06-27 03:46:42.396249');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_complaints`
--

CREATE TABLE `tbl_complaints` (
  `id` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  `user_type` varchar(100) DEFAULT NULL,
  `title` varchar(225) DEFAULT NULL,
  `message` varchar(225) DEFAULT NULL,
  `reply` varchar(225) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_complaints`
--

INSERT INTO `tbl_complaints` (`id`, `uid`, `user_type`, `title`, `message`, `reply`) VALUES
(6, 5, 'rider', 'bug issues', 'there we can accept simultaneously a request here', 'ok i will check on it and resolve it');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_driver`
--

CREATE TABLE `tbl_driver` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `phone` varchar(15) NOT NULL,
  `email` varchar(50) NOT NULL,
  `aadhaar` varchar(100) NOT NULL,
  `licence` varchar(100) NOT NULL,
  `password` varchar(20) NOT NULL,
  `lat` varchar(50) DEFAULT NULL,
  `lng` varchar(50) DEFAULT NULL,
  `location` varchar(50) DEFAULT NULL,
  `status` varchar(100) DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_driver`
--

INSERT INTO `tbl_driver` (`id`, `name`, `phone`, `email`, `aadhaar`, `licence`, `password`, `lat`, `lng`, `location`, `status`) VALUES
(17, 'Augustine ', '8590412672', 'augu414@gmail.com', 'driver/8590412672_driver_aadhaar.jpg', 'driver/8590412672_driver_licence.jpg', '123', '10.0068336', '76.3044295', 'Ernakulam', 'Accepted'),
(18, 'Meera', '9526721550', 'meera@gmail.com', 'driver/9526721550_driver_aadhaar.jpg', 'driver/9526721550_driver_licence.jpg', '123', '10.1164391', '76.2946303', 'Alangad', 'Accepted');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_driver_ride_request`
--

CREATE TABLE `tbl_driver_ride_request` (
  `id` int(11) NOT NULL,
  `drive_id` int(11) NOT NULL,
  `driver_id` int(11) NOT NULL,
  `status` varchar(50) NOT NULL,
  `requested_at` varchar(50) NOT NULL,
  `updated_at` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_driver_ride_request`
--

INSERT INTO `tbl_driver_ride_request` (`id`, `drive_id`, `driver_id`, `status`, `requested_at`, `updated_at`) VALUES
(8, 8, 17, 'accepted', '2025-07-04 10:17:57', NULL),
(10, 8, 18, 'accepted', '2025-07-04 10:19:36', NULL),
(15, 10, 17, 'accepted', '2025-07-08 13:51:44', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_family`
--

CREATE TABLE `tbl_family` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `phone` varchar(15) NOT NULL,
  `email` varchar(30) NOT NULL,
  `aadhaar` varchar(225) NOT NULL,
  `password` varchar(20) NOT NULL,
  `status` varchar(100) DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_family`
--

INSERT INTO `tbl_family` (`id`, `name`, `phone`, `email`, `aadhaar`, `password`, `status`) VALUES
(48, 'Mathew P A', '9349983242', 'mathew@gmail.com', 'family/9349983242_family_aadhaar.jpg', '123', 'Accepted');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_family_ride`
--

CREATE TABLE `tbl_family_ride` (
  `id` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  `vehicle` int(11) NOT NULL,
  `start` varchar(255) NOT NULL,
  `end` varchar(255) NOT NULL,
  `polyline` text NOT NULL,
  `slat` varchar(50) NOT NULL,
  `slon` varchar(50) NOT NULL,
  `elat` varchar(50) NOT NULL,
  `elon` varchar(50) NOT NULL,
  `date_time` varchar(50) NOT NULL,
  `price` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_family_ride`
--

INSERT INTO `tbl_family_ride` (`id`, `uid`, `vehicle`, `start`, `end`, `polyline`, `slat`, `slon`, `elat`, `elon`, `date_time`, `price`) VALUES
(8, 48, 5, '478V+PMJ, Alangad, Kerala 683511, India', 'SH21, Athirappilly, Vettilappara, Pariyaram, Kerala 680724, India', 'uzv|@khtpMQw@l@}A{AqAeDWiENEbAgAKuBkBaAAQYk@uI_@OwDLaBq@_AoDc@}KBs@yAa@yCUgEIyGn@_JCsDE}AZNaEDw@gCwCfB{MtBgNvF{`@~@kQe@cFcAcEXqJI_WBmXl@oKfCaK~AiCrE_FvJgF~BqCtCmHtAuKx@aDf@gFG_Ac@KyBxA_P`KaC~@gDByB}@gKyJwKqKeCuDu@qGFyE^}QMoFqAkBkEqB}GoB_Dc@cTf@kL?kMx@wK|@oIg@}P}DiE]kM}@sGcA}CByGp@{ADmCi@{BoAkAoB}EuI_E_GoB{J_F_JyFqKaGmAaEmDkCwBEkEOyGgC_QoFaFeDoS}HgMoI{AyB_A_C_C{AwGiDuD_DsEm@wILwHuBwOwHmBuA}BmEyDeJ{EqFcH{AmHGgUtGi_@hLqTjDoGbAgFBgKLuBZDwAJqCqCuK_@qErAoFf@wGa@iIeAcF}A_GkGoJ[}A|CqEHsD{@{DkAiBm@uCEaCc@yF[}Ia@sGFsGVqCaA{AYgAUYu@Ny@Am@gAyHo@uB}Mu@uEu@cA_DqAIc@Ue@yEeAmJcAiLu@_JiByCgAeFmAwBk@iBqAi@}EIsC{GwAgC[u@k@w@}@aE}AwJoIeB_AmDq@eH{DqE_BkLoB_JwBiQiDmHsAkJkAsAi@w@cAeBcAgEeBaCIm@a@iAkAsE]wCWiCy@{Er@w@fAc@ZsCLsClA}JqBgCu@}@gCUWcAiBn@gBKg@sIsAyFuBD{D@mBiA}IiC_Du@aI_A{AIIo@_@sFBiEe@aDyAgAkAkBqC{@yFcAqA`AqA@yFg@kJhA{@dAeBFg@lAeCpAcDlM{@zG[~JcLxByCDi@m@a@mA}AyAWc@HaCAmBaAmAgBsDMaA}@Gs@EwDi@WeDrA}BZoB}@}Bi@_CsAPeAi@gB_FaFoIOsE`@aAx@qE`@iHr@qEt@gBF_Cw@}FeFiCoFsA{@s@w@_Fu@uBeAo@_DeMNuC~@sCmAgD]uJ{@aJJ_E^yA@oEr@gFZ}GxBqHp@_Eq@qEReD|AqGdCqIhAqFbEsHpDmDrBkDi@qEk@_EXkCm@yNe@cEa@q@uCv@kJhCiEpA}@aBUyEw@gFa@cE|@cDx@iCOaBeFmGHgK_BiFKaJzDqHhBcFp@yExA_JtB}DtA_FpBkFH{FlDuDtDmECiAo@{AcAuA_@}BReAnAuBuAgCq@{DI}AYbA{BCgEp@_B~BeC@k@gAkAgAsA^aDbC{Bv@gCFaAm@cAaBSOg@E}IK{B_B}A@iB', '10.116390732637724', '76.29459153860807', '10.290866804932575', '76.51653930544853', '2025-07-05 13:15', '500'),
(9, 48, 5, '478V+PMJ, Alangad, Kerala 683511, India', '789X+6JX, Koratty Bazar Rd, Koratty, Kerala 680309, India', '_{v|@}gtpMHMHW[S?Kl@}A}@k@SOIU]OOCwBCcAAeCP?t@ELU?q@Kk@k@iA_AaAAQ@?[]gHMm@_@OmBTiAGq@Mo@c@g@oAW_Bg@gGBuCBs@?SyAMkBMm@G{ACyA@QGqBTgDX_D@_B@_BG}@Io@MeAP}AZNaEDw@gCwCn@}Eb@{CRaBr@oEb@gCoCl@cEfBqM`BeLd@}EiIYmCOyB[qBg@qACc@H}@FeAJiELyCIiHM{HG}AA}B@uD?kET_Mb@_Dh@eDZuA`AeC~AiCbD_En@_@tDmB|BkAbAm@XOX]jAcBnA_CdAmDVaALcANcBLsBp@qCXgAf@gFBs@KKc@KyBxAiFlDmDvBgCzAeAh@{@TgBJ_AGqAa@g@[eEmDsCsCm@w@oCiCgGgGsA_Bq@uASm@M{@Ik@I{B?}@ViLNoI@gDOgAe@}@k@m@}Ay@uDuAuEqA{A[cAG}ADwJd@eC?gACeEGeFF}FVcLdAaEXoDI_D]{D{@eMuCeCI_CMwCEkAKgB]sGcA_AC}AFmEb@kAL{ADk@GaBa@{Au@_@Ye@o@e@_AyAwCeAmB}@oA{CqD[q@G[s@}Em@aCM[[q@_DuEc@wA}@sE{@wDe@qCaAeGWmCGkDCuAOiA_@cA]s@aAcAs@g@w@_@q@IwDHyAUsA_@eEgBqDwAwDmAuEiAy@s@[QkC_B_Ae@gC{@yCeAoAc@}EqBsEuCsFyDm@k@m@mA_A_C]a@aBy@sD_BcBiAmBsBgAk@qAYeAO{@CcA?cBNkADcBGaAOm@QgEsAiFcC{CwAqC{AsAy@Y[y@sAcAyBiBkEoAyCg@s@eCqCm@k@gAg@m@QmDa@sDUyBLu@J}HzBgDhAkDbAyAb@}FpBuAh@eAJoBl@wC~@mGnByA`@kFt@sCZwEv@iDn@eBRwBFoBCcEIeCJ}@JgCv@sCzAuJvE}DlByB`A}FrCwAp@s@ZcCfAgA^kGxAmFnAoLvCmEx@mPdCuEx@{S|CoHlAcB^eEVkB@_CIaCOmFK}DN_FNqJXoDLuCR{Cp@gEzA_@T}FnEeD|BqBfAuCtAgInCFVgEdAiDdAmBh@sBp@}Af@_ElByFnBgFfA_AV}@^aB|@kBnAw@p@cArA[h@c@bA}@vCc@vAGHMD{@hCqClHiDxJiFxMoAtCaCbFkCdEgApAwKpIaJxH^l@]B', '10.116468627633038', '76.29453487694263', '10.26809055098296', '76.349126547575', '2025-07-13 12:30', '400'),
(10, 48, 5, '509, near Metro Pillar No, Mamangalam, Palarivattom, Ernakulam, Kochi, Kerala 682025, India', '69HF+7WV, Angamaly, Karukutty, Kerala 683576, India', 'cna|@{dvpMKi@yCj@w@ReA^{@RqCr@UFkDx@aMdCgDn@kBb@{@H]?oDGyCOaAQoBaA_CyAcCwBeAuAg@i@u@s@oA{@sDqB}@c@eGmCuJ}E}IkEgBy@eCcAqKmFqMoGsHwDgGgCsTwH}JkDaDeAeEgA}E_AwJsByE}@iCi@mGuAkCm@sYgGgIqBiNqCyEeAyAUyBa@mBe@eDy@{@YiAc@w@a@cBoAcAaAg@m@mAwAsC{DiAsAiBkB_Au@_As@yDgCkBoA{KuHkA}@eEcEwCyCeFeFwAmAo@g@kDaCwBkBi@_@aFeFsDaEmCqCsAsAkAy@a@U{B_A}Cu@iFyAmGcBiCy@qEiBkCkAuDeB}GyCcGuCwV}LsFcC{Bs@yD{@yDm@uAM{AKsCKmDW}AQu@OaCo@iA_@kBy@oDgBsEwBeB{@iBm@_Dw@gCe@{BUaCIuBEeCDeADwBTsHdAsBf@uCz@cA`@o@`@kBzA_BlAcBzAeDxCoA`A_BjAyB|AiB|@qDfA}@kQhI}LhIiGtDiAl@w@V}ANkAEg@Ik@Sc@WqCuBkEgEY_@aCgCsCkC}C}CsA_Be@{@[}@S_AS{BAaBJ_FTqMHoFI_AMg@[m@e@i@{@i@aCeAiA_@sHqBiAK{ABuIb@mBDsBCuCIwEDkDFmCLuE`@oEb@oEs@@iBG}CU_E}@oG{AiEaAeAIiDMmBEiBEgAKgEy@sB[aAKuABiBLuEf@_BDsAO{@Yq@[y@c@m@s@c@w@mAgCo@mAaAaBqDmEc@s@Oi@a@iCe@sC_@kAYs@cA}AwAsB]q@Sw@u@{D{AgHaAcGa@{CIcBA_BC{ACk@Km@Qm@a@{@c@q@OQaBkAq@UWCu@?_CF_@As@KkA[aA]sB{@gDwAmC_A_Bg@_AS_Ba@u@S[Qq@m@aC{Ac@U}Ao@_FcB_Bi@_Bs@_C_AmAs@uA{@eFoDyAgAMQc@u@}@aC_@i@i@c@wEqByAy@[W}@w@_@c@o@q@e@UkAYuB[iAA}@BwBPsA?qAOmFyAeD{AqEwBoC{A_By@o@i@g@m@gAwBqBuEuAiDc@{@iAsAmBoBy@e@u@Ym@M}AQmE]}AB_BRk@J}C|@gEpAeC|@{Bl@aGhBwDxAeAJu@RmAb@kA^kGjByBp@aFv@{Gz@uHvAyBP_DAgDEoBAuBPgCn@_@PyLdG_GrCoB|@iGxCqDdBcC~@yCx@aJtBaLlCuA^iHhAiQpCaG`A', '10.006738494171422', '76.30434203892946', '10.228279221128561', '76.37449353933334', '2025-07-08 18:00', '350');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_feedback`
--

CREATE TABLE `tbl_feedback` (
  `id` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  `user_type` varchar(50) NOT NULL,
  `feedback` varchar(225) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_feedback`
--

INSERT INTO `tbl_feedback` (`id`, `uid`, `user_type`, `feedback`) VALUES
(9, 17, 'seeker', 'hi'),
(10, 5, 'rider', 'high'),
(11, 5, 'rider', 'heooo'),
(12, 5, 'rider', 'hehsh'),
(13, 48, 'family', 'good'),
(14, 17, 'driver', 'jdjrjr'),
(15, 17, 'seeker', 'hhhhsbsbeh'),
(17, 5, 'rider', 'rider feedback 1'),
(18, 48, 'family', 'car owner feedback '),
(19, 17, 'driver', 'driver feee'),
(20, 17, 'seeker', 'seeker');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_rider`
--

CREATE TABLE `tbl_rider` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `password` varchar(20) NOT NULL,
  `email` varchar(50) NOT NULL,
  `license` varchar(255) NOT NULL,
  `aadhaar` varchar(255) NOT NULL,
  `phone_number` varchar(25) NOT NULL,
  `status` varchar(100) DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_rider`
--

INSERT INTO `tbl_rider` (`id`, `name`, `password`, `email`, `license`, `aadhaar`, `phone_number`, `status`) VALUES
(4, 'Alfin', '123', 'alf@gmail.com', 'rider/6456789710_licence.jpg', 'rider/6456789710_aadhaar.jpg', '6456789710', 'Rejected'),
(5, 'Likhil Jacob', '123', 'lj@gmail.com', 'rider/7812356712_licence.jpg', 'rider/7812356712_aadhaar.jpg', '7812356712', 'Accepted');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_riders`
--

CREATE TABLE `tbl_riders` (
  `id` int(11) NOT NULL,
  `rid` int(11) NOT NULL,
  `vehicle_type` varchar(20) NOT NULL,
  `start` text NOT NULL,
  `end` text NOT NULL,
  `polyline` text NOT NULL,
  `slat` varchar(50) NOT NULL,
  `slon` varchar(50) NOT NULL,
  `elat` varchar(50) NOT NULL,
  `elon` varchar(50) NOT NULL,
  `date_time` varchar(20) NOT NULL,
  `seats` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_riders`
--

INSERT INTO `tbl_riders` (`id`, `rid`, `vehicle_type`, `start`, `end`, `polyline`, `slat`, `slon`, `elat`, `elon`, `date_time`, `seats`) VALUES
(6, 5, 'Two Wheeler', '48G5+42X, Malikampeedika, Aduvathuruthu, Kerala 683511, India', '49P3+H8W, Kaprassery, Kerala 683102, India', 'qvx|@guvpMc@K{@W}Ak@[KqCYb@gC\\oCl@cE|@uGh@{D`BeLRcBPyBReFHcBCc@UiBOyBIu@Q{@Uq@Q_@Cc@H}@DW@m@@sAHuBLyC?mBI{DM{HG}AA}B@uD?kET_MFo@ZoBh@eDZuA\\eAb@_AZm@bA{AbD_E^YNEn@]dCoA|BkAbAm@XOX]jAcB^m@n@qAdAmDVaALcANcBLsBPw@^yARk@D[f@gFFk@CGKKc@KyBxAiFlDmDvBgCzAeAh@{@TYDmAD_AGq@S_@Mg@[mAaAs@i@cAaAsCsCm@w@cAaAkAgAgGgGs@w@_@g@Yg@Wm@Sm@M{@Ik@I{B?}@ViLFcEFkC@gDOgAQa@S[k@m@}Ay@mBw@gA]uEqA{A[cAG}ADgJd@', '10.126018212823736', '76.30683314055204', '10.136101854310366', '76.35314282029867', '2025-07-04 18:00', 1),
(7, 5, 'Two Wheeler', '2843+PRF, Palarivattom - Edappally Rd, Sonia Nagar, Mamangalam, Palarivattom, Ernakulam, Kochi, Kerala 682565, India', '69JG+VPX, Angamaly, Karukutty, Kerala 683576, India', 'qma|@ofvpMwDt@w@ReA^{@RqCr@UFkDx@aMdCgDn@kBb@{@H]?oDGyCOaAQoBaA_CyAcCwBeAuAg@i@u@s@oA{@sDqB}@c@eGmCuJ}E}IkEgBy@eCcAqKmFqMoGsHwDgGgCsTwH}JkDaDeAeEgA}E_AwJsByE}@iCi@mGuAkCm@sYgGgIqBiNqCyEeAyAUyBa@mBe@eDy@{@YiAc@w@a@cBoAcAaAg@m@mAwAsC{DiAsAiBkB_Au@_As@yDgCkBoA{KuHkA}@eEcEwCyCeFeFwAmAo@g@kDaCwBkBi@_@aFeFsDaEmCqCsAsAkAy@a@U{B_A}Cu@iFyAmGcBiCy@qEiBkCkAuDeB}GyCcGuCwV}LsFcC{Bs@yD{@yDm@uAM{AKsCKmDW}AQu@OaCo@iA_@kBy@oDgBsEwBeB{@iBm@_Dw@gCe@{BUaCIuBEeCDeADwBTsHdAsBf@uCz@cA`@o@`@kBzA_BlAcBzAeDxCoA`A_BjAyB|AiB|@qDfA}@\\kQhI}LhIiGtDiAl@w@V}ANkAEg@Ik@Sc@WqCuBkEgEY_@aCgCsCkC}C}CsA_Be@{@[}@S_AS{BAaBJ_FTqMHoFI_AMg@[m@e@i@{@i@aCeAiA_@sHqBiAK{ABuIb@mBDsBCuCIwEDkDFmCLuE`@oEb@oE\\s@@iBG}CU_E}@oG{AiEaAeAIiDMmBEiBEgAKgEy@sB[aAKuABiBLuEf@_BDsAO{@Yq@[y@c@m@s@c@w@mAgCo@mAaAaBqDmEc@s@Oi@a@iCe@sC_@kAYs@cA}AwAsB]q@Sw@u@{D{AgHaAcGa@{CIcBA_BC{ACk@Km@Qm@a@{@c@q@OQaBkAq@UWCu@?_CF_@As@KkA[aA]sB{@gDwAmC_A_Bg@_AS_Ba@u@S[Qq@m@aC{Ac@U}Ao@_FcB_Bi@_Bs@_C_AmAs@uA{@eFoDyAgAMQc@u@}@aC_@i@i@c@wEqByAy@[W}@w@_@c@o@q@e@UkAYuB[iAA}@BwBPsA?qAOmFyAeD{AqEwBoC{A_By@o@i@g@m@gAwBqBuEuAiDc@{@iAsAmBoBy@e@u@Ym@M}AQmE]}AB_BRk@J}C|@gEpAeC|@{Bl@aGhBwDxAeAJu@RmAb@kA^kGjByBp@aFv@{Gz@uHvAyBP_DAgDEoBAuBPgCn@I_@{CrA_FbCgEnB_EpBgBt@wBfAeGvCc@Di@TqBr@}IzB_UhFiRzC[PoBZk@HG[IyBCeAC]UgAMs@eC?kAHcDd@mALoAJaABuA@{@I]Bm@EkAI', '10.006820377729643', '76.3046008720994', '10.231822182417778', '76.3761156052351', '2025-07-09 15:00', 1);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_ride_request`
--

CREATE TABLE `tbl_ride_request` (
  `id` int(11) NOT NULL,
  `ride_id` int(11) NOT NULL,
  `rider_id` int(11) NOT NULL,
  `seeker_id` int(11) NOT NULL,
  `start` varchar(255) NOT NULL,
  `end` varchar(255) NOT NULL,
  `slat` varchar(255) NOT NULL,
  `slon` varchar(255) NOT NULL,
  `elat` varchar(255) NOT NULL,
  `elon` varchar(255) NOT NULL,
  `polyline` text NOT NULL,
  `date_time` varchar(50) NOT NULL,
  `price` varchar(10) NOT NULL,
  `status` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_ride_request`
--

INSERT INTO `tbl_ride_request` (`id`, `ride_id`, `rider_id`, `seeker_id`, `start`, `end`, `slat`, `slon`, `elat`, `elon`, `polyline`, `date_time`, `price`, `status`) VALUES
(7, 6, 5, 17, 'Parambayam, Desom, Kerala 683102, India', '48GM+37P, Aluva - Paravoor Rd, Kadungalloor, Aluva, Kerala 683102, India', '10.13510215159483', '76.35346502065659', '10.125328399892112', '76.33329514414072', 'eoz|@kx_qMAK?EJAzCOxACn@D~@L~Cz@tBj@nClAxAl@h@^d@f@Vd@Pn@Dd@@j@IbGC|COxFErAErD@hCTzAPf@d@nAr@hA|CbDtEpEfBbBvDtDjEtD|@b@v@NbABfAINCl@Ql@[tHmErLgIHNARGp@QrB]fDEZe@tAWjAGZInAMxAEl@MbAm@rBo@zBo@pAyA|Bk@p@YNcAl@cGzCo@\\OD_@XcD~DcAzA', '2025-07-04 18:00', '37.61', 'confirmed'),
(8, 6, 5, 17, 'Parambayam, Desom, Kerala 683102, India', '48GM+37P, Aluva - Paravoor Rd, Kadungalloor, Aluva, Kerala 683102, India', '10.13510215159483', '76.35346502065659', '10.125328399892112', '76.33329514414072', 'eoz|@kx_qMAK?EJAzCOxACn@D~@L~Cz@tBj@nClAxAl@h@^d@f@Vd@Pn@Dd@@j@IbGC|COxFErAErD@hCTzAPf@d@nAr@hA|CbDtEpEfBbBvDtDjEtD|@b@v@NbABfAINCl@Ql@[tHmErLgIHNARGp@QrB]fDEZe@tAWjAGZInAMxAEl@MbAm@rBo@zBo@pAyA|Bk@p@YNcAl@cGzCo@\\OD_@XcD~DcAzA', '2025-07-04 18:00', '37.61', 'rejected'),
(9, 6, 5, 18, '49P3+H8W, Kaprassery, Kerala 683102, India', '48H4+2RX, Aduvathuruthu, Kerala 683511, India', '10.136253674192517', '76.35339226573706', '10.127820960955413', '76.30757242441177', 'qvz|@uw_qM{B?gACuAEoBAeFFyDNcAFmE`@uEb@oCTq@Bc@@ASfCI|D]~De@hCUvBIzCKzECfA?zBHbD@fGYzCOxACn@D~@L~Cz@tBj@nClAxAl@h@^d@f@Vd@Pn@Dd@@j@IbGC|COxFErAErD@hCTzAPf@d@nAr@hA|CbDlAlAtElEpEnEjEtD|@b@v@NbABfAINCl@Ql@[tHmErLgIHNARGp@QrB]fDEZe@tAWjAGZInAMxAEl@MbAm@rBo@zBo@pAyA|Bk@p@YNcAl@cGzCo@\\OD_@XcD~DcAzA[l@c@~@]dA[tAeAtGGn@CvAMdHCzB?tFApA@|BF|ADjCN~H@nAAhBUnFC`CM~@Af@BPP^Tp@Pz@Ht@HlARlBHv@A`AOnDIjBQxBs@dFyAlKi@bEk@~Dg@fD]nC_@zB', '2025-07-04 18:00', '80.45', 'confirmed'),
(10, 7, 5, 17, '27/459, near Metro Inn, Toll Junction, Nethaji Nagar, Edappally, Kochi, Ernakulam, Kerala 682024, India', '48CQ+HVR, Jubilee Rd, Thottakkattukara, Aluva, Kerala 683101, India', '10.028358007597094', '76.3101614266634', '10.121446276683741', '76.33992791175842', 'kte|@giwpMwJ}E{KqFmAo@mCkAyB{@wCgAaJ}CyNcFqC_AoBk@cD{@eB]wBa@iCi@kIcB{Bc@gAUkE_A}D}@qAYsGuA}MsCkCk@{DaAmDy@_JgB}@QyEeAsEw@oHiBiBs@w@a@s@g@o@g@cAaAsA{AuEiGi@o@iBkByAiAuCqB{BwAuByA_JiGkA}@eEcEwCyCcAcAaDaDwAmAo@g@kDaCwBkBi@_@aFeFsDaEsBwBgAgAe@e@m@c@_Ak@{B_AoBe@qCu@kGcBgCs@cA[eA]qEiBkGsCqK{EyYuN_HcDcCy@}Ae@kCi@yDm@uAM{AKsCKaCOiCYmBc@iA[iA_@kBy@uBcA{C{AqB_A]UgAe@iBm@yBk@eB_@mC_@mBMmCGmB?yBFmBNaFr@qBXsBf@uCz@c@P_@No@`@kBzA_BlAiGtFeBtAmClBu@f@eAh@aBn@gCt@yOfH{At@uA|@sGnEsAz@?`AAb@MlAMt@ER`A\\d@N@?', '2025-07-09 15:00', '109.96', 'confirmed'),
(11, 7, 5, 18, '2892+2XC, Elamakkara Rd, Devankulangara, Edappally, Ernakulam, Kochi, Kerala 682024, India', 'Near K G Hospital , N H Road 1 st Floor K G Hospital Complex, Angamaly, Kerala 683572, India', '10.017537700657387', '76.30234781652689', '10.197794528394576', '76.3845481351018', 'spc|@qxupMNCPMm@y@wB_EOWeAuAg@i@u@s@WSw@g@yAw@wC}AkCiAyBcA_CmAwJ}E{E}BgBy@uB_AOCgEuBiEwBaFcCoFkCsHwDgGgCwCgAqFiBiHeCoE_BmDkAsAe@mA_@eEgA}E_AwJsB}AY{Bc@iCi@mGuAkCm@yN}CyIiB_Cm@gEcAiE}@_HsAyEeAyAUyBa@mBe@eDy@{@YiAc@w@a@cBoAcAaAg@m@mAwAsC{DiAsAiBkB_Au@_As@yDgCq@a@y@m@{KuHkA}@eEcEwCyCeFeFwAmAo@g@kDaCwBkBi@_@aFeFsDaEmCqCsAsAkAy@a@U{B_A}Cu@iFyAmGcBiCy@qEiBkCkAuDeB}GyCcGuCaI{DuLaG{DiBw@Y{Bs@m@QkCi@yDm@uAM{AKsCKmDW}AQu@OaCo@iA_@kBy@oDgBsEwB]UgAe@iBm@_Dw@gCe@{BUwFOkEJwBToBXcEj@sBf@uCz@cA`@o@`@kBzA_BlAcBzAeDxCoA`A_BjAyB|AiB|@qDfA}@\\mIxD}FnC{CpBaHvEiGtDiAl@w@V[FaAFm@?]Eg@Ik@Sc@WqCuBkEgEY_@iAoAw@w@sCkC}C}C]_@u@_AS]Q][}@S_AGg@KsAAaBDsCDkAP_IBqCHoFI_AMg@[m@e@i@{@i@aCeAiA_@qDcAaCm@iAK{ABcBJqFVmBDsBCuCIwEDkDFmCLuE`@oEb@kCTcAFs@@iBGmAKoAI_E}@oG{AiEaAeAIkAA}AKmBEiBEgAKgEy@sB[aAKuABiBLuEf@_BDWA{@M{@Yq@[y@c@m@s@c@w@mAgCo@mAaAaB{AkBuAaBc@s@Oi@a@iCe@sC_@kAYs@Sa@o@{@wAsB]q@Sw@u@{Dg@{Bs@kDaAcGa@{CIcBA_BC{ACk@Km@Qm@a@{@c@q@OQq@i@o@a@q@UWCu@?_CF_@As@KkA[aA]sB{@gDwAmC_A_Bg@_AS_@M_ASu@S[Q]a@SKs@c@mAw@c@U}Ao@_FcB_Bi@_Bs@_C_AmAs@uA{@eFoDyAgAMQc@u@}@aC_@i@i@c@wEqByAy@[W}@w@_@c@_@c@OMe@UkAYgASm@GiAA}@BwBPsA?qAOmFyAeD{AqEwBoC{A_By@o@i@g@m@gAwBqBuEuAiDc@{@iAsAmBoBy@e@u@Ym@M}AQmE]}AB_BRk@J}C|@gEpAeC|@{Bl@_AVaEpANr@', '2025-07-09 15:00', '225.54', 'pending');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_route`
--

CREATE TABLE `tbl_route` (
  `id` int(11) NOT NULL,
  `route` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `tbl_seeker`
--

CREATE TABLE `tbl_seeker` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `aadhaar` varchar(50) NOT NULL,
  `password` varchar(20) NOT NULL,
  `status` varchar(100) DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_seeker`
--

INSERT INTO `tbl_seeker` (`id`, `name`, `email`, `phone`, `aadhaar`, `password`, `status`) VALUES
(17, 'Jenson', 'jen@gmail.com', '7892356789', 'seeker/7892356789_seeker_aadhaar.jpg', '123', 'Accepted'),
(18, 'Alfin', 'alf@gmail.com', '6345678910', 'seeker/6345678910_seeker_aadhaar.jpg', '123', 'Accepted');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_vehicles`
--

CREATE TABLE `tbl_vehicles` (
  `id` int(11) NOT NULL,
  `uid` int(11) NOT NULL,
  `model_name` varchar(50) NOT NULL,
  `make` varchar(50) NOT NULL,
  `type` varchar(50) NOT NULL,
  `gas` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_vehicles`
--

INSERT INTO `tbl_vehicles` (`id`, `uid`, `model_name`, `make`, `type`, `gas`) VALUES
(5, 48, 'Createa', 'Hyundai ', 'SUV', 'Petrol ');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `id` bigint(20) NOT NULL,
  `password` varchar(128) NOT NULL,
  `last_login` datetime(6) DEFAULT NULL,
  `is_superuser` tinyint(1) NOT NULL,
  `first_name` varchar(150) NOT NULL,
  `last_name` varchar(150) NOT NULL,
  `is_staff` tinyint(1) NOT NULL,
  `is_active` tinyint(1) NOT NULL,
  `date_joined` datetime(6) NOT NULL,
  `email` varchar(254) NOT NULL,
  `phone` varchar(15) DEFAULT NULL,
  `fullname` varchar(100) DEFAULT NULL,
  `address` longtext NOT NULL,
  `profile` varchar(100) NOT NULL,
  `role` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`id`, `password`, `last_login`, `is_superuser`, `first_name`, `last_name`, `is_staff`, `is_active`, `date_joined`, `email`, `phone`, `fullname`, `address`, `profile`, `role`) VALUES
(1, 'pbkdf2_sha256$260000$vLpiONUqybyXk3s6Wc80Vw$CTDL+tEm84VBVAvNxfZz/rOC+BgIG1T49G6yWYyezVk=', '2025-07-08 07:41:54.554082', 1, '', '', 1, 1, '2025-06-12 10:04:38.651551', 'admin@gmail.com', NULL, NULL, '', '', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `user_groups`
--

CREATE TABLE `user_groups` (
  `id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL,
  `group_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `user_user_permissions`
--

CREATE TABLE `user_user_permissions` (
  `id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL,
  `permission_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `auth_group`
--
ALTER TABLE `auth_group`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `name` (`name`);

--
-- Indexes for table `auth_group_permissions`
--
ALTER TABLE `auth_group_permissions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `auth_group_permissions_group_id_permission_id_0cd325b0_uniq` (`group_id`,`permission_id`),
  ADD KEY `auth_group_permissio_permission_id_84c5c92e_fk_auth_perm` (`permission_id`);

--
-- Indexes for table `auth_permission`
--
ALTER TABLE `auth_permission`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `auth_permission_content_type_id_codename_01ab375a_uniq` (`content_type_id`,`codename`);

--
-- Indexes for table `django_admin_log`
--
ALTER TABLE `django_admin_log`
  ADD PRIMARY KEY (`id`),
  ADD KEY `django_admin_log_content_type_id_c4bce8eb_fk_django_co` (`content_type_id`),
  ADD KEY `django_admin_log_user_id_c564eba6_fk_user_id` (`user_id`);

--
-- Indexes for table `django_content_type`
--
ALTER TABLE `django_content_type`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `django_content_type_app_label_model_76bd3d3b_uniq` (`app_label`,`model`);

--
-- Indexes for table `django_migrations`
--
ALTER TABLE `django_migrations`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `django_session`
--
ALTER TABLE `django_session`
  ADD PRIMARY KEY (`session_key`),
  ADD KEY `django_session_expire_date_a5c62663` (`expire_date`);

--
-- Indexes for table `tbl_complaints`
--
ALTER TABLE `tbl_complaints`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_driver`
--
ALTER TABLE `tbl_driver`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_driver_ride_request`
--
ALTER TABLE `tbl_driver_ride_request`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_family`
--
ALTER TABLE `tbl_family`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_family_ride`
--
ALTER TABLE `tbl_family_ride`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_feedback`
--
ALTER TABLE `tbl_feedback`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_rider`
--
ALTER TABLE `tbl_rider`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_riders`
--
ALTER TABLE `tbl_riders`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_ride_request`
--
ALTER TABLE `tbl_ride_request`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_route`
--
ALTER TABLE `tbl_route`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_seeker`
--
ALTER TABLE `tbl_seeker`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tbl_vehicles`
--
ALTER TABLE `tbl_vehicles`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `user_groups`
--
ALTER TABLE `user_groups`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_groups_user_id_group_id_40beef00_uniq` (`user_id`,`group_id`),
  ADD KEY `user_groups_group_id_b76f8aba_fk_auth_group_id` (`group_id`);

--
-- Indexes for table `user_user_permissions`
--
ALTER TABLE `user_user_permissions`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_user_permissions_user_id_permission_id_7dc6e2e0_uniq` (`user_id`,`permission_id`),
  ADD KEY `user_user_permission_permission_id_9deb68a3_fk_auth_perm` (`permission_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `auth_group`
--
ALTER TABLE `auth_group`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `auth_group_permissions`
--
ALTER TABLE `auth_group_permissions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `auth_permission`
--
ALTER TABLE `auth_permission`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=73;

--
-- AUTO_INCREMENT for table `django_admin_log`
--
ALTER TABLE `django_admin_log`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `django_content_type`
--
ALTER TABLE `django_content_type`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `django_migrations`
--
ALTER TABLE `django_migrations`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT for table `tbl_complaints`
--
ALTER TABLE `tbl_complaints`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `tbl_driver`
--
ALTER TABLE `tbl_driver`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `tbl_driver_ride_request`
--
ALTER TABLE `tbl_driver_ride_request`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `tbl_family`
--
ALTER TABLE `tbl_family`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=49;

--
-- AUTO_INCREMENT for table `tbl_family_ride`
--
ALTER TABLE `tbl_family_ride`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `tbl_feedback`
--
ALTER TABLE `tbl_feedback`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `tbl_rider`
--
ALTER TABLE `tbl_rider`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `tbl_riders`
--
ALTER TABLE `tbl_riders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `tbl_ride_request`
--
ALTER TABLE `tbl_ride_request`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `tbl_route`
--
ALTER TABLE `tbl_route`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `tbl_seeker`
--
ALTER TABLE `tbl_seeker`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `tbl_vehicles`
--
ALTER TABLE `tbl_vehicles`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `user_groups`
--
ALTER TABLE `user_groups`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `user_user_permissions`
--
ALTER TABLE `user_user_permissions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `auth_group_permissions`
--
ALTER TABLE `auth_group_permissions`
  ADD CONSTRAINT `auth_group_permissio_permission_id_84c5c92e_fk_auth_perm` FOREIGN KEY (`permission_id`) REFERENCES `auth_permission` (`id`),
  ADD CONSTRAINT `auth_group_permissions_group_id_b120cbf9_fk_auth_group_id` FOREIGN KEY (`group_id`) REFERENCES `auth_group` (`id`);

--
-- Constraints for table `auth_permission`
--
ALTER TABLE `auth_permission`
  ADD CONSTRAINT `auth_permission_content_type_id_2f476e4b_fk_django_co` FOREIGN KEY (`content_type_id`) REFERENCES `django_content_type` (`id`);

--
-- Constraints for table `django_admin_log`
--
ALTER TABLE `django_admin_log`
  ADD CONSTRAINT `django_admin_log_content_type_id_c4bce8eb_fk_django_co` FOREIGN KEY (`content_type_id`) REFERENCES `django_content_type` (`id`),
  ADD CONSTRAINT `django_admin_log_user_id_c564eba6_fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`);

--
-- Constraints for table `user_groups`
--
ALTER TABLE `user_groups`
  ADD CONSTRAINT `user_groups_group_id_b76f8aba_fk_auth_group_id` FOREIGN KEY (`group_id`) REFERENCES `auth_group` (`id`),
  ADD CONSTRAINT `user_groups_user_id_abaea130_fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`);

--
-- Constraints for table `user_user_permissions`
--
ALTER TABLE `user_user_permissions`
  ADD CONSTRAINT `user_user_permission_permission_id_9deb68a3_fk_auth_perm` FOREIGN KEY (`permission_id`) REFERENCES `auth_permission` (`id`),
  ADD CONSTRAINT `user_user_permissions_user_id_ed4a47ea_fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
