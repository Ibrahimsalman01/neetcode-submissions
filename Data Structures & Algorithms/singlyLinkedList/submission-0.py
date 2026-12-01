class Node:
    def __init__(self, val, next=None):
        self.val = val
        self.next = next

class LinkedList:
    def __init__(self):
        self.head = Node(-1)
        self.tail = self.head
    
    def get(self, index: int) -> int:
        cur = self.head.next
        i = 0
        while cur:
            if i == index:
                return cur.val
            i += 1
            cur = cur.next
        return -1

    def insertHead(self, val: int) -> None:
        temp_node = Node(val)
        temp_node.next = self.head.next
        self.head.next = temp_node
        if not temp_node.next:
            self.tail = temp_node

    def insertTail(self, val: int) -> None:
        temp_node = Node(val)
        self.tail.next = temp_node
        self.tail = temp_node

    def remove(self, index: int) -> bool:
        i = 0
        cur = self.head
        while i < index and cur:
            i += 1
            cur = cur.next

        if cur and cur.next:
            if cur.next == self.tail:
                self.tail = cur
            cur.next = cur.next.next
            return True
        return False


    def getValues(self) -> List[int]:
        val_list = []
        cur = self.head.next
        while cur:
            val_list.append(cur.val)
            cur = cur.next
        return val_list