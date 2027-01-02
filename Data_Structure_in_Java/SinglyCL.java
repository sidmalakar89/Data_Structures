// Represents a single node of the linked list
class node
{
    public int data;
    public node next;

    // Initializes a new node with the given data
    public node(int iNo)
    {
        this.data = iNo;
        this.next = null;
    }
}

// Implements the operations of a Singly Circular Linked List
class SinglyCL
{
    public node first;
    public node last;
    public int iCount;

    // Initializes an empty circular linked list
    public SinglyCL()
    {
        System.out.println("Object gets created successfully for Singly Circular Linked list");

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
            newn.next = first;
            first = newn;
        }

        // Maintains the circular connection between the last and first nodes
        last.next = first;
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
            last.next = newn;
            last = newn;
        }

        // Maintains the circular connection between the last and first nodes
        last.next = first;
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

            // Adjusts links to insert the new node
            newn.next = temp.next;
            temp.next = newn;

            last.next = first;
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

            first = first.next;

            temp = null;

            // Updates the circular connection after deletion
            last.next = first;
            iCount--;
        }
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

            // Traverses to the second-last node
            while(temp.next != last)
            {
                temp = temp.next;
            }

            // Updates the last node after deletion
            last = null;
            last = temp;
        }

        last.next = first;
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

            // Removes the target node by adjusting links
            target = temp.next;
            temp.next = temp.next.next;
            target = null;

            last.next = first;
            iCount--;
        }
    }

    // Displays all elements of the circular linked list
    public void Display()
    {
        System.out.println("Elements of the linked list are");

        if((first == null) && (last == null))
        {
            return;
        }

        // Traverses the list until it reaches the first node again
        do
        {
            System.out.print("| "+first.data+" | -> ");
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

// Contains the main method to execute the circular linked list operations
public class SinglyCL1
{
    public static void main (String A[])
    {
        int iRet = 0;

        SinglyCL obj = new SinglyCL();

        obj.InsertFirst(79);
        obj.InsertFirst(59);
        obj.InsertFirst(39);
        obj.InsertFirst(29);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);

        obj.InsertLast(151);
        obj.InsertLast(251);
        obj.InsertLast(351);
        obj.InsertLast(451);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);

        obj.InsertAtPos(199, 6);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);

        obj.DeleteFirst();

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);

        obj.DeleteLast();

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);

        obj.DeleteAtPos(5);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are : "+iRet);
    }
}
