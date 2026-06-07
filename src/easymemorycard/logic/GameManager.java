package easymemorycard.logic;

import java.util.ArrayList;
import java.util.Random;
import model.Card;

public class GameManager {

    private ArrayList<Card> cards = new ArrayList<Card>();
    private int firstIndex = -1;
    private int secondIndex = -1;
    private int wrongCount = 0;

    public GameManager() {
        createCards();
        shuffleCards();
    }

    private void createCards() {
        for (int i = 1; i <= 4; i++) {
            cards.add(new Card(i));
            cards.add(new Card(i));
        }
    }

    private void shuffleCards() {
        Random random = new Random();

        for (int i = 0; i < cards.size(); i++) {
            int randomIndex = random.nextInt(cards.size());

            Card temp = cards.get(i);
            cards.set(i, cards.get(randomIndex));
            cards.set(randomIndex, temp);
        }
    }

    public boolean selectCard(int index) {

        if (cards.get(index).isMatched()) {
            return false;
        }

        if (index == firstIndex) {
            return false;
        }

        if (firstIndex == -1) {
            firstIndex = index;
        } else {
            secondIndex = index;
        }

        return true;
    }

    public boolean twoCardsSelected() {
        return firstIndex != -1 && secondIndex != -1;
    }

    public boolean isMatch() {
        Card firstCard = cards.get(firstIndex);
        Card secondCard = cards.get(secondIndex);

        if (firstCard.getId() == secondCard.getId()) {
            firstCard.setMatched(true);
            secondCard.setMatched(true);
            return true;
        } else {
            wrongCount++;
            return false;
        }
    }

    public void clearSelection() {
        firstIndex = -1;
        secondIndex = -1;
    }

    public boolean isGameFinished() {
        for (Card card : cards) {
            if (!card.isMatched()) {
                return false;
            }
        }

        return true;
    }

    public int calculateScore() {
        int score = 100 - wrongCount * 10;

        if (score < 0) {
            score = 0;
        }

        return score;
    }

    public int getCardId(int index) {
        return cards.get(index).getId();
    }

    public int getFirstIndex() {
        return firstIndex;
    }

    public int getSecondIndex() {
        return secondIndex;
    }

    public int getWrongCount() {
        return wrongCount;
    }
}