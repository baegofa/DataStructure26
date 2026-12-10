//package ds_lecture_26;
//
//import java.util.Iterator;
//import java.util.NoSuchElementException;
//
//public class SinglyLinkedList<E> implements List<E>, Iterable<E>{
//	protected class Node<E> {
//		E item;
//		Node<E> next;
//		Node(E element, Node<E> next){
//			this.item = element;
//			this.next = next;
//		}
//	}
//	
//	protected Node<E> first;
//	protected Node<E> last;
//	protected int size = 0;
//
//	@Override
//	public int size() {
//		return size;
//	}
//
//	@Override
//	public boolean isEmpty() {
//		return (size()==0);
//	}
//	
//	protected void checkIndex(int i, int n) throws IndexOutOfBoundsException{
//		if(i < 0 || i >= n) throw new IndexOutOfBoundsException("Illegal index : " + i);
//	}
//	
//	protected Node<E> node(int i) throws IndexOutOfBoundsException{
//		Node<E> ptr = first;
//		for(int k =0; k<i;k++) 
//			ptr = ptr.next;
//		return ptr;
//		
//	}
//
//	@Override
//	public E get(int i) throws IndexOutOfBoundsException {
//		checkIndex(i, size);
//		Node<E> x = node(i);
//		return x.item;
//	}
//
//	@Override
//	public E set(int i, E newValue) throws IndexOutOfBoundsException {
//		checkIndex(i, size);
//		Node<E> x = node(i);
//		E oldValue = x.item;
//		x.item = newValue;
//		return oldValue;
//		
//	}
//
//	@Override
//	public void add(int i, E e) throws IndexOutOfBoundsException {
//		checkIndex(i, size+1);
//		if(i==0)
//			addFirst(e);
//		else if(i==size-1)
//			addLast(e);
//		else {
//			Node<E> preNode = node(i-1);
//			Node<E> newNode = new Node<>(e, preNode.next);
//			preNode.next = newNode;
//			size++;
//		}
//	}
//
//	@Override
//	public boolean remove(int i) throws IndexOutOfBoundsException {
//		checkIndex(i, size);
//		if(i==0) {
//			first = first.next;
//			if(first == null)
//				last = null;
//		}
//		else {
//			Node<E> preNode = node(i-1);
//			Node<E> deleted = preNode.next;
//			preNode.next = deleted.next;
//			if(deleted == last)
//				last = preNode;
//		}
//		size--;
//		return true;
//	}
//
//	@Override
//	public void addFirst(E e) {
//		if(first == null) {
//			first = new Node<>(e, null);
//			last = first;
//			size++;
//		}
//		else {
//			Node<E> addNode = new Node<>(e,first);
//			first = addNode;
//			size++;
//		}
//	}
//
//	@Override
//	public void addLast(E e) {
//		Node<E> x = new Node<E>(e, null);
//		if (first == null)
//			first = x;
//		else
//			last.next = x;
//		last = x;
//		size += 1;
//		
//	}
//
//	@Override
//	public boolean remove(E e) {
//		if(first == null) return false;
//		
//		if(e.equals(first.item)) {
//			first = first.next;
//			if(first == null) last = null;
//			size--;
//			return true;
//		}
//		
//		for(Node<E> x = first; x.next != null; x = x.next)
//			if(e.equals(x.next.item)) {
//				Node<E> deleted = x.next;
//				x.next = deleted.next;
//				if(deleted == last) last = x;
//				size--;
//				return true;
//			}
//		return false;
//	}
//
//	@Override
//	public Iterator<E> iterator() {
//		return new SinglyLinkedListIterator();
//	}
//	
//	private class SinglyLinkedListIterator implements Iterator<E>{
//		private Node<E> lastReturned, nextNode;
//		private int nextIndex;
//		
//		public SinglyLinkedListIterator() {nextNode = first;}
//		
//		public boolean hasNext() {return nextIndex < size;}
//		
//		public E next() {
//			if(!hasNext()) throw new NoSuchElementException();
//			lastReturned = nextNode;
//			nextNode = nextNode.next;
//			nextIndex++;
//			return lastReturned.item;
//		}
//	}
//	public static void main(String[] arsgs) {
//		SinglyLinkedList<Integer> test = new SinglyLinkedList<Integer>();
//		test.addFirst(1);
//		test.add(0, 18);
//		Iterator<Integer> s = test.iterator();
//		System.out.println(s.next());
//		System.out.println(s.next());
//
//	}
//}

package ds_lecture_26;

import java.util.Iterator;

public class SinglyLinkedList<E> implements List<E>, Iterator<E>{
	
	class Node<E> {
		E item;
		Node<E> next;
		
		Node (E item, Node<E> next) {
			this.item = item;
			this.next = next;
		}
	}
	
	Node<E> first,last;
	int size;
	

	// hasNext(), next() are method of Iterator
	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public E next() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public boolean checkIndex(int i, int size) {
		if(i < 0 || i >= size) return false;
		return true;
	}
	
	protected Node<E> node(int i) {
		Node<E> ptr = first;
		
		for(int k = 0; k < i; k++) {
			ptr = ptr.next;
		}
		return ptr;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return size==0;
	}

	@Override
	public E get(int i) throws IndexOutOfBoundsException {
		if(checkIndex(i) == false) return null;
		
		Node<E> ptr = first;
		for(int k = 0; k < i; i++) 
			ptr = ptr.next;
		
		return ptr.item;
	}
	public E getFirst() {
		return get(0);
	}
	public E getLast() {
		return get(size-1);
	}

	@Override
	public E set(int i, E e) throws IndexOutOfBoundsException {
		if(checkIndex(i) == false) return null;
		
		Node<E> ptr = first;
		E oldValue;
		
		for(int k = 0; k < i; i++) 
			ptr = ptr.next;
		
		oldValue = ptr.item;
		ptr.item = e;
		
		return oldValue;
	}

	@Override
	public void add(int i, E e) throws IndexOutOfBoundsException {
		if(checkIndex(i) == false) return;
		
		if (i == 0) {
			addFirst(e);
			return;
		}
		else if (i == size-1) {
			addLast(e);
			return;
		}
		else {
			Node<E> preNode = node(i-1);
			Node<E> ptr = new Node<E>(e,preNode.next);
			preNode.next = ptr;
			size++;
			return;
		}
	}

	@Override
	public boolean remove(int i) throws IndexOutOfBoundsException {
		
		return false;
	}

	@Override
	public void addFirst(E e) {
		if (first == null) {
			first = new Node<E>(e,null);
			last = first;
		}
		else {
			Node<E> ptr = new Node<E>(e,first);
			first = ptr;
		}
		size++;
	}

	@Override
	public void addLast(E e) {
		if (last == null) {
			addFirst(e);
		}
		else {
			Node<E> ptr = new Node<E>(e, null);
			last.next = ptr;
			last = ptr;
		}
		size++;
	}

	@Override
	public boolean remove(E e) {
		// TODO Auto-generated method stub
		return false;
	}
}
