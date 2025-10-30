package stringmethod;

import java.util.Arrays;

public class strmethod {

	public static void main(String[] args) {
		String n="Saranya";
		String s=" world ";
		String x="Saran";
		String y="saranya";
		String z="";
	
		
		System.out.println(n.toUpperCase()); //SARANYA
		
		System.out.println(n.toLowerCase()); //saranya
		
        System.out.println(n.charAt(5)); //y
        
        System.out.println(n.length()); //7
        
        System.out.println(n.concat(s)); //Saranya world
        
        System.out.println(n.equals(s)); //false
        
        System.out.println(n.equalsIgnoreCase(y)); //True
        
        System.out.println(s.trim()); //world
        
        System.out.println(n.substring(3)); //anya
        
        System.out.println(s.substring(1, 4)); //wor
        
        System.out.println(n.contains(x)); //true
        
        System.out.println(n.replace('a', 'e')); //serenye
        
        System.out.println(x.replaceAll("Saran", "Star")); //Star
        
        System.out.println(y.startsWith("sa")); //true
        
        System.out.println(y.startsWith("ra")); //false
        
        System.out.println(s.endsWith("d ")); //true
        
        System.out.println(s.endsWith("d")); //false
        
        System.out.println(x.indexOf("a")); //1
        
        System.out.println(y.lastIndexOf("a")); //6
        
        System.out.println(s.isEmpty()); //false
        
        System.out.println(z.isEmpty()); //true
        
        System.out.println(Arrays.toString(x.toCharArray())); //[S, a, r, a, n]
     
        System.out.println(n.compareTo(x)); //2
        
        System.out.println(Arrays.toString(x.split("r"))); //[Sa, ra]
        
	}

}
