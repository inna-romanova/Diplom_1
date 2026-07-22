package praktikum;
import net.datafaker.Faker;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    public static final Faker faker = new Faker();

    public static final float DELTA = 0.01F;

    protected Burger burger;
    @Mock
    Bun bunMock;
    @Mock
    Ingredient ingredientMock1, ingredientMock2;

    @Before
    public void setBurger() {
        burger = new Burger();
    }

    @Test
    public void setBunsTest() {
        burger.setBuns(bunMock);
        assertEquals("Булочка не засеталась в бургер", bunMock, burger.bun);
    }

    @Test
    public void addIngredientTest() {
        burger.addIngredient(ingredientMock1);
        assertTrue("В бургер не добавился нужный ингредиент", burger.ingredients.contains(ingredientMock1));
    }

    @Test
    public void removeIngredientTest() {
        int expectedListSize = 1;
        int index = 0;

        burger.addIngredient(ingredientMock1);
        assertTrue("Ингредиент не добавился в бургер", burger.ingredients.contains(ingredientMock1));
        assertEquals("Количество ингредиентов не совпадает", expectedListSize, burger.ingredients.size());

        burger.removeIngredient(index);
        assertFalse("Ингредиент не был удален", burger.ingredients.contains(ingredientMock1));
    }

    @Test
    public void moveIngredinetTest() {
        int expectedListSize = 2;

        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        assertEquals("Количество ингредиентов не совпадает", expectedListSize, burger.ingredients.size());

        burger.moveIngredient(0, 1);
        assertEquals("Ожидался ingredientMock1 на позиции 1", ingredientMock1, burger.ingredients.get(1));
        assertEquals("Ожидался ingredientMock2 на позиции 0", ingredientMock2, burger.ingredients.get(0));
    }

    @Test
    public void getPriceTest() {
        List<Integer> ingredientCases = Arrays.asList(0, 1, 4);

        for (int count : ingredientCases) {
            burger = new Burger();

            float bunPrice = (float) faker.number().randomDouble(2, 50, 500);
            Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
            burger.setBuns(bunMock);

            float expectedIngredientsPrice = 0.0F;

            for (int i = 0; i < count; i++) {
                Ingredient dynamicIngredientMock = Mockito.mock(Ingredient.class);

                float ingredientPrice = (float) faker.number().randomDouble(2, 10, 300);
                Mockito.when(dynamicIngredientMock.getPrice()).thenReturn(ingredientPrice);

                burger.addIngredient(dynamicIngredientMock);
                expectedIngredientsPrice += ingredientPrice;
            }

            float expectedBurgerPrice = (bunPrice * 2) + expectedIngredientsPrice;
            float actualBurgerPrice = burger.getPrice();

            assertEquals("Цена бургера не совпадает для количества ингредиентов: " + count,
                    expectedBurgerPrice, actualBurgerPrice, DELTA);
        }
    }

    @Test
    public void getReceiptTest() {
        for (IngredientType type : IngredientType.values()) {
            burger = new Burger();

            float bunPrice = (float) faker.number().randomDouble(2, 50, 500);
            String bunName = faker.food().ingredient() + " Bun";

            float ingredientPrice = (float) faker.number().randomDouble(2, 10, 300);
            String ingredientName = faker.food().ingredient();

            float expectedBurgerPrice = (bunPrice * 2) + ingredientPrice;

            burger.setBuns(bunMock);
            burger.addIngredient(ingredientMock1);

            String expectedReceipt =
                    String.format("(==== %s ====)%n", bunName)
                            + String.format("= %s %s =%n", type.toString().toLowerCase(), ingredientName)
                            + String.format("(==== %s ====)%n", bunName)
                            + String.format("%nPrice: %f%n", expectedBurgerPrice);

            Mockito.when(bunMock.getName()).thenReturn(bunName);
            Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);

            Mockito.when(ingredientMock1.getName()).thenReturn(ingredientName);
            Mockito.when(ingredientMock1.getPrice()).thenReturn(ingredientPrice);
            Mockito.when(ingredientMock1.getType()).thenReturn(type); // Внедряем параметризованный тип

            assertEquals("Чеки не совпадают для типа ингредиента: " + type, expectedReceipt, burger.getReceipt());
        }
    }
}
