# Claude 168 Interview Questions

## Strings and characters

1. ★ Compress a string using run lengths (`aaabcc` → `a3b1c2`).
2. Decode a nested encoded string such as `3[a2[c]]`.
3. ★ Check whether one string is a rotation of another.
4. Check whether two strings are isomorphic (one-to-one character mapping).
5. ★ Implement `atoi`, handling sign, spaces and overflow.
6. ★ Convert a Roman numeral to an integer.
7. Convert an integer to a Roman numeral.
8. Add two very large numbers given as strings, without `BigInteger`.
9. Find the first occurrence of a pattern in a text without `indexOf`.
10. Compare two version strings such as `1.2.10` and `1.3`.
11. Check whether one string is a subsequence of another.
12. ★ Find the smallest substring of `s` that contains all characters of `t`.
13. Capitalise the first letter of every word, keeping the original spacing.
14. Validate an IPv4 address without regular expressions.
15. Check password rules: length, upper case, digit, symbol, no three repeats in a row.
16. Generate all permutations of a string with repeated letters, without duplicate results.
17. Parse a query string such as `a=1&b=2&a=3` into a `Map<String, List<String>>`.
18. Mask all but the last four digits of each card-like number in a log line.

## Arrays, hashing, two pointers and search

19. ★ Find the contiguous subarray with the largest sum (Kadane).
20. ★ Find the best profit from one buy and one sell of a stock.
21. Find the best profit when unlimited transactions are allowed.
22. ★ Find all unique triplets that sum to zero.
23. ★ Pick two lines that hold the most water (container with most water).
24. Compute how much rain water is trapped between bars.
25. ★ Sort an array of 0s, 1s and 2s in one pass.
26. ★ Merge overlapping intervals.
27. Insert a new interval into a sorted, non-overlapping list.
28. ★ Find the minimum number of meeting rooms for a set of meetings.
29. ★ Return an array of products of all other elements, without division.
30. ★ Count the subarrays whose sum equals `k`.
31. Find the longest subarray with equal numbers of 0s and 1s.
32. Find the length of the longest consecutive sequence in an unsorted array.
33. ★ Return the K most frequent elements.
34. Find the maximum sum of any window of size `k`.
35. Find the smallest subarray with sum at least `target`.
36. ★ Find the maximum of every sliding window of size `k`.
37. ★ Search for a value in a rotated sorted array.
38. Find the first and last position of a value in a sorted array.
39. Find a peak element in logarithmic time.
40. Find the smallest ship capacity that delivers all packages within `d` days.
41. Search a matrix whose rows and columns are sorted.
42. ★ Print a matrix in spiral order.
43. Rotate a square matrix by 90 degrees in place.
44. If a cell is zero, set its whole row and column to zero, in place.
45. Rearrange numbers into the next greater permutation.
46. Find the smallest missing positive integer.

## Linked lists, stacks and queues

47. ★ Detect whether a linked list has a cycle.
48. Find the node where a cycle begins.
49. ★ Find the middle node in one pass.
50. ★ Remove the Nth node from the end.
51. Find where two linked lists intersect.
52. Add two numbers stored as linked lists.
53. Copy a list that has `next` and random pointers.
54. Reorder a list as first, last, second, second last, and so on.
55. ★ Build a stack that returns its minimum in constant time.
56. ★ Find the next greater element for each array item.
57. Find how many days until a warmer temperature, for each day.
58. Evaluate a postfix (reverse Polish) expression.
59. Simplify a Unix file path such as `/a/./b/../c`.
60. Design a circular queue on a fixed array.

## Trees, heaps and graphs

61. ★ Traverse a binary tree in order, without recursion.
62. ★ Traverse a tree level by level.
63. ★ Find the height of a binary tree.
64. Find the diameter of a binary tree.
65. Mirror a binary tree.
66. Return the nodes visible from the right side.
67. ★ Check whether a tree is a valid binary search tree.
68. ★ Find the lowest common ancestor of two nodes.
69. Find the Kth smallest value in a binary search tree.
70. Serialize a binary tree to a string and rebuild it.
71. Check for a root-to-leaf path with a given sum.
72. Find the K points closest to the origin.
73. Keep a running median of a stream of numbers.
74. ★ Count the islands in a grid.
75. Find the minutes until all oranges in a grid rot.
76. ★ Detect a circular dependency among tasks or modules.
77. ★ Return a valid build order for tasks with prerequisites.
78. Find the shortest path in an unweighted graph.

## Recursion, greedy and dynamic programming

79. ★ Count the ways to climb `n` stairs taking one or two steps.
80. Find the most money you can take without robbing adjacent houses.
81. ★ Find the fewest coins that make an amount.
82. Find the length of the longest increasing subsequence.
83. Find the longest common subsequence of two strings.
84. Count the unique paths across a grid with obstacles.
85. Check whether a string can be split into dictionary words.
86. Decide whether an array can be split into two equal-sum halves.
87. ★ Generate all subsets of a set.
88. Find all combinations that reach a target sum.
89. Generate all well-formed bracket strings with `n` pairs.
90. Decide whether you can reach the last index by jumping.

## Streams and Java 8+

Solve 91–108 on `Employee(name, department, salary, joinDate, skills, city)`.

91. ★ Group employees by department.
92. ★ Count the employees in each department.
93. ★ Find the highest-paid employee in each department.
94. ★ Find the average salary per department, sorted from highest to lowest.
95. Find the department with the largest total salary bill.
96. ★ List the top three salaries in each department, ties included.
97. ★ Sort by department, then salary descending, then name.
98. ★ Build a `Map<String, Employee>` by name, handling duplicate keys.
99. ★ Collect every unique skill across all employees with `flatMap`.
100. Map each skill to the employees who have it.
101. Split employees into those above and below the average salary.
102. Get minimum, maximum, average and total salary in one pass.
103. Group by department and then by city.
104. List employees who joined in the last six months.
105. Join the names in each department into one comma-separated string.
106. Find the city with the most employees.
107. Return results in department order using a `TreeMap` or `LinkedHashMap` collector.
108. Use `teeing` to get the highest and lowest earner together.

Then these:

109. ★ Given orders with line items, find total revenue per customer.
110. Find the five best-selling products from a list of orders.
111. Group words by their length.
112. Flatten a `List<List<Integer>>` and return the squares of the even values.
113. ★ Replace nested null checks on `user.address.city` with `Optional`.
114. Write a custom `Collector` that splits a stream into batches of size `n`.

## Collections and OOP

115. ★ Implement a simple `HashMap` with `put`, `get`, `remove` and resizing.
116. ★ Use a custom object as a map key, with correct `equals` and `hashCode`.
117. Show what breaks when a key is mutated after insertion.
118. ★ Write a fully immutable class that holds a list and a date.
119. Implement a growable array like `ArrayList`.
120. ★ Remove items from a list while iterating, without `ConcurrentModificationException`.
121. Write an `Iterator` over a list of lists.
122. Compare `Comparable` and `Comparator` by sorting the same class both ways.
123. ★ Make a deep copy of an object with nested collections.
124. Implement the Builder pattern for a class with many optional fields.
125. ★ Replace a long `if-else` on payment type with Strategy and a factory.
126. Implement the Observer pattern for order status updates.
127. Add logging and caching to a service using Decorator.
128. Wrap an old third-party API with an Adapter.
129. Time every method call on an interface using a dynamic proxy.
130. Model order states so that invalid transitions are rejected.

## Concurrency

131. ★ Print odd and even numbers alternately using two threads.
132. ★ Print `ABCABC…` in order using three threads.
133. Make three threads run one after another using `join`.
134. Start several workers and continue only when all finish (`CountDownLatch`).
135. Make threads wait for each other between phases (`CyclicBarrier`).
136. ★ Limit access to a pool of five connections with `Semaphore`.
137. ★ Reproduce a race condition on a bank balance, then fix it.
138. Transfer money between accounts safely from many threads.
139. Build a simple thread pool with a task queue and clean shutdown.
140. Implement a read-heavy store with `ReadWriteLock`.
141. ★ Stop a running thread cleanly using interruption.
142. Show a visibility bug and fix it with `volatile`.
143. Call three slow services in parallel and combine the results with a timeout.
144. Retry an async call with increasing delays.
145. Run a task on a fixed schedule with `ScheduledExecutorService`.
146. Run 10,000 blocking tasks on virtual threads (Java 21) and compare with a fixed pool.

## Exceptions, generics, I/O and modern Java

147. ★ Create checked and unchecked custom exceptions, keeping the original cause.
148. Close two resources with try-with-resources and inspect suppressed exceptions.
149. ★ Write a generic method that returns the largest item in any comparable list.
150. Build a generic `Pair` or `Result<T>` type.
151. Write a method using bounded wildcards to copy one list into another.
152. Create a custom annotation and process it with reflection.
153. Model payment types with a sealed interface and pattern-matching `switch`.
154. Read a large CSV line by line and report the invalid rows.
155. Serialize an object while excluding a sensitive field.
156. Write code that leaks memory through a static collection, then fix it.

## Small design exercises in plain Java

157. ★ Build a rate limiter allowing `n` requests per user per minute.
158. ★ Design a parking lot with vehicle types and fees.
159. Design a vending machine.
160. ★ Build an in-memory URL shortener.
161. Design a library system for issuing and returning books.
162. ★ Split shared expenses and show who owes whom.
163. Design a movie seat booking flow that prevents double booking.
164. Build a publish–subscribe event bus.
165. Write a logger with levels and pluggable outputs.
166. Design elevator request handling.
167. Write a circuit breaker that stops calls after repeated failures.
168. Build a shopping cart with discount rules that can be combined.

## Sources

Most questions are standard problems chosen from general knowledge. These pages helped check what gets asked; no YouTube videos were watched.

- [Truemeds SDE-2 backend interview experience](https://leetcode.com/discuss/interview-experience/6886380)
- [Java 8 Stream API coding questions](https://medium.com/@anant.bandewar/java-8-stream-api-coding-interview-questions-answers-611bd018d8b9)
- [Striver SDE sheet](https://www.slideshare.net/slideshow/striver-sde-sheet-1pdf/252007948), a free problem list for extra practice
