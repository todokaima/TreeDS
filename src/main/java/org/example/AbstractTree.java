package org.example;

public abstract class AbstractTree<E> implements Tree<E> {
    public boolean isInternal(Position<E> p) { return numChildren(p) > 0; }
    public boolean isExternal(Position<E> p) { return numChildren(p) == 0; }
    public boolean isRoot(Position<E> p) {return p == root(); }
    public boolean isEmpty() { return size() == 0; }

    public int depth(Position<E> p) {
        if (isRoot(p))
                return 0;
        else
            return 1 + depth(parent(p));
    }
    private int heightBad() {
        int currentMaxHeight = 0;
        for (Position<E> position : positions())   //positions are the set of nodes
            if (isExternal(position))              //only check the heights of the externals
                currentMaxHeight = Math.max(currentMaxHeight, depth(position));  //keep the max
        return currentMaxHeight;
    }
    public int height(Position<E> position) {
        int currentMaxHeight = 0;                                   //because it chooses the child with the maxHeight
        for (Position<E> positionOfChild : children(position))      //the algorithm traverses top down with less iteration
            currentMaxHeight = Math.max(currentMaxHeight, 1 + height(positionOfChild));
        return currentMaxHeight;

    }
}
