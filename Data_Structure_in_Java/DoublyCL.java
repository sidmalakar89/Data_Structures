// Represents a single node of the doubly circular linked list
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

// Implements the operations of a Doubly Circular Linked List
class DoublyCircular
{
    public node first;
    public node last;
    public int iCount;

    // Initializes an empty doubly circular linked list
    public DoublyCircular()
    {
        System.out.println("Object gets created successfully for Doubly Circular Linked list");

        this.first = null;
        this.last = null;
        this.iCount = 0;
    }

    // Inserts a new node at the beginning of the linked list
    public void InsertFirst(int iNo)
    {
        node newn = null;

        newn = new node(iNo);

        if((first == null) && (last == null))
        {
            first = newn;
            last = newn;
        }
        else
        {
            // Connects the new node with the existing first node
            newn.next = first;
            first.prev = newn;
            first = newn;
        }

        // Maintains circular connections between the first and last nodes
        last.next = first;
        first.prev = last;

        iCount++;
    }

    // Inserts a new node at the end of the linked list
    public void InsertLast(int iNo)
    {
        node newn = null;

        newn = new node(iNo);

        if((first == null) && (last == null))
        {
            first = newn;
            last = newn;
        }
        else
        {
            // Connects the new node with the existing last node
            last.next = newn;
            newn.prev = last;
            last = newn;
        }

        // Maintains circular connections between the first and last nodes
        last.next = first;
        first.prev = last;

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

            newn.data = iNo;
            newn.next = null;
            newn.prev = null;

            // Traverses to the node before the insertion position
            for(i = 1; i < iPos-1; i++)
            {
                temp = temp.next;
            }

            // Adjusts next and previous links to insert the new node
            newn.next = temp.next;
            temp.next.prev = newn;
            temp.next = newn;
            newn.prev = temp;

            // Maintains circular connections between the first and last nodes
            last.next = first;
            first.prev = last;

            iCount++;
        }
    }

    // Deletes the first node of the linked list
    public void DeleteFirst()
    {
        node temp = null;

        if((first == null) && (last == null))
        {
            return;
        }
        else if(first == last)
        {
            first = null;
            last = null;
        }
        else
        {
            temp = first;

            // Updates the first node and its previous link
            first = first.next;
            first.prev = first;

            temp = null;
        }

        // Maintains circular connections after deletion
        last.next = first;
        first.prev = last;

        iCount--;
    }

    // Deletes the last node of the linked list
    public void DeleteLast()
    {
        node temp = null;

        if((first == null) && (last == null))
        {
            return;
        }
        else if(first == last)
        {
            first = null;
            last = null;
        }
        else
        {
            temp = first;

            // Traverses to the node before the last node
            while(temp.next != last)
            {
                temp = temp.next;
            }

            // Updates the last node after deletion
            last = null;
            last = temp;
        }

        // Maintains circular connections after deletion
        last.next = first;
        first.prev = last;

        iCount--;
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
            temp.next.prev = temp;
            target = null;

            // Maintains circular connections after deletion
            last.next = first;
            first.prev = last;

            iCount--;
        }
    }

    // Displays all elements of the doubly circular linked list
    public void Display()
    {
        System.out.println("Elements of the linked list are");

        // Checks whether the linked list is empty
        if((first == null) && (last == null))
        {
            return;
        }

        // Traverses the list until it reaches the first node again
        do
        {
            System.out.print("| "+first.data+" | <=> ");
            first = first.next;
        }while(first != last.next);

        System.out.println("NULL");
    }

    // Returns the total number of nodes in the linked list
    public int Count()
    {
        return this.iCount;
    }
}

// Contains the main method to execute the doubly circular linked list operations
public class DoublyCL
{
    public static void main (String A[])
    {
        int iRet = 0;

        DoublyCircular Cobj = new DoublyCircular();

        Cobj.InsertFirst(66);
        Cobj.InsertFirst(46);
        Cobj.InsertFirst(26);
        Cobj.InsertFirst(16);

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);

        Cobj.InsertLast(106);
        Cobj.InsertLast(116);
        Cobj.InsertLast(136);
        Cobj.InsertLast(156);

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);

        Cobj.DeleteFirst();

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);

        Cobj.DeleteLast();

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);

        Cobj.InsertAtPos(88, 4);

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);

        Cobj.DeleteAtPos(4);

        Cobj.Display();
        iRet = Cobj.Count();
        System.out.println("Number of nodes are : "+iRet);
    }
}
