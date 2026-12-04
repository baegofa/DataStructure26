package ds_lecture_26;

@SuppressWarnings("rawtypes")
public class InsertionSort extends AbstractSort {
	
	public static void sort(Comparable[] a) {
		int i,j;
		
		for (i = 1; i < a.length; i++) {
			Comparable next = a[i];
			for(j = i - 1; j >= 0 && less(next, a[j]); j--) 
				a[j+1] = a[j];
			a[j+1] = next;
		}
	}

}
