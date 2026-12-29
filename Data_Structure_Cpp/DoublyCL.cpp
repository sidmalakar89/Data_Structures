#include <iostream>
using namespace std;

template <class T>
struct Dnode
{
    T data;
    struct Dnode<T> *next;
    struct Dnode<T> *prev;
};

template <class T>
class DoublyCL
{
    private:
        struct Dnode<T> * first;
        struct Dnode<T> * last;
        int iCount;
    
    public:
        DoublyCL();
        void InsertFirst(T no);
        void InsertLast(T no);
        void DeleteFirst();
        void DeleteLast();
        void Display();
        int Count();
        void InsertAtPos(T no, int iPos);
        void DeleteAtPos(int iPos);
};

template <class T>
DoublyCL<T> :: DoublyCL()
{
    cout<<"Inside Constructor of Doubly Circular linked list\n";

    this -> first = NULL;
    this -> last = NULL;
    this -> iCount = 0;
}

template <class T>
void DoublyCL<T> ::  InsertFirst(T no)
{
    struct Dnode<T> *newn = NULL;

    newn = new struct Dnode<T>;

    newn -> data = no;
    newn -> next = NULL;
    newn -> prev = NULL;

    if((first == NULL) && (last == NULL))
    {
        first = newn;
        last = newn;
    }

    else
    {
        newn -> next = first;
        first -> prev = newn;

        first = newn;
    }

    last -> next = first;
    first -> prev = last;

    iCount++;
}

template <class T>
void DoublyCL<T> :: InsertLast(T no)
{
    struct Dnode<T> *newn = NULL;

    newn = new struct Dnode<T>;

    newn -> data = no;
    newn -> next = NULL;
    newn -> prev = NULL;

    if((first == NULL) && (last == NULL))
    {
        first = newn;
        last = newn;
    }

    else
    {
        last -> next = newn;
        newn -> prev = last;

        last = newn;
    }

    last -> next = first;
    first -> prev = last;

    iCount++;
}

template <class T>
void DoublyCL<T> :: DeleteFirst()
{
    if((first == NULL) && (last == NULL))
    {
        return;
    }

    else if(first == last)
    {
        delete first;

        first = NULL;
        last = NULL;
    }

    else
    {
        first = first -> next;
        delete first -> prev;

        first -> prev = last;
        last -> next = first;
    }

    iCount--;
}

template <class T>
void DoublyCL<T> :: DeleteLast()
{
    if((first == NULL) && (last == NULL))
    {
        return;
    }

    else if(first == last)
    {
        delete first;

        first = NULL;
        last = NULL;
    }

    else
    {
        last = last -> prev;
        delete last -> next;

        first -> prev = last;
        last -> next = first;
    }

    iCount--;
}

template <class T>
void DoublyCL<T> :: Display()
{
    cout<<"Elements of the Doubly Circular Linked list are\n";

    if((first == NULL) && (last == NULL))
    {
        return;
    }   

    struct Dnode<T> * temp = first;

    cout<<" <=> ";
    do
    {
        cout<<"[ "<<temp -> data<<" ] <=> ";
        temp = temp -> next;
    }while(temp != last -> next);

    cout<<"\n";
}

template <class T>
int DoublyCL<T> :: Count()
{
    return iCount;
}

template <class T>
void DoublyCL<T> :: InsertAtPos(T no, int iPos)
{
    struct Dnode<T> * temp = NULL;
    struct Dnode<T> * newn  = NULL;

    int iCnt = 0;

    if((iPos < 1) || (iPos > iCount+1))
    {
        cout<<"Invalid Position\n";
        return;
    }

    if(iPos == 1)
    {
        InsertFirst(no);
    }

    else if(iPos == iCount+1)
    {
        InsertLast(no);
    }

    else
    {
        newn = new struct Dnode<T>;

        newn -> data = no;
        newn -> next = NULL;
        newn -> prev = NULL;

        temp = first;

        for(iCnt = 1; iCnt < iPos - 1; iCnt++)
        {
            temp = temp -> next;
        }

        newn -> next = temp -> next;
        temp -> next -> prev = newn;

        temp -> next = newn;
        newn -> prev = temp;

        iCount++;
    }
}

template <class T>
void DoublyCL<T> :: DeleteAtPos(int iPos)
{
    struct Dnode<T> * target = NULL;
    struct Dnode<T> * temp  = NULL;

    int iCnt = 0;

    if((iPos < 1) || (iPos > iCount))
    {
        cout<<"Invalid Position\n";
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

        for(iCnt = 1; iCnt < iPos - 1; iCnt++)
        {
            temp = temp -> next;
        }

        target = temp -> next;

        temp -> next = target -> next;
        temp -> next -> prev = temp;

        delete target;

        iCount--;
    }
}

int main()
{
    DoublyCL<int> dobj;
    int iRet = 0;

    dobj.InsertFirst(51);
    dobj.InsertFirst(21);
    dobj.InsertFirst(11);
    
    dobj.InsertLast(101);
    dobj.InsertLast(111);
    dobj.InsertLast(121);

    dobj.Display();
    iRet = dobj.Count();
    cout<<"Number of elements are : "<<iRet<<"\n";
    
    dobj.InsertAtPos(105,5);

    dobj.Display();
    iRet = dobj.Count();
    cout<<"Number of elements are : "<<iRet<<"\n";

    dobj.DeleteAtPos(5);

    dobj.Display();
    iRet = dobj.Count();
    cout<<"Number of elements are : "<<iRet<<"\n";

    dobj.DeleteFirst();

    dobj.Display();
    iRet = dobj.Count();
    cout<<"Number of elements are : "<<iRet<<"\n";

    dobj.DeleteLast();

    dobj.Display();
    iRet = dobj.Count();
    cout<<"Number of elements are : "<<iRet<<"\n";

    return EXIT_SUCCESS;
}
