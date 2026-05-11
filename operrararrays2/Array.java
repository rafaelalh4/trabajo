import java.util.Arrays;// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Array{
public static void main (String[]args){
    Array array1 = new Array();
    int probando[] = new int[10];
    array1.rellenarArray(probando);
    System.out.println("Contenido del array: " + Arrays.toString(probando));
    }
    public void rellenarArray(int[] array){

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 20) + 1;
        }
    }
}
