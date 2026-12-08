class Solution {
public:
    vector<int> maxSlidingWindow(vector<int>& nums, int k) {
        multiset<int>set;
        int n=nums.size();
        for(int i=0;i<k;i++)
        {
            set.insert(nums[i]);
        }
        vector<int>ans;
        ans.push_back(*set.rbegin());
        for(int l=0,r=k;r<n&&l<=n-k;l++,r++)
        {
            set.erase(set.find(nums[l]));
            set.insert(nums[r]);
            ans.push_back(*set.rbegin());   
        }
        return ans;
    }
};