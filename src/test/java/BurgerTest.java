import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertNull;
import praktikum.Burger;
import praktikum.Bun;
import praktikum.Ingredient;
import praktikum.IngredientType;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    // БУЛКИ

    @Test
    @DisplayName("Добавление булки в бургер")
    @Description("Добавляем одну стандартную булку")
    public void setBunsTest() {
        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun);
    }

    @Test
    @DisplayName("Возможность замены одной булки на другую")
    @Description("Создаем две булки, сначала добавляем одну, потом меняем на другую")
    public void replaceBunTest() {
        Bun secondBun = Mockito.mock(Bun.class);

        burger.setBuns(mockBun);
        burger.setBuns(secondBun);

        assertEquals(secondBun, burger.bun);
    }

    @Test
    @DisplayName("Изменение значения булки на пустое (null)")
    @Description("Проверяем, что метод принимает пустое значение, и поле булки действительно становится пустым")
    public void setNullBunTest() {
        burger.setBuns(null);
        assertNull(burger.bun);
    }

    @Test
    @DisplayName("Получение ошибки расчета стоимости бургера с пустой булкой")
    @Description("Передаем null в качестве булки и проверяем, что расчет стоимости приводит к ошибке")
    public void getPriceWithNullBunTest() {
        burger.setBuns(null);
        assertThrows(NullPointerException.class, burger::getPrice);
    }

    // ИНГРЕДИЕНТЫ

    @Test
    @DisplayName("Добавление ингредиента в бургер")
    @Description("Берем один ингредиент и добавляем к нашему бургеру")
    public void addIngredientTest() {
        burger.addIngredient(mockIngredient1);
        assertEquals(1, burger.ingredients.size());
        assertTrue(burger.ingredients.contains(mockIngredient1));
    }

    @Test
    @DisplayName("Добавление двух ингредиентов в бургер")
    @Description("Берем два ингредиента и добавляем к нашему бургеру")
    public void addTwoIngredientsTest() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        assertEquals(2, burger.ingredients.size());
        assertEquals(mockIngredient1, burger.ingredients.get(0));
        assertEquals(mockIngredient2, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("Удаление ингредиента из бургера")
    @Description("После удаления и проверки должен остаться второй ингредиент")
    public void removeIngredientTest() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(mockIngredient2, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Удаление ингредиента по несуществующему индексу")
    @Description("Пытаемся удалить ингредиент из пустого списка, должна появиться ошибка")
    public void removeIngredientOutOfIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(0));
    }

    @Test
    @DisplayName("Перемещение ингредиента на другую позицию")
    @Description("На новую позицию - смена мест двух ингредиентов")
    public void moveIngredientTest() {
        burger.addIngredient(mockIngredient1); // индекс 0
        burger.addIngredient(mockIngredient2); // индекс 1

        burger.moveIngredient(0, 1);

        assertEquals(mockIngredient1, burger.ingredients.get(1));
        assertEquals(mockIngredient2, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Перемещение ингредиента на ту же самую позицию")
    @Description("Перемещаем элемент на его собственный индекс")
    public void moveIngredientToSameIndexTest() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        burger.moveIngredient(1, 1);

        assertEquals(mockIngredient1, burger.ingredients.get(0));
        assertEquals(mockIngredient2, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("Перемещение ингредиента по несуществующему индексу")
    @Description("Пытаемся переместить ингредиент в пустом бургере, ожидаем ошибку")
    public void moveIngredientOutOfIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> burger.moveIngredient(0, 1));
    }

    // ЧЕК

    @Test
    @DisplayName("Генерация чека")
    @Description("Проверяем структуру чека с использованием моков для булки и разных типов ингредиентов")
    public void getReceiptTest() {
        // Задаем параметры для булки
        Mockito.when(mockBun.getName()).thenReturn("black bun");
        Mockito.when(mockBun.getPrice()).thenReturn(100f);

        // Первый ингредиент — СОУС
        Mockito.when(mockIngredient1.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(mockIngredient1.getName()).thenReturn("hot sauce");
        Mockito.when(mockIngredient1.getPrice()).thenReturn(100f);

        // Второй ингредиент — НАЧИНКА
        Mockito.when(mockIngredient2.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(mockIngredient2.getName()).thenReturn("cutlet");
        Mockito.when(mockIngredient2.getPrice()).thenReturn(150f);

        // Собираем бургер
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        // Шаблон ожидаемого чека
        String expectedReceipt = String.format("(==== black bun ====)%n" +
                "= sauce hot sauce =%n" +
                "= filling cutlet =%n" +
                "(==== black bun ====)%n" +
                "%n" +
                "Price: 450,000000%n");

        String actualReceipt = burger.getReceipt();

        String finalActual = actualReceipt.toLowerCase().replace(",", ".").trim();
        String finalExpected = expectedReceipt.toLowerCase().replace(",", ".").trim();

        assertEquals(finalExpected, finalActual);
    }
}