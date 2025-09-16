package ame;

public class arraymaxelement {
	public static int arraymaxelements(int a[]) {
		int max=0;
		for(int i:a) {
			if(i>max)
				max=i;
		}
		return max;
	}

}
