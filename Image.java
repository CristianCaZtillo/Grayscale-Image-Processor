import java.util.Iterator;

/**
 * Represents a 2D image stored as a 2D doubly linked list.
 *
 * @param <T> the type of value stored in each node
 */
public class Image<T extends Comparable<T>> implements Iterable<Node<T>>
{
    /** 
     * Top left node of the list.
     */
    private Node<T> head;

    /** 
     * Number of columns in the list.
     */
    private int width;

    /** 
     * Number of rows in the list.
     */
    private int height;

    /**
     * Creates a 2D doubly linked list with a given width and height.
     *
     * @param width number of columns in the list
     * @param height number of rows in the list
     * @throws RuntimeException if width or height are not greater then zero
     */
    public Image(int width, int height){

        if (width <= 0 || height <= 0 ){
            throw new RuntimeException();
        }

        this.width = width;
        this.height = height;

        Node<T> firstNode = null;

        for (int row = 0; row < height; row++){
            Node<T> currNode = null;
            Node<T> prevNode = null;
            Node<T> upperNode = firstNode;

            for (int col = 0; col < width; col++){
                Node<T> newNode = new Node<>();

                if (row == 0 && col == 0){
                    head = newNode;
                }
                if (prevNode != null){
                    prevNode.setRight(newNode);
                    newNode.setLeft(prevNode);
                }
                if (upperNode != null){
                    upperNode.setDown(newNode);
                    newNode.setUp(upperNode);
                    upperNode = upperNode.getRight();
                }
                if (currNode == null){
                    currNode = newNode;
                }
                prevNode = newNode;
            }
            firstNode = currNode;
        }
    }

    /**
     * Returns the width of the list.
     *
     * @return list width
     */
    public int getWidth(){
        return width;
    }

    /**
     * Returns the height of the list.
     *
     * @return list height
     */
    public int getHeight(){
        return  height;
    }

    /**
     * Returns the head of the list.
     *
     * @return head node of the list
     */
    public Node<T> getHead(){
        return head;
    }

    /**
     * Inserts a new row at a specified index and sets it with the given value.
     *
     * @param index where the new row is inserted
     * @param value value to set each new node 
     * @throws RuntimeException if index is out of bounds
     */
    public void insertRow(int index, T value){
        if (index < 0 || index > getHeight()){
            throw new RuntimeException();
        }

        Node<T> newRow = null;
        Node<T> prevNode = null;
        for (int i = 0; i < getWidth(); i++){
            Node<T> node = new Node<>();
            node.setValue(value);

            if (newRow == null){
                newRow = node;
            }
            if (prevNode != null){
                prevNode.setRight(node);
                node.setLeft(prevNode);
            }
            prevNode = node;
        }   

        Node<T> topNode = null;
        Node<T> bottomNode = head;
        for (int i = 0; i < index; i++){
            topNode = bottomNode;
            bottomNode = bottomNode.getDown();
        }

        Node<T> tmpNewRow = newRow;
        Node<T> tmpTop = topNode;
        Node<T> tmpBottom = bottomNode;
        for (int i = 0; i < getWidth(); i++){
            if (tmpTop != null){
                tmpTop.setDown(tmpNewRow);
                tmpNewRow.setUp(tmpTop);
                tmpTop = tmpTop.getRight();
            }
            if (tmpBottom != null){
                tmpNewRow.setDown(tmpBottom);
                tmpBottom.setUp(tmpNewRow);
                tmpBottom = tmpBottom.getRight();
            }
            tmpNewRow = tmpNewRow.getRight();
        }
        if (index == 0){
            head = newRow;
        }
        height++;
    }

    /**
     * Removes the column at a specified index.
     *
     * @param index where the column is removed
     * @throws RuntimeException if index is out of bounds
     */
    public void removeColumn(int index){
        if (index < 0 || index >= getWidth()){
            throw new RuntimeException();
        }

        Node<T> target = head;
        for (int i = 0; i < index; i++){
            target = target.getRight();
        }
        
        while (target != null){
            Node<T> leftNode  = target.getLeft();
            Node<T> rightNode  = target.getRight();

            if (leftNode != null){
                leftNode.setRight(rightNode);
            }
            if (rightNode != null){
                rightNode.setLeft(leftNode);
            }
            target = target.getDown();
        }
        if (index == 0) {
            head = head.getRight();
            if (head != null){
                head.setLeft(null);
            }
        }
        width--;
    }

    /**
     * Removes any duplicate rows or columns that next to eachother.
     *
     * @return number of nodes that were removed
     */
    public int compress(){
        int numOfNodes = 0;
        boolean changed = true;

        while (changed) {
            changed = false;

            Node<T> firstRow = head;
            while (firstRow != null && firstRow.getDown() != null){
                Node<T> secondRow = firstRow.getDown();
                boolean same = true;
                Node<T> firstNode = firstRow;
                Node<T> secondNode = secondRow;

                while (firstNode != null && secondNode != null){
                    if (!firstNode.getValue().equals(secondNode.getValue())){
                        same = false;
                        break;
                    }
                    firstNode = firstNode.getRight();
                    secondNode = secondNode.getRight();
                }

                if (same){
                    Node<T> remove = secondRow;

                    while (remove != null){
                        Node<T> topNode = remove.getUp();
                        Node<T> bottomNode = remove.getDown();

                        if (topNode != null){
                            topNode.setDown(bottomNode);
                        }
                        if (bottomNode != null){
                            bottomNode.setUp(topNode);
                        }
                        remove = remove.getRight();
                    }
                    height--;
                    numOfNodes += width;
                    changed = true;
                } 
                else {
                    firstRow = firstRow.getDown();
                }
            }

            Node<T> firstCol = head;
            while (firstCol != null && firstCol.getRight() != null){
                Node<T> secondCol = firstCol.getRight();
                boolean same = true;
                Node<T> firstNode = firstCol;
                Node<T> secondNode = secondCol;

                while (firstNode != null && secondNode != null){
                    if (!firstNode.getValue().equals(secondNode.getValue())){
                        same = false;
                        break;
                    }
                    firstNode = firstNode.getDown();
                    secondNode = secondNode.getDown();
                }

                if (same == false){
                    Node<T> remove = secondCol;

                    while (remove != null) {
                        Node<T> prevNode  = remove.getLeft();
                        Node<T> nextNode = remove.getRight();

                        if (prevNode  != null){
                            prevNode.setRight(nextNode);
                        }
                        if (nextNode != null){
                            nextNode.setLeft(prevNode);
                        }
                        remove = remove.getDown();
                    }
                    width--;
                    numOfNodes += height;
                    changed = true;
                } 
                else {
                    firstCol = firstCol.getRight();
                }
            }
        }
        return numOfNodes;
    }

    /**
     * Adds a nodes around the list by duplicating the outer rows and columns.
     */
    public void addBorder(){
        Node<T> currNode = head;
        Node<T> prevNewNode = null;
        Node<T> newHead = null;

        while (currNode != null){
            Node<T> newNode = new Node<>();
            newNode.setValue(currNode.getValue());
            newNode.setRight(currNode);
            currNode.setLeft(newNode);

            if (prevNewNode != null){
                prevNewNode.setDown(newNode);
                newNode.setUp(prevNewNode);
            } 
            else {
                newHead = newNode;
            }

            prevNewNode = newNode;
            currNode = currNode.getDown();
        }
        head = newHead;
        width++;

        Node<T> topRightCol = head;

        for (int i = 0; i < getWidth()-1; i++){
            topRightCol = topRightCol.getRight();
        }

        currNode = topRightCol;
        prevNewNode = null;

        while (currNode != null){
            Node<T> newNode = new Node<>();
            newNode.setValue(currNode.getValue());
            currNode.setRight(newNode);
            newNode.setLeft(currNode);

            if (prevNewNode != null){
                prevNewNode.setDown(newNode);
                newNode.setUp(prevNewNode);
            }

            prevNewNode = newNode;
            currNode = currNode.getDown();
        }
        width++;

        Node<T> bottomCurrNode = head;
        Node<T> newRowHead = null;
        prevNewNode = null;

        while (bottomCurrNode != null){
            Node<T> newNode = new Node<>();
            newNode.setValue(bottomCurrNode.getValue());
            newNode.setDown(bottomCurrNode);
            bottomCurrNode.setUp(newNode);

            if (prevNewNode != null){
                prevNewNode.setRight(newNode);
                newNode.setLeft(prevNewNode);
            } 
            else {
                newRowHead = newNode;
            }

            prevNewNode = newNode;
            bottomCurrNode = bottomCurrNode.getRight();
        }
        head = newRowHead;
        height++;

        Node<T> startOfBottomCurrNode = head;
        for (int i = 0; i < getHeight()-1; i++){
            startOfBottomCurrNode = startOfBottomCurrNode.getDown();
        }

        Node<T> currTopNode = startOfBottomCurrNode;
        prevNewNode = null;

        while (currTopNode != null){
            Node<T> newNode = new Node<>();
            newNode.setValue(currTopNode.getValue());
            currTopNode.setDown(newNode);
            newNode.setUp(currTopNode);

            if (prevNewNode != null){
                prevNewNode.setRight(newNode);
                newNode.setLeft(prevNewNode);
            }

            prevNewNode = newNode;
            currTopNode = currTopNode.getRight();
        }
        height++;
    }

    /**
     * Removes the outer rows and columns of the list.
     *
     * @throws RuntimeException if the list is too small to remove nodes
     */
    public void removeBorder(){
        if (getHeight() < 3 || getWidth() < 3) {
            throw new RuntimeException();
        }

        Node<T> currNode = head;
        while (currNode != null){
            if (currNode.getDown() != null) {
                currNode.getDown().setUp(null);
            }
            currNode = currNode.getRight();
        }
        head = head.getDown();
        height--;

        Node<T> secondToLastRow = head;
        for (int i = 0; i < height - 2; i++){
            secondToLastRow = secondToLastRow.getDown();
        }

        currNode = secondToLastRow;
        while (currNode != null){
            currNode.setDown(null);
            currNode = currNode.getRight();
        }
        height--;

        currNode = head;
        while (currNode != null){
            if (currNode.getRight() != null){
                currNode.getRight().setLeft(null);
            }
            currNode = currNode.getDown();
        }
        head = head.getRight();
        width--;

        Node<T> secondToLastCol = head;
        for (int j = 0; j < width - 2; j++){
            secondToLastCol = secondToLastCol.getRight();
        }

        currNode = secondToLastCol;
        while (currNode != null){
            currNode.setRight(null);
            currNode = currNode.getDown();
        }
        width--;
    }
       
    /**
     * It creates a new image that has the same size with the original, but the value of each pixel is replaced by the maximum value in its neighborhood.
     *
     * @return a new Image containing the filtered values
     */
    public Image<T> maxFilter(){
        Image<T> result = new Image<>(width, height);
        Node<T> currentRowStart = head;
        Node<T> resultRowStart  = result.head;

        while (currentRowStart != null){
            Node<T> currentPixel = currentRowStart;
            Node<T> resultPixel  = resultRowStart;

            while (currentPixel != null){
                T maxValue = currentPixel.getValue();
                Node<T> rowAbovePixel;
                Node<T> rowBelowPixel; 

                if (currentPixel.getUp() != null){ 
                    rowAbovePixel = currentPixel.getUp();
                } 
                else{ 
                    rowAbovePixel = currentPixel;
                }

                if (currentPixel.getDown() != null){ 
                    rowBelowPixel = currentPixel.getDown();
                } 
                else { 
                    rowBelowPixel = currentPixel;
                }

                maxValue = scanRow(rowAbovePixel, maxValue);
                maxValue = scanRow(currentPixel,  maxValue);
                maxValue = scanRow(rowBelowPixel, maxValue);

                resultPixel.setValue(maxValue);
                currentPixel = currentPixel.getRight();
                resultPixel  = resultPixel.getRight();
            }

            currentRowStart = currentRowStart.getDown();
            resultRowStart  = resultRowStart.getDown();
        }
        return result;
    }

    /**
     * Scans three horizontal neighbors to find maximum value found.
     *
     * @param rowNode starting node of the row
     * @param currentMax current maximum value
     * @return maximum value
     */
    private T scanRow(Node<T> rowNode, T currentMax) {
        Node<T> neighborNode;
        int nodeScanned = 0;

        if (rowNode.getLeft() != null){
            neighborNode = rowNode.getLeft();
        }
        else {
            neighborNode = rowNode;
        }

        while (neighborNode != null && nodeScanned < 3){
            if (neighborNode.getValue().compareTo(currentMax) > 0) {
                currentMax = neighborNode.getValue();
            }
            neighborNode = neighborNode.getRight();
            nodeScanned++;
        }
        return currentMax;
    }

    /**
     * Returns an iterator that goes through the list.
     *
     * @return iterator over the nodes
     */
    public Iterator<Node<T>> iterator(){
        return new ImageIterator<T>(head);
    }

    /**
     * Returns an iterator that goes through the list in a given direction.
     *
     * @param dir the given direction
     * @return iterator over the nodes
     */
    public Iterator<Node<T>> iterator(Direction dir){
        return new ImageIterator<T>(head, dir);
    }
}

