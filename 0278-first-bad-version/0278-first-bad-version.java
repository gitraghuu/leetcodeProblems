/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) 
    {
         int left = 1;
         int right = n;
         while(left <= right)
         {
            int mid = left + (right - left) / 2;
            if(isBadVersion(mid))
            {
                right = mid - 1;
            }
            else
                left = mid + 1;
         }
        return left;
    }
}
//  0    1    2    3   4   5   6   7   8   9
// good good good bad bad bad bad bad bad bad 
//  l         r    l  
//            mid  l
//                mid