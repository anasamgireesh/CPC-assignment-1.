class Main {
    
    //code with same logic but complex implementation

    // private static int[] overlap(int[][] l1, int[][] l2, int m){
    //     int a = l1.length;
    //     int b = l2.length;
        
    //     int i=0;
    //     int j=0;
        
    //     // total 2 cases
    //     // l1 = [a, b]
    //     // l2 = [c, d]
    //     // case 1 - d>a && d<=b
    //     //     subcase 1 = c>=a
    //     //     subcase 2 = c<a
    //     // case 2 - d>b
    //     //     subcase 1 = c>=a
    //     //     subcase 2 = c<a
        
    //     while(i<a && j<b){
    //         if(l2[j][1] > l1[i][0] && l2[j][1] <= l1[i][1]){
    //             if(l2[j][0] >= l1[i][0]){
    //                 if(l2[j][1] - l2[j][0] >= m){
    //                     return new int[]{l2[j][0], l2[j][0]+m};
    //                 }
    //             }else{
    //                 if(l2[j][1] - l1[i][0] >= m){
    //                     return new int[]{l1[i][0], l1[i][0]+m};
    //                 }
    //             }
    //         }else if(l2[j][1] > l1[i][1]){
    //             if(l2[j][0] >= l1[i][0]){
    //                 if(l1[i][1] - l2[j][0] >= m){
    //                     return new int[]{l2[j][0], l2[j][0]+m};
    //                 }
    //             }else{
    //                 if(l1[i][1] - l1[i][0] >= m){
    //                     return new int[]{l1[i][0], l1[i][0]+m};
    //                 }
    //             }
    //         }
    //         if(l1[i][1] > l2[j][1]){
    //             j++;
    //         }else if(l1[i][1] < l2[j][1]){
    //             i++;
    //         }else{
    //             i++;
    //             j++;
    //         }
    //     }
        
    //     return new int[]{-1, -1};
    // }

    //code with same logic as above but with simplier implementation
    private static int[] overlap(int[][] l1, int[][] l2, int m){
        int a = l1.length;
        int b = l2.length;
        
        int i=0;
        int j=0;        
        while(i<a && j<b){            
            int start = Math.max(l1[i][0], l2[j][0]);
            int end = Math.min(l1[i][1], l2[j][1]);
            
            if(end - start >= m){
                return new int[]{start, start+m};
            }
            
            if(l1[i][1] > l2[j][1]){
                j++;
            }else if(l1[i][1] < l2[j][1]){
                i++;
            }else{
                i++;
                j++;
            }
        }        
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int m = 10;
        int[][] l1 = {{15, 50}, {60, 120}};
        int[][] l2 = {{0, 15}, {15,20}};
        
        int[] answer = overlap(l1, l2, m);
        
        System.out.print(answer[0] + " " + answer[1]);
    }
}