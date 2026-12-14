class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer,Set<Character>> rowMap = new HashMap<>();
        Map<Integer,Set<Character>> colMap = new HashMap<>();
        Map<String,Set<Character>> sqrMap = new HashMap<>();

        int m = board.length;
        int n = board[0].length;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                char c = board[i][j];

                if(c == '.')
                    continue;

                String sqrKey = i/3 + "," + j/3;

                if((rowMap.computeIfAbsent(i, k -> new HashSet<>()).contains(c)) || 
                (colMap.computeIfAbsent(j, k -> new HashSet<>()).contains(c)) || (sqrMap.computeIfAbsent(sqrKey, k -> new HashSet<>()).contains(c)))
                    return false;

                rowMap.get(i).add(c);
                colMap.get(j).add(c);
                sqrMap.get(sqrKey).add(c);
            }
        }
        return true;
    }
}
