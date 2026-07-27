package praktikum;

import net.datafaker.Faker;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collection;
import java.util.Random;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerPriceTest {
    public static final float DELTA = 0.01F;
    private static final int MIN_BUN_PRICE = 50;
    private static final int MAX_BUN_PRICE = 500;
    private static final int MIN_INGREDIENT_PRICE = 10;
    private static final int MAX_INGREDIENT_PRICE = 300;

    private static final Faker faker = new Faker(new Random(42));

    @Mock
    private Bun bunMock;

    private final int ingredientCount;

    public BurgerPriceTest(int ingredientCount) {
        this.ingredientCount = ingredientCount;
    }

    @Parameters(name = "Количество ингредиентов: {0}")
    public static Collection<Integer> data() {
        return Arrays.asList(0, 1, 4);
    }

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void getPriceTest() {
        Burger burger = new Burger();

        float bunPrice = generateRandomPrice(MIN_BUN_PRICE, MAX_BUN_PRICE);

        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);

        burger.setBuns(bunMock);

        float expectedIngredientsPrice = 0.0F;

        for (int i = 0; i < ingredientCount; i++) {
            Ingredient dynamicIngredientMock = Mockito.mock(Ingredient.class);

            float ingredientPrice = generateRandomPrice(MIN_INGREDIENT_PRICE, MAX_INGREDIENT_PRICE);
            Mockito.when(dynamicIngredientMock.getPrice()).thenReturn(ingredientPrice);

            burger.addIngredient(dynamicIngredientMock);
            expectedIngredientsPrice += ingredientPrice;
        }

        float expectedBurgerPrice = (bunPrice * 2) + expectedIngredientsPrice;
        float actualBurgerPrice = burger.getPrice();

        assertEquals("Цена бургера не совпадает для количества ингредиентов: " + ingredientCount,
                expectedBurgerPrice, actualBurgerPrice, DELTA);
    }

    private float generateRandomPrice(int min, int max) {
        return (float) faker.number().randomDouble(2, min, max);
    }
}
