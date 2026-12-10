
# Binary Search Tree (BST)

## 1. Definition
A Binary Search Tree is a binary tree in which:
- Left child contains smaller values.
- Right child contains greater values.
- Each node can have at most two children.

## 2. Example

        40
       /  \
      20   60
     / \   / \
    10 30 50 70

## 3. Important Operations
- Insertion: Adds a new node.
- Searching: Finds a particular value.
- Deletion: Removes a node.

## 4. Time Complexity

| Operation | Average | Worst |
|-----------|---------|-------|
|    Search | O(log n)| O(n)  |
|    Insert | O(log n)| O(n)  |
|    Delete | O(log n)| O(n)  |

## 5. Balanced BST
A balanced BST maintains its height to keep operations efficient.

Examples:
- AVL Tree
- Red-Black Tree

TreeSet and TreeMap use Red-Black Trees internally.
