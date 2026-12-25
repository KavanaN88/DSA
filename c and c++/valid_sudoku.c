#include <stdio.h>
#include <stdbool.h>

bool isValidSudoku(char board[9][9]) {

    bool rows[9][9] = {false};
    bool cols[9][9] = {false};
    bool boxes[9][9] = {false};

    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {

            if (board[i][j] == '.')
                continue;

            int num = board[i][j] - '1';

            int boxIndex = (i / 3) * 3 + (j / 3);

            if (rows[i][num] || cols[j][num] || boxes[boxIndex][num]) {
                return false;
            }

            rows[i][num] = true;
            cols[j][num] = true;
            boxes[boxIndex][num] = true;
        }
    }

    return true;
}

int main() {
    char board[9][9];

    printf("Enter the Sudoku board (use . for empty cells):\n");

    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            scanf(" %c", &board[i][j]);
        }
    }

    bool result = isValidSudoku(board);

    if (result)
        printf("Valid Sudoku\n");
    else
        printf("Invalid Sudoku\n");

    return 0;
}
