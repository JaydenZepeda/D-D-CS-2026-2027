import java.util.Arrays;

public class SortedArrayList<E extends Comparable<E>> extends MyArrayList<E> {

	public SortedArrayList(E[] array) {
		Arrays.sort(array);
		this.internalArray = array;

	}

	@Override
	public boolean contains(E obj) {
		return Arrays.binarySearch(this.internalArray, obj) >= 0;
	}

	// May not contain more than one of the same object
	@Override
	public boolean add(E obj) {
		int a = Arrays.binarySearch(internalArray, obj);
		if (a >= 0) {
			return false;
		}
		super.add(-a - 1, obj);
		return true;
	}

	@Override
	public boolean remove(E obj) {
		if (!contains(obj)) {
			return false;
		}
		int index = Arrays.binarySearch(internalArray, obj);
		super.remove(index);
		return true;
	}

	public E min() {
		return internalArray[0];
	}

	public E max() {
		return internalArray[objectCount - 1];
	}
}
