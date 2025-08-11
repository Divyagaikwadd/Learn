
import java.util.*;


public class Demo{

    public static void main(String args[]){

      //  IterableI.printnames();
      //    CollectionI.print();
      //      ListI.print();
      //  ArrayListC.print();
      //  LinkedListc.print();
      //  StackDemo.print();
        TreeSetC.print();


    }
}

/* ----------------------------------------------------------------------------------------------------------------------
                       Iterable<E>
                             ↑
                       Collection<E>
               ┌─────────────┼─────────────┐
               ↓             ↓             ↓
             List<E>       Set<E>       Queue<E>

List
Speciality: Ordered collection with duplicates allowed and indexed access
Use case: When you need to maintain insertion order, allow duplicate elements, and support
random access by index. Examples include maintaining a playlist, storing search results, or any sequence where position matters.
Example: ArrayList, LinkedList.

Queue
Speciality: Order-based processing (FIFO or priority-based)
Use case: When you want to process elements in the order they arrive (First-In-First-Out), like tasks in a print queue,
 requests in a server, or events in an event handler.
Example: LinkedList or ArrayDeque as FIFO queue, PriorityQueue for priority ordering.

 Set
Speciality: Unique elements, no duplicates allowed
Use case: When you want to store distinct elements only, with no duplicates, and fast membership checks.
 Useful for things like storing unique user IDs, eliminating duplicates, or checking existence quickly.
Example: HashSet (unordered), LinkedHashSet (ordered), TreeSet (sorted

-------------------------------------------------------------------------------------------------------------------------
------****List<E>*****--
Use List when you need ordered, index-based storage.
Can contain duplicates.
Allows null values.
Useful when you want to access elements by position as well as iterate over them.
Can use ListIterator to traverse the list in both directions (forward and backward).
-----------------------
 ├── ArrayList<E>
 ├── LinkedList<E>
 ├── Vector<E>
 │     └── Stack<E>

###ArrayList<E> :
dynamic array (resizes automatically when full).,ArrayList
Not thread-safe — must be wrapped with Collections.synchronizedList() if needed in multi-threaded environments.
Index Access Performance: O(1) random access because it’s backed by a dynamic array.
((((( List, Queue, Deque, and Stack ))))))
When to Use:
Ideal when you need fast random access by index(O(1)). (when index is known of ele)
Suitable for scenarios where insertions/removals happen mostly at the end.
Avoid frequent middle insertions/removals due to shifting cost (O(n)).
Operation	Time Complexity
get(index)	O(1)
set(index, element)	O(1)
add(element) (end)	O(1) amortized
add(index, element)	O(n)
remove(size-1)	O(1)
remove(index)	O(n)
contains(value)	O(n)
Iteration (for-each)	O(n)

##LinkedList :Doubly Linked List (each node has reference to previous and next node)
LinkedList is implemented as a doubly linked list—not a singly linked list or circular linked list
((((( List, Queue, Deque, and Stack ))))))
Not thread-safe — must be wrapped with Collections.synchronizedList() if used in multi-threaded environment.
Index Access Performance: O(n) (Must traverse from head or tail to reach the index)
When to Use:
Ideal when frequent insertions/deletions at start or end are needed.
Suitable for queue/deque operations like adding/removing from both ends.
Avoid when fast random access is needed (get(index) is slow).
LinkedList adds double-ended queue behavior (front + back operations).
Insert/remove at start or end	     O(1)             	No shifting needed.
Insert/remove in middle by index	 O(n)	           Must traverse to that position.
Access by index	                     O(n)	           Must traverse from head/tail.
Search by value	                     O(n)	           Traversal needed.

##Vector
Vector and ArrayList are both resizable arrays with very similar behavior.
The main difference is that Vector is synchronized (thread-safe), while ArrayList is not.
Because of synchronization, Vector has some overhead and can be slower in single-threaded scenarios.
For most modern single-threaded code, ArrayList is preferred.
Use Vector only if you specifically need built-in thread safety and want to avoid external synchronization.
nsert at end (add)	Amortized             O(1)                    	Adds at the end; may trigger resizing occasionally
Insert/remove at start or middle	      O(n)	            Shifts elements to maintain contiguous array
Access by index (get/set)              	  O(1)                     	Direct index-based access
Search by value (contains, indexOf)	      O(n)             	Linear search through array
Remove by value	O(n)	Linear search plus shifting

#####Stack :
Use Stack if you need a simple thread-safe stack and want classic stack behavior out of the box.
Use LinkedList (or ArrayDeque) as a stack for modern, more flexible, and faster implementations,
especially if you don’t need built-in synchronization or will handle concurrency yourself.
Many Java experts now recommend ArrayDeque over both for stack usage in single-threaded scenarios because it’s faster and cleaner.

--------------------------------------------------------------------------------------------------------------------------------------
-------***Queue****----
Stores elements in a specific order (typically FIFO — First In, First Out; but depends on implementation).
Duplicates allowed (most Queue implementations do not prevent them).
Order is based on insertion or priority (PriorityQueue orders by natural order or comparator).
Provides special methods: offer(), poll(), peek() for safe element handling without exceptions.
Does not allow random index-based access — you retrieve elements from the head.
Null handling: Most queues do not allow null (e.g., LinkedList as a queue allows it, but PriorityQueue does not).
----------------------

├── Queue<E> (interface)
             ├── PriorityQueue<E>
             ├── ArrayDeque<E>    (implements Deque<E>)
             ├── LinkedList<E>                            --done in list same

PriorityQueue : PriorityQueue does not add a bunch of brand-new methods — it mostly inherits all Queue and
Collection methods, but it overrides their behavior to maintain a priority ordering
------------------------------------------------------------------------------------------------------------------------
------****Set<E> (interface)****-
Stores unique elements only (no duplicates).
No order guarantee (unless using LinkedHashSet or TreeSet).
Fast search, add, and remove (O(1) average for HashSet).
No duplicate allow.
Allows one null value (in most implementations).
-------------------------------
Set<E> (interface)
├── HashSet<E>                    -----
│     ├── LinkedHashSet<E>
├── SortedSet<E> (interface)
│     └── NavigableSet<E> (interface)
│           └── TreeSet<E>        ----

No — Set does not add any new methods beyond what it inherits from Collection. Its main purpose is behavioral, not functional:
There’s no concept of “middle” because a Set does not store elements in index-based order like a List does.
****HashSet (HashSet → fastest, unordered.) : similar like set. does not introduce any new public methods that aren’t already in Set or Collection.
****Linkedhashset (LinkedHashSet → keep insertion order.) : When you need both uniqueness and predictable iteration order (add any new public methods beyond what it inherits from HashSet / Set / Collection.)
*****TreeSet ( keep sorted order + navigation features.): it always stores elements in sorted order based on either. numbers in ascending order, strings in alphabetical order.
------------------------------------------------------------------------------------------------------------------------
*/
//Iterable interface is the root interface of the Java Collection Framework hierarchy

class IterableI{

    public static void printnames(){
        List <String> names = Arrays.asList("Divya","raj","Jash");

        System.out.println("Lambda Expression ");
        names.forEach(name-> System.out.println(name));

        System.out.println("using method reference");
        names.forEach(System.out::println);

        System.out.println("Using itertor method of iterator interface");
        Iterator <String> name = names.iterator();
        while (name.hasNext()){
            System.out.println(name.next());
        }

        System.out.println("Enhanced for-loop ");
        for(String str : names){
            System.out.println(str);
        }
    }

}

// Collection is interface in java.util package

class CollectionI {
    public static void print() {

        Collection<String> coll = new ArrayList<>();
        List <String> strs = Arrays.asList("a","b");

        // Add elements [A, B]
        coll.add("A");
        coll.add("B");
        System.out.println(coll);

        //Add all ( Adds all elements from another collection.) [A, B, C, B]
        coll.addAll(List.of("C", "B"));
        System.out.println(coll);
        coll.addAll(strs);
        System.out.println(coll);

        //can add one collection in another
        List <String> names=new ArrayList<>(Arrays.asList("A","B","C"));
        List <String> names1=new LinkedList<>(Arrays.asList("a","b","c"));
        names.addAll(names1);
        System.out.println(names);

        // Remove one B [A, C, B]
        coll.remove("B");
        System.out.println(coll);

        // Remove all B
        coll.removeAll(Collections.singleton("B"));
        System.out.println(coll);

        // Size -- Size: 2
        System.out.println("Size: " + coll.size());

        // contains //true or false  Contains A? true
        System.out.println("Contains A? " + coll.contains("A"));

        //contains all  contain AB?true
        System.out.println("contain AB?"+coll.containsAll(List.of("a","A")));

        //Retain only specific elements
        coll.retainAll(List.of("A","a"));
        System.out.println(coll);

        // Clear
        coll.clear();
        System.out.println(coll);

        //isEmpty true or false
        System.out.println("Is Empty? " + coll.isEmpty());
    }
}

// List interface

class ListI{

   public static void print(){
       List <String> names = new ArrayList<>(Arrays.asList("A","B"));

       //add(int index, E element)
       //Inserts an element at the specified position.
       names.add("C");
       names.add(1, "x");  // Inserts "x" at index 1 [A, x, B, C]
       System.out.println(names);

       //get(int index)
       //Returns the element at the specified index.
       System.out.println(names.get(1));

       //set(int index, E element)
       //Replaces the element at the specified position. [Y, x, B, C]
       names.set(0,"Y");
       System.out.println(names);

       //remove(int index)
       //Removes the element at the given index. [x, B, C]
       names.remove(0);
       System.out.println(names);

       //remove index range last index not include
       names.subList(1, 4).clear();  //here 4th index ele remain as it is

       //indexOf(Object o)
       //Returns the first index of the specified element, or -1 if not found.
       System.out.println(names.indexOf("D"));  //-1

       //lastIndexOf(Object o)
       //Returns the last index of the specified element, or -1 if not found.
       System.out.println(names.lastIndexOf("x")); //0

       //subList(int fromIndex, int toIndex)
       //Returns a view of the portion of this list from fromIndex (inclusive) to toIndex (exclusive).
       List <String> str=names.subList(1,2);   //[B]
       System.out.println(str);

       List<String> newItems = Arrays.asList("C", "D");

       names.addAll(2, newItems);  // Insert "C", "D" at index 2
       System.out.println(names);        // [x, B, C, D, C]

       //ListIterator to traverse the list in both directions (forward and backward)
       //forward
       List <Integer> arr = new ArrayList<>(Arrays.asList(0,1,2,3,4,5,6));
       ListIterator<Integer> stri = arr.listIterator(2); // Start from index 2 ("C") curser move  0 index in backward now in next it strt from 0

       System.out.println("Backward:");        // 1 0
       while (stri.hasPrevious()) {
           System.out.println(stri.previous());
       }
       System.out.println("Forward:");    // 0 1 2 3 4 5 6
       while (stri.hasNext()) {
           System.out.println(stri.next());
       }
   }
}

class ArrayListC {

    public static void print() {

        // present in arraylist only not work for list so showing error List<String> names = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>(100);  // capacity 100
        names.ensureCapacity(2); //hold at least minCapacity elements without resizing.
        names.add("0");
        names.add("1");
        names.add("2");
        names.add("3");
        names.add("4");

        names.trimToSize(); //Trims the capacity of the list to its current size (removes unused memory space).

        System.out.println(names); // prepares capacity for 50 elements
    };
}

/*As a List → it has all List methods (add(int, E), get(int), set(int, E), indexOf(), etc.).
As a Queue → it has all Queue methods (offer(), poll(), peek(), remove(), element()), and also Deque methods like offerFirst(), pollLast(), etc. */

class LinkedListc {
    public static void print(){

        LinkedList <String> nums=new LinkedList<>();

        //Inserts the specified element at the front (head) of the deque.
        nums.addFirst("1");
        nums.addFirst("2");
        nums.addFirst("3");
        System.out.println(nums);  //[3, 2, 1]

        //Inserts the specified element at the end (tail) of the deque. Same as add().
        nums.add("Last1");
        nums.addLast("last2");
        System.out.println(nums); //[3, 2, 1, Last1, last2]

        //Removes and returns the first element of the deque. Throws NoSuchElementException if empty.
        nums.removeFirst(); //
        System.out.println(nums); //[2, 1, Last1, last2]
        nums.remove();
        System.out.println(nums); //[ 1, Last1, last2]

        // Removes and returns the last element of the deque. Throws NoSuchElementException if empty.
        nums.removeLast();
        System.out.println(nums); //[1, Last1]

        //Retrieves, but does not remove, the first element/ last ele of the deque, or returns null if empty.

        System.out.println("1st ele :"+nums.peekFirst()); //1st ele :1
        System.out.println("Last ele :"+nums.peekLast()); //Last ele :Last1

        //Retrieves and removes the first element of the deque, or returns null if empty.
        System.out.println(nums.pollFirst()); //1
        System.out.println(nums.pollFirst()); //Last1
        System.out.println(nums);  //[]

        //Inserts the specified element at the front of the deque. Returns true if successful.
        System.out.println(nums.offerFirst("0")); //true
        System.out.println(nums.offerFirst("10")); //true

        //like stack operations
        nums.push("top");
        System.out.println(nums); //[top, 10, 0]
        nums.pop();               //[10, 0]
        System.out.println(nums);


    }
}

class VectorDemo {
    public static void print() {
        Vector<String> nums = new Vector<>();

        // Adds elements to the end (like add())
        nums.add("1");
        nums.add("2");
        nums.add("3");
        System.out.println(nums); // [1, 2, 3]

        // Adds element at the end using addElement() - legacy method
        nums.addElement("Last1");
        nums.addElement("Last2");
        System.out.println(nums); // [1, 2, 3, Last1, Last2]

        // Inserts element at specified index
        nums.insertElementAt("InsertedAt2", 2);
        System.out.println(nums); // [1, 2, InsertedAt2, 3, Last1, Last2]

        // Removes element by object
        nums.removeElement("2");
        System.out.println(nums); // [1, InsertedAt2, 3, Last1, Last2]

        // Removes element at index
        nums.removeElementAt(3);
        System.out.println(nums); // [1, InsertedAt2, 3, Last2]

        // Gets element at index
        System.out.println("Element at index 2: " + nums.elementAt(2)); // 3

        // Gets first and last element
        System.out.println("First element: " + nums.firstElement()); // 1
        System.out.println("Last element: " + nums.lastElement());   // Last2

        // Sets element at index
        nums.setElementAt("UpdatedAt2", 1);
        System.out.println(nums); // [1, UpdatedAt2, 3, Last2]

        // Capacity related
        System.out.println("Capacity before ensureCapacity: " + nums.capacity());
        nums.ensureCapacity(20);
        System.out.println("Capacity after ensureCapacity(20): " + nums.capacity());

        // Trims capacity to current size
        nums.trimToSize();
       // System.out.println("Capacity after trimToSize: " + nums.capacity());

        // Convert to array
        Object[] arr = nums.toArray();
        System.out.print("Vector as array: ");
        for (Object o : arr) {
            System.out.print(o + " ");
        }
        System.out.println();
    }
}
class StackDemo {
    public static void print() {
        Stack<String> stack = new Stack<>();

        // Push elements onto the stack
        stack.push("1");
        stack.push("2");
        stack.push("3");
        System.out.println(stack); // [1, 2, 3]

        // Peek at the top element (without removing)
        System.out.println("Top element (peek): " + stack.peek()); // 3
        System.out.println(stack); // [1, 2, 3]

        // Pop element from the top (removes and returns)
        String popped = stack.pop();
        System.out.println("Popped element: " + popped); // 3
        System.out.println(stack); // [1, 2]

        // Check if stack is empty
        System.out.println("Is stack empty? " + stack.empty()); // false

        // Push more elements
        stack.push("Last1");
        stack.push("Last2");
        System.out.println(stack); // [1, 2, Last1, Last2]

        // Search element from top (1-based position)
        System.out.println("Position of '2' from top: " + stack.search("2")); // 3
        System.out.println("Position of 'Last2' from top: " + stack.search("Last2")); // 1
        System.out.println("Position of 'X' from top: " + stack.search("X")); // -1 (not found)

        // Pop all elements to empty the stack
        while (!stack.empty()) {
            System.out.println("Popped: " + stack.pop());
        }

        System.out.println("Is stack empty after popping all? " + stack.empty()); // true
    }
}

class TreeSetC {
    public static void print() {

        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("TreeSet: " + numbers); // Sorted order: [10, 20, 30, 40, 50]

        // ---- Methods from SortedSet ----
        // Returns first (lowest) element
        System.out.println("First: " + numbers.first()); // 10

        // Returns last (highest) element
        System.out.println("Last: " + numbers.last());   // 50

        // Returns a view of elements less than given
        System.out.println("HeadSet(<30): " + numbers.headSet(30)); // [10, 20]

        // Returns a view of elements greater than or equal to given
        System.out.println("TailSet(>=30): " + numbers.tailSet(30)); // [30, 40, 50]

        // Returns a view of elements between given range
        System.out.println("SubSet(20, 50): " + numbers.subSet(20, 50)); // [20, 30, 40]

        // Comparator (null → natural order)
        System.out.println("Comparator: " + numbers.comparator()); // null

        // ---- Methods from NavigableSet ----
        // Smallest element >= given
        System.out.println("Ceiling(25): " + numbers.ceiling(25)); // 30

        // Greatest element <= given
        System.out.println("Floor(25): " + numbers.floor(25));     // 20

        // Smallest element > given
        System.out.println("Higher(30): " + numbers.higher(30));   // 40

        // Greatest element < given
        System.out.println("Lower(30): " + numbers.lower(30));     // 20

        // Removes and returns first element
        System.out.println("PollFirst(): " + numbers.pollFirst()); // 10

        // Removes and returns last element
        System.out.println("PollLast(): " + numbers.pollLast());   // 50
        System.out.println("After poll: " + numbers); // [20, 30, 40]

        // Reverse order view
        NavigableSet<Integer> reverseSet = numbers.descendingSet();
        System.out.println("Descending Set: " + reverseSet); // [40, 30, 20]


        System.out.println();

        // Inclusive/Exclusive range views
        System.out.println("HeadSet(30, true): " + numbers.headSet(30, true)); // [20, 30]
        System.out.println("TailSet(30, false): " + numbers.tailSet(30, false)); // [40]
        System.out.println("SubSet(20, true, 40, false): " + numbers.subSet(20, true, 40, false)); // [20, 30]
    }
}


class QueueI {

    public static void print() {
        Queue<String> queue = new LinkedList<>(Arrays.asList("A", "B"));

        // offer(E e)
        // Inserts element if possible without throwing exception.
        // Returns true if added, false if capacity restrictions prevent adding.
        queue.offer("C"); // [A, B, C]
        System.out.println(queue);

        // remove()
        // Retrieves and removes head of the queue.
        // Throws NoSuchElementException if queue is empty.
        String removed = queue.remove(); // Removes "A"
        System.out.println("Removed (remove): " + removed); // A
        System.out.println(queue); // [B, C]

        // poll()
        // Retrieves and removes head of the queue.
        // Returns null if queue is empty.
        String polled = queue.poll(); // Removes "B"
        System.out.println("Removed (poll): " + polled); // B
        System.out.println(queue); // [C]

        // element()
        // Retrieves head of queue without removing.
        // Throws NoSuchElementException if queue is empty.
        String head = queue.element(); // "C"
        System.out.println("Head (element): " + head); // C
        System.out.println(queue); // [C] (unchanged)

        // peek()
        // Retrieves head of queue without removing.
        // Returns null if queue is empty.
        String peeked = queue.peek(); // "C"
        System.out.println("Head (peek): " + peeked); // C
        System.out.println(queue); // [C] (unchanged)

        // Demonstrating poll() returning null instead of exception
        queue.poll(); // Removes "C" → Queue is now empty
        System.out.println("Empty queue after poll: " + queue);
        System.out.println("poll() on empty: " + queue.poll()); // null
        // remove() here would throw an exception
    }
}
 class PriorityQueuePriorityExample {

     static void print(String[] args) {

        // 1️⃣ PriorityQueue with natural ordering (smallest first)
        PriorityQueue<Integer> pqNatural = new PriorityQueue<>();
        pqNatural.offer(30);
        pqNatural.offer(10);
        pqNatural.offer(20);

        System.out.println("Natural Order PriorityQueue:");
        while (!pqNatural.isEmpty()) {
            System.out.println(pqNatural.poll()); // 10, 20, 30
        }

        // 2️⃣ PriorityQueue with custom ordering (largest first)
        PriorityQueue<Integer> pqCustom = new PriorityQueue<>(Comparator.reverseOrder());
        pqCustom.offer(30);
        pqCustom.offer(10);
        pqCustom.offer(20);

        System.out.println("\nCustom Order PriorityQueue (largest first):");
        while (!pqCustom.isEmpty()) {
            System.out.println(pqCustom.poll()); // 30, 20, 10
        }

        // 3️⃣ Using comparator() method to check priority rule
        PriorityQueue<String> pqStrings = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.length(), a.length()) // longer strings first
        );
        pqStrings.offer("Apple");
        pqStrings.offer("Banana");
        pqStrings.offer("Kiwi");

        System.out.println("\nString PriorityQueue (longest first):");
        System.out.println("Comparator used: " + pqStrings.comparator());

        while (!pqStrings.isEmpty()) {
            System.out.println(pqStrings.poll()); // Banana, Apple, Kiwi
        }
    }
}