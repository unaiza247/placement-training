# Java Sorted Collections

## 1. TreeSet
- Stores unique elements.
- Automatically sorts elements in ascending order.
- Does not maintain insertion order.
- Uses a Red-Black Tree internally.
- Add, remove and search: O(log n).

## 2. TreeMap
- Stores key-value pairs.
- Keys must be unique.
- Automatically sorts keys.
- Duplicate values are allowed.
- Uses a Red-Black Tree internally.

## 3. NavigableSet and NavigableMap
- Provide navigation methods for sorted collections.
- TreeSet implements NavigableSet.
- TreeMap implements NavigableMap.

### Important Methods
- lower(): Greatest element strictly smaller than the given value.
- floor(): Greatest element smaller than or equal to the given value.
- ceiling(): Smallest element greater than or equal to the given value.
- higher(): Smallest element strictly greater than the given value.

## 4. Comparable vs Comparator

### Comparable
- Defines natural/default sorting order.
- Uses compareTo().
- Implemented inside the class.
- Belongs to java.lang.

### Comparator
- Defines custom sorting order.
- Uses compare().
- Defined separately from the class.
- Belongs to java.util.

## 5. Binary Search Tree
- Left child contains smaller values.
- Right child contains greater values.
- Each node has at most two children.
- Red-Black Tree is a self-balancing BST.

## 6. Interval and Range
- An interval represents a range between two values.
- Intervals can overlap or be non-overlapping.
- Common problems include merging overlapping intervals.

## 7. Custom Object Sorting
- Used to sort user-defined objects.
- Comparator defines custom sorting rules.
- compare() is used for comparison.

## 8. Kth Smallest Element
- Finds the kth smallest element in a collection.
- Sorting the array and accessing index k-1 is one simple approach.
