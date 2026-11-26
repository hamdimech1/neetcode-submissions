class Solution {
    public boolean isValidSudoku(char[][] board) {
          Map<Integer,Integer> mp=new HashMap<>();
        for (int i=0;i<9;i++){

            for (int j=0;j<9;j++){
                char ch=board[i][j];
                if (ch!='.'){
                Integer nm=Character.getNumericValue(ch);

                mp.put(nm, mp.getOrDefault(nm,0)+1);}

            }

            for (Integer k:mp.keySet()){
                if (mp.get(k)!=1){
                    return false;
                }
            }
            mp.clear();

        }
        for (int m=0;m<9;m++){

            for (int n=0;n<9;n++){
                char ch=board[n][m];
                if (ch!='.'){
                    Integer nm=Character.getNumericValue(ch);

                    mp.put(nm, mp.getOrDefault(nm,0)+1);}

            }

            for (Integer k:mp.keySet()){
                if (mp.get(k)!=1){
                    return false;
                }
            }
            mp.clear();

        }

        int k = 0;

        while (k <= 6) {

            int l = 0;

            while (l <= 6) {

                mp.clear();

                int i = k;

                while (i < k + 3) {

                    int j = l;

                    while (j < l + 3) {

                        char ch = board[i][j];

                        if (ch != '.') {

                            int nm = Character.getNumericValue(ch);

                            if (mp.getOrDefault(nm, 0) >= 1) {
                                return false;
                            }

                            mp.put(nm, 1);
                        }

                        j++;
                    }

                    i++;
                }

                l += 3;
            }

            k += 3;
        }

        return true;
  
    }
}
