package Virus;

    // КЛЕТКА
    class Cell {
        private int x;
        private int y;
        private String color;

        public Cell(int x, int y, String color) {
            this.x = x;
            this.y = y;
            this.color = color;
        }

        public int getX() { return x; }
        public int getY() { return y; }
        public String getColor() { return color; }
    }


    interface DistanceStrategy {
        double calculate(Cell a, Cell b);
    }



    // Между центрами (Евклидово)
    class EuclideanCenter implements DistanceStrategy {
        @Override
        public double calculate(Cell a, Cell b) {
            int dx = b.getX() - a.getX();
            int dy = b.getY() - a.getY();
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    //  Между углами (Евклидово)

    class EuclideanCorner implements DistanceStrategy {
        @Override
        public double calculate(Cell a, Cell b) {

            int dx = (b.getX() + 1) - a.getX();
            int dy = (b.getY() + 1) - a.getY();
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    // Манхэттенское (по Нейману)
    class Manhattan implements DistanceStrategy {
        @Override
        public double calculate(Cell a, Cell b) {
            int dx = Math.abs(b.getX() - a.getX());
            int dy = Math.abs(b.getY() - a.getY());
            return dx + dy;
        }
    }

    // По Муру (Чебышёва)
    class Moore implements DistanceStrategy {
        @Override
        public double calculate(Cell a, Cell b) {
            int dx = Math.abs(b.getX() - a.getX());
            int dy = Math.abs(b.getY() - a.getY());

            return Math.max(dx, dy);
        }
    }


    public class Infection  {
        public static void main(String[] args) {
            Cell a = new Cell(0, 0, "Красный"); // Стартовая клетка
            Cell b = new Cell(3, 4, "Белый");   // Клетка назначения


            DistanceStrategy centerDist = new EuclideanCenter();
            DistanceStrategy cornerDist = new EuclideanCorner();
            DistanceStrategy manhattanDist = new Manhattan();
            DistanceStrategy mooreDist = new Moore();

            System.out.println("Клетка А: (" + a.getX() + ", " + a.getY() + ")");
            System.out.println("Клетка Б: (" + b.getX() + ", " + b.getY() + ")\n");


            System.out.printf("Евклидово (центры): %.2f\n", centerDist.calculate(a, b));
            System.out.printf("Евклидово (углы):   %.2f\n", cornerDist.calculate(a, b));
            System.out.printf("Манхэттенское:      %.2f\n", manhattanDist.calculate(a, b));
            System.out.printf("По Муру:            %.2f\n", mooreDist.calculate(a, b));
        }
    }

