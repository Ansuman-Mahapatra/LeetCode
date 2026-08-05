class NestedIterator:
    def __init__(self, nestedList):
        self.stack = nestedList[::-1]

    def next(self):
        return self.stack.pop()

    def hasNext(self):
        while self.stack:
            top = self.stack[-1]

            if top.isInteger():
                return True

            # Remove the nested list
            nested = self.stack.pop()

            # Add its elements in reverse order
            for item in reversed(nested.getList()):
                self.stack.append(item)

        return False