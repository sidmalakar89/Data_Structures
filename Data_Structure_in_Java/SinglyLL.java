// Singly Linear Linked List

// Represents a single node of the linked list
class node
{
    public int data;     // Stores the data of the node
    public node next;   // Stores the address of the next node

    // Initializes a new node with the given data
    public node(int iNo)            // parameterized constructor
    {
        this.data = iNo;
        this.next = null;
    }
}

// Implements the operations of a Singly Linear Linked List
class SinglyLLL
{
    public node first;
    public int iCount;

    // Initializes an empty linked list
    public SinglyLLL()
    {
        System.out.println("Object gets Created successfully");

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
            newn.next = first;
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

            while(temp.next != null)
            {
                temp = temp.next;
            }

            newn.next = temp.next;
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

        // Filter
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

            for(i = 1; i < iPos-1; i++)
            {
                temp = temp.next;
            }

            newn.next = temp.next;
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

            first = first.next;

            temp = null;
        }

        iCount--;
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

            while(temp.next.next != null)
            {
                temp = temp.next;
            }

            temp.next = null;
        }

        iCount--;
    }

    // Deletes a node from the specified position
    public void DeleteAtPos(int iPos)
    {
        node target = null;
        node temp = null;
        int i = 0;

        // Filter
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

            for(i = 1; i < iPos-1; i++)
            {
                temp = temp.next;
            }

            target = temp.next;

            temp.next = temp.next.next;

            target = null;

            iCount--;
        }
    }

    // Displays all the elements of the linked list
    public void Display()
    {
        System.out.println("Elements of the Singly Linear Linked List are ");

        node temp = null;

        temp = first;

        while(temp != null)
        {
            System.out.print("[ "+temp.data+" ] -> ");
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

class SinglyLL
{
    public static void main (String A[])
    {
        int iRet = 0;

        SinglyLLL obj = new SinglyLLL();

        obj.InsertFirst(51);
        obj.InsertFirst(21);
        obj.InsertFirst(11);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.InsertLast(101);
        obj.InsertLast(111);
        obj.InsertLast(121);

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

        obj.InsertAtPos(84, 4);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);

        obj.DeleteAtPos(4);

        obj.Display();
        iRet = obj.Count();
        System.out.println("Number of nodes are :"+iRet);
    }
}
