public class Practicum  {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Square square = new Square();
        Rectangle rectangle = new Rectangle();
        Ellipse ellipse = new Ellipse();
        circle.drawCircle();
        square.drawSquare();
        rectangle.drawRectangle();
        ellipse.drawCircle();
        ellipse.circleToEllipse();
    }
}

class Figure {
    public void drawCircle() {
        System.out.println("Рисуем круг");
    }

    public void drawSquare() {
        System.out.println("Рисуем квадрат");
    }

    public void drawRectangle() {
        System.out.println("Рисуем прямоугольник");
    }
}

class Circle extends Figure {
}

class Square extends Figure {
}

class Rectangle extends Figure {
}

class Ellipse extends Figure {
    public void circleToEllipse() {
        System.out.println("Превращаем круг в овал");
    }

    class Practicum_2 {
        public static void main(String[] args) {
            ModelQ testCar = new ModelQ();

            System.out.println("Характеристики модели:");
            System.out.println("Ускорение: " + testCar.acceleration + " км/(ч*с)");
            System.out.println("Максимальная скорость: " + testCar.maxSpeed + " км/ч");
            // Символ \n позволяет оставлять пустую строку в консоли
            System.out.println("\nНачало теста!");
            System.out.println("Количество колёс: " + testCar.wheelsNumber);

            testCar.turnTo("Север");
            System.out.println("Направление: " + testCar.direction);
            System.out.println("Едем на автопилоте:");
            for (int second = 0; second < 5; second++) {
                testCar.accelerateByAutopilot();
            }
            System.out.println("Скорость Q спустя 5с на автопилоте: " + testCar.speed + " км/ч");
            for (int second = 0; second < 5; second++) {
                testCar.accelerateByAutopilot();
            }
            System.out.println("Скорость Q спустя ещё 5с на автопилоте: " + testCar.speed + " км/ч");

            System.out.println("Переходим в ручной режим:");
            for (int second = 0; second < 2; second++) {
                testCar.accelerate();
            }
            System.out.println("Скорость Q спустя 2с в ручном режиме: " + testCar.speed + " км/ч");
            System.out.println("Проверяем торможение:");
            int brakingTime = 0;
            while (testCar.speed > 0) {
                testCar.brake();
                brakingTime++;
            }
            System.out.println("Время торможения до полной остановки: " + brakingTime + "c");
        }
    }
    class Transport {
        public double speed;
        public double maxSpeed;
        public double acceleration;
        public double brakingSpeed;
        public int wheelsNumber;

        public void accelerate() {
            if (speed < maxSpeed) {
                speed += acceleration;
            }
        }

        public void brake() {
            if (speed > 0) {
                speed -= brakingSpeed;
            }
        }
    }
    class Automobile extends Transport {
        public Automobile() {
            wheelsNumber = 4;
        }

        protected String direction;

        public class Practicum_3 {
            public static void main(String[] args) {
                Dog dog = new Dog();
                Cat cat = new Cat();
                Bird bird = new Bird();
                Mouse mouse = new Mouse();
                Cow cow = new Cow();
                Frog frog = new Frog();
                Elephant elephant =new Elephant();
                Duck duck = new Duck();
                Fish fish = new Fish();
                Seal seal = new Seal();// инициализируйте все нужные объекты
                System.out.println("Dog goes " + dog.say());
                System.out.println("Cat goes " + cat.say());
                System.out.println("Bird goes " + bird.say());
                System.out.println("And mouse goes " + mouse.say());
                System.out.println("Cow goes " + cow.say());
                System.out.println("Frog goes " + frog.say());
                System.out.println("And the elephant goes " + elephant.say());
                System.out.println("Ducks say " + duck.say());
                System.out.println("And fish go " + fish.say());
                System.out.println("And the seal goes " + seal.say());
                // вызовите переопределённые методы
            }
        }
        class Animal {
            public String say() {
                return "I'm an Animal!";
            }
        }

        // Сделайте так, чтобы классы наследовали от Animal и переопределите в них метод say().
        class Dog extends Animal {
            @Override
            public String say() {
                return "woof";
            }
        }
        class Cat extends Animal {
            @Override
            public String say() {
                return "meow";
            }
        }
        class Bird extends Animal {
            @Override
            public String say() {
                return "tweet";
            }
        }
        class Mouse extends Animal {
            @Override
            public String say() {
                return "squeek";
            }
        }
        class Cow extends Animal {
            @Override
            public String say() {
                return "moo";
            }
        }
        class Frog extends Animal {
            @Override
            public String say() {
                return "croak";
            }
        }
        class Elephant extends Animal {
            @Override
            public String say() {
                return "toot";
            }
        }
        class Duck extends Animal {
            @Override
            public String say() {
                return "quack";
            }
        }
        class Fish extends Animal {
            @Override
            public String say() {
                return "blub";
            }
        }
        class Seal extends Animal {
            @Override
            public String say() {
                return "ow ow ow";
            }
        }
