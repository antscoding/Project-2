

public class LinkedDS<T> implements SequenceInterface<T> {

    private Node[] array; //1-D array of linked lists
    private int size; //the number of items in the sequence
    private T[] alphabet; //the possible item values (e.g., the decimal digits)
    private T firstItem; //the first item
    private T lastItem; //the last item

    @SuppressWarnings("unchecked")
    public LinkedDS(T[] alphabet){
		this.alphabet = alphabet;
		array = new Node[alphabet.length];
    }
    

    /** Add a new Object to the logical start of the sequence in O(1) time
	 * @param item the item to be added.
	 */
    public void push(T item){
        int itemLo = itemAt(item);

        if (itemLo < 0)
            throw new IllegalArgumentException();

        if (size > 0) {
            int firstLo = itemAt(firstItem);
                Node newNode = new Node(firstLo);
                newNode.next = array[itemLo];
                array[itemLo] = newNode;
        }

        firstItem = item;

        if (size == 0)
            lastItem = item;

        size++;
    }

    /** Delete the item at the logical start of the sequence in O(1) item
	 * @return the deleted item
	 * @throws EmptySequenceException if the sequence is empty
	 */
    public T pop() {
        if (size == 0) throw new EmptySequenceException();

        T removedItem = firstItem;
        int itemLo = itemAt(removedItem);

        // Update firstItem to the next in sequence
        if (array[itemLo] != null) {
            int nextIndex = array[itemLo].item;
            firstItem = alphabet[nextIndex];

            // REMOVE the node from the linked list!
            array[itemLo] = array[itemLo].next;
        } else {
            firstItem = null;
            lastItem = null;
        }

        size--;
        return removedItem;
    }



	/** Check if the sequence is empty in O(1) time
	 * @return true if the sequence is empty, and false otherwise
	 */
	public boolean isEmpty(){
		if (size == 0) return true;
		return false;
    }

	/** Return the number of items in the sequence in O(1) time
	 * @return the number of items currently in the sequence
	 */
	public int size(){
		return size;
    }

	/**
	 * @return the the logically first item in the sequence in O(1) time
	 */
	public T first(){
        if (isEmpty())
            return null;
        else {
            return firstItem;
        }
    }

	/**
	 * @return the the logically last item in the sequence in O(1) time
	 */
	public T last(){
		//
        return lastItem;
    }

    /** Return the number of times in the sequence that an item appears.
     * The running time is O(frequency of item in sequence).
	 * @param item an T item
	 * @return the number of occurences in the sequence of item
	 */
	public int getFrequencyOf(T item){
        if (size == 0) return 0;

        int frequency = 0;

        if (firstItem.equals(item))
            frequency++;

        for (int i = 0; i < array.length; i++) {
            Node current = array[i];
            while(current != null) {
                if (current == item) {
                    frequency++;
                }
                current = current.next;
            }
        }
        return frequency;
    }


	/** Return the number of times in the sequence that an ordered pair of 
	 * items appear in the sequence. The running time is O(frequency of first 
	 * item).
	 * @param first the first item in the ordered pait
	 * @param second the second item in the ordered pair
	 * @return the number of occurences in the sequence of (first, second)
	 */
    public int getFrequencyOf(T first, T second) {
        if (size == 0) return 0;

        int firstLo = itemAt(first);
        int secondLo = itemAt(second);
        int frequency = 0;

        Node current = array[firstLo];
        while (current != null) {
            if (current.item == secondLo) {
                frequency++;
            }
            current = current.next;
        }

        return frequency;
    }

	/**
	 * Returns an array of all unique successors of an item in the sequence.
	 * The running time should be better than or equal to 
	 * O(frequency of item in sequence * number of successors).
	 * @param item an item
	 * @return an array of all unique successors of item or null if 
     * item doesn't exist in the sequence.
	 */
    @SuppressWarnings("unchecked")
	public T[] successors(T item){
        int itemLo =  itemAt(item);

        if (itemLo < 0 || array[itemLo] == null) {
            return null;
        }
        T[] temp = (T[]) new Object[size];
        int count = 0;

        Node current = array[itemLo];
        while(current != null){
            T successor = alphabet[current.item];
            boolean exist = false;
            for (int i = 0; i < count; i++){
                if (successor.equals(temp[i])   ){
                    exist = true;
                    break;
                }
            }
            if (!exist) {
                temp[count++] = successor;
            }
            current = current.next;
        }

        T[] copySuccess = (T[]) new Object[count];
        for (int i = 0; i < count; i++){
            copySuccess[i] = temp[i];
        }
        return copySuccess;
    }

    private static class Node {
        private int item; //index in alphabet of item
        private Node next;
    
        private Node(int item){
            this.item = item;
            next = null;
        }
    }
    private int itemAt(T item){
        for(int i = 0; i < alphabet.length; i++){
            if(alphabet[i].equals(item)){
                return i;
            }
        }
        return -1;
    }
}