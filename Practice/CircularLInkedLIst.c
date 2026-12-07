#include <stdio.h>
#include <stdlib.h>

void addFirst(int data);
void addLast(int data);
void deleteFirst();
void deleteLast();
void printList();

struct Node
{
    int data;
    struct Node *next;
};

struct Node *head = NULL;
struct Node *tail = NULL;
int main()
{
    addFirst(30);
    addFirst(20);
    addFirst(10);
    addLast(40);
    addLast(50);
    addLast(70);
    printList();
    deleteFirst();
    deleteFirst();
    deleteLast();
    deleteLast();
    printList();

    return 0;
}

/* Add First */
void addFirst(int data)
{
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node));
    newNode->data = data;
    if (head == NULL)
    {
        head = tail = newNode;
        head->next = head;
        return;
    }
    newNode->next = head;
    head = newNode;
    tail-> next = head;
}

/* Add Last */
void addLast(int data)
{
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node));
    newNode->data = data;
    if (head == NULL)
    {
        head = tail = newNode;
        head->next = head;
        return;
    }
  tail->next = newNode;
  tail = newNode;
  tail->next = head;
}

/* Delete first node */
void deleteFirst()
{
    if (head == NULL)
    {
        printf("List is empty ...!\n");
        return;
    }
    if (head ==  tail)
    {
        free(head);
        free(tail);
        head = tail = NULL;
        return;
    }
    struct Node *temp = head;
    head = head->next;
    tail->next = head;
    free(temp);
}

/* Delete last Node */
void deleteLast()
{
    if (head == NULL)
    {
        printf("List is empty ..!\n");
        return;
    }
    if(head == tail){
        free(head);
        free(tail);
        head = tail = NULL;
        return;
    }
    struct Node * currNode = head;
    struct Node * temp = tail;
    while(currNode->next != tail){
        currNode = currNode-> next;
    }
    tail = currNode;
    tail->next = head;
    free(temp);
}

/* Print List */
void printList()
{
    if (head == NULL)
    {
        printf("NULL \n");
        return;
    }
    struct Node *currNode = head;
    do
    {
        printf("%d -> ", currNode->data);
        currNode = currNode->next;
    } while (currNode != head);
    printf("%d \n", currNode->data);
}