class Solution 
{
public:
    string intToRoman(int num) 
    {
        int arr[] = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        string arr1[] = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        string sb;
        int length = sizeof(arr) / sizeof(arr[0]);
        for(int i = 0; i < length; i++)
        {
            if(num == 0)
                break;
            while(num >= arr[i])
            {
                sb = sb+arr1[i];
                num -= arr[i];
            }
        }  
        return sb;
    }
};