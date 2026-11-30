package d3;

import java.util.Locale;

public class StringDemo {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        String c = new String("java");
        String d = c.intern();

        System.out.println(a == b);
        //System.out.println(c);
        System.out.println(a == c);
        System.out.println(a.equals(c));
       // System.out.println(d);
        System.out.println(a == d);

        String e = "ja" + "va";
        //System.out.println(e);
        System.out.println(a == e);

        String half = "ja";
        String f = half + "va";
       // System.out.println(f);
        System.out.println(a == f);

        String s = "hi";
        s.toUpperCase();
        System.out.println(s);

        StringBuilder sb = new StringBuilder("hi");
        sb.append("!").append("!");
        System.out.println(sb);
        System.out.println(sb.reverse());


    }
}
