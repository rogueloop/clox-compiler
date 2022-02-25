#include<stdio.h>
#include<stdlib.h>

struct node {
    char item;
    struct node *next;
    struct node *previous; 
}

struct node *head;

void insertAtStart{
    struct node *ptr;   
    char item;  
    ptr = (struct node *)malloc(sizeof(struct node));  
    if(ptr == NULL)  
    {  
        printf("OVERFLOW");  
    }  
    else  
    {  
        printf("Enter Item value");  
        scanf("%c",&item);  
        
    if(head==NULL)  
    {  
        ptr->next = NULL;  
        ptr->prev=NULL;  
        ptr->data=item;  
        head=ptr;  
    }  
    else   
    {  
        ptr->data=item;  
        ptr->prev=NULL;  
        ptr->next = head;  
        head->prev=ptr;  
        head=ptr;  
    }  
  }
}




