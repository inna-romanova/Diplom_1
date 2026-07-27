package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    protected Burger burger;
    @Mock
    Bun bunMock;
    @Mock
    Ingredient firstIngredientMock, secondIngredientMock;

    @Before
    public void setBurger() {
        burger = new Burger();
    }

    @Test
    public void setBunsShouldSetBuns() {
        burger.setBuns(bunMock);
        assertEquals("Булочка не засеталась в бургер", bunMock, burger.bun);
    }

    @Test
    public void addIngredientShouldIncreaseIngredientCount() {
        burger.addIngredient(firstIngredientMock);
        int expectedListSize = 1;
        assertEquals("Количество ингредиентов не увеличилось после добавления", expectedListSize, burger.ingredients.size());
    }

    @Test
    public void addIngredientShouldContainAddedIngredient() {
        burger.addIngredient(firstIngredientMock);
        assertTrue("В бургер не добавился нужный ингредиент", burger.ingredients.contains(firstIngredientMock));
    }

    @Test
    public void removeIngredientShouldDecreaseIngredientsCount() {
        burger.addIngredient(firstIngredientMock);
        int index = 0;
        int expectedListSize = 0;

        burger.removeIngredient(index);
        assertEquals("Количество ингредиентов не уменьшилось после удаления", expectedListSize, burger.ingredients.size());
    }

    @Test
    public void moveIngredientShouldChangeIngredientOrder() {

        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);

        burger.moveIngredient(0, 1);
        assertEquals("Ожидался ingredientMock1 на позиции 1", firstIngredientMock, burger.ingredients.get(1));
    }
}
