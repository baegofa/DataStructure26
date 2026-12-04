package ds_lecture_26;

import java.util.Arrays;
import java.util.Random;

public class SelectionSort extends AbstractSort{

	public static void sort(Comparable[] a) {
		for (int i = 0; i < a.length-1; i++) {
			int minPos = i;
			for (int j = i + 1; j < a.length; j++)
				if(less(a[j], a[minPos]))
					minPos = j;
			swap(a, i, minPos);
		}
	}
	
	public boolean isSorted(int[] A) {
		for (int i = 0; i < A.length - 1; i++)
			if (A[i] > A[i+1])
				return false;
		return true;
	}
}
