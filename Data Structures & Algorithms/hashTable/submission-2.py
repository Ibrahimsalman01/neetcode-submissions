class Pair:
    def __init__(self, key: int, val: int):
        self.key = key
        self.val = val

class HashTable:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.size = 0
        self.map = [None] * capacity

    def hash(self, key: int) -> int:
        return key % self.capacity

    def insert(self, key: int, value: int) -> None:
        index = self.hash(key)

        while True:
            if self.map[index] == None:
                self.map[index] = Pair(key, value)
                self.size += 1
                if self.size >= (self.capacity // 2):
                    self.resize()
                break
            elif self.map[index].key == key:
                self.map[index].val = value
                break
            index += 1
            index = index % self.capacity

    def get(self, key: int) -> int:
        index = self.hash(key)

        while self.map[index] != None:
            if self.map[index].key == key:
                return self.map[index].val
            index += 1
            index = index % self.capacity
        return -1

    def remove(self, key: int) -> bool:
        index = self.hash(key)

        while self.map[index] != None:
            if self.map[index].key == key:
                self.map[index] = None
                self.size -= 1
                return True
            index += 1
            index = index % self.capacity
        return False

    def getSize(self) -> int:
        return self.size

    def getCapacity(self) -> int:
        return self.capacity

    def resize(self) -> None:
        old_cap = self.capacity
        self.capacity *= 2
        old_map = self.map
        self.map = [None] * self.capacity

        for i in range(old_cap):
            if old_map[i] != None:
                old_map_pair = old_map[i]
                new_index = self.hash(old_map_pair.key)

                if self.map[new_index] == None:
                    self.map[new_index] = Pair(
                        old_map_pair.key, 
                        old_map_pair.val
                    )
                else:
                    while self.map[new_index] != None:
                        new_index += 1
                        new_index = new_index % self.capacity
                    self.map[new_index] = Pair(
                        old_map_pair.key,
                        old_map_pair.val
                    )