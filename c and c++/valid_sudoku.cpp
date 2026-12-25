#include <iostream>
#include <vector>
using namespace std;

class Solution {
    public:
    bool isValidSudoku(vector<vector<char>> & board) {
        bool rows[9][9] = {};
        bool cols[9][9] = {};
        bool boxes[9][9] = {};

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                if(board[i][j] == '.')
                    continue;

                int num = board[i][j] - '1';
                int boxIndex = (i / 3) * 3 + (j / 3);
                if(rows[i][num] || cols[j][num] || boxes[boxIndex][num]){
                    return false;
                }
                rows[i][num] = true;
                cols[j][num] = true;
                boxes[boxIndex][num] = true;
            }
        }
        return true;
    }
};
int main() {
    vector<vector<char>> board(9, vector<char>(9));
    cout << "Enter the sudoku board (use . for empty cells) : \n";
    for(int i = 0; i < 9; i++) {
        for(int j = 0; j < 9; j++) {
            cin >> board[i][j];
        }
    }
    Solution obj;
    bool result = obj.isValidSudoku(board);
    if(result == true) {
        cout << "Valid Sudoku" << endl;
    }
    else{
        cout << "Invalid Sudoku" << endl;
    }
    return 0;
}
