public class ConversorDeTipo {
    public static void main(String[] args){
        double varDouble = 10.5;
        int varInt = (int) (varDouble);
        System.out.println(String.format("A variavel %.2f convertido para int é %d.",varDouble, varInt));
    }
}
