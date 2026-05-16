/**
 * Represents a single node in a 2D doubly linked list.
 *
 * @param <T> the type of value stored in the node
 */
public final class Node<T extends Comparable<T>> implements Comparable<Node<T>>
{
    /** 
     * Value stored in the node. 
     */
    private T data;

    /** 
     * Reference to the node above.
     */
    private Node<T> up;

    /** 
     * Reference to the node below.
     */
    private Node<T> down;

    /** 
     * Reference to the node on the right. 
     */
    private Node<T> right;

    /** 
     * Reference to the node on the left.
     */
    private Node<T> left;  

    /** 
     * Creates an node with null value and no neighbors.
     */
    public Node(){
        this.data = null;
        this.up = null;
        this.down = null;
        this.right = null;
        this.left = null;
    }

    /**
     * Creates a node with a given value and no neighbors.
     *
     * @param value the value to store in the node
     */
    public Node(T value){
        this.data = value;
        this.up = null;
        this.down = null;
        this.right = null;
        this.left = null;
    }

    /**
     * Returns the value stored in the node.
     *
     * @return node value
    */
    public T getValue(){
        return this.data;
    }
    
    /**
     * Returns the node above is node.
     *
     * @return upper neighbor
     */
    public Node<T> getUp(){
        return this.up;
    }

    /**
     * Returns the node below this node.
     *
     * @return lower neighbor
     */
    public Node<T> getDown(){
        return this.down;
    }

    /**
     * Returns the node to the right.
     *
     * @return right neighbor
     */
    public Node<T> getRight(){
        return this.right;
    }

    /**
     * Returns the node to the left.
     *
     * @return left neighbor
     */
    public Node<T> getLeft(){
        return this.left;
    }

    /**
     * Sets the value stored in the node.
     *
     * @param value new value
     */
    public void setValue(T value){
        this.data = value;
    }

    /**
     * Sets the upper node of this node.
     *
     * @param p node to set above
     */
    public void setUp(Node<T> p){
        this.up = p;
    }

    /**
     * Sets the lower node of this node.
     *
     * @param p node to set below
     */
    public void setDown(Node<T> p){
        this.down = p;
    }

    /**
     * Sets the right node of this node.
     *
     * @param p node to set to the right
     */
    public void setRight(Node<T> p){
        this.right = p;
    }

    /**
     * Sets the left node of this node.
     *
     * @param p node to set to the left
     */
    public void setLeft(Node<T> p){
        this.left = p;
    }

    /**
     * Compares this node to another node based on their values.
     *
     * @param otherNode the node to compare with
     * @return positive if this node is greater then the other, negative if the other node is greater then this node and  0 if equal
     */
    public int compareTo(Node<T> otherNode){
        return this.data.compareTo(otherNode.data);
    }
}

    