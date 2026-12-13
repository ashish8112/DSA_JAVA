# DSA in Java

I'm an MCA student preparing for placements. This repo is where I keep every DSA problem I solve, along with my own notes on why each approach works.

I learned C and C++ first during my UG. Back then I built linked lists (single, double, circular, polynomial), stacks and queues from scratch with pointers. I picked up Java later, mainly for DSA.

I mostly follow Striver's A2Z sheet, and NeetCode 75 alongside it.

LeetCode: https://leetcode.com/ashish-shukla81

## Where I am right now

Done (or close to done):
- Arrays: about 55 problems, easy to hard
- Binary Search: about 33, including binary search on answer and the median of two sorted arrays
- Linked List: about 28, including merge sort on a list, copy list with random pointer, and reverse in k-groups
- Strings: about 14
- Binary Trees: about 30, covering traversals, views (top, bottom, right, vertical), construction from traversals, LCA, max path sum, burning tree, serialize and deserialize

In progress:
- Recursion and Backtracking: subsets, combination sum, generate parentheses, fast power
- Graphs: just started. BFS, DFS, number of provinces, islands, flood fill, enclaves
- Custom sorting with comparators: ranks, k weakest rows, sorting while keeping the original index
- Greedy: a few problems so far
- Stack: started
- BST: insert, delete, search

Not started yet: DP, Heaps, Bit Manipulation, Tries.

There are also some side folders: sorting algorithms, star patterns, and basic Java practice (OOP, threads, exceptions, generics).

## How the files are written

Most files have more than one solution for the same problem. I usually start with brute force, then improve it step by step, and I write the time and space complexity under each version. Many files also have a comment block at the end with the idea behind the problem, in my own words. That block is mainly for me, so I can revise later without re-reading the whole code.

Some comments are in Hinglish. That's just how I think.

## Folders

```
Array/              Easy, Medium, Hard, Rotation
BinarySearch/       numbered in the order I solved them
LinkedList/         SingleLinkedList, DoubleLinkedList
String/
SlidingWindow/
BinaryTree/
BinarySearchTree/
Recursion/          EasyBasic, Implementation (backtracking etc.)
Graph/              representation, traversal, problems
Custom Sorting/
GreedyAlgorithm/
Stack/
Math/, Sorting/, Pattern_Star/
Basic/, Collections/, WrapperAndGeneric/, MAP/   Java practice
```

## Things I keep forgetting (so I wrote them down)

- `(long) a * b`, not `(long) (a * b)`. The second one overflows before the cast.
- `==` on `Integer` breaks outside -128 to 127. Use `.equals()`.
- Java is pass by value. A primitive changed inside recursion doesn't need an undo. A list does.
- `Arrays.sort(int[], comparator)` doesn't exist. Use `Integer[]`, `int[][]` or a list.
- In a comparator, `a - b` gives ascending and `b - a` gives descending.
- Tree recursion space is O(h), not O(n). It only becomes O(n) when the tree is skewed.
- In backtracking, copying the current list (`new ArrayList<>(curr)`) has a cost too. Count it.
- In mod problems, take `% MOD` after every multiplication, not just at the end.
- Read the constraints first. They usually tell you the complexity you need.

## How I practice

- I give myself a time limit (about 20 minutes for easy, 40 for medium) before asking for a hint.
- After understanding a solution, I close everything and write it again from a blank file.
- I keep a short list of problems whose idea I'm likely to forget, and solve those again without notes every few weeks. Some I still get stuck on. That's the point of the list.

## Contact

- LinkedIn: https://www.linkedin.com/in/ashish-shukla81/
- GitHub: https://github.com/ashish8112
- Email: ashishkrshukla.dev@gmail.com
