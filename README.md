# Java_Sudoku-Solver
This simply has one file, that solves a sudoku board upon running the code.

<h1> The Functions</h1>

<h2> printSudoku</h2>

  <p> Takes in the board, and prints it</p>

<h2> find_empty </h2>

  <p> Takes in the board, and return an integer array of <strong> row, pos </strong> 
      where the next empty slot is in the board.</p>
  <p> If there is no empty slot, <strong> returns null</strong></p>

<h2> isValid </h2>

<p> Takes in the board, row index, column index, and number you'd like to place and...</p>
<p> Sees if you can validly place the number in the given:</p>
<ul>
  <li> Row </li>
  <li> Column </li>
  <li> 3x3 Box </li>
</ul>

<h2> solve </h2>

<p> Takes in the board, and solves it using recursive backtracking </p>
