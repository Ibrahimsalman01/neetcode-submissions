class ListNode:
    def __init__(self, val):
        self.val = val
        self.next = None
        self.prev = None

class Deque:
    
    def __init__(self):
        self.head = ListNode(-1)
        self.tail = ListNode(-1)
        self.head.next = self.tail
        self.tail.prev = self.head

    def isEmpty(self) -> bool:
        return self.head.next == self.tail

    def append(self, value: int) -> None:
        prev, node, next = self.tail.prev, ListNode(value), self.tail

        node.next = next
        node.prev = prev
        next.prev = node
        prev.next = node

    def appendleft(self, value: int) -> None:
        prev, node, next = self.head, ListNode(value), self.head.next
        
        node.next = next
        node.prev = prev
        next.prev = node
        prev.next = node

    def pop(self) -> int:
        if self.isEmpty(): return -1

        prev, val, next = self.tail.prev.prev, self.tail.prev.val, self.tail
        prev.next = next
        next.prev = prev
        return val

    def popleft(self) -> int:
        if self.isEmpty(): return -1

        prev, val, next = self.head, self.head.next.val, self.head.next.next
        prev.next = next
        next.prev = prev
        return val
