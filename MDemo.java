import java.sql.SQLOutput;
import java.util.Comparator;
import java .util.Map;
import java .util.HashMap;
import java .util.TreeMap;
 class MDemo {

  public static void main(String args[]){
   MapI.print();
  }
}

/*
         Interface
            ↓
           Map
         ↙     ↘
SortedMap     HashMap (Class)   (sortedmap --> interface)
     ↓             ↓
  TreeMap     LinkedHashMap

Map in Java
A Map is an object that stores key–value pairs.
Each key is unique, but values can be duplicated.
A key maps to exactly one value.
use:
count frequency of elements
You want to store data as key-value pairs (like a dictionary).
You need fast lookups based on a key (instead of searching a list).
You want to avoid duplicate keys (unique identifiers).

Main Implementations:
HashMap --------→ Fast, no order maintained.   ------> No extra methods.
LinkedHashMap --→ Maintains insertion order.   ------>removeEldestEntry() (unique, used for LRU Cache).
TreeMap --------→ Slower, but keeps keys sorted.----->Many extra methods

###Hashmap:
Allows one null key & multiple null values
Stores data in hash table buckets.
No ordering of keys or values.
constant-time O(1) performance for get(), put(), and remove().
Best Use Case:
When you only care about fast lookups and updates, not the order of keys.
No need to maintain order

####LinkedHashMap:
Nulls: Allows one null key & multiple null values.
Storage: Backed by Hash table + Doubly Linked List.
Ordering: Maintains insertion order (or access order if configured).
Performance: Constant-time O(1) for get(), put(), and remove(), slightly slower than HashMap due to linked list overhead.
Best Use Case:
When you want fast lookups like HashMap but also need to maintain insertion order.
Useful for caches where you may want predictable iteration order.

########TreeMap:  Order in a TreeMap is always based on keys only, not on values.
Nulls: Does not allow null keys (throws NullPointerException), but allows multiple null values.
Storage: Backed by Red-Black Tree (self-balancing binary search tree).
Ordering: Maintains keys in sorted (natural order or custom Comparator).
Performance:
get(), put(), remove() → O(log n) (slower than HashMap/LinkedHashMap).
Best Use Case:
When you need sorted keys.
Useful for range queries, like “get all keys < X” or “between A and B”.
 */
class MapI{

  public static void print(){

   Map<Integer,String>mymap=new HashMap<>();

   //add value
   mymap.put(1,"A");
   mymap.put(2,"B");
   mymap.put(3,"C");
   mymap.put(4,"D");
   System.out.println(mymap); //{1=A, 2=B, 3=C, 4=D}

   //get value
   System.out.println(mymap.get(3));

   // key present
   System.out.println(mymap.getOrDefault(1, "Default")); // A

   // key not present → fallback
   System.out.println(mymap.getOrDefault(5, "Default")); // Default

   //get kay and value set
   System.out.println(mymap.keySet());  //[1, 2, 3, 4]
   System.out.println((mymap.values())); //[A, B, C, D]

   //put key if abset
   mymap.put(9,"C");
   mymap.put(5,"G");
   mymap.putIfAbsent(7,"B");              //{1=A, 2=B, 3=C, 4=D, 5=G, 7=B, 9=C}
   System.out.println(mymap);

   //replace value
   mymap.replace(9,"D");
   System.out.println(mymap);            //{1=A, 2=B, 3=C, 4=D, 5=G, 7=B, 9=D}

   //containvalue-->true/false                                      ++
   System.out.println(mymap.containsKey(4)); //true
   //containkey-->true/false                                        ++
   System.out.println(mymap.containsValue("X"));//false

   //remove kay-value pair using key                                ++
   mymap.remove(3); //{1=A, 2=B, 4=D}

   //remove all ele                                                 ++
   //mymap.clear();

   //size                                                           ++
   System.out.println("size: "+ mymap.size());

   //isEmpty true/false                                             ++
   System.out.println(mymap.isEmpty());

   //putall
   Map< Integer,String> map1 = new HashMap<>();
   map1.put(67,"a");
   map1.put(40,"b");


   mymap.putAll(map1);
   System.out.println(mymap);       //{1=A, 2=B, 67=a, 4=D, 5=G, 7=B, 40=b, 9=D}

   //Iteration through forEach
   mymap.forEach((Key,Value)->System.out.println("Key: " + Key + " Values: " + Value));

   //Iteration using Enhance for loop using keys

   for(Integer a:mymap.keySet()){
    System.out.println("Key:" + a + "Value:" + mymap.get(a));
   }

   //Iteration using values only
   for(String a:mymap.values()){
    System.out.println("Value:" + a);
   }
  }
}

//---------------------------Tree Map----------------------------

class TreeMapDemo {
 public static void main(String[] args) {
  // Create TreeMap (Sorted by natural order of keys)
  TreeMap<Integer, String> treeMap = new TreeMap<>();

  // Add values
  treeMap.put(10, "A");
  treeMap.put(5, "B");
  treeMap.put(20, "C");
  treeMap.put(15, "D");
  treeMap.put(30, "E");

  System.out.println("Original TreeMap: " + treeMap);
  // Keys auto-sorted → {5=B, 10=A, 15=D, 20=C, 30=E}

  // ------------------ SortedMap methods ------------------
  System.out.println("First Key: " + treeMap.firstKey());   // 5
  System.out.println("Last Key: " + treeMap.lastKey());     // 30
  System.out.println("HeadMap(<15): " + treeMap.headMap(15));   // {5=B, 10=A}
  System.out.println("TailMap(>=15): " + treeMap.tailMap(15));  // {15=D, 20=C, 30=E}
  System.out.println("SubMap(10 to 20): " + treeMap.subMap(10, 20)); // {10=A, 15=D}

  // ------------------ NavigableMap methods ------------------
  System.out.println("LowerKey(15): " + treeMap.lowerKey(15));   // 10
  System.out.println("FloorKey(15): " + treeMap.floorKey(15));   // 15
  System.out.println("CeilingKey(16): " + treeMap.ceilingKey(16)); // 20
  System.out.println("HigherKey(20): " + treeMap.higherKey(20));   // 30

  // Poll methods remove and return first/last
  System.out.println("PollFirstEntry: " + treeMap.pollFirstEntry()); // removes 5=B
  System.out.println("PollLastEntry: " + treeMap.pollLastEntry());   // removes 30=E
  System.out.println("After poll ops: " + treeMap);  // {10=A, 15=D, 20=C}

  // Descending order
  System.out.println("DescendingMap: " + treeMap.descendingMap()); // {20=C, 15=D, 10=A}

  // ------------------ Iteration ------------------
  System.out.println("\nIteration using forEach:");
  treeMap.forEach((k, v) -> System.out.println("Key: " + k + " Value: " + v));

  System.out.println("\nIteration using EntrySet:");
  for (Map.Entry<Integer, String> entry : treeMap.entrySet()) {
   System.out.println(entry.getKey() + " => " + entry.getValue());

   //----------------------------------------------------------------------
   //Descending Order
   TreeMap<Integer, String> map = new TreeMap<>(Comparator.reverseOrder());

   map.put(30, "A");
   map.put(10, "B");
   map.put(50, "C");
   map.put(20, "D");

   System.out.println(map); // {50=C, 30=A, 20=D, 10=B}

   //=-----------------------------------------------
   //based on string length
   TreeMap<String, Integer> map2 = new TreeMap<>((s1, s2) -> s1.length() - s2.length());

   map2.put("Apple", 1);
   map2.put("Banana", 2);
   map2.put("Mango", 3);
   map2.put("Kiwi", 4);

   System.out.println(map2); // {Kiwi=4, Mango=3, Apple=1, Banana=2}
  }
 }
}
