public class Backtracking1 {

    public static void printMazePath(int sr , int sc , int er ,int ec ,String s,  int [][] maze){

        if(sr < 0 || sc < 0){
            return;
        }
        if(sr > er || sc > ec){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        if(maze[sr][sc] == 0)return;
        if(maze[sr][sc] == -1) return;

        maze[sr][sc] = -1;

        printMazePath(sr,sc+1,er,ec,s+"R",maze);
        printMazePath(sr+1,sc,er,ec,s+"D",maze);
        printMazePath(sr,sc-1,er,ec,s+"L",maze);
        printMazePath(sr-1,sc,er,ec,s+"U",maze);

        maze[sr][sc] = 1;
    }
    public static void main(String [] args){
        int row = 3;
        int col = 4;

        int [][] maze = {{1,0,1,1},
                        {1,1,1,1},
                        {1,1,0,1}};

        printMazePath(0,0,row-1,col-1,"",maze);
    }
    
}
