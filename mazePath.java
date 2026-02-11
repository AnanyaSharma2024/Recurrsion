public class mazePath {
    public static void main(String[] args) {
        int n = 3;//rows
        int m = 3;//columns
        mazePath(0, 0, n - 1, m - 1,"");
    }
    //cr is current row
    //cc is current column  
    //er is end row
    //ec is end column
    public static void mazePath(int cr, int cc, int er, int ec,String ans){
        if(er == cr && cc == ec){// base case: when we reach the end cell
            System.out.println(ans);
            return;
        }
        if(cr > er || cc > ec){// when we cross the boundary of the maze
            return;// invalid case
        }
        mazePath(cr + 1, cc, er, ec, ans + "V");// vertical move
        mazePath(cr, cc + 1, er, ec, ans + "H");//   horizontal move
    }
}
