package array;

public class HighestAndLowestMark {

	public static void main(String[] args) {
		int marks[] = {85, 32, 90, 45, 67, 28, 75};
		int highest=Integer.MIN_VALUE;
		int lowest=Integer.MAX_VALUE;
		for(int i=0;i<marks.length;i++) {
			if(highest<marks[i]) {
				highest=marks[i];
			}else if(lowest>marks[i]) {
				lowest=marks[i];
			}
		}
		System.out.println("Highest mark : "+highest);
		System.out.println("Lowest mark : "+lowest);

	}

}
