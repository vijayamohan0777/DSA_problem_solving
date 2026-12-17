class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q=new LinkedList<>();
        int ans=0;
        for(int x: students){
            q.offer(x);
        }
        int n=students.length;
        int i=0;
        int shift=0;
        while(!q.isEmpty() && shift< q.size() && i<n ){
            int stud=q.poll();
            if(sandwiches[i] != stud){
                shift++;
                q.offer(stud);
            }else{
                shift=0;
                i++;
            }
        }

       ans= n-i;
        return ans;
    }
}