**Data Structures CA
MaxHeap Project**

_**Introduction:**_

For this project, I selected the MaxHeap data structure to research and implement.

My aim for this project is to understand the structure, its principles. How it stores info and its core ADT operations.

I developed a MaxHeap using an integer array with a fixed capacity of 10 values.
I also created a task priority system to demonstrate the data structure in a simple use case.

I created JUnit tests to verify that the implementation behaves as expected for representative inputs and relevant edge cases.

_**What is a MaxHeap?**_

A MaxHeap is a Data Structure with:
* It's a complete binary tree.
* Each parent node must be greater than or equal to its child nodes.
* The largest value is always stored at the root of the tree.

These properties must be maintained throughout the tree.

A complete binary tree is a tree where all levels are filled except possibly the last level, which is filled from left to right.

_**How does a MaxHeap store information?**_

A MaxHeap can be represented using an array. This means that individual tree nodes and pointers are not required.

I used an integer array with a fixed capacity of 10 values in my implementation.

The root is stored at index 0. The parent and child positions are calculated using:
* Parent: (index - 1) / 2

* Left child: 2 * index + 1
* Right child: 2 * index + 2

These formulas are used in my implementation to find the parent and child nodes.

_**Core ADT Operations**_

The main operations of a MaxHeap are insertion, removal and peek.

In my implementation, I created the following methods:

_**Method               Description**_

insert(int value)       Adds a new value to the heap.

removeMax()             Removes and returns the largest value.

peek()                  Returns the largest value without removing it.

size()                  Returns the number of values stored in the heap.

isEmpty()               Checks if the heap is empty.


_**Helper Methods**_

I also created private helper methods to maintain the MaxHeap property.

_**Method               Description**_

heapifyUp()             Moves a value up the tree after insertion.

heapifyDown()           Moves a value down the tree after removal.

swap()                  Swaps two values in the array.

getParent()             Calculates the parent index.

getLeftChild()          Calculates the left child index.

getRightChild()         Calculates the right child index.

_**How the MaxHeap Works**_

**Insertion (Heapify Up)**

When a new value is inserted:

1. The value is added to the next available position in the array.
2. The value is compared with its parent.
3. If the value is larger than its parent, they are swapped.
4. This repeats until the MaxHeap property is restored.

For example, inserting 100 into the following heap:

                    90
                /        \
               /          \
              70          50

100 is added to the next available position.

                    90
                /        \
               /          \
              70          50
             /
           100

100 is swapped with 70 and then with 90.

                    100
                /         \
               /           \
              90           50
             /
            70

The largest value is now at the root.

_**Removal (Heapify Down)**_

When the largest value is removed:

1. The root value is saved.
2. The last value in the heap is moved to the root.
3. The number of stored values is decreased.
4. The new root is compared with its children
5. If necessary, it is swapped with its largest child until the MaxHeap property is restored.

For example, removing 100 from the previous heap moves 70 to the root.

                    70
                /        \
               /          \
              90          50                

70 is then swapped with 90.

                    90
                /        \
               /          \
              70          50

90 is now the largest value and is stored at the root.

_**Research References**_

GeeksforGeeks - Introduction
https://www.geeksforgeeks.org/dsa/introduction-to-max-heap-data-structure/

Codecademy - What is a MaxHeap
https://www.codecademy.com/article/max-heap

Educative - What Is a Max Heap?
https://www.educative.io/courses/learn-data-structures-and-algorithms-in-javascript/what-is-a-max-heap