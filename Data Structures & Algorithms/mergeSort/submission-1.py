# Definition for a pair.
# class Pair:
#     def __init__(self, key: int, value: str):
#         self.key = key
#         self.value = value
class Solution:
    def mergeSort(self, pairs: List[Pair]) -> List[Pair]:
        return self.mergeSortHelper(pairs, 0, len(pairs) - 1)

    def mergeSortHelper(self, arr: List[Pair], s, e) -> List[Pair]:
        if e - s + 1 <= 1:
            return arr

        m = (s + e) // 2

        # left half
        self.mergeSortHelper(arr, s, m)

        # right half
        self.mergeSortHelper(arr, m + 1, e)

        # merge
        self.mergeHelper(arr, s, m, e)

        return arr

    def mergeHelper(self, arr, s, m, e):
        # left and right halves of the array
        L = arr[s : m + 1]
        R = arr[m + 1 : e + 1]

        i = 0 # start for left
        j = 0 # start for right
        k = s # where values need to go in arr

        while i < len(L) and j < len(R):
            if L[i].key <= R[j].key:
                arr[k] = L[i]
                i += 1
            else:
                arr[k] = R[j]
                j += 1
            k += 1

        while i < len(L):
            arr[k] = L[i]
            i += 1
            k += 1
        while j < len(R):
            arr[k] = R[j]
            j += 1
            k += 1
