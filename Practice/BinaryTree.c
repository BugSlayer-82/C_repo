#include <stdio.h>
#include <stdlib.h>

struct Node
{
    int data;
    struct Node *left;
    struct Node *right;
};

struct Node *buildTree(struct Node *root, int data)
{
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node));
    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;
    if (root == NULL)
    {
        root = newNode;
        return root;
    }
    struct Node *currRoot = root;

    while (1)
    {
        if (currRoot->data >= data)
        {
            if (currRoot->left == NULL)
            {
                currRoot->left = newNode;
                break;
            }
            currRoot = currRoot->left;
        }
        else
        {
            if (currRoot->right == NULL)
            {
                currRoot->right = newNode;
                break;
            }
            currRoot = currRoot->right;
        }
    }
    return root;
}
void postOrder(struct Node *root)
{
    if (root == NULL)
    {
        return;
    }
    postOrder(root->left);
    postOrder(root->right);
    printf("%d ", root->data);
}
void inOrder(struct Node *root)
{
    if(root == NULL){
        return;
    }
    inOrder(root->left);
    printf("%d ",root->data);
    inOrder(root->right);
}
void preOrder(struct Node*root){
    if(root==NULL){
        return;
    }
    printf("%d ",root->data);
    preOrder(root->left);
    preOrder(root->right);
}

int main()
{
    struct Node *root = NULL;
    int arr[] = {2, 4, 6, 3, 8, 9, 5, 7, 1};
    int n = sizeof(arr) / sizeof(int);
    for (int i = 0; i < n; i++)
    {
        root = buildTree(root, arr[i]);
    }
    printf("PostOrder ==> ");
    postOrder(root);
    printf("\n");
    printf("InOrder ==> ");
    inOrder(root);
    printf("\n");
    printf("PreOrder ==> ");
    preOrder(root);
    printf("\n");
    
    return 0;
}