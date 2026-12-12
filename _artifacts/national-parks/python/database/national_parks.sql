#   National Parks Database
##############################

CREATE DATABASE IF NOT EXISTS NationalParks;
USE NationalParks;


# delete the old stuff first
# tables that point to other tables have to go first or mysql gives an error
DROP VIEW IF EXISTS affordableaccommodations;
DROP VIEW IF EXISTS mostvisitedparks;
DROP TABLE IF EXISTS WildlifeSightings;
DROP TABLE IF EXISTS Wildlife;
DROP TABLE IF EXISTS Accommodations;
DROP TABLE IF EXISTS Visits;
DROP TABLE IF EXISTS Visitor;
DROP TABLE IF EXISTS NationalParks;


#   tables
#################

# all the parks, the other tables link back to this one by parkName
CREATE TABLE NationalParks (
    parkName         VARCHAR(45) NOT NULL,
    parkState        VARCHAR(45),
    parkCountry      VARCHAR(45),
    annualVisitors   INT,
    landSize         DOUBLE,
    dateEstablished  DATE,
    entryFee         DOUBLE,
    campingAvailable TINYINT(1),
    visitStatus      TINYINT(1),
    PRIMARY KEY (parkName)
);

# people using the app
CREATE TABLE Visitor (
    visitorID         INT NOT NULL AUTO_INCREMENT,
    visitorName       VARCHAR(45),
    email             VARCHAR(45),
    totalParksVisited INT,
    PRIMARY KEY (visitorID)
);

# each time someone visited a park
CREATE TABLE Visits (
    visitID     INT NOT NULL AUTO_INCREMENT,
    yearVisited VARCHAR(45),
    parkName    VARCHAR(45),
    PRIMARY KEY (visitID),
    FOREIGN KEY (parkName) REFERENCES NationalParks (parkName)
);

# places to stay at each park
CREATE TABLE Accommodations (
    accommodationsName VARCHAR(45) NOT NULL,
    parkLocation       VARCHAR(45),
    typeOfStay         VARCHAR(45),
    price              DOUBLE,
    stayStatus         TINYINT(1),
    PRIMARY KEY (accommodationsName),
    FOREIGN KEY (parkLocation) REFERENCES NationalParks (parkName)
);

# animals that live in each park
CREATE TABLE Wildlife (
    wildlifeName       VARCHAR(45) NOT NULL,
    species            VARCHAR(100),
    populationEstimate INT,
    parkofLocation     VARCHAR(45),
    sightingStatus     TINYINT(1),
    PRIMARY KEY (wildlifeName),
    FOREIGN KEY (parkofLocation) REFERENCES NationalParks (parkName)
);

# where an animal was spotted
CREATE TABLE WildlifeSightings (
    wildlifeSightingID INT NOT NULL,
    wildlifeName       VARCHAR(45),
    parkOfSighting     VARCHAR(45),
    locationOfSighting VARCHAR(100),
    PRIMARY KEY (wildlifeSightingID),
    FOREIGN KEY (wildlifeName) REFERENCES Wildlife (wildlifeName),
    FOREIGN KEY (parkOfSighting) REFERENCES NationalParks (parkName)
);


#   data
#################

INSERT INTO NationalParks VALUES
('Banff National Park',                 'Alberta',    'Canada',  4100000,  2560000, '1885-11-25', 20, 1, 0),
('Crater Lake National Park',           'Oregon',     'USA',      750000,   183224, '1902-05-22', 30, 1, 1),
('Glacier National Park',               'Montana',    'USA',     2900000,  1013322, '1910-05-11', 35, 1, 0),
('Grand Teton National Park',           'Wyoming',    'USA',     3600000,   310000, '1929-02-26', 35, 1, 1),
('Jasper National Park',                'Alberta',    'Canada',  2300000,  4200000, '1907-09-14', 20, 1, 0),
('Mt. Rainier National Park',           'Washington', 'USA',     1500000,   236381, '1899-03-02', 30, 1, 1),
('Olympic National Park',               'Washington', 'USA',     2800000,   922650, '1938-06-29', 30, 1, 0),
('Pinnacles National Park',             'California', 'USA',      350000,    26606, '2013-01-10', 30, 1, 1),
('Rocky Mountains National Park',       'Colorado',   'USA',     4500000,   265807, '1915-01-26', 30, 1, 1),
('Yellowstone National Park',           'Wyoming',    'USA',     4100000,  2219791, '1872-03-01', 35, 1, 1),
('Yosemite National Park',              'California', 'USA',     3800000, 761747.5, '1890-10-01', 35, 1, 1),
('Acadia National Park',                'Maine',      'USA',     3960000,    49071, '1919-02-26', 35, 1, 0),
('Arches National Park',                'Utah',       'USA',     1470000,    76679, '1971-11-12', 30, 1, 0),
('Bryce Canyon National Park',          'Utah',       'USA',     2500000,    35835, '1928-02-25', 35, 1, 0),
('Death Valley National Park',          'California', 'USA',     1440000,  3408396, '1994-10-31', 30, 1, 0),
('Grand Canyon National Park',          'Arizona',    'USA',     4920000,  1201647, '1919-02-26', 35, 1, 0),
('Great Smoky Mountains National Park', 'Tennessee',  'USA',    12190000,   522427, '1934-06-15',  0, 1, 0),
('Joshua Tree National Park',           'California', 'USA',     2990000,   795156, '1994-10-31', 30, 1, 0),
('Sequoia National Park',               'California', 'USA',     1310000,   404063, '1890-09-25', 35, 1, 0),
('Zion National Park',                  'Utah',       'USA',     4950000,   147243, '1919-11-19', 35, 1, 0);

-- Visitor seed records omitted from this public copy.

INSERT INTO Visits VALUES
(  9, '2020-05-22', 'Jasper National Park'),
(101, '2022',       'Yosemite National Park'),
(102, '2021',       'Pinnacles National Park'),
(103, '2023',       'Yellowstone National Park'),
(104, '2023',       'Grand Teton National Park'),
(105, '2023',       'Crater Lake National Park'),
(106, '2023',       'Rocky Mountains National Park'),
(107, '2023',       'Mt. Rainier National Park');

INSERT INTO Accommodations VALUES
('Crater Lake Lodge',        'Crater Lake National Park',           'Lodge',      225, 1),
('Curry Village',            'Yosemite National Park',              'Cabin',      120, 1),
('Fairmont Banff Springs',   'Banff National Park',                 'Resort',     350, 0),
('Glacier Basin Campground', 'Rocky Mountains National Park',       'Campground',  40, 0),
('Jackson Lake Lodge',       'Grand Teton National Park',           'Lodge',      280, 0),
('Jasper Park Lodge',        'Jasper National Park',                'Resort',     330, 0),
('Kalaloch Lodge',           'Olympic National Park',               'Lodge',      190, 0),
('Lake McDonald Lodge',      'Glacier National Park',               'Lodge',      260, 0),
('Many Glacier Hotel',       'Glacier National Park',               'Hotel',      275, 0),
('Old Faithful Inn',         'Yellowstone National Park',           'Hotel',      300, 0),
('Paradise Inn',             'Mt. Rainier National Park',           'Hotel',      275, 0),
('Pinnacles Campground',     'Pinnacles National Park',             'Campground',  35, 1),
('Yosemite Lodge',           'Yosemite National Park',              'Lodge',      250, 1),
('Blackwoods Campground',    'Acadia National Park',                'Campground',  30, 0),
('Devils Garden Campground', 'Arches National Park',                'Campground',  25, 0),
('North Campground',         'Bryce Canyon National Park',          'Campground',  30, 0),
('Furnace Creek Campground', 'Death Valley National Park',          'Campground',  30, 0),
('Mather Campground',        'Grand Canyon National Park',          'Campground',  30, 0),
('Cades Cove Campground',    'Great Smoky Mountains National Park', 'Campground',  30, 0),
('Jumbo Rocks Campground',   'Joshua Tree National Park',           'Campground',  30, 0),
('Lodgepole Campground',     'Sequoia National Park',               'Campground',  32, 0),
('Watchman Campground',      'Zion National Park',                  'Campground',  35, 0);

INSERT INTO Wildlife VALUES
('American Bison',              'Bison bison',                  5000, 'Yellowstone National Park',           1),
('Black Bear',                  'Ursus americanus',             1000, 'Yosemite National Park',              1),
('Brown Bear',                  'Ursus arctos',                  500, 'Glacier National Park',               0),
('California Condor',           'Gymnogyps californianus',        90, 'Pinnacles National Park',             1),
('Canada Lynx',                 'Lynx canadensis',               150, 'Jasper National Park',                0),
('Gray Wolf',                   'Canis lupus',                   200, 'Banff National Park',                 0),
('Grizzly Bear',                'Ursus arctos horribilis',      1500, 'Yellowstone National Park',           1),
('Moose',                       'Alces alces shirasi',          1000, 'Grand Teton National Park',           1),
('Mountain Goat',               'Oreamnos americanus',           400, 'Mt. Rainier National Park',           1),
('Mountain Lion',               'Puma concolor',                 250, 'Glacier National Park',               0),
('Mule Deer',                   'Odocoileus hemionus',           800, 'Crater Lake National Park',           1),
('Roosevelt Elk',               'Cervus canadensis roosevelti', 1000, 'Olympic National Park',               0),
('Sierra Nevada Red Fox',       'Vulpes vulpes necator',          50, 'Yosemite National Park',              0),
('Desert Bighorn Sheep',        'Ovis canadensis nelsoni',        75, 'Arches National Park',                0),
('Utah Prairie Dog',            'Cynomys parvidens',             153, 'Bryce Canyon National Park',          0),
('Devils Hole Pupfish',         'Cyprinodon diabolis',           137, 'Death Valley National Park',          0),
('Elk',                         'Cervus canadensis',             200, 'Great Smoky Mountains National Park', 0),
('Peregrine Falcon',            'Falco peregrinus',                6, 'Acadia National Park',                0),
('Sierra Nevada Bighorn Sheep', 'Ovis canadensis sierrae',        70, 'Sequoia National Park',               0),
('Mexican Spotted Owl',         'Strix occidentalis lucida',      60, 'Zion National Park',                  0),
# couldn't find real counts for these two animals so the numbers are guesses
('Kaibab Squirrel',             'Sciurus aberti kaibabensis',    300, 'Grand Canyon National Park',          0),
('Desert Tortoise',             'Gopherus agassizii',            100, 'Joshua Tree National Park',           0);

INSERT INTO WildlifeSightings VALUES
(201, 'Grizzly Bear',   'Yellowstone National Park', 'Lamar Valley'),
(202, 'American Bison', 'Yellowstone National Park', 'Lamar Valley'),
(203, 'Black Bear',     'Yosemite National Park',    'El Capitan Meadow'),
(204, 'Mountain Goat',  'Mt. Rainier National Park', 'Paradise');


#   views
#################

# places to stay that are $150 or less a night
CREATE VIEW affordableaccommodations AS
SELECT accommodationsName, parkLocation, typeOfStay, price
FROM Accommodations
WHERE price <= 150;

# parks with more than 3 million visitors a year
CREATE VIEW mostvisitedparks AS
SELECT parkName, annualVisitors
FROM NationalParks
WHERE annualVisitors > 3000000;
