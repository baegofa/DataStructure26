package ds_lecture_26;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Seed와 데이터 수(N)를 입력: ");
		long seed = sc.nextLong();
		int N = sc.nextInt();
		Random rand = new Random(seed);
		int[] keys = new int[N];
		BST<Integer, Integer> tree = new BST<>();
		
		for (int i = 0; i < N; i++) {
			int key = rand.nextInt() % 20 + 20;
			int value = rand.nextInt() % 1000;
			tree.put(key, value);		// 이진 검색 트리에 (key, value) 쌍을 추가
			keys[i] = key;
		}
		
		System.out.println("입력 키 = " + Arrays.toString(keys));
		System.out.println("문제 1.1: Tree의 노드 수 = " + tree.size());	// 5점
		System.out.println("문제 1.2: Tree의 깊이 = " + tree.depth());		// 5점
		System.out.print("문제 1.3: Level order로 순회 = ");				// 15점
		tree.level_order();
		sc.close();
	}
}
