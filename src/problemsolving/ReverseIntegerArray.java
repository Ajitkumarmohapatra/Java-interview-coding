package problemsolving;

public class ReverseIntegerArray {
	public static void main(String[] args) {
		int datas[]= {12,13,45,67,87,90,9};
		int revData[]=new int[datas.length];
		int j=0;
		for(int i=datas.length-1;i>=0;i--) {
			System.out.println(datas[i]);
			//Store the array in reverse order
			revData[j] = datas[i];
            j++;
				
		}
		
		
		System.out.println("Retrieve Reverse store data");
		for(int k=0;k<revData.length;k++) {
			System.out.println(revData[k]);
		}
		
		
		
		
	}

}
