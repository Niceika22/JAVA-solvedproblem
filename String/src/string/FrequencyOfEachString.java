package string;

public class FrequencyOfEachString {

	public static void main(String[] args) {

        String a[] = {"Java", "Python", "Java", "C", "Python", "Java"};

        for(int i = 0; i < a.length; i++) {

            int count = 0;

            for(int j = 0; j < a.length; j++) {

                if(a[i].equals(a[j])) {
                    count++;
                }
            }

            boolean duplicate = false;

            for(int k = 0; k < i; k++) {
                if(a[i].equals(a[k])) {
                    duplicate = true;
                    break;
                }
            }

            if(!duplicate) {
                System.out.println(a[i] + " : " + count);
            }
        }

	}

}
