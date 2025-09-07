public class Main {
    public static void main(String[] args) {
        // Задача 1
        System.out.println("Задача 1");
        var dog = 8.0;
        System.out.println("Переменная dog = " + dog);
        var cat = 3.6;
        System.out.println("Переменная cat = " + cat);
        var paper = 763789;
        System.out.println("Переменная paper = " + paper);

        // Задача 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println("\nЗадача 2");
        System.out.println("Увеличенное значение переменной dog = " + dog);
        System.out.println("Увеличенное значение переменной cat = " + cat);
        System.out.println("Увеличенное значение переменной paper = " + paper);

        // Задача 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println("\nЗадача 3");
        System.out.println("Уменьшенное значение переменной dog = " + dog);
        System.out.println("Уменьшенное значение переменной cat = " + cat);
        System.out.println("Уменьшенное значение переменной paper = " + paper);

        // Задача 4
        var friend = 19;
        System.out.println("\nЗадача 4");
        System.out.println("Переменная friend = " + friend);
        friend = friend + 2;
        System.out.println("Увеличенное значение переменной friend = " + friend);
        friend = friend / 7;
        System.out.println("Переменная friend после деления = " + friend);

        // Задача 5
        var frog = 3.5;
        System.out.println("\nЗадача 5");
        System.out.println("Переменная frog = " + frog);
        frog = frog * 10;
        System.out.println("Переменная frog после умножения на 10 = " + frog);
        frog =  frog / 3.5;
        System.out.println("Переменная frog после деления = " + frog);
        frog = frog + 4;
        System.out.println("Увеличенное значение переменной frog = " + frog);

        // Задача 6
        var weightFirstBoxer = 78.2;
        var weightSecondBoxer = 82.7;
        var totalWeight = weightFirstBoxer + weightSecondBoxer;
        System.out.println("\nЗадача 6");
        System.out.println("Общая масса двух бойцов - " + totalWeight + "кг");
        var difference = weightSecondBoxer - weightFirstBoxer;
        System.out.println("Разница между массами бойцов - " + difference + "кг");

        // Задача 7
        var restDivision = weightSecondBoxer % weightFirstBoxer;
        System.out.println("\nЗадача 7");
        System.out.println("Остаток от деления между двумя весами - " + restDivision);

        // Задача 8
        var fullTime = 640;
        var time = 8;
        var employees = fullTime / time;
        System.out.println("\nЗадача 8");
        System.out.println("Всего работников в компании - " + employees + " человек");
        var addEmployees = employees + 94;
        var allTime = addEmployees * time;
        System.out.println("Если в компании работает " + addEmployees + " человек, то всего " + allTime + " часов работы может быть поделено между сотрудниками");
    }
}
