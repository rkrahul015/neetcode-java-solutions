class Solution {
    private boolean isRowValid(char[] row) {
        boolean[] bool = new boolean[10];
        for(char ch: row) {
            if(ch == '.'){
                continue;
            }
            int num = ch -'0';
            if(bool[num]){
                return false;
            }
            bool[num] = true;
        }
        return true;
    }
    private boolean isColValid(char[][] board, int j) {
        boolean[] bool = new boolean[10];
        for(int i=0; i<9; i++) {
            char ch = board[i][j];
            if(ch == '.'){
                continue;
            }
            int num = ch -'0';
            if(bool[num]){
                return false;
            }
            bool[num] = true;
        }
        return true;
    }
    private boolean isBoxValid(char[][] board, int boxNum) {
        int row = 3*(boxNum/3);
        int col = 3*(boxNum%3);
        boolean[] bool = new boolean[10];
        for(int i=row; i<= row+2; i++) {
            for(int j= col; j<=col+2; j++) {
                char ch = board[i][j];
                if(ch == '.'){
                    continue;
                }
                int num = ch -'0';
                if(bool[num]){
                    return false;
                }
                bool[num] = true;
            }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        
        for(int i=0; i<9; i++) {
            // Row validatiomn Check
            if(!isRowValid(board[i])){
                return false;
            }

            //Column vcalidation check
            if(!isColValid(board, i)){
                return false;
            }
        }
        //Bov validation check
        for(int i=0; i<9; i++){
            if(!isBoxValid(board, i)){
                return false;
            }
        }
        return true;
        
    }
}
