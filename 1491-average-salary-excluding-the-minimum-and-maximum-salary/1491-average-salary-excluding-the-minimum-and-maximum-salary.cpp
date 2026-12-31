class Solution {
public:
    double average(vector<int>& salary) 
    {
        int n=salary.size();
        sort(salary.begin(),salary.end());
        double avg=0;
        double count=0;
        for(int i=1;i<(n-1);i++){

            avg=avg+salary[i];
            count++;
        } 
        return avg/count;  
    }
};