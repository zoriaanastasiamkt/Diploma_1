import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertEquals;
import praktikum.Burger;
import praktikum.Bun;
import praktikum.Ingredient;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private final String testName;
    private final float bunPrice;
    private final float[] ingredientPrices;
    private final float expectedPrice;

    public BurgerPriceParameterizedTest(String testName, float bunPrice, float[] ingredientPrices, float expectedPrice) {
        this.testName = testName;
        this.bunPrice = bunPrice;
        this.ingredientPrices = ingredientPrices;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Стандартный бургер (Булка 100, 2 ингредиента)", 100f, new float[]{100f, 200f}, 500f},
                {"Бургер без начинки (Только булка 100)", 100f, new float[]{}, 200f},
                {"Бесплатная булка 0", 0f, new float[]{150f}, 150f},
                {"Огромный бургер (Булка 300, 3 ингредиента)", 300f, new float[]{300f, 300f, 300f}, 1500f}
        });
    }

    @Test
    @DisplayName("Параметризованный тест расчета стоимости бургера")
    public void getPriceTest() {
        Burger burger = new Burger();

        // Создаем мок на булку
        Bun mockBun = Mockito.mock(Bun.class);
        Mockito.when(mockBun.getPrice()).thenReturn(bunPrice);
        burger.setBuns(mockBun);

        // Создаем мок на ингредиенты
        for (float price : ingredientPrices) {
            Ingredient mockIngredient = Mockito.mock(Ingredient.class);
            burger.addIngredient(Mockito.when(mockIngredient.getPrice()).thenReturn(price).getMock());
        }

        // Проверяем цену
        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }
}