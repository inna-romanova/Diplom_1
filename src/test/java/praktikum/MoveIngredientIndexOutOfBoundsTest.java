package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.mockito.Mock;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class MoveIngredientIndexOutOfBoundsTest {
    protected Burger burger;
    @Mock
    Ingredient firstIngredientMock, secondIngredientMock;

    private final int invalidIndex;

    public MoveIngredientIndexOutOfBoundsTest(int index) {
        this.invalidIndex = index;
    }

    @Parameters(name = "Индекс ингредиента: {0}")
    public static Collection<Integer> data() {
        return Arrays.asList(-1, 10);
    }

    @Before
    public void setBurger() {
        burger = new Burger();
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void moveIngredientToInvalidIndexShouldThrowException() {
        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);

        burger.moveIngredient(0, invalidIndex);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void moveIngredientFromInvalidIndexShouldThrowException() {
        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);

        burger.moveIngredient(invalidIndex,0);
    }
}
