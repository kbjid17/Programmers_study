import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int[] ar = new int[3];
		Arrays.fill(ar, -1);
		
		while(true) {
			int max = Integer.MIN_VALUE;
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			for (int i = 0; i < ar.length; i++) {
				ar[i] = Integer.parseInt(st.nextToken());
			}
			
			if(ar[0] + ar[1] + ar[2] == 0)
				break;
			
			Arrays.sort(ar);
			
			if(ar[0] + ar[1] <= ar[2])
				System.out.println("Invalid");
			else {
				int same_cnt = 0;
				for (int i = 1; i < ar.length; i++) {
					if(ar[i] == ar[i-1])
						same_cnt++;
				}
				
				switch(same_cnt) {
				case 0:
					System.out.println("Scalene");
					break;
				case 1:
					System.out.println("Isosceles");
					break;
				case 2:
					System.out.println("Equilateral");
					break;
				}
			}
			
		}
		

	}

}