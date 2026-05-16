import java.util.Iterator;

/**
 * Iterator for going though the 2D doubly linked list.
 *
 * @param <T> the type of value stored in each node
 */
public class ImageIterator<T extends Comparable<T>> implements Iterator<Node<T>>
{
    /** 
     * The current node being returned by the iterator.
     */
    private Node<T> currentNode;

    /** 
     * The first node of the current row or column.
     */
    private Node<T> firstNodeOfRoworCol;

    /** 
     * the Direction.
     */
    private Direction dir;

    /**
     * Creates an iterator that goes though horizontally starting at head.
     *
     * @param head the starting node 
     */
    public ImageIterator(Node<T> head){
        this.currentNode = head;
        this.firstNodeOfRoworCol = head;
        this.dir = Direction.HORIZONTAL;

    }

    /**
     * Creates an iterator that goes though in the specified direction.
     *
     * @param head the starting node
     * @param dir traversal direction
     */
    public ImageIterator(Node<T> head, Direction dir){
        this.currentNode = head;
        this.firstNodeOfRoworCol = head;
        this.dir = dir;
    }

    /**
     * Returns true if there are more nodes to visit.
     *
     * @return true if another node isn't null and false if it is
     */
    public boolean hasNext(){
        return currentNode != null;
    }

    /**
     * Returns the current node and moves the iterator based on the direction.
     *
     * @return the next node
     */
    public Node<T> next(){
        Node<T> nextNode = currentNode;

        if (dir == Direction.HORIZONTAL){
            if (currentNode.getRight() != null){
                currentNode = currentNode.getRight();
            }
            else{
                firstNodeOfRoworCol = firstNodeOfRoworCol.getDown();
                currentNode = firstNodeOfRoworCol;
            }
        }
        else{
            if (currentNode.getDown() != null){
                currentNode = currentNode.getDown();
            }
            else{
                firstNodeOfRoworCol = firstNodeOfRoworCol.getRight();
                currentNode = firstNodeOfRoworCol;
            }
        }
        return nextNode;
    }
}
