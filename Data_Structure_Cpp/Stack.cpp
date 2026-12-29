// Stack of Generic programming

#include<iostream>
using namespace std;

template <class T>
struct node
{
    T Data;
    struct node<T> *next;
};

template <class T>
class Stack
{
    public:
        int iCount;
        struct node<T> *first;

        Stack();
        void Push(T iNo);
        T Pop();
        void Display();
        int Count();
};

template <class T>
Stack<T>::Stack()
{
    cout<<"Stack Object Gets Created Successfully\n";

    this->iCount = 0;
    this->first = NULL;
}

// InsertFirst
template <class T>
void Stack<T>::Push(T iNo)
{
    struct node<T> *newn = NULL;

    newn = new node<T>;

    newn->Data = iNo;
    newn->next = NULL;

    newn->next = first;
    first = newn;

    iCount++;
}

// DeleteFirst
template <class T>
T Stack<T>::Pop()
{
    T iRet = T();
    struct node<T> *temp = NULL;

    if(first == NULL)
    {
        cout<<"Stack is Empty\n";
        return T();
    }
    else
    {
        iRet = first->Data;
        temp = first;

        first = first->next;

        delete temp;

        iCount--;

        return iRet;
    }
}

template <class T>
void Stack<T>::Display()
{
    struct node<T> *temp = NULL;

    temp = first;

    while(temp != NULL)
    {
        cout<<"| "<<temp->Data<<" |"<<endl;
        temp = temp->next;
    }

    cout<<"|_____|\n\n";
}

template <class T>
int Stack<T>::Count()
{
    return iCount;
}

////////////////////////////////////////////////////////////

int main()
{
    Stack<int> *obj = new Stack<int>();
    int iRet = 0;
    
    obj->Push(11);
    obj->Push(21);
    obj->Push(51);
    obj->Push(101);
    obj->Push(111);
    obj->Push(121);

    obj->Display();
    
    iRet = obj->Count();
    cout<<"Number of elements in the stack are : "<<iRet<<endl;

    iRet = obj->Pop();
    cout<<"Removed element is : "<<iRet<<endl;

    obj->Display();
    
    iRet = obj->Count();
    cout<<"Number of elements in the stack are : "<<iRet<<endl;

    return EXIT_SUCCESS;
}
