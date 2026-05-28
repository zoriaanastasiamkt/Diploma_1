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
    private Ingredient sauceIngredient;

    @Mock
    private Ingredient fillingIngredient;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    // БУЛКИ

    @Test
    //Добавление одной стандартной булки в бургер
    public void setBunsTest() {
        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun);
    }

    @Test
    //Возможность замены одной булки на другую: Создаем две булки, сначала добавляем одну, потом меняем на другую
    public void replaceBunTest() {
        Bun secondBun = Mockito.mock(Bun.class);

        burger.setBuns(mockBun);
        burger.setBuns(secondBun);

        assertEquals(secondBun, burger.bun);
    }

    @Test
    //Изменение значения булки на пустое (null)")
    public void setNullBunTest() {
        burger.setBuns(null);
        assertNull(burger.bun);
    }

    @Test
    //Получение ошибки расчета стоимости бургера с пустой булкой
    public void getPriceWithNullBunTest() {
        burger.setBuns(null);
        assertThrows(NullPointerException.class, burger::getPrice);
    }

    // ИНГРЕДИЕНТЫ

    @Test
    //Добавление ингредиента в бургер: проверка размера списка (
    public void addIngredientCountTest() {
        burger.addIngredient(sauceIngredient);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    // Добавление ингредиента к бургеру: проверка наличия ингредиента в списке
    public void addIngredientContainsTest() {
        burger.addIngredient(sauceIngredient);
        assertTrue(burger.ingredients.contains(sauceIngredient));
    }

    @Test
    //Добавление двух ингредиентов в бургер: проверка размера списка (должен быть 2)
    public void addTwoIngredientsCountTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        assertEquals(2, burger.ingredients.size());
    }

    @Test
    //Добавление двух ингредиентов в бургер: проверка первого добавленного элемента (д.б.индекс 0)
    public void addTwoIngredientsFirstElementTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        assertEquals(sauceIngredient, burger.ingredients.get(0));
    }

    @Test
    //Добавление двух ингредиентов в бургер: проверка второго добавленного элемента (д.б.индекс 1)
    public void addTwoIngredientsSecondElementTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);
        assertEquals(fillingIngredient, burger.ingredients.get(1));
    }

    @Test
    //Удаление ингредиента из бургера: проверка размера списка ингредиентов (д.б.1)
    public void removeIngredientCountTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    //Удаление ингредиента из бургера: проверка оставшегося элемента (после удаления соуса с индексом 0 на его месте должна оказаться начинка)
    public void removeIngredientCheckRemainingTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

        burger.removeIngredient(0);

        assertEquals(fillingIngredient, burger.ingredients.get(0));
    }

    @Test
    //Удаление ингредиента по несуществующему индексу (должна появиться ошибка)
    public void removeIngredientOutOfIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(0));
    }

    @Test
    //Перемещение ингредиента внутри бургера: проверка первого элемента (с индексом 0)
    public void moveIngredientFirstElementTest() {
        burger.addIngredient(sauceIngredient);   // индекс 0
        burger.addIngredient(fillingIngredient); // индекс 1

        burger.moveIngredient(0, 1);

        assertEquals(fillingIngredient, burger.ingredients.get(0));
    }

    @Test
    //Перемещение ингредиента внутри бургера: проверка второго элемента (должен быть индекс 1)
    public void moveIngredientSecondElementTest() {
        burger.addIngredient(sauceIngredient);   // индекс 0
        burger.addIngredient(fillingIngredient); // индекс 1

        burger.moveIngredient(0, 1);

        assertEquals(sauceIngredient, burger.ingredients.get(1));
    }

    @Test
    //Перемещение ингредиента на ту же самую позицию: проверка первого элемента
    public void moveIngredientToSameIndexFirstElementTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

        burger.moveIngredient(1, 1);

        assertEquals(sauceIngredient, burger.ingredients.get(0));
    }

    @Test
    //Перемещение ингредиента на ту же самую позицию: проверка второго элемента
    public void moveIngredientToSameIndexSecondElementTest() {
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

        burger.moveIngredient(1, 1);

        assertEquals(fillingIngredient, burger.ingredients.get(1));
    }

    @Test
    //Перемещение ингредиента по несуществующему индексу (т.е. в пустом бургере пытаемся переместить элемент, ожидаем ошибку)
    public void moveIngredientOutOfIndexTest() {
        assertThrows(IndexOutOfBoundsException.class, () -> burger.moveIngredient(0, 1));
    }

    // ЧЕК

    @Test
    //Генерируем чек, проверяем структуру чека с использованием моков для булки и разных типов ингредиентов
    public void getReceiptTest() {
        // Задаем параметры для булки
        Mockito.when(mockBun.getName()).thenReturn("black bun");
        Mockito.when(mockBun.getPrice()).thenReturn(100f);

        // Первый ингредиент — СОУС
        Mockito.when(sauceIngredient.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(sauceIngredient.getName()).thenReturn("hot sauce");
        Mockito.when(sauceIngredient.getPrice()).thenReturn(100f);

        // Второй ингредиент — НАЧИНКА
        Mockito.when(fillingIngredient.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(fillingIngredient.getName()).thenReturn("cutlet");
        Mockito.when(fillingIngredient.getPrice()).thenReturn(150f);

        // Собираем бургер
        burger.setBuns(mockBun);
        burger.addIngredient(sauceIngredient);
        burger.addIngredient(fillingIngredient);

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