class Solution {
public:
    int finalValueAfterOperations(vector<string>& operations) 
    {
        int fin = 0;
        for(int i = 0; i < operations.size(); i++)
        {
            if(operations[i] == "X++")
                fin++;
            else if(operations[i] == "++X")
                ++fin;
            else if(operations[i] == "X--")
                fin--;
            else if(operations[i] == "--X")
                --fin;
        }
        return fin;
    }
};