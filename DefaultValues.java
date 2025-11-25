

public class DefaultValues{
        byte a;
        short b;
        int c;
        long e;
        double f;
        float g;
        char h;
        boolean i;

    public static void main(String[]args){
       DefaultValues a= new DefaultValues();
       System.out.println("byte: " + a.a);
       System.out.println("short: " + a.b);
       System.out.println("int: " + a.c);
       System.out.println("long: " + a.e);
       System.out.println("double: " + a.f);
       System.out.println("float: " + a.g);
       System.out.println("char: " + a.h);
       System.out.println("boolean: " + a.i);
       //Local variable donot get default values.
        
    }
}