public class Main {
    public static void main(String[] args) {
        //task1
        int example1 = 128;
        System.out.println("Значение переменной example1 с типом int равно " + example1);
        byte example2 = 127;
        System.out.println("Значение переменной example2 с типом byte равно " + example2);
        short example3 = 32000;
        System.out.println("Значение переменной example3 с типом short равно " + example3);
        long example4 = 1234567891011121314L;
        System.out.println("Значение переменной example4 с типом long равно " + example4);
        float example5 = 123.12345f;
        System.out.println("Значение переменной example5 с типом float равно " + example5);
        double example6 = 123.123456789;
        System.out.println("Значение переменной example6 с типом double равно " + example6);
        //task2
        float firstVar = 27.12f;
        long secondVar = 987678965549L;
        float thirdVar = 2.786f;
        short fourthVar = 569;
        short fifthVar = -159;
        short sixthVar = 27897;
        byte seventhVar = 67;
        //task3
        byte ludPavl = 23;
        byte annSerg = 27;
        byte ekaAndr = 30;
        short paper = 480;
        int paperPerStudent = paper / (ludPavl + annSerg + ekaAndr);
        System.out.println("На каждого ученика рассчитано " + paperPerStudent + " листов бумаги");
        //task 4
        byte bottlesPerTwoMinutes = 16;
        int bottlesPerTwentyMinutes = bottlesPerTwoMinutes * 10;
        System.out.println("За 20 минут машина произвела " + bottlesPerTwentyMinutes + " бутылок.");
        int bottlesPerDay = bottlesPerTwentyMinutes * 72;
        System.out.println("За сутки машина произвела " + bottlesPerDay + " бутылок.");
        int bottlesPerThreeDays = bottlesPerDay * 3;
        System.out.println("За 3 дня машина произвела " + bottlesPerThreeDays + " бутылок.");
        int bottlesPerMonth = bottlesPerThreeDays * 10;
        System.out.println("За месяц машина произвела " + bottlesPerMonth + " бутылок.");
        //task 5
        byte totalBanks = 120;
        byte whiteBanksPerClassroom = 2;
        byte brownBanksPerClassroom = 4;
        int totalBanksPerClassroom = whiteBanksPerClassroom + brownBanksPerClassroom;
        int classrooms = totalBanks / totalBanksPerClassroom;
        int totalWhiteBanks = whiteBanksPerClassroom * classrooms;
        int totalBrownBanks = brownBanksPerClassroom * classrooms;
        System.out.println("В школе, где " + classrooms + " классов, нужно " + totalWhiteBanks + " банок белой краски и " + totalBrownBanks + " банок коричневой краски");
        //task 6
        short bananasWeight = 5 * 80;
        short milkWeight = 2 * 105;
        short icecreamWeight = 2 * 100;
        short eggsWeight = 4 * 70;
        int totalWeight = bananasWeight + milkWeight + icecreamWeight + eggsWeight;
        System.out.println("Вес завтрака в граммах: " + totalWeight + "г");
        float totalWeightInKilos = totalWeight / 1000f;
        System.out.println("Вес завтрака в килограммах: " + totalWeightInKilos + "кг");
        //task 7
        short goal = 7 * 1000;
        int days250 = goal / 250;
        int days500 = goal / 500;
        System.out.println("Если спортсмен будет худеть по 250г в день, то уйдет " + days250 + " дней, а если, по 500г — " + days500 + " дней.");
        float daysOverage = goal / (250f + 500f);
        System.out.println("В среднем может потребоваться " + daysOverage + " дней"); //несколько сомневаюсь в правильности выбора переменной, смущает результат ~9.3 дня
        //task 8
        int mashaSalary = 67760;
        int denisSalary = 83690;
        int chrisSalary = 76230;
        float newMashaSalary = mashaSalary * 1.1f;
        float newDenisSalary = denisSalary * 1.1f;
        float newChrisSalary = chrisSalary * 1.1f;
        float diffMasha = (newMashaSalary * 12f) - (mashaSalary * 12f);
        float diffDenis = (newDenisSalary * 12f) - (denisSalary * 12f);
        float diffChris = (newChrisSalary * 12f) - (chrisSalary * 12f);
        System.out.println("Маша теперь получает " + newMashaSalary + " рублей. Годовой доход вырос на " + diffMasha + " рублей");
        System.out.println("Денис теперь получает " + newDenisSalary + " рублей. Годовой доход вырос на " + diffDenis + " рублей");
        System.out.println("Кристина теперь получает " + newChrisSalary + " рублей. Годовой доход вырос на " + diffChris + " рублей");
    }
}