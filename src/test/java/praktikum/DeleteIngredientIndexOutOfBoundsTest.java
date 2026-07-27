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
public class DeleteIngredientIndexOutOfBoundsTest {
    protected Burger burger;

    @Mock
    Ingredient ingredientMock;

    private final int invalidIndex;

    public DeleteIngredientIndexOutOfBoundsTest(int index) {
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
    public void removeIngredientWithInvalidIndexShouldThrowException() {
        burger.addIngredient(ingredientMock);
        burger.removeIngredient(invalidIndex);
    }
}
