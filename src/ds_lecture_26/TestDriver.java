package ds_lecture_26;
import java.util.Arrays;
import java.util.Random;

public class TestDriver {

	public static void main(String[] args) {
		int N =10000;
		Integer[] A = new Integer[N];
		Integer[] B = new Integer[N];
		Integer[] C = new Integer[N];
		Random rand = new Random();
		
		for (int i = 0; i <10; i++)
			A[i] = rand.nextInt(0, 100);
		
		System.arraycopy(A, 0, B, 0, N);
		System.arraycopy(A, 0, C, 0, N);
		
		long start = System.currentTimeMillis();
		SelectionSort.sort(A);
		long finish = System.currentTimeMillis();
				
		System.out.println("Selection" + SelectionSort.isSorted(A));
		System.out.println("실행시간은 "+ (finish - start) / 1000.0);
		
		start = System.currentTimeMillis();
		InsertionSort.sort(B);
		finish = System.currentTimeMillis();
				
		System.out.println("InsertionSort 실행여부:" + InsertionSort.isSorted(A));
		System.out.println("실행시간은 "+ (finish - start) / 1000.0);
		
		start = System.currentTimeMillis();
		QuickSort.sort(C);
		finish = System.currentTimeMillis();
				
		System.out.println("QuickSort 실행여부:" + QuickSort.isSorted(A));
		System.out.println("실행시간은 "+ (finish - start) / 1000.0);
	}

}