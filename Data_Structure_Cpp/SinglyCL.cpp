#include <iostream>
using namespace std;

template <class T>
struct Snode
{
    T data;
    struct Snode<T> *next;
};

template <class T>
class SinglyCL
{
    private:
        struct Snode<T> * first;
        struct Snode<T> * last;
        int iCount;

    public:
        SinglyCL();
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
SinglyCL<T> :: SinglyCL()
{
    cout<<"Inside Constructor of Singly Circular linked list\n";

    this -> first = NULL;
    this -> last = NULL;
    this -> iCount = 0;
}

template <class T>
void SinglyCL<T> :: InsertFirst(T no)
{
    struct Snode<T> * newn = NULL;

    newn = new struct Snode<T>;

    newn -> data = no;
    newn -> next = NULL;

    if((first == NULL) && (last == NULL))
    {
        first = newn;
        last = newn;
    }

    else
    {
        newn -> next = first;
        first = newn;
    }

    last -> next = first;
    iCount++;
}
template <class T>
void SinglyCL<T> :: InsertLast(T no)
{
    struct Snode<T> * newn = NULL;

    newn = new struct Snode<T>;

    newn -> data = no;
    newn -> next = NULL;

    if((first == NULL) && (last == NULL))
    {
        first = newn;
        last = newn;
    }

    else
    {
        last -> next = newn;
        last = newn;
    }

    last -> next = first;
    iCount++;
}

template <class T>
void SinglyCL<T> :: DeleteFirst()
{
    struct Snode<T> * temp = NULL;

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
        temp = first;
        first = first -> next;
        delete temp;
    }

    last -> next = first;
    iCount--;
}

template <class T>
void SinglyCL<T> :: DeleteLast()
{
    struct Snode<T> * temp = NULL;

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
        temp = first;

        while(temp -> next != last)
        {
            temp = temp -> next;
        }

        delete last;
        last = temp;
    }

    last -> next = first;
    iCount--;
}

template <class T>
void SinglyCL<T> :: Display()
{
    struct Snode<T> * temp = NULL;
    cout<<"Elements of the Singly Circular Linked List are \n";

    if((first == NULL) && (last == NULL))
    {
        return;
    }

    temp = first;

    cout<<" -> ";
    do
    {
        cout<<"[ "<<temp -> data<<" ] -> ";
        temp = temp -> next;
    }while(temp != last -> next);

    cout<<"\n";
}

template <class T>
int SinglyCL<T> :: Count()
{
    return this->iCount;
}

template <class T>
void SinglyCL<T> :: InsertAtPos(T no, int iPos)
{
    struct Snode<T> *newn = NULL;
    struct Snode<T> *temp = NULL;

    int iCnt = 0;

    if((iPos < 1) || (iPos > this->iCount+1))
    {
        cout<<"Invalid Position\n";
        return;
    }

    if(iPos == 1)
    {
        this->InsertFirst(no);
    }

    else if(iPos == this->iCount+1)
    {
        this->InsertLast(no);
    }

    else
    {
        newn = new struct Snode<T>;

        newn -> data = no;
        newn -> next = NULL;

        temp = this->first;

        for(iCnt = 1; iCnt < iPos -1; iCnt++)
        {
            temp = temp -> next;
        }

        newn -> next = temp -> next;
        temp -> next = newn;

        iCount++;
    }
}

template <class T>
void SinglyCL<T> :: DeleteAtPos(int iPos)
{
    struct Snode<T> *target = NULL;
    struct Snode<T> *temp = NULL;

    int iCnt = 0;

    if((iPos < 1) || (iPos > this->iCount))
    {
        cout<<"Invalid Position\n";
        return;
    }

    if(iPos == 1)
    {
        this->DeleteFirst();
    }

    else if(iPos == this->iCount)
    {
        this->DeleteLast();
    }

    else
    {
        temp = this->first;

        for(iCnt = 1; iCnt < iPos -1; iCnt++)
        {
            temp = temp -> next;
        }

        target = temp -> next;

        temp -> next = temp -> next -> next;
        delete target;

        iCount--;
    }
}

int main()
{
    SinglyCL<int> sobj;
    int iRet = 0;

    sobj.InsertFirst(51);
    sobj.InsertFirst(21);
    sobj.InsertFirst(11);
    
    sobj.InsertLast(101);
    sobj.InsertLast(111);
    sobj.InsertLast(121);

    sobj.Display();
    iRet = sobj.Count();
    cout<<"Number of nodes are: "<<iRet <<"\n";

    sobj.DeleteFirst();

    sobj.Display();
    iRet = sobj.Count();
    cout<<"Number of nodes are: "<<iRet <<"\n";
    
    sobj.DeleteLast();

    sobj.Display();
    iRet = sobj.Count();
    cout<<"Number of nodes are: "<<iRet <<"\n";

    sobj.InsertAtPos(60,1);

    sobj.Display();
    iRet = sobj.Count();
    cout<<"Number of nodes are: "<<iRet <<"\n";

    sobj.DeleteAtPos(1);

    sobj.Display();
    iRet = sobj.Count();
    cout<<"Number of nodes are: "<<iRet <<"\n";

    return EXIT_SUCCESS;
}
