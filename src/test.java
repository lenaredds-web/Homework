public class test {


        public static void main(String[] args) {

            Car car = new Car();
            car.move();     // Едем на машине
        }
    }

    interface Movable{

        void move();
    }
    // класс машины
    class Car implements Movable{

        public void move(){

            System.out.println("Едем на машине");
        }
    }

