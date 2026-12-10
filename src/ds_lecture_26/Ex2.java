package ds_lecture_26;
 
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
 
public class Ex2 {
 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Seed와 데이터 수(N)를 입력: ");
		long seed = sc.nextLong();
		int N = sc.nextInt();
		Random rand = new Random(seed);
		int[] keys = new int[N];
		SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
 
		for (int i = 0; i < N; i++) {
			int key = rand.nextInt() % 20 + 20;
			if (key % 3 == 0)
				list.addFirst(key);		// 3의 배수는 리스트의 맨 앞에 삽입
			else
				list.addLast(key);		// 나머지는 리스트의 맨 뒤에 삽입
			keys[i] = key;
		}
 
		System.out.println("입력 키 = " + Arrays.toString(keys));
		System.out.println("문제 2.1: 리스트 = " + list + ", 크기 = " + list.size());		// 5점
		list.remove(0);						// 맨 앞 노드 삭제
		list.remove(list.size() - 1);		// 맨 뒤 노드 삭제
		System.out.println("문제 2.2: 앞·뒤 삭제 후 = " + list + ", 크기 = " + list.size()
				+ ", first = " + list.getFirst() + ", last = " + list.getLast());			// 10점
		list.add(list.size() / 2, 100);	// 가운데에 삽입
		list.add(list.size(), 200);		// 맨 뒤(인덱스 size)에 삽입
		System.out.println("문제 2.3: add 후 = " + list + ", 크기 = " + list.size()
				+ ", last = " + list.getLast());											// 10점
		sc.close();
	}
}
 