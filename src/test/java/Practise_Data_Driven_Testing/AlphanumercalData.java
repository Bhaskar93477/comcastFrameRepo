package Practise_Data_Driven_Testing;

public class AlphanumercalData {
public static void main(String[] args) {
	int n=20;
	String AlphanumericString="abcdefhijkaljklakjdlk";
	StringBuilder sb=new StringBuilder(n);
	for(int i=0;i<n;i++) {
		int index=(int)(AlphanumericString.length()*Math.random());
		sb.append(AlphanumericString.charAt(index));
	}
	System.out.println(sb);
}
}
