public class Recursion {

	// Prints the value of every node in the singly linked list with the given head,
	// but in reverse
	public static void printListInReverse(ListNode head) {
		if (head == null) {
			return;
		}
		printListInReverse(head.getNext());
		System.out.println(head.getValue());
	}

	// For the given 2D array of Strings, replaces the String at index[r][c]
	// with "infected" unless the String is "vaccinated";
	// also, any Strings they are orthogonally adjacent to
	// that are not "vaccinated" will also be infected, and any adjacent to
	// them as well etc.
	// Infecting someone who is already infected has no effect
	// Trying to infect outside the confines of the grid also has no effect
	// Precondition: grid has no null entries
	public static void infect(String[][] grid, int r, int c) {
		if (r < 0 || r >= grid.length || c < 0 || c >= grid[r].length) {
			return;
		}
		if (grid[r][c].equals("vaccinated") ||
				grid[r][c].equals("infected")) {
			return;
		}
		grid[r][c] = "infected";
		infect(grid, r, c + 1);
		infect(grid, r, c - 1);
		infect(grid, r - 1, c);
		infect(grid, r + 1, c);

		return;
	}

	// How many subsets are there of the numbers 1...n
	// that don't contain any consecutive integers?
	// e.g. for n = 4, the subsets are {}, {1}, {2}, {3}, {4},
	// {1, 3}, {1, 4}, {2, 4}
	// The other subsets of 1,2,3,4 that DO contain consecutive integers are
	// {1,2}, {2,3}, {3,4}, {1,2,3}, {1,2,4}, {1,3,4}, {1,2,3,4}
	// Precondition: n > 0
	public static long countNonConsecutiveSubsets(int n) {
		if (n == 1) {
			return 2;
		}
		if (n == 0) {
			return 1;
		}
		return countNonConsecutiveSubsets(n - 2) + countNonConsecutiveSubsets(n - 1);

	}

	// A kid at the bottom of the stairs can jump up 1, 2, or 3 stairs at a time.
	// How many different ways can they jump up n stairs?
	// Jumping 1-1-2 is considered different than jumping 1-2-1
	// Precondition: n > 0
	public static long countWaysToJumpUpStairs(int n) {
		if (n <= 0) {
			return 0;
		}
		if (n == 1) {
			return 1;
		}
		if (n == 2) {
			return 2;
		}
		if (n == 3) {
			return 4;
		}
		return countWaysToJumpUpStairs(n - 2) + countWaysToJumpUpStairs(n - 1) + countWaysToJumpUpStairs(n - 3);
	}

	// Everything above this line does NOT require a recursive helper method
	// ----------------------------------
	// Everything below this line requires a recursive helper method
	// Any recursive helper method you write MUST have a comment describing:
	// 1) what the helper method does/returns
	// 2) your description must include role of each parameter in the helper method

	// return the index of a taregt in a sorted array
	// return -1 if the target is not in the arry
	public static int binarySearch(int target, int[] array) {
		return binarySearch(target, array, 0, array.length - 1);
	}

	// returns index of a target in a sortted array as long as it is in between
	// start and end index
	// return -1 if not in between
	public static int binarySearch(int target, int[] array, int startIndex, int endIndex) {
		if (endIndex < startIndex) {
			return -1;
		}
		int middleIndex = (startIndex + endIndex) / 2;
		int middle = array[middleIndex];
		if (target == middle) {
			return middleIndex;
		} else if (target > middle) {
			return binarySearch(target, array, middleIndex + 1, endIndex);
		} else {
			return binarySearch(target, array, startIndex, middleIndex - 1);
		}
	}

	// Prints all the subsets of str on separate lines
	// You may assume that str has no repeated characters
	// For example, subsets("abc") would print out "", "a", "b", "c", "ab", "ac",
	// "bc", "abc"
	// Order is your choice
	public static void printSubsets(String str) {
		printSubsets(str, "");
	}

	// gets subsets of word and adds prefix
	private static void printSubsets(String word, String prefix) {
		if (word.length() == 0) {
			System.out.println(prefix);
			return;
		}
		String firstLetter = word.substring(0, 1);
		String remainingString = word.substring(1);
		printSubsets(remainingString, prefix + firstLetter);
		printSubsets(remainingString, prefix);
	}

	// List contains a single String to start.
	// Prints all the permutations of str on separate lines
	// You may assume that str has no repeated characters
	// For example, permute("abc") could print out "abc", "acb", "bac", "bca",
	// "cab", "cba"
	// Order is your choice
	public static void printPermutations(String str) {
		printPermutations(str, "");
	}

	// prints permuations of word and adds prefix
	private static void printPermutations(String word, String prefix) {
		if (word.length() == 0) {
			System.out.println(prefix);
			return;
		}
		for (int i = 0; i < word.length(); i++) {
			String letter = word.substring(i, i + 1);
			String remainingString = word.substring(0, i) + word.substring(i + 1);
			printPermutations(remainingString, prefix + letter);
		}
		return;
	}

	// Performs a mergeSort on the given array of ints
	// Precondition: you may assume there are NO duplicates!!!
	public static void mergeSort(int[] ints) {
		mergeSort(ints, 0, ints.length - 1);
	}

	// mergesorts ints from start to end - recursively
	private static void mergeSort(int[] ints, int startIndex, int endIndex) {
		if (startIndex >= endIndex) {
			return;
		}
		int mid = (startIndex + endIndex) / 2;
		mergeSort(ints, startIndex, mid);
		mergeSort(ints, mid + 1, endIndex);
		merge(ints, startIndex, mid, endIndex);
	}

	// merges ints together from start to mid and mid to end
	private static void merge(int[] ints, int startIndex, int mid, int endIndex) {
		int[] temp = new int[endIndex - startIndex + 1];
		int i = startIndex;
		int j = mid + 1;
		for (int k = 0; k < temp.length; k++) {
			if (i > mid) {
				temp[k] = ints[j];
				j++;
			} else if (j > endIndex) {
				temp[k] = ints[i];
				i++;
			} else if (ints[i] <= ints[j]) {
				temp[k] = ints[i];
				i++;
			} else {
				temp[k] = ints[j];
				j++;
			}
		}
		for (int l = 0; l < temp.length; l++) {
			ints[startIndex + l] = temp[l];
		}
	}

	// Performs a quickSort on the given array of ints
	// Use the middle element (index n/2) as the pivot
	// Precondition: you may assume there are NO duplicates!!!
	public static void quickSort(int[] ints) {
		if (ints == null || ints.length <= 1) {
			return;
		}
		quickSort(ints, 0, ints.length - 1);
	}

	// sorts ints from start to end - recursively
	private static void quickSort(int[] ints, int start, int end) {
		if (start >= end) {
			return;
		}
		int index = pivot(ints, start, end);
		quickSort(ints, start, index - 1);
		quickSort(ints, index + 1, end);
	}

	// gets the pivot from ints in the range from start to end
	private static int pivot(int[] ints, int start, int end) {
		int mid = start + (end - start) / 2;
		int pivot = ints[mid];
		int temp = ints[mid];
		ints[mid] = ints[end];
		ints[end] = temp;
		int i = start;
		for (int j = start; j < end; j++) {
			if (ints[j] < pivot) {
				int smallerNum = ints[i];
				ints[i] = ints[j];
				ints[j] = smallerNum;
				i++;
			}
		}
		int t = ints[i];
		ints[i] = ints[end];
		ints[end] = t;
		return i;
	}

	// Prints a sequence of moves (one on each line)
	// to complete a Towers of Hanoi problem:
	// disks start on tower 0 and must end on tower 2.
	// The towers are number 0, 1, 2, and each move should be of
	// the form "1 -> 2", meaning "take the top disk of tower 1 and
	// put it on tower 2" etc.
	public static void solveHanoi(int startingDisks) {
		solveHanoi(startingDisks, 0, 2);
	}

	// moves starting disks to end posistion from start posistion
	private static void solveHanoi(int startingDisks, int startPosition, int endPosition) {
		if (startingDisks == 0) {
			return;
		}
		int other = 3 - startPosition - endPosition;
		solveHanoi(startingDisks - 1, startPosition, other);
		System.out.println(startPosition + " -> " + endPosition);
		solveHanoi(startingDisks - 1, other, endPosition);
	}

	// You are partaking in a scavenger hunt!
	// You've gotten a secret map to find many of the more difficult
	// items, but they are only available at VERY specific times at
	// specific places. You have an array, times[], that lists at which
	// MINUTE an item is available. Times is sorted in ascending order.
	// Items in the ScavHunt are worth varying numbers of points.
	// You also have an array, points[], same length as times[],
	// that lists how many points each of the corresponding items is worth.
	// Problem is: to get from one location to the other takes 5 minutes,
	// so if there is an item, for example, available at time 23 and another
	// at time 27, it's just not possible for you to make it to both: you'll
	// have to choose!
	// (but you COULD make it from a place at time 23 to another at time 28)
	// Write a method that returns the maximum POINTS you can get.
	// For example, if times = [3, 7, 9]
	// and points = [10, 15, 10]
	// Then the best possible result is getting the item at time 3 and the one at
	// time 9
	// for a total of 20 points, so it would return 20.
	// Time is always in order - no negatives - no dupe times
	public static int scavHunt(int[] times, int[] points) {
		return scavHunt(times, points, 0);
	}

	// finds best path to take from startIndex
	public static int scavHunt(int[] times, int[] points, int startIndex) {
		if (startIndex >= times.length) {
			return 0;
		}
		int skipPath = scavHunt(times, points, startIndex + 1);
		int next = times.length;
		for (int i = startIndex + 1; i < points.length; i++) {
			if (times[i] >= times[startIndex] + 5 && next == times.length) {
				next = i;
			}
		}
		int takePath = points[startIndex] + scavHunt(times, points, next);
		if (takePath > skipPath) {
			return takePath;
		}
		return skipPath;
	}

}
