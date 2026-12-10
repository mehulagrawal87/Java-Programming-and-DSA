package com.portfolio.menu;

import com.portfolio.datastructures.ArrayToolkit;
import com.portfolio.datastructures.BinarySearchTree;
import com.portfolio.datastructures.CustomHashMap;
import com.portfolio.datastructures.CustomQueue;
import com.portfolio.datastructures.CustomStack;
import com.portfolio.datastructures.DoublyLinkedList;
import com.portfolio.datastructures.SinglyLinkedList;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Interactive console lab for all 7 custom data structures implemented from scratch.
 * Maintains stateful instances across operations within the session so users can
 * insert, delete, search, and traverse interactively.
 */
public class DataStructuresMenu implements MenuHandler {

    private int[] workingArray = new int[]{10, 20, 30, 40, 50};
    private final SinglyLinkedList<Integer> singlyList = new SinglyLinkedList<>();
    private final DoublyLinkedList<String> doublyList = new DoublyLinkedList<>();
    private final CustomStack<Integer> stack = new CustomStack<>();
    private final CustomQueue<String> queue = new CustomQueue<>();
    private final CustomHashMap<String, String> hashMap = new CustomHashMap<>();
    private final BinarySearchTree<Integer> bst = new BinarySearchTree<>();

    @Override
    public String getTitle() {
        return "Data Structures";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "DATA STRUCTURES PLAYGROUND",
                    "Array Operations (Insert, Delete, Rotate, Reverse, Merge)",
                    "Singly Linked List (Integer)",
                    "Doubly Linked List (String)",
                    "Stack (LIFO) & Balanced Parentheses Checker",
                    "Queue (Circular Array FIFO)",
                    "HashMap (Custom Separate Chaining & Rehashing)",
                    "Binary Search Tree (Insert, Delete, Search & 4 Traversals)"
            );
            int choice = input.readIntInRange("Select a data structure: ", 0, 7);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> handleArrayMenu(input);
                case 2 -> handleSinglyLinkedListMenu(input);
                case 3 -> handleDoublyLinkedListMenu(input);
                case 4 -> handleStackMenu(input);
                case 5 -> handleQueueMenu(input);
                case 6 -> handleHashMapMenu(input);
                case 7 -> handleBstMenu(input);
            }
        }
    }

    private void handleArrayMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "ARRAY OPERATIONS | Current: " + Arrays.toString(workingArray),
                    "Replace Current Array with Custom Input",
                    "Insert Element at Index",
                    "Delete Element at Index",
                    "Search Element (Linear Index Lookup)",
                    "Reverse Array",
                    "Rotate Array Left / Right",
                    "Find Min, Max & Second Largest",
                    "Merge With Another Sorted Array"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 8);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        workingArray = input.readIntArray("Enter integers: ");
                        ConsolePrinter.printSuccess("Array updated: " + Arrays.toString(workingArray));
                    }
                    case 2 -> {
                        int idx = input.readInt("Index (0.." + workingArray.length + "): ");
                        int val = input.readInt("Value to insert: ");
                        workingArray = ArrayToolkit.insertAt(workingArray, idx, val);
                        ConsolePrinter.printSuccess("Updated: " + Arrays.toString(workingArray));
                    }
                    case 3 -> {
                        int idx = input.readInt("Index to delete: ");
                        workingArray = ArrayToolkit.deleteAt(workingArray, idx);
                        ConsolePrinter.printSuccess("Updated: " + Arrays.toString(workingArray));
                    }
                    case 4 -> {
                        int target = input.readInt("Value to find: ");
                        int foundIdx = ArrayToolkit.indexOf(workingArray, target);
                        ConsolePrinter.printInfo(foundIdx >= 0
                                ? "Found at index " + foundIdx
                                : "Value not found in array.");
                    }
                    case 5 -> {
                        workingArray = ArrayToolkit.reverse(workingArray);
                        ConsolePrinter.printSuccess("Reversed: " + Arrays.toString(workingArray));
                    }
                    case 6 -> {
                        int steps = input.readInt("Rotation steps: ");
                        boolean left = input.readYesNo("Rotate left? ('y' for left, 'n' for right): ");
                        workingArray = left
                                ? ArrayToolkit.rotateLeft(workingArray, steps)
                                : ArrayToolkit.rotateRight(workingArray, steps);
                        ConsolePrinter.printSuccess("Rotated: " + Arrays.toString(workingArray));
                    }
                    case 7 -> {
                        int min = ArrayToolkit.findMin(workingArray);
                        int max = ArrayToolkit.findMax(workingArray);
                        int second = ArrayToolkit.findSecondLargest(workingArray);
                        ConsolePrinter.printInfo(String.format("Min=%d, Max=%d, Second Largest=%d", min, max, second));
                    }
                    case 8 -> {
                        int[] first = input.readIntArray("First sorted array (e.g., 1 4 7): ");
                        int[] second = input.readIntArray("Second sorted array (e.g., 2 5 9): ");
                        int[] merged = ArrayToolkit.mergeSorted(first, second);
                        ConsolePrinter.printSuccess("Merged: " + Arrays.toString(merged));
                    }
                }
            } catch (RuntimeException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void handleSinglyLinkedListMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "SINGLY LINKED LIST | Size: " + singlyList.size() + " | " + singlyList,
                    "Insert at Beginning",
                    "Insert at End",
                    "Insert at Index",
                    "Delete First",
                    "Delete Last",
                    "Delete by Value",
                    "Search Value",
                    "Reverse List In-Place & Find Middle"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 8);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        singlyList.insertFirst(input.readInt("Integer to insert first: "));
                        ConsolePrinter.printSuccess(singlyList.toString());
                    }
                    case 2 -> {
                        singlyList.insertLast(input.readInt("Integer to insert last: "));
                        ConsolePrinter.printSuccess(singlyList.toString());
                    }
                    case 3 -> {
                        int idx = input.readInt("Index (0.." + singlyList.size() + "): ");
                        int val = input.readInt("Integer value: ");
                        singlyList.insertAt(idx, val);
                        ConsolePrinter.printSuccess(singlyList.toString());
                    }
                    case 4 -> ConsolePrinter.printSuccess("Removed first: " + singlyList.deleteFirst());
                    case 5 -> ConsolePrinter.printSuccess("Removed last: " + singlyList.deleteLast());
                    case 6 -> {
                        int target = input.readInt("Value to remove: ");
                        ConsolePrinter.printInfo(singlyList.deleteValue(target)
                                ? "Deleted " + target + ". List: " + singlyList
                                : target + " not found.");
                    }
                    case 7 -> {
                        int target = input.readInt("Value to search: ");
                        int idx = singlyList.indexOf(target);
                        ConsolePrinter.printInfo(idx >= 0 ? "Found at index " + idx : "Not found.");
                    }
                    case 8 -> {
                        singlyList.reverse();
                        ConsolePrinter.printSuccess("Reversed list: " + singlyList);
                        if (!singlyList.isEmpty()) {
                            ConsolePrinter.printInfo("Middle element: " + singlyList.findMiddle());
                        }
                    }
                }
            } catch (RuntimeException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void handleDoublyLinkedListMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "DOUBLY LINKED LIST | Size: " + doublyList.size() + " | " + doublyList,
                    "Insert at Beginning",
                    "Insert at End",
                    "Insert at Index",
                    "Delete First / Delete Last",
                    "Delete by Value",
                    "Search Value",
                    "Traverse Forward & Backward"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 7);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        doublyList.insertFirst(input.readNonEmptyString("Text to insert first: "));
                        ConsolePrinter.printSuccess(doublyList.toString());
                    }
                    case 2 -> {
                        doublyList.insertLast(input.readNonEmptyString("Text to insert last: "));
                        ConsolePrinter.printSuccess(doublyList.toString());
                    }
                    case 3 -> {
                        int idx = input.readInt("Index (0.." + doublyList.size() + "): ");
                        String val = input.readNonEmptyString("Text value: ");
                        doublyList.insertAt(idx, val);
                        ConsolePrinter.printSuccess(doublyList.toString());
                    }
                    case 4 -> {
                        boolean first = input.readYesNo("Delete first? ('y' for first, 'n' for last): ");
                        String removed = first ? doublyList.deleteFirst() : doublyList.deleteLast();
                        ConsolePrinter.printSuccess("Removed: " + removed);
                    }
                    case 5 -> {
                        String val = input.readNonEmptyString("Text value to remove: ");
                        ConsolePrinter.printInfo(doublyList.deleteValue(val)
                                ? "Deleted '" + val + "'"
                                : "Value not found.");
                    }
                    case 6 -> {
                        String val = input.readNonEmptyString("Text value to search: ");
                        int idx = doublyList.indexOf(val);
                        ConsolePrinter.printInfo(idx >= 0 ? "Found at index " + idx : "Not found.");
                    }
                    case 7 -> {
                        System.out.println("  Forward : " + doublyList.toListForward());
                        System.out.println("  Backward: " + doublyList.toListBackward());
                    }
                }
            } catch (RuntimeException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void handleStackMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "STACK (LIFO) | Size: " + stack.size() + " | " + stack,
                    "Push Integer",
                    "Pop Top Integer",
                    "Peek Top Integer",
                    "Search Element (1-based distance from top)",
                    "Balanced Brackets Checker (Stack Application)"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 5);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        int val = input.readInt("Integer to push: ");
                        stack.push(val);
                        ConsolePrinter.printSuccess("Pushed " + val + ". " + stack);
                    }
                    case 2 -> ConsolePrinter.printSuccess("Popped: " + stack.pop());
                    case 3 -> ConsolePrinter.printInfo("Top element: " + stack.peek());
                    case 4 -> {
                        int target = input.readInt("Value to search: ");
                        int dist = stack.search(target);
                        ConsolePrinter.printInfo(dist > 0
                                ? "Distance from top: " + dist
                                : "Not present in stack.");
                    }
                    case 5 -> {
                        String expr = input.readNonEmptyString("Enter bracket expression (e.g., {[()]} or ([)]): ");
                        boolean balanced = CustomStack.isBalancedBrackets(expr);
                        if (balanced) {
                            ConsolePrinter.printSuccess("Expression '" + expr + "' has BALANCED brackets.");
                        } else {
                            ConsolePrinter.printError("Expression '" + expr + "' has UNBALANCED brackets.");
                        }
                    }
                }
            } catch (NoSuchElementException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void handleQueueMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "CIRCULAR QUEUE (FIFO) | Size: " + queue.size() + " | " + queue,
                    "Enqueue Item",
                    "Dequeue Front Item",
                    "Peek Front Item",
                    "Check Contains Item",
                    "Clear Queue"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 5);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        String item = input.readNonEmptyString("Enter item to enqueue: ");
                        queue.enqueue(item);
                        ConsolePrinter.printSuccess("Enqueued '" + item + "'. " + queue);
                    }
                    case 2 -> ConsolePrinter.printSuccess("Dequeued: " + queue.dequeue());
                    case 3 -> ConsolePrinter.printInfo("Front item: " + queue.peek());
                    case 4 -> {
                        String item = input.readNonEmptyString("Item to check: ");
                        ConsolePrinter.printInfo(queue.contains(item) ? "Present in queue." : "Not in queue.");
                    }
                    case 5 -> {
                        queue.clear();
                        ConsolePrinter.printSuccess("Queue cleared.");
                    }
                }
            } catch (NoSuchElementException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void handleHashMapMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "CUSTOM HASHMAP | Size: " + hashMap.size() + " | Capacity: " + hashMap.capacity(),
                    "Put Key-Value Pair",
                    "Get Value by Key",
                    "Remove Key",
                    "Display All Entries & Internal Hash Buckets",
                    "Clear HashMap"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 5);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    String key = input.readNonEmptyString("Key: ");
                    String value = input.readNonEmptyString("Value: ");
                    String prev = hashMap.put(key, value);
                    ConsolePrinter.printSuccess(prev == null
                            ? "Inserted (" + key + " -> " + value + ")"
                            : "Updated key '" + key + "' (previous value: " + prev + ")");
                }
                case 2 -> {
                    String key = input.readNonEmptyString("Key to lookup: ");
                    if (hashMap.containsKey(key)) {
                        ConsolePrinter.printSuccess(key + " -> " + hashMap.get(key));
                    } else {
                        ConsolePrinter.printInfo("Key not found: " + key);
                    }
                }
                case 3 -> {
                    String key = input.readNonEmptyString("Key to remove: ");
                    String removed = hashMap.remove(key);
                    ConsolePrinter.printInfo(removed != null
                            ? "Removed '" + key + "' (was " + removed + ")"
                            : "Key not found: " + key);
                }
                case 4 -> {
                    System.out.println("\n  Entries: " + hashMap);
                    System.out.println("\n  Bucket Layout:");
                    System.out.println(hashMap.formatBuckets());
                }
                case 5 -> {
                    hashMap.clear();
                    ConsolePrinter.printSuccess("HashMap cleared.");
                }
            }
            input.pressEnterToContinue();
        }
    }

    private void handleBstMenu(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "BINARY SEARCH TREE | Size: " + bst.size() + " | Height: " + bst.height(),
                    "Insert Value(s)",
                    "Delete Value",
                    "Search Value",
                    "Show All 4 Traversals (Inorder, Preorder, Postorder, Level-Order)",
                    "Show Min, Max & ASCII Tree Visualization",
                    "Clear Tree"
            );
            int choice = input.readIntInRange("Select operation: ", 0, 6);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> {
                        int[] values = input.readIntArray("Enter integer(s) to insert (e.g., 50 30 70 20 40 60 80): ");
                        int insertedCount = 0;
                        for (int val : values) {
                            if (bst.insert(val)) {
                                insertedCount++;
                            }
                        }
                        ConsolePrinter.printSuccess("Inserted " + insertedCount + " unique value(s).");
                    }
                    case 2 -> {
                        int val = input.readInt("Value to delete: ");
                        ConsolePrinter.printInfo(bst.delete(val)
                                ? "Deleted " + val + " from BST."
                                : val + " was not found in BST.");
                    }
                    case 3 -> {
                        int val = input.readInt("Value to search: ");
                        ConsolePrinter.printInfo(bst.search(val) ? val + " exists in BST." : val + " not found.");
                    }
                    case 4 -> {
                        System.out.println("  Inorder     (L-Root-R): " + bst.inorder());
                        System.out.println("  Preorder    (Root-L-R): " + bst.preorder());
                        System.out.println("  Postorder   (L-R-Root): " + bst.postorder());
                        System.out.println("  Level-Order (BFS)     : " + bst.levelOrder());
                    }
                    case 5 -> {
                        System.out.println("\n" + bst.toAsciiTree());
                        if (!bst.isEmpty()) {
                            ConsolePrinter.printInfo("Min=" + bst.findMin() + ", Max=" + bst.findMax()
                                    + ", Height=" + bst.height());
                        }
                    }
                    case 6 -> {
                        bst.clear();
                        ConsolePrinter.printSuccess("BST cleared.");
                    }
                }
            } catch (RuntimeException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }
}
