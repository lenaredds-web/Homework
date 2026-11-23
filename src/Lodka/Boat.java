package Lodka;//Сделать Моторную лодку на основе просто Лодки
////-завести мотор
////-заглушить мотор
////-тарахтеть
////Сделать Пассажирскую моторную лодку с массивом строк - именами пассажиров
////-принять пассажира
////-выгрузить пассажира
class Boat {
    protected String name;

    public Boat(String name) {
        this.name = name;
    }

    public void move() {
        System.out.println(name + " начинает движение с помощью весел");
    }
}
    class MotorBoat extends Boat {
        private boolean engineOn;

        public MotorBoat(String name) {
            super(name);
            this.engineOn = false;
        }

        public void startEngine() {
            engineOn = true;
            System.out.println(name + ": Мотор заведен! ТРрРРРРРр");
        }

        public void stopEngine() {
            engineOn = false;
            System.out.println(name + ": Мотор заглушен.");
        }

        public void rumble() {
            if (engineOn) {
                System.out.println(name + ": ТЫр-тыр-тыр-тыр!");
            } else {
                System.out.println(name + ": мотор заглушен");
            }
        }

        @Override
        public void move() {
            if (engineOn) {
                System.out.println(name + ": Мчимся вперед по волнам на моторе!");
            } else {
                System.out.println(name + ": Мотор заглушен, не получится плыть!");
            }
        }
    }
        class PassengerMotorBoat extends MotorBoat {
            private String[] passengers;
            private int count;

            public PassengerMotorBoat(String name, int capacity) {
                super(name);
                this.passengers = new String[capacity];
                this.count = 0;
            }

            public void addPassenger(String passengerName) {
                if (count < passengers.length) {
                    passengers[count] = passengerName;
                    count++;
                    System.out.println("Пассажир " + passengerName + "  сел на " + name);
                } else {
                    System.out.println("Мест нет! " + passengerName + " не поместился " + name);
                }
            }

            public void removePassenger(String passengerName) {
                for (int i = 0; i < count; i++) {
                    if (passengers[i].equals(passengerName)) {
                        for (int j = i; j < count - 1; j++) {
                            passengers[j] = passengers[j + 1];
                        }
                        passengers[count - 1] = null;
                        count--;
                        System.out.println("Пассажир " + passengerName + " сошел на берег.");
                        return;
                    }
                }
                System.out.println("Пассажир " + passengerName + " сходит с" + name);
            }
        }
class Main {
    public static void main(String[] args) {
        System.out.println("Тест весельной лодки: ");
        Boat simpleBoat = new Boat("Борт 'Голуби Удмуртии'");
        simpleBoat.move();

        System.out.println("Тест моторной лодки: ");
        MotorBoat motorBoat = new MotorBoat("Борт 'Сосновые выхухоли'");

        motorBoat.move();
        motorBoat.startEngine();
        motorBoat.rumble();
        motorBoat.rumble();
        motorBoat.rumble();
        motorBoat.move();
        motorBoat.stopEngine();

        System.out.println("Тест пассажирской моторной лодки: ");
        PassengerMotorBoat kater = new PassengerMotorBoat("Борт 'Зубастый филин'", 2);
       kater.move();
        kater.startEngine();
        kater.rumble();
        kater.rumble();
        kater.addPassenger("Люся");
        kater.addPassenger("Рита");
        kater.addPassenger("Боря");
        kater.move();
        kater.removePassenger("Рита");
        kater.addPassenger("Боря");

    }
}


