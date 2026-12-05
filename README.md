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

_**Time Complexity**_

Time complexity describes how the performance of an operation changes as the number of values increases.

_**Operation           Best Case           Worst Case**_

insert()            O(1)                O(log n)

removeMax()         O(1)                O(log n)

peek()              O(1)                O(1)

size()              O(1)                O(1)

isEmpty()           O(1)                O(1)


These time complexities describe how a MaxHeap performs in general as the number of values (n) increases, 
even though my implementation has a fixed capacity of 10 values.

_**Insertion**_

* Best case: O(1) because the new value is already in the correct position and no swaps are needed.
* Worst case: O(log n) because the new value may need to move from the bottom of the tree to the root.

_**Removal**_

* Best case: O(1) because the replacement value is already in the correct position.
* Worst case: O(log n) because the replacement value may need to move from the root to the bottom of the tree. 

Insertion and removal have a worst-case time complexity of O(log n) because a complete binary tree has a logarithmic height.

The average-case performance of insertion and removal depends on the values stored in the heap and how many swaps are required. Both operations have an upper bound of O(log n).

_**Peek**_

O(1) because the largest value is always stored at index 0.

_**Size**_

O(1) because the count variable stores the number of values in the heap.

_**isEmpty**_

O(1) because it only checks whether count equals 0.

_**Space Complexity**_

An array-based Maxheap generally requires O(n) storage when its capacity is proportional to the number of elements.

However, my implementation uses a fixed array capacity of 10 values, meaning its storage remains constant at O(1).

My heapify methods also use O(1) additional space because they use loops and temporary variables instead of recursion.

_**Strengths and Weaknesses**_

_**Strengths**_
* Quick access to the largest value with a time complexity of O(1).
* Efficient insertion and removal with a worst-case time complexity of O(log n).
* Can be stored using an array without needing pointers.
* Useful for priority queues and task scheduling.

_**Weaknesses**_
* Searching for a specific value can take O(n) time.
* The values in the heap are not fully sorted.
* Insertion and removal may require multiple swaps to maintain the MaxHeap property.
* It is not designed for quickly accessing the smallest value.

_**Limitations of My Implementation**_

My implementation has a fixed capacity of 10 values and cannot automatically increase in size.

It also only stores integer values.

I chose this approach to keep my implementation simple and focus on understanding the core MaxHeap operations.

_**MaxHeap VS Unsorted Array**_

A MaxHeap and an unsorted array can both store integer values. 
However, they organise and access their values differently.

_**Operation                    MaxHeap(worst case)         Unsorted Array(worst case)**_

Insertion                       O(log n)                    O(1)

Find largest value              O(1)                        O(n)

Remove largest value            O(log n)                    O(n)

Search for a specific value     O(n)                        O(n)

_**When is a MaxHeap better?**_

A MaxHeap is better when the largest value needs to be accessed or removed regularly, such as in a task priority system.

_**When is an unsorted array better?**_

An unsorted array is better when values are frequently added but finding the largest value is not a regular requirement.

_**Trade-offs**_

A MaxHeap may require additional swaps when inserting values, whereas an unsorted array can simply add a value to the next available position.

However, a MaxHeap provides faster access to the largest value because it is always stored at the root.

_**Real-World Application - Task Priority System**_

A MaxHeap can be used to implement a priority queue where tasks with the highest priority are processed first.

For my implementation, I created a task priority system.

This could represent an IT support system where urgent support tickets need to be handled before less urgent tickets.

My application inserts the following priority values:

3, 8, 1, 10, 5

The removeMax() method is used to remove and process the highest priority value first.

Tasks are processed in the following order:

10, 8, 5, 3, 1

_**Why use a MaxHeap?**_

A MaxHeap is suitable for this application because:

* The highest priority value is always stored at the root.
* New priorities can be inserted efficiently.
* The highest priority value can be removed efficiently.
* The entire array does not need to be sorted after each insertion.

_**When would another data structure be better?**_

If tasks needed to be processed in the order they arrived rather than by priority,
a standard FIFO queue would be more suitable.

My implementation is a simplified example that stores integer priority values rather than complete task objects.

_**How to run my project**_

1. Clone the Git repository. 
2. Open the project in IntelliJ IDEA. 
3. Allow Maven to load the dependencies. 
4. Navigate to the CaProject.apps package. 
5. Run TestingMaxHeap.java.

_**Running the Task Priority System**_

1. Navigate to the Caproject.apps package.
2. Run TaskPrioritySystem.java

_**Using the MaxHeap**_

Create a MaxHeap object and use insert() to add values, peek() to view the largest value and removeMax() to remove the largest value.

Running the Tests

Navigate to MaxHeapTest.java in the test directory and run the JUnit tests.

_**JUnit Testing**_

I created nine JUnit tests in MaxHeapTest.java to verify that my implementation works correctly.

_**Test                    Purpose**_

testEmptyHeap           Checks that a new heap is empty.

testInsert              Checks that values are inserted correctly.

testPeek                Checks that the largest value is returned without removing it.

testRemoveMax           Checks that the largest value is removed correctly.

testDuplicates          Checks that duplicate values are supported.

testNegativeValues      Checks that negative values are supported.

testRemoveEmpty         Checks that an exception is thrown when removing from an empty heap.

testPeekEmpty           Checks that an exception is thrown when viewing an empty heap.

testFullHeap            Checks that an exception is thrown when inserting into a full heap.

These tests cover normal operations and relevant edge cases to verify the behaviour of my MaxHeap implementation.

_**Research References**_

GeeksforGeeks - Introduction & code
https://www.geeksforgeeks.org/dsa/introduction-to-max-heap-data-structure/

https://www.geeksforgeeks.org/java/max-heap-in-java/

Codecademy - What is a MaxHeap
https://www.codecademy.com/article/max-heap

Educative - What Is a Max Heap?
https://www.educative.io/courses/learn-data-structures-and-algorithms-in-javascript/what-is-a-max-heap

Tutorials Point - Code

https://www.tutorialspoint.com/data_structures_algorithms/heap_data_structure.htm

Leyaa.ai

https://leyaa.ai/codefly/learn/data-structures-theory/qna/what-is-max-heap

Programiz - 

Heap Data Structure

Opendsa - 

12.17. Heaps and Priority Queues — OpenDSA Data Structures and Algorithms Modules Col

_**AI Use**_

I used ChatGPT to help me understand parts of this project.

* Develop images and short videos to help understand MaxHeap visually.
* Help develop and understand parts of my MaxHeap code, explain how the methods and operations work if i didn't fully understand it in the websites I was using.
* Help identify coding errors.
* Gif on slide 4 is from chatgpt as I couldn’t find a video or image to demostrate insertion and removal.
