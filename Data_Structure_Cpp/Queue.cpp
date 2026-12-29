#include <iostream>
using namespace std;

#pragma pack(1)
template <class T>
struct node
{
    T data;
    struct node *next;
};

template <class T>
class Queue
{
    public :
        struct node<T> *first;
        int iCount;

        Queue();                     // Default Constructor 
        void Enqueue(T iNo);
        T Dequeue();
        void Display();
        int Count();
};

template <class T>
Queue<T> :: Queue()  
{
    cout<<"Queue Object gets created successfully\n";

    this->first = NULL;
    this->iCount = 0;
}       
          
template <class T>
void Queue<T> :: Enqueue(T iNo)
{
    struct node<T> *newn = NULL;
    struct node<T> *temp = NULL;

    newn = new node<T>;

    newn -> data = iNo;
    newn -> next = NULL;

    if(first == NULL)
    {
        first = newn;
    }

    else
    {
        temp = first;

        while(temp -> next != NULL)
        {
            temp = temp -> next;
        }

        temp -> next = newn;
    }

    iCount++;
}

template <class T>
T Queue<T> :: Dequeue()
{
    T iRet = T();
    struct node<T> *temp = NULL;

    if(first == NULL)
    {
        cout<<"Queue is empty\n";
        return T();
    }

    else
    {
        iRet = first -> data;

        temp = first;

        first = first -> next;

        delete temp;

        iCount--;

        return iRet;
    }
}

template <class T>
void Queue<T> :: Display()
{
    struct node<T> *temp = NULL;

    cout<<"Elements of the Queue are :\n";

    temp = first;
    while(temp != NULL)
    {
        cout<<temp -> data<<"\n";
        temp = temp -> next;
    }

    cout<<"\n";
}

template <class T>
int Queue<T> :: Count()
{
    return iCount;
}

int main()
{
    Queue<int> *obj = new Queue<int>();
    int iRet = 0;

    obj->Enqueue(11);
    obj->Enqueue(21);
    obj->Enqueue(51);
    obj->Enqueue(101);
    obj->Enqueue(111);
    obj->Enqueue(121);

    obj->Display();
    
    iRet = obj->Count();
    cout<<"Number of elements in the Queue are : "<<iRet<<endl;

    iRet = obj->Dequeue();
    cout<<"Removed element is : "<<iRet<<endl;

    obj->Display();
    
    iRet = obj->Count();
    cout<<"Number of elements in the stack are : "<<iRet<<endl;
    
    return EXIT_SUCCESS;
}
