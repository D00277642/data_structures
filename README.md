**Data Structures CA
MaxHeap Project**

_**Introduction:**_

For this project, I selected the MaxHeap data structure to research and implement.

My aim of this project is to understand the structure, its principles. How it stores info and its core ADT operations.

I developed a MsxHeap using an integer array with a fixed capacity of 10 values.
I also created a task priority system to demonstrate the data structure in a simple use case.

I created JUnit tests to verify that the implementation behaves as expected for representative inputs and relevant edge cases.

_**What is a MaxHeap?**_

A MaxHeap is a Data Structure with:
* It's a complete binary tree.
* Each parent node must be greater than or equal to its child nodes.
* The largest value is always stored at the root of the tree.

These properties must be maintained throughout the tree.

_**How does a MaxHeap store information?**_

A MaxHeap can be represented using an array. This means that individual tree nodes and pointers are not required.

I used an integer array with a fixed capacity of 10 values in my implementation.

The root is stored at index 0. The parent and child positions are calculated using:
* Parent: (index - 1) / 2

* Left child: 2 * index + 1
* Right child: 2 * index + 2

These formulas are used in my implementation to find the parent and child nodes

_**Research References**_

GeeksforGeeks - Introduction
https://www.geeksforgeeks.org/dsa/introduction-to-max-heap-data-structure/

Codecademy - What is a MaxHeap
https://www.codecademy.com/article/max-heap

Educative - What Is a Max Heap?
https://www.educative.io/courses/learn-data-structures-and-algorithms-in-javascript/what-is-a-max-heap