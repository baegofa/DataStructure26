package ds_lecture_26;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class BST<K extends Comparable<K>, V> {
	class TreeNode {
		K key;
		V value;
		TreeNode lchild, rchild;
		
		public TreeNode(K key, V value) {
			this.key = key;
			this.value = value;
		}
	}
	
	private TreeNode root;
	
	private TreeNode treeSearch(K searchKey) {
		if (root == null)
			return null;
		
		TreeNode ptr = root;
		
		while(ptr != null) {
			if (ptr.key.equals(searchKey))
				return ptr;
			
			if (searchKey.compareTo(ptr.key) < 0) {
				if (ptr.lchild == null)
					return ptr;
				ptr = ptr.lchild;
			}
			else {
				if (ptr.rchild == null)
					return ptr;
				ptr = ptr.rchild;
			}
		}
		return null;
	}
	
	public V get(K searchKey) {
		TreeNode x = treeSearch(searchKey);
		if (x != null && x.key.equals(searchKey))
			return x.value;
		else
			return null;
	}
	
	public void put(K key, V value) {
		TreeNode x = treeSearch(key);
		
		if (x == null) {
			root = new TreeNode(key,value);
			return;
		}
		
		if (x.key.equals(key)) {
			x.value = value;
			return;
		}
		
		if (key.compareTo(x.key) < 0) 
			x.lchild = new TreeNode(key, value);
		else
			x.rchild = new TreeNode(key,value);	
	}
	
	public int size() {
		return size(root);
	}
	private int size(TreeNode ptr) {
		if (ptr == null)
			return 0;
		else
			return size(ptr.lchild) + size(ptr.rchild) + 1;
	}
	
	public int depth() {
		return depth(root);
	}
	private int depth(TreeNode ptr) {
		if (ptr == null)
			return 0;
		else
			return Math.max(depth(ptr.lchild), depth(ptr.rchild)) + 1;
	}
	
	public void level_order() {
		if (root == null) {
			System.out.println("Level Order : Empty Tree!!");
			return;
		}
		
		ArrayDeque<TreeNode> queue = new ArrayDeque<>();
		ArrayList<K> result	= new ArrayList<>();
		
		queue.add(root);
		while (!queue.isEmpty()) {
			TreeNode ptr = queue.pollFirst();
			result.add(ptr.key);
			if (ptr.lchild != null)
				queue.add(ptr.lchild);
			if(ptr.rchild != null)
				queue.add(ptr.rchild);
		}
		System.out.println("Level Order: " + result);
	}

}
