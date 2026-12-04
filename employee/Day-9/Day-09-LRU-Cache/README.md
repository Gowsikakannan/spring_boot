# Day-09: LRU Cache (Java)

LRU means **Least Recently Used**. When the cache is full, inserting a new item removes the item that has not been used for the longest time.

## Features
- `put(key, value)`: add or update an item.
- `get(key)`: retrieve an item and mark it most recently used.
- Automatically evicts the least recently used item when full.
- Displays items from most recently used (MRU) to least recently used (LRU).

## Design
- `HashMap<Integer, Node>` finds a node by key in O(1) average time.
- A doubly linked list tracks usage order and supports O(1) node movement/removal.

## Files
- `Node.java`: doubly linked list node.
- `LRUCache.java`: cache implementation.
- `Main.java`: interactive console menu.

## Run (Java 17 or later)
Open a terminal in the `src` folder:

```bash
javac *.java
java Main
```

## Example
With capacity 3: put (1,10), put (2,20), put (3,30), get (1), then put (4,40).
Key 2 is removed because it is least recently used.

## Complexity
- `get`: O(1) average time.
- `put`: O(1) average time.
- Space: O(capacity).
