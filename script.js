const JAVA_WORDS = ["interface", "inheritance", "polymorphism", "encapsulation", "bytecode", "object", "method", "class"];
const PYTHON_WORDS = ["dictionary", "tuple", "lambda", "decorator", "iterator", "list", "module", "syntax"];

const STAGES = [
    "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n=========",
    "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
    "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
    "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
    "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
    "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
    "  +---+\n  |   |\n      |\n      |\n      |\n      |\n========="
];

let gameState = {
    word: "",
    display: [],
    guessed: [],
    lives: 6,
    language: "Java",
    difficulty: "Medium",
    history: JSON.parse(localStorage.getItem('hangmanHistory')) || [],
    highScore: localStorage.getItem('hangmanHighScore') || 0
};

function showScreen(id) {
    document.querySelectorAll('.screen').forEach(s => s.classList.add('hidden'));
    document.getElementById(id).classList.remove('hidden');
}

function initGame() {
    const lang = document.getElementById('language-select').value;
    const diff = document.getElementById('difficulty-select').value;
    
    const list = lang === "Java" ? JAVA_WORDS : PYTHON_WORDS;
    gameState.word = list[Math.floor(Math.random() * list.length)];
    gameState.display = Array(gameState.word.length).fill("_");
    gameState.guessed = [];
    gameState.language = lang;
    
    switch(diff) {
        case "Easy": gameState.lives = 8; break;
        case "Hard": gameState.lives = 4; break;
        default: gameState.lives = 6;
    }

    showScreen('game-screen');
    updateUI();
    document.getElementById('encouragement-msg').innerText = "You can do it!";
    document.getElementById('word-info').innerText = `Hint: A common ${lang} keyword.`;
}

function updateUI() {
    document.getElementById('word-display').innerText = gameState.display.join(" ");
    document.getElementById('lives-display').innerText = `Lives: ${gameState.lives}`;
    document.getElementById('guessed-letters').innerText = `Guessed: ${gameState.guessed.join(", ")}`;
    
    const stageIndex = Math.min(gameState.lives, 6);
    document.getElementById('hangman-drawing').innerText = STAGES[stageIndex];

    if (gameState.lives <= 2 && gameState.lives > 0) {
        document.getElementById('encouragement-msg').innerText = "Cheer up man, you can solve easily!";
    }
}

function handleGuess() {
    const input = document.getElementById('letter-input');
    const char = input.value.toLowerCase();
    input.value = "";
    input.focus();

    if (!char || !/[a-z]/.test(char) || gameState.guessed.includes(char)) return;

    gameState.guessed.push(char);

    if (gameState.word.includes(char)) {
        for (let i = 0; i < gameState.word.length; i++) {
            if (gameState.word[i] === char) gameState.display[i] = char;
        }
    } else {
        gameState.lives--;
    }

    updateUI();
    checkGameOver();
}

function checkGameOver() {
    if (!gameState.display.includes("_")) {
        endGame(true);
    } else if (gameState.lives <= 0) {
        endGame(false);
    }
}

function endGame(won) {
    const msg = won ? `Congrats! You won! Word: ${gameState.word.toUpperCase()}` : 
                      `Ok, try again. The word was ${gameState.word.toUpperCase()}`;
    
    if (won) {
        gameState.highScore++;
        localStorage.setItem('hangmanHighScore', gameState.highScore);
    }

    const record = `[${won ? 'WIN' : 'LOSS'}] ${gameState.language} - Word: ${gameState.word.toUpperCase()}`;
    gameState.history.push(record);
    localStorage.setItem('hangmanHistory', JSON.stringify(gameState.history));

    alert(msg);
    showScreen('menu-screen');
}

function exitGame() {
    if (confirm("Are you sure you want to exit?")) {
        window.close();
        // Fallback if window.close() is blocked by browser
        alert("Please close this tab to exit.");
    }
}

function showHistory() {
    const list = document.getElementById('history-list');
    list.innerHTML = gameState.history.length ? 
        gameState.history.map(item => `<div>${item}</div>`).reverse().join("") : 
        "No games played yet.";
    showScreen('history-screen');
}

function showHighScore() {
    alert(`Your High Score: ${gameState.highScore} wins!`);
}

function resetData() {
    if (confirm("Reset all history and scores?")) {
        localStorage.clear();
        gameState.history = [];
        gameState.highScore = 0;
        alert("Data cleared.");
    }
}

// Listen for Enter key
document.getElementById('letter-input')?.addEventListener('keypress', (e) => {
    if (e.key === 'Enter') handleGuess();
});