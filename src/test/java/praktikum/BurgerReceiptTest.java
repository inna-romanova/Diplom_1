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
public class BurgerReceiptTest {

    private static final int MIN_BUN_PRICE = 50;
    private static final int MAX_BUN_PRICE = 500;
    private static final int MIN_INGREDIENT_PRICE = 10;
    private static final int MAX_INGREDIENT_PRICE = 300;
    private static final String BUN_NAME_SUFFIX = " Bun";

    private static final Faker faker = new Faker(new Random(42));

    @Mock
    private Bun bunMock;
    @Mock
    private Ingredient ingredientMock;

    private final IngredientType ingredientType;

    public BurgerReceiptTest(IngredientType ingredientType) {
        this.ingredientType = ingredientType;
    }

    @Parameters(name = "Тип ингредиента: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {IngredientType.SAUCE},
                {IngredientType.FILLING}
        });
    }

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void getReceiptShouldReturnCorrectFormatForEveryType() {
        Burger burger = new Burger();

        float bunPrice = generateRandomPrice(MIN_BUN_PRICE, MAX_BUN_PRICE);
        String bunName = generateRandomBunName();
        float ingredientPrice = generateRandomPrice(MIN_INGREDIENT_PRICE, MAX_INGREDIENT_PRICE);
        String ingredientName = faker.food().ingredient();
        float expectedBurgerPrice = (bunPrice * 2) + ingredientPrice;

        Mockito.when(bunMock.getName()).thenReturn(bunName);
        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
        Mockito.when(ingredientMock.getName()).thenReturn(ingredientName);
        Mockito.when(ingredientMock.getPrice()).thenReturn(ingredientPrice);
        Mockito.when(ingredientMock.getType()).thenReturn(ingredientType);

        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        String expectedReceipt = String.format("(==== %s ====)%n", bunName) +
                String.format("= %s %s =%n", ingredientType.toString().toLowerCase(), ingredientName) +
                String.format("(==== %s ====)%n", bunName) +
                String.format("%nPrice: %f%n", expectedBurgerPrice);

        String actualReceipt = burger.getReceipt();

        assertEquals("Чек сформирован некорректно для типа: " + ingredientType, expectedReceipt, actualReceipt);
    }

    private float generateRandomPrice(int min, int max) {
        return (float) faker.number().randomDouble(2, min, max);
    }

    private String generateRandomBunName() {
        return faker.food().ingredient() + BUN_NAME_SUFFIX;
    }
}

