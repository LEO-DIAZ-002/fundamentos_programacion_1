public class Main {
    public static void main(String[] args) {
        int encontrado=0;
        System.out.println("Al revés");
        int[] num= {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
        System.out.println("-----------------------------------------");
        System.out.println("Numeros registrados");
        mostrar(num);

        invertir(num);

        System.out.println("-----------------------------------------");
        System.out.println("Numeros registrados invertidos");
        mostrar(num);

        int num1 = buscar(num,20);
        if (num1 != -1) {
            System.out.println("El 20 quedó en la posición " + num1);
        } else {
            System.out.println("El 20 no está en el arreglo (" + num1 + ")");
        }

        int num2 = buscar(num,99);
        if (num2 != -1) {
            System.out.println("El 99 quedó en la posición " + num2);
        } else {
            System.out.println("El 99 no está en el arreglo (" + num2 + ")");
        }

    }
    static void mostrar(int [] num){

        for(int i=0; i<num.length;i++){
            System.out.println((i+1)+". "+num[i]);
        }
    }
    static void invertir(int [] num){
        int j = num.length - 1;
        for (int i = 0; i < num.length / 2; i++) {
            int temp = num[i];
            num[i] = num[j];
            num[j] = temp;
            j--;
        }
    }
    static int buscar(int [] num, int objetivo){
        for(int i=0; i<num.length; i++){
            if(num[i] == objetivo){
                return i + 1;
            }
        }
        return -1;
    }


}