class Solution:
    def treeQueries(self, root: Optional[TreeNode], queries: List[int]) -> List[int]:
        depth, height = {}, {}

        # Preorder (parent before children)
        stack, order = [root], []
        depth[root.val] = 0
        while stack:
            u = stack.pop()
            order.append(u)
            if u.left:
                depth[u.left.val] = depth[u.val] + 1
                stack.append(u.left)
            if u.right:
                depth[u.right.val] = depth[u.val] + 1
                stack.append(u.right)

        # Postorder (children before parent)
        for u in reversed(order):
            best = -1
            if u.left:  best = max(best, height[u.left.val])
            if u.right: best = max(best, height[u.right.val])
            height[u.val] = best + 1

        # Reroot: rest[v] = height of tree with v's subtree removed
        rest = {root.val: 0}
        for u in order:
            kids = [c for c in (u.left, u.right) if c]
            for c in kids:
                hsib = -1
                for o in kids:
                    if o is not c:
                        hsib = height[o.val]
                rest[c.val] = max(rest[u.val], depth[c.val] + hsib)

        return [rest[q] for q in queries]