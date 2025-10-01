public class FivePerLine {
    public static void main(String[] args) {
        int i=1000;
        System.out.print(i+" ");
        while(i<=1999){
            i++;
            System.out.print(i+" ");
            if(i%5==4){
                System.out.println();
            }
        }
    }
}
