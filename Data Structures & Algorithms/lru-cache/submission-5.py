class LRUCache:

    def __init__(self, capacity: int):
        self.map = {}
        self.capacity = capacity
        self.size = 0
        self.last_key = []

    def get(self, key: int) -> int:
        if key in self.map:
            self.last_key.remove(key)
            self.last_key.append(key)
            return self.map.get(key)
        else:
            return -1

    def put(self, key: int, value: int) -> None:
        if key in self.map:
            self.map[key] = value
            self.last_key.remove(key)
            self.last_key.append(key)
        else:
            self.map[key] = value
            self.last_key.append(key)
        
        if len(self.map) > self.capacity:
            popped_key = self.last_key.pop(0)
            self.map.pop(popped_key)
