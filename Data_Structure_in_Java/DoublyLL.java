// Represents a single node of the doubly linked list
class node
{
    public int data;
    public node next;
    public node prev;

    // Initializes a new node with the given data
    public node(int iNo)
    {
        this.data = iNo;
        this.next = null;
        this.prev = null;
    }
}

// Implements the operations of a Doubly Linear Linked List
class Doubly
{
    public node first;
    public int iCount;

    // Initializes an empty doubly linked list
    public Doubly()
    {
        System.out.println("Object gets created successfully for Doubly Linear Linked list");

        this.first = null;
        this.iCount = 0;
    }

    // Inserts a new node at the beginning of the linked list
    public void InsertFirst(int iNo)
    {
        node newn = null;

        newn = new node(iNo);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            // Connects the new node with the existing first node
            newn.next = first;
            first.prev = newn;
            first = newn;
        }

        iCount++;
    }

    // Inserts a new node at the end of the linked list
    public void InsertLast(int iNo)
    {
        node newn = null;
        node temp = null;

        newn = new node(iNo);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            temp = first;

            // Traverses the list until the last node
            while(temp.next != null)
            {
                temp = temp.next;
            }

            // Connects the new node with the last node
            newn.prev = temp;
            temp.next = newn;
            newn.next = null;
        }

        iCount++;
    }

    // Inserts a new node at the specified position
    public void InsertAtPos(int iNo, int iPos)
    {
        node newn = null;
        node temp = null;
        int i = 0;

        // Validates the given insertion position
        if((iPos < 1) || (iPos > iCount+1))
        {
            System.out.println("Invalid Position");
            return;
        }

        if(iPos == 1)
        {
            InsertFirst(iNo);
        }
        else if(iPos == iCount+1)
        {
            InsertLast(iNo);
        }
        else
        {
            temp = first;

            newn = new node(iNo);

            // Traverses to the node before the insertion position
            for(i = 1; i < iPos-1; i++)
            {
                temp = temp.next;
            }

            // Adjusts next and previous links to insert the new node
            newn.next = temp.next;
            newn.prev = temp;
            temp.next.prev = newn;
            temp.next = newn;

            iCount++;
        }
    }

    // Deletes the first node of the linked list
    public void DeleteFirst()
    {
        node temp = null;

        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;
        }
        else
        {
            temp = first;

            // Updates the first node and removes its previous link
            first = first.next;
            first.prev = null;

            temp = null;

            iCount--;
        }
    }

    // Deletes the last node of the linked list
    public void DeleteLast()
    {
        node temp = null;

        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;
        }
        else
        {
            temp = first;

            // Traverses to the second-last node
            while(temp.next.next != null)
            {
                temp = temp.next;
            }

            // Removes the connection to the last node
            temp.next = null;
            temp.prev = temp;

            iCount--;
        }
    }

    // Deletes a node from the specified position
    public void DeleteAtPos(int iPos)
    {
        node target = null;
        node temp = null;
        int i = 0;

        // Validates the given deletion position
        if((iPos < 1) || (iPos > iCount))
        {
            System.out.println("Invalid Position");
            return;
        }

        if(iPos == 1)
        {
            DeleteFirst();
        }
        else if(iPos == iCount)
        {
            DeleteLast();
        }
        else
        {
            temp = first;

            // Traverses to the node before the deletion position
            for(i = 1; i < iPos-1; i++)
            {
                temp = temp.next;
            }

            // Removes the target node by adjusting both links
            target = temp.next;
            temp.next = temp.next.next;
            temp.prev = temp;
            temp.next.prev = temp;
            target = null;

            iCount--;
        }
    }

    // Displays all elements of the doubly linked list
    public void Display()
    {
        node temp = null;

        System.out.println("Elements of the Doubly Linear Linked list are");

        temp = first;

        // Traverses and displays each node
        while(temp != null)
        {
            System.out.print("| "+temp.data+" | <=> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Returns the total number of nodes in the linked list
    public int Count()
    {
        return this.iCount;
    }
}

// Contains the main method to execute the doubly linked list operations
public class DoublyLL
{
    public static void main (String A[])
    {
        int iRet = 0;

        Doubly obj = new Doubly();

        obj.InsertFirst(78);
        obj.InsertFirst(58);
        obj.InsertFirst(28);
        obj.InsertFirst(18);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.InsertLast(108);
        obj.InsertLast(118);
        obj.InsertLast(128);
        obj.InsertLast(158);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.DeleteFirst();

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.DeleteLast();

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.InsertAtPos(99, 4);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.DeleteAtPos(4);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);
    }
}
