package hammurabi;
import java.util.*;

public class Hammurabi {

    ///////////Hammurabi Instance/Local Variables///////////
    
    Random rand = new Random();
    Scanner scanner = new Scanner(System.in);

    
    ///////////Hammurabi Instance/Local Variables///////////
     
    
    
    
    ///////////Main Method/ JAVA Entryway/////////////
    
    public static void main(String[] args) { 

    new Hammurabi().playGame();
   

    }

    ///////////Main Method/ JAVA Entryway/////////////




    ///////////Play Game Method/////////////
    void playGame() {



        // int population, grain, acres, landValue, price, bushels, acresOwned;
        // int population, bushels, acresOwned, population, price;

        int population = 100;
        int bushels = 2800;
        int acresOwned = 1000;
        int price = 19;

        // int plagueDeaths;
        // int starvationDeaths;
        // int immigrants;
        // int harvest;
        // int grainEatenByRats;
        //int newCostOfLand;

        int plagueDeathCount;
        int howManyPeopleStarved;
        boolean uprisingHappened;
        int newArrivals;
        int harvestAmount;
        int ratsAte;
        int landPrice;
        
        int totalStarved = 0;


        // int population, grain, acres, landValue, price, bushels, acresOwned;

        int year = 1;
        boolean gameOver = false;

        while (year <= 10 && !gameOver) {

             /////////////Questions////////////////
        int acresBought = askHowManyAcresToBuy(price, bushels);
        acresOwned += acresBought;
        bushels -= acresBought * price;

        int acresSold = askHowManyAcresToSell(acresOwned);
        acresOwned -= acresSold;
        bushels += acresSold * price;

        int grainFed = askHowMuchGrainToFeedPeople(bushels);
        bushels -= grainFed;

        int acresPlanted = askHowManyAcresToPlant(acresOwned, population, bushels);
        bushels -= acresPlanted * 2; //because 2 bushels are needed to plant 1 acre as per the instructions.
        /////////////Questions////////////////
        

        /////////////Necessary Calculations////////////////
        plagueDeathCount = plagueDeaths(population);
        howManyPeopleStarved = starvationDeaths(population, grainFed);
        uprisingHappened = uprising(population, howManyPeopleStarved);

        newArrivals = 0;
        if (howManyPeopleStarved == 0) {
            newArrivals = immigrants(population, acresOwned, bushels);
        }
        
        harvestAmount = harvest(acresPlanted, acresPlanted);

        int perAcreYield = harvestAmount / acresPlanted;

        ratsAte = grainEatenByRats(bushels);
        landPrice = newCostOfLand();

      
        /////////////Necessary Calculations////////////////
        
        // statements go after the declations

        population = population - plagueDeathCount - howManyPeopleStarved + newArrivals;
        bushels = bushels + harvestAmount - ratsAte;
        price = landPrice;

            //check before next year
            if (uprisingHappened) {
                gameOver = true;
            }

            printSummary(year, howManyPeopleStarved, newArrivals, population, harvestAmount, perAcreYield, ratsAte, bushels, acresOwned, landPrice);

            totalStarved += howManyPeopleStarved;

            year++;
        } //end while loop
       
        finalSummary(totalStarved, population, acresOwned);


    } //end playGame
    ///////////Play Game Method/////////////

    /////////////Questions////////////////
        
        public int askHowManyAcresToBuy(int price, int bushels) {
            while (true) {
                System.out.println("How many acres do you want to buy?: "); 
                int buyThisManyAcres = scanner.nextInt();
                if (bushels < buyThisManyAcres * price) {
                     System.out.println("You do not have enough grain to buy " + buyThisManyAcres + ". Please choose a valid number");
                } else {
                    return buyThisManyAcres;
                }
            }
            
        }


        public int askHowManyAcresToSell(int acresOwned) {
            while (true) {
                System.out.println("How many acres do you want to sell?");
                int sellThisManyAcres = scanner.nextInt();
                if (acresOwned < sellThisManyAcres) {
                System.out.println("You can't sell more land then you have. Please choose a valid number");
            } else {
                return sellThisManyAcres;
            }
            }
          
        }
        
        public int askHowMuchGrainToFeedPeople(int bushels) {
            while (true) {
                System.out.println("How many bushels of grain do you want to feed to your people?");
                int feedThisManyBushels = scanner.nextInt();
                if (bushels < feedThisManyBushels) {
                    System.out.println("You can't use more bushels than you have. Please choose a valid number");
                } else {
                    return feedThisManyBushels;
                }
            }
        }

        int askHowManyAcresToPlant(int acresOwned, int population, int bushels) {
            while (true) {
                System.out.println("How many acres do you wish to plant?");
                int plantThisManyAcres = scanner.nextInt();
                //need 2 bushels of grain to plant one acre
                //need 1 person per 10 acres
                if (!(plantThisManyAcres <= acresOwned )) {
                    System.out.println("You can't plant " + plantThisManyAcres + " becuase you only own " + acresOwned + ". Please enter a valid number.");
                } else if (!((plantThisManyAcres * 2) <= bushels) && !(plantThisManyAcres <= population * 10)) {
                    System.out.println("You don't have enough grain or people to plant " + plantThisManyAcres + "Please enter a valid number");
                }
                 else if (!((plantThisManyAcres * 2) <= bushels)) {
                    System.out.println("You don't have enough grain to plant " + plantThisManyAcres + "Please enter a valid number");
                } else if (!(plantThisManyAcres <= population * 10)) {
                    System.out.println("You don't have enough people to plant " + plantThisManyAcres + "Please enter a valid number");
                } else {
                    return plantThisManyAcres;
                }
            }
        }
        /////////////Questions////////////////
        

        /////////////Necessary Calculations//////////////
        
        public int plagueDeaths(int population) {
            if (rand.nextInt(100) < 15) {
                return population / 2;
            } else {
                return 0;
            }
        }

        public int starvationDeaths(int population, int bushelsFedToPeople) {
            if (bushelsFedToPeople < population * 20) {
                int starved = ((population * 20) - bushelsFedToPeople) / 20;
                return starved;
            } else {
                return 0;
            }
        }

         public boolean uprising(int population, int howManyPeopleStarved) {
        if (((howManyPeopleStarved * 100)/ population) > 45) {
            //I don't know how to end game;
            return true;
        } else {
            return false;
        }
    }

        public int immigrants(int population, int acresOwned, int grainInStorage) {
        int immigrants = (20 * acresOwned + grainInStorage) / (100 * population) + 1;
        return immigrants;
    }

        public int harvest(int acres, int bushelsUsedAsSeed) {
            int randomHarvest = rand.nextInt(6) + 1 ;
            int bushelsHarvested =  randomHarvest * acres;
            return bushelsHarvested;
        }

        public int grainEatenByRats(int bushels) {
            int chance = rand.nextInt(30 - 10 + 1) + 10;
            if (rand.nextInt(100) < 40) {
                int bushelsEatenByRats = bushels * chance / 100;
                return bushelsEatenByRats;
            }  else {
                return 0;
            }
        }

        public int newCostOfLand() {
            int newPrice = rand.nextInt(23 - 17 + 1) + 17;
            return newPrice;
        }

        /////////////Necessary Calculations//////////////
        
   public void printSummary(int year, int howManyPeopleStarved, int newArrivals, int population,
                   int harvestAmount, int perAcreYield, int ratsAte, int bushels, int acresOwned, int landPrice) {
    System.out.println("O great Hammurabi!");
    System.out.println("You are in year " + year + " of your ten year rule.");
    System.out.println("In the previous year " + howManyPeopleStarved + " people starved to death.");
    System.out.println("In the previous year " + newArrivals + " people entered the kingdom.");
    System.out.println("The population is now " + population + ".");
    System.out.println("We harvested " + harvestAmount + " bushels at " + perAcreYield + " bushels per acre.");
    System.out.println("Rats destroyed " + ratsAte + " bushels, leaving " + bushels + " bushels in storage.");
    System.out.println("The city owns " + acresOwned + " acres of land.");
    System.out.println("Land is currently worth " + landPrice + " bushels per acre.");
}


    //review       
   public void finalSummary(int totalStarved, int population, int acresOwned) {
    System.out.println("\nYour ten-year reign has ended, O Hammurabi.");
    System.out.println("A total of " + totalStarved + " people starved during your rule.");

    if (population == 0) {
        System.out.println("Your kingdom has no people left. A grim legacy.");
        return;
    }

    int acresPerPerson = acresOwned / population;
    System.out.println("You leave behind " + acresPerPerson + " acres per person.");

    if (totalStarved > 0 && acresPerPerson < 7) {
        System.out.println("A despotic ruler — you have been dismissed from office!");
    } else if (acresPerPerson >= 10) {
        System.out.println("A fantastic performance, worthy of celebration!");
    } else if (acresPerPerson >= 7) {
        System.out.println("A satisfactory reign. The people are content.");
    } else {
        System.out.println("Your rule was mediocre at best.");
    }
}


//other methods go here

}