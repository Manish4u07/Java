public class Typeconversion {
   public static void main(String[] args){
    short a=4;
    char b='s';
    byte c=8;
    int d= a+b+c;
    byte w= (byte) (a+b+c);
    System.out.println(w);
    System.out.println(d); 
    int s =186;
    float f =650.2f;
    float g = d+s+f;
    int m = (int) (d+f+s);
    System.out.println(m);
    System.out.println(g);
}
}