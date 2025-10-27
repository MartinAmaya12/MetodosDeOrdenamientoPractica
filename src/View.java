import java.util.Scanner;


public class View {
    //Variable global privada para el Scanner
    private final Scanner scanner;

    public View(){
        System.out.println("Metodos de Ordenamiento");
        scanner = new Scanner(System.in);
    }

    public void showMenu(){
        System.out.println("\n--Menu Metodos ");
        System.out.println("1->Slection");
        System.out.println("2->Insertion");
        System.out.println("3.->Bubble");
        System.out.println("4.->Salir");
        System.err.print("Selecciones la opcion: ");
    }

    public int inputOption(int max){
        int option = -1;
        while(true){
            if(scanner.hasNextInt()){
                option = scanner.nextInt();
                if(option >= 1 && option <= max)
                    break; //Salir del bucle
            }else{
                scanner.next();
            }
            System.out.print("Opcion invalida, Ingrese otra vez: ");
        }
        return option;
    }
    
}
