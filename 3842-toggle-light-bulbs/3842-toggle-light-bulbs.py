class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        on = [False] * 101
        for b in bulbs:
            on[b] = not on[b]

        return [i for i in range(1, 101) if on[i]]