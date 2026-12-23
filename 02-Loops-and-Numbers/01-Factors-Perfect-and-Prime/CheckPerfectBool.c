
#include<stdio.h>
#include<stdlib.h>
#include<stdbool.h>

bool CheckPerfect(int iNo)
{
    int iCnt=0;
    int iSum=0;
    for( iCnt=1;iCnt<=iNo/2;iCnt++)
    {
        if((iNo % iCnt)==0)
        {
            iSum=iSum+iCnt;
        }
    }
    if(iSum==iNo)
    {
        return true;
    }
    else{
        return false;
    }
}
int main()
{
    int iValue=0;
    bool bRet=0;

    printf("Enter number : \n");
    scanf("%d",&iValue);
    
    bRet=CheckPerfect(iValue);

    if(bRet==true)
    {
        printf("the number is perfect");
    }
    else
    {
        printf("the number is not perfect");
    }

    

    return EXIT_FAILURE;
}

// TIME COMPLEXITY : O(N/2)