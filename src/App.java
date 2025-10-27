public class App {
    public static void main(String[] args) throws Exception {
        View view = new View();
        
        while(true){
            view.showMenu();
            int option = view.inputOption(4);

            switch (option) {
                case 1:
                    System.out.println("Metodo Seleccion");
                    break;
                case 2:
                    System.out.println("Metodo insersion");
                    break;
                case 3:
                    System.out.println("Metodo Burbuja");
                    break;
                case 4:
                    System.out.println("Adios");
                    System.exit(0);
                    break;
                default:
                    break;
            }
        }

    }
}
