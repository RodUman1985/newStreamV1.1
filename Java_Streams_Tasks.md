# Задачи по стримам Java для лайвкода

## Задача 1: groupingBy

**Бизнес описание проекта:**
Система управления заказами интернет-магазина. Позволяет создавать, отслеживать и анализировать заказы клиентов.

**Бизнес описание задачи:**
Необходимо сгруппировать заказы по статусу выполнения для анализа эффективности обработки заказов.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long id;
    private String customerName;
    private OrderStatus status;
    private Double totalAmount;
    private LocalDateTime orderDate;
}

public enum OrderStatus {
    PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<OrderStatus, List<Order>> groupOrdersByStatus(List<Order> orders) {
    return orders.stream()
        // TODO: дописать логику группировки заказов по статусу
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Order> orders = Arrays.asList(
        new Order(1L, "Иван Петров", OrderStatus.PENDING, 1500.0, LocalDateTime.now()),
        new Order(2L, "Мария Сидорова", OrderStatus.PROCESSING, 2300.0, LocalDateTime.now()),
        new Order(3L, "Алексей Козлов", OrderStatus.SHIPPED, 1800.0, LocalDateTime.now()),
        new Order(4L, "Елена Волкова", OrderStatus.DELIVERED, 3200.0, LocalDateTime.now()),
        new Order(5L, "Дмитрий Соколов", OrderStatus.PENDING, 950.0, LocalDateTime.now()),
        new Order(6L, "Анна Морозова", OrderStatus.CANCELLED, 2100.0, LocalDateTime.now())
    );
    
    Map<OrderStatus, List<Order>> groupedOrders = groupOrdersByStatus(orders);
    groupedOrders.forEach((status, orderList) -> {
        System.out.println(status + ": " + orderList.size() + " заказов");
    });
}
```

---

## Задача 2: collectAndThen

**Бизнес описание проекта:**
Система аналитики продаж для розничной сети. Анализирует продажи товаров по различным метрикам.

**Бизнес описание задачи:**
Необходимо найти среднюю стоимость продаж и округлить результат до двух знаков после запятой.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sale {
    private Long id;
    private String productName;
    private Double price;
    private Integer quantity;
    private LocalDate saleDate;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double calculateAverageSalePrice(List<Sale> sales) {
    return sales.stream()
        .mapToDouble(Sale::getPrice)
        // TODO: дописать логику вычисления среднего значения с округлением
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Sale> sales = Arrays.asList(
        new Sale(1L, "Ноутбук", 45000.0, 1, LocalDate.now()),
        new Sale(2L, "Мышь", 1200.0, 2, LocalDate.now()),
        new Sale(3L, "Клавиатура", 3500.0, 1, LocalDate.now()),
        new Sale(4L, "Монитор", 25000.0, 1, LocalDate.now()),
        new Sale(5L, "Коврик", 500.0, 3, LocalDate.now())
    );
    
    Double averagePrice = calculateAverageSalePrice(sales);
    System.out.println("Средняя цена продажи: " + averagePrice);
}
```

---

## Задача 3: flatMap

**Бизнес описание проекта:**
Система обработки документов. Обрабатывает различные типы документов и извлекает из них текстовую информацию.

**Бизнес описание задачи:**
Необходимо извлечь все слова из всех документов и создать единый список уникальных слов.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Document {
    private Long id;
    private String title;
    private List<String> paragraphs;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Word {
    private String text;
    private Integer length;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public List<Word> extractAllWords(List<Document> documents) {
    return documents.stream()
        // TODO: дописать логику извлечения всех слов из всех документов
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Document> documents = Arrays.asList(
        new Document(1L, "Документ 1", Arrays.asList("Привет мир", "Java программирование")),
        new Document(2L, "Документ 2", Arrays.asList("Стримы в Java", "Функциональное программирование")),
        new Document(3L, "Документ 3", Arrays.asList("Коллекции и стримы", "Лямбда выражения"))
    );
    
    List<Word> words = extractAllWords(documents);
    words.forEach(word -> System.out.println(word.getText() + " (длина: " + word.getLength() + ")"));
}
```

---

## Задача 4: groupingBy + collectAndThen

**Бизнес описание проекта:**
Система управления сотрудниками компании. Отслеживает информацию о сотрудниках и их зарплатах.

**Бизнес описание задачи:**
Необходимо сгруппировать сотрудников по отделам и найти максимальную зарплату в каждом отделе.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private Long id;
    private String name;
    private String department;
    private Double salary;
    private LocalDate hireDate;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, Double> findMaxSalaryByDepartment(List<Employee> employees) {
    return employees.stream()
        // TODO: дописать логику группировки по отделам и поиска максимальной зарплаты
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Employee> employees = Arrays.asList(
        new Employee(1L, "Иван Петров", "IT", 80000.0, LocalDate.of(2020, 1, 15)),
        new Employee(2L, "Мария Сидорова", "HR", 60000.0, LocalDate.of(2019, 3, 20)),
        new Employee(3L, "Алексей Козлов", "IT", 95000.0, LocalDate.of(2021, 6, 10)),
        new Employee(4L, "Елена Волкова", "Finance", 70000.0, LocalDate.of(2018, 9, 5)),
        new Employee(5L, "Дмитрий Соколов", "IT", 75000.0, LocalDate.of(2022, 2, 28)),
        new Employee(6L, "Анна Морозова", "HR", 55000.0, LocalDate.of(2020, 11, 12))
    );
    
    Map<String, Double> maxSalaries = findMaxSalaryByDepartment(employees);
    maxSalaries.forEach((department, maxSalary) -> {
        System.out.println(department + ": " + maxSalary);
    });
}
```

---

## Задача 5: flatMap + groupingBy

**Бизнес описание проекта:**
Система управления проектами. Отслеживает задачи в различных проектах и их исполнителей.

**Бизнес описание задачи:**
Необходимо извлечь всех исполнителей из всех задач и сгруппировать их по количеству назначенных задач.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    private Long id;
    private String name;
    private List<Task> tasks;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    private Long id;
    private String title;
    private List<String> assignees;
    private TaskStatus status;
}

public enum TaskStatus {
    TODO, IN_PROGRESS, DONE
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, Long> countTasksByAssignee(List<Project> projects) {
    return projects.stream()
        // TODO: дописать логику извлечения исполнителей и подсчета задач
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Project> projects = Arrays.asList(
        new Project(1L, "Проект А", Arrays.asList(
            new Task(1L, "Задача 1", Arrays.asList("Иван", "Мария"), TaskStatus.TODO),
            new Task(2L, "Задача 2", Arrays.asList("Алексей"), TaskStatus.IN_PROGRESS)
        )),
        new Project(2L, "Проект Б", Arrays.asList(
            new Task(3L, "Задача 3", Arrays.asList("Мария", "Елена"), TaskStatus.DONE),
            new Task(4L, "Задача 4", Arrays.asList("Иван"), TaskStatus.TODO)
        ))
    );
    
    Map<String, Long> taskCounts = countTasksByAssignee(projects);
    taskCounts.forEach((assignee, count) -> {
        System.out.println(assignee + ": " + count + " задач");
    });
}
```

---

## Задача 6: flatMap + collectAndThen

**Бизнес описание проекта:**
Система управления библиотекой. Обрабатывает информацию о книгах и их авторах.

**Бизнес описание задачи:**
Необходимо извлечь всех авторов из всех книг и найти автора с наибольшим количеством книг.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private Long id;
    private String title;
    private List<String> authors;
    private Integer year;
    private String genre;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public String findMostProductiveAuthor(List<Book> books) {
    return books.stream()
        // TODO: дописать логику поиска автора с наибольшим количеством книг
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Book> books = Arrays.asList(
        new Book(1L, "Java для начинающих", Arrays.asList("Иван Петров"), 2020, "Программирование"),
        new Book(2L, "Алгоритмы и структуры данных", Arrays.asList("Мария Сидорова", "Алексей Козлов"), 2019, "Программирование"),
        new Book(3L, "Продвинутый Java", Arrays.asList("Иван Петров"), 2021, "Программирование"),
        new Book(4L, "Базы данных", Arrays.asList("Елена Волкова"), 2020, "IT"),
        new Book(5L, "Веб-разработка", Arrays.asList("Иван Петров", "Дмитрий Соколов"), 2022, "Программирование")
    );
    
    String mostProductiveAuthor = findMostProductiveAuthor(books);
    System.out.println("Самый продуктивный автор: " + mostProductiveAuthor);
}
```

---

## Задача 7: flatMap + groupingBy + collectAndThen

**Бизнес описание проекта:**
Система управления интернет-магазином. Обрабатывает заказы с множественными товарами и анализирует продажи.

**Бизнес описание задачи:**
Необходимо извлечь все товары из всех заказов, сгруппировать их по категориям и найти категорию с наибольшим количеством проданных единиц.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long id;
    private String customerName;
    private List<OrderItem> items;
    private LocalDateTime orderDate;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    private Long productId;
    private String productName;
    private String category;
    private Integer quantity;
    private Double price;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public String findBestSellingCategory(List<Order> orders) {
    return orders.stream()
        // TODO: дописать логику поиска категории с наибольшим количеством проданных единиц
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Order> orders = Arrays.asList(
        new Order(1L, "Иван Петров", Arrays.asList(
            new OrderItem(1L, "Ноутбук", "Электроника", 1, 45000.0),
            new OrderItem(2L, "Мышь", "Электроника", 2, 1200.0)
        ), LocalDateTime.now()),
        new Order(2L, "Мария Сидорова", Arrays.asList(
            new OrderItem(3L, "Книга Java", "Книги", 1, 1500.0),
            new OrderItem(4L, "Ручка", "Канцелярия", 5, 50.0)
        ), LocalDateTime.now()),
        new Order(3L, "Алексей Козлов", Arrays.asList(
            new OrderItem(5L, "Телефон", "Электроника", 1, 30000.0),
            new OrderItem(6L, "Чехол", "Аксессуары", 2, 800.0)
        ), LocalDateTime.now())
    );
    
    String bestCategory = findBestSellingCategory(orders);
    System.out.println("Самая продаваемая категория: " + bestCategory);
}
```

---

## Задача 8: partitioningBy

**Бизнес описание проекта:**
Система управления студентами университета. Отслеживает успеваемость и посещаемость студентов.

**Бизнес описание задачи:**
Необходимо разделить студентов на две группы: тех, кто имеет средний балл выше 4.0, и остальных.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private Long id;
    private String name;
    private String group;
    private Double averageGrade;
    private Integer attendance;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<Boolean, List<Student>> partitionStudentsByGrade(List<Student> students) {
    return students.stream()
        // TODO: дописать логику разделения студентов по среднему баллу
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Student> students = Arrays.asList(
        new Student(1L, "Иван Петров", "ИТ-21", 4.5, 95),
        new Student(2L, "Мария Сидорова", "ИТ-21", 3.8, 88),
        new Student(3L, "Алексей Козлов", "ИТ-22", 4.2, 92),
        new Student(4L, "Елена Волкова", "ИТ-22", 3.5, 85),
        new Student(5L, "Дмитрий Соколов", "ИТ-21", 4.8, 98)
    );
    
    Map<Boolean, List<Student>> partitioned = partitionStudentsByGrade(students);
    System.out.println("Отличники (средний балл > 4.0): " + partitioned.get(true).size());
    System.out.println("Остальные: " + partitioned.get(false).size());
}
```

---

## Задача 9: reducing

**Бизнес описание проекта:**
Система управления складом. Отслеживает остатки товаров и их стоимость.

**Бизнес описание задачи:**
Необходимо вычислить общую стоимость всех товаров на складе.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
    private String category;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double calculateTotalInventoryValue(List<Product> products) {
    return products.stream()
        // TODO: дописать логику вычисления общей стоимости товаров
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Product> products = Arrays.asList(
        new Product(1L, "Ноутбук", 45000.0, 5, "Электроника"),
        new Product(2L, "Мышь", 1200.0, 20, "Электроника"),
        new Product(3L, "Клавиатура", 3500.0, 15, "Электроника"),
        new Product(4L, "Монитор", 25000.0, 8, "Электроника"),
        new Product(5L, "Коврик", 500.0, 50, "Аксессуары")
    );
    
    Double totalValue = calculateTotalInventoryValue(products);
    System.out.println("Общая стоимость товаров на складе: " + totalValue);
}
```

---

## Задача 10: mapping + groupingBy

**Бизнес описание проекта:**
Система управления рестораном. Отслеживает заказы и их детали.

**Бизнес описание задачи:**
Необходимо сгруппировать заказы по типу блюда и получить только названия блюд в каждой группе.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private Long id;
    private String dishName;
    private String dishType;
    private Double price;
    private LocalDateTime orderTime;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, List<String>> groupDishNamesByType(List<Order> orders) {
    return orders.stream()
        // TODO: дописать логику группировки названий блюд по типу
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Order> orders = Arrays.asList(
        new Order(1L, "Борщ", "Супы", 250.0, LocalDateTime.now()),
        new Order(2L, "Стейк", "Мясо", 800.0, LocalDateTime.now()),
        new Order(3L, "Салат Цезарь", "Салаты", 300.0, LocalDateTime.now()),
        new Order(4L, "Куриный суп", "Супы", 200.0, LocalDateTime.now()),
        new Order(5L, "Рыба на гриле", "Рыба", 600.0, LocalDateTime.now())
    );
    
    Map<String, List<String>> groupedDishes = groupDishNamesByType(orders);
    groupedDishes.forEach((type, dishNames) -> {
        System.out.println(type + ": " + dishNames);
    });
}
```

---

## Задача 11: filtering + collectAndThen

**Бизнес описание проекта:**
Система управления фитнес-клубом. Отслеживает тренировки и достижения клиентов.

**Бизнес описание задачи:**
Необходимо найти среднюю продолжительность тренировок, которые длились более 60 минут.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Workout {
    private Long id;
    private String clientName;
    private String workoutType;
    private Integer durationMinutes;
    private LocalDate workoutDate;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double calculateAverageLongWorkoutDuration(List<Workout> workouts) {
    return workouts.stream()
        // TODO: дописать логику вычисления средней продолжительности длинных тренировок
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Workout> workouts = Arrays.asList(
        new Workout(1L, "Иван Петров", "Силовая", 90, LocalDate.now()),
        new Workout(2L, "Мария Сидорова", "Кардио", 45, LocalDate.now()),
        new Workout(3L, "Алексей Козлов", "Йога", 75, LocalDate.now()),
        new Workout(4L, "Елена Волкова", "Плавание", 120, LocalDate.now()),
        new Workout(5L, "Дмитрий Соколов", "Бег", 30, LocalDate.now())
    );
    
    Double averageDuration = calculateAverageLongWorkoutDuration(workouts);
    System.out.println("Средняя продолжительность длинных тренировок: " + averageDuration + " минут");
}
```

---

## Задача 12: sorted + groupingBy

**Бизнес описание проекта:**
Система управления библиотекой. Отслеживает книги и их рейтинги.

**Бизнес описание задачи:**
Необходимо сгруппировать книги по жанру, отсортировав их по рейтингу в убывающем порядке.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private Double rating;
    private Integer year;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, List<Book>> groupBooksByGenreSortedByRating(List<Book> books) {
    return books.stream()
        // TODO: дописать логику группировки книг по жанру с сортировкой по рейтингу
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Book> books = Arrays.asList(
        new Book(1L, "1984", "Джордж Оруэлл", "Антиутопия", 4.5, 1949),
        new Book(2L, "Война и мир", "Лев Толстой", "Классика", 4.8, 1869),
        new Book(3L, "Гарри Поттер", "Джоан Роулинг", "Фэнтези", 4.7, 1997),
        new Book(4L, "Мастер и Маргарита", "Михаил Булгаков", "Классика", 4.6, 1967),
        new Book(5L, "Властелин колец", "Джон Толкин", "Фэнтези", 4.9, 1954)
    );
    
    Map<String, List<Book>> groupedBooks = groupBooksByGenreSortedByRating(books);
    groupedBooks.forEach((genre, bookList) -> {
        System.out.println(genre + ":");
        bookList.forEach(book -> System.out.println("  " + book.getTitle() + " (рейтинг: " + book.getRating() + ")"));
    });
}
```

---

## Задача 13: distinct + flatMap

**Бизнес описание проекта:**
Система управления социальной сетью. Обрабатывает посты и их теги.

**Бизнес описание задачи:**
Необходимо извлечь все уникальные теги из всех постов.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    private Long id;
    private String content;
    private List<String> tags;
    private LocalDateTime createdAt;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public List<String> extractUniqueTags(List<Post> posts) {
    return posts.stream()
        // TODO: дописать логику извлечения уникальных тегов
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Post> posts = Arrays.asList(
        new Post(1L, "Красивый закат", Arrays.asList("природа", "фото", "закат"), LocalDateTime.now()),
        new Post(2L, "Новая книга", Arrays.asList("книги", "чтение", "литература"), LocalDateTime.now()),
        new Post(3L, "Прогулка в парке", Arrays.asList("природа", "прогулка", "отдых"), LocalDateTime.now()),
        new Post(4L, "Готовлю ужин", Arrays.asList("готовка", "еда", "рецепт"), LocalDateTime.now())
    );
    
    List<String> uniqueTags = extractUniqueTags(posts);
    System.out.println("Уникальные теги: " + uniqueTags);
}
```

---

## Задача 14: limit + collectAndThen

**Бизнес описание проекта:**
Система управления интернет-магазином. Анализирует популярные товары.

**Бизнес описание задачи:**
Необходимо найти среднюю цену среди 3 самых дорогих товаров.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Long id;
    private String name;
    private Double price;
    private String category;
    private Integer salesCount;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double calculateAveragePriceOfTop3Products(List<Product> products) {
    return products.stream()
        // TODO: дописать логику вычисления средней цены топ-3 товаров
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Product> products = Arrays.asList(
        new Product(1L, "Ноутбук", 45000.0, "Электроника", 15),
        new Product(2L, "Телефон", 35000.0, "Электроника", 25),
        new Product(3L, "Планшет", 25000.0, "Электроника", 20),
        new Product(4L, "Наушники", 8000.0, "Аксессуары", 50),
        new Product(5L, "Часы", 15000.0, "Аксессуары", 30),
        new Product(6L, "Клавиатура", 3000.0, "Периферия", 40)
    );
    
    Double averagePrice = calculateAveragePriceOfTop3Products(products);
    System.out.println("Средняя цена топ-3 товаров: " + averagePrice);
}
```

---

## Задача 15: skip + groupingBy

**Бизнес описание проекта:**
Система управления турниром. Отслеживает результаты участников.

**Бизнес описание задачи:**
Необходимо сгруппировать участников по категории, исключив первых 2 участников.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Participant {
    private Long id;
    private String name;
    private String category;
    private Integer score;
    private Integer rank;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, List<Participant>> groupParticipantsByCategorySkippingFirst2(List<Participant> participants) {
    return participants.stream()
        // TODO: дописать логику группировки участников с пропуском первых двух
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Participant> participants = Arrays.asList(
        new Participant(1L, "Иван Петров", "Профессионалы", 95, 1),
        new Participant(2L, "Мария Сидорова", "Любители", 88, 2),
        new Participant(3L, "Алексей Козлов", "Профессионалы", 92, 3),
        new Participant(4L, "Елена Волкова", "Любители", 85, 4),
        new Participant(5L, "Дмитрий Соколов", "Профессионалы", 90, 5)
    );
    
    Map<String, List<Participant>> grouped = groupParticipantsByCategorySkippingFirst2(participants);
    grouped.forEach((category, participantList) -> {
        System.out.println(category + ": " + participantList.size() + " участников");
    });
}
```

---

## Задача 16: anyMatch + flatMap

**Бизнес описание проекта:**
Система управления проектами. Проверяет наличие критических задач.

**Бизнес описание задачи:**
Необходимо проверить, есть ли хотя бы одна критическая задача в любом из проектов.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    private Long id;
    private String name;
    private List<Task> tasks;
    private String status;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    private Long id;
    private String title;
    private String priority;
    private String status;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Boolean hasAnyCriticalTask(List<Project> projects) {
    return projects.stream()
        // TODO: дописать логику проверки наличия критических задач
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Project> projects = Arrays.asList(
        new Project(1L, "Проект А", Arrays.asList(
            new Task(1L, "Задача 1", "HIGH", "TODO"),
            new Task(2L, "Задача 2", "MEDIUM", "IN_PROGRESS")
        ), "ACTIVE"),
        new Project(2L, "Проект Б", Arrays.asList(
            new Task(3L, "Задача 3", "LOW", "DONE"),
            new Task(4L, "Задача 4", "CRITICAL", "TODO")
        ), "ACTIVE")
    );
    
    Boolean hasCritical = hasAnyCriticalTask(projects);
    System.out.println("Есть критические задачи: " + hasCritical);
}
```

---

## Задача 17: allMatch + collectAndThen

**Бизнес описание проекта:**
Система управления качеством. Проверяет соответствие товаров стандартам.

**Бизнес описание задачи:**
Необходимо проверить, все ли товары соответствуют стандартам, и если да, то вычислить среднюю оценку качества.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Long id;
    private String name;
    private Double qualityScore;
    private Boolean meetsStandards;
    private String category;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double checkAllProductsAndCalculateAverageQuality(List<Product> products) {
    return products.stream()
        // TODO: дописать логику проверки всех товаров и вычисления средней оценки
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Product> products = Arrays.asList(
        new Product(1L, "Товар 1", 8.5, true, "Электроника"),
        new Product(2L, "Товар 2", 9.2, true, "Электроника"),
        new Product(3L, "Товар 3", 7.8, true, "Одежда"),
        new Product(4L, "Товар 4", 8.9, true, "Одежда")
    );
    
    Double averageQuality = checkAllProductsAndCalculateAverageQuality(products);
    System.out.println("Средняя оценка качества: " + averageQuality);
}
```

---

## Задача 18: noneMatch + groupingBy

**Бизнес описание проекта:**
Система управления безопасностью. Проверяет доступы пользователей.

**Бизнес описание задачи:**
Необходимо сгруппировать пользователей по отделам, исключив тех, у кого есть административные права.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;
    private String name;
    private String department;
    private List<String> permissions;
    private Boolean isActive;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Map<String, List<User>> groupUsersByDepartmentExcludingAdmins(List<User> users) {
    return users.stream()
        // TODO: дописать логику группировки пользователей без администраторов
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<User> users = Arrays.asList(
        new User(1L, "Иван Петров", "IT", Arrays.asList("read", "write"), true),
        new User(2L, "Мария Сидорова", "HR", Arrays.asList("admin", "read"), true),
        new User(3L, "Алексей Козлов", "IT", Arrays.asList("read"), true),
        new User(4L, "Елена Волкова", "Finance", Arrays.asList("read", "write"), true),
        new User(5L, "Дмитрий Соколов", "IT", Arrays.asList("admin", "read", "write"), true)
    );
    
    Map<String, List<User>> grouped = groupUsersByDepartmentExcludingAdmins(users);
    grouped.forEach((department, userList) -> {
        System.out.println(department + ": " + userList.size() + " пользователей");
    });
}
```

---

## Задача 19: findFirst + flatMap

**Бизнес описание проекта:**
Система управления библиотекой. Поиск книг по различным критериям.

**Бизнес описание задачи:**
Необходимо найти первую книгу с рейтингом выше 4.5 из всех жанров.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Genre {
    private String name;
    private List<Book> books;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private Long id;
    private String title;
    private String author;
    private Double rating;
    private Integer year;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Optional<Book> findFirstHighRatedBook(List<Genre> genres) {
    return genres.stream()
        // TODO: дописать логику поиска первой книги с высоким рейтингом
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Genre> genres = Arrays.asList(
        new Genre("Фантастика", Arrays.asList(
            new Book(1L, "Дюна", "Фрэнк Герберт", 4.2, 1965),
            new Book(2L, "Основание", "Айзек Азимов", 4.6, 1951)
        )),
        new Genre("Классика", Arrays.asList(
            new Book(3L, "Война и мир", "Лев Толстой", 4.8, 1869),
            new Book(4L, "Анна Каренина", "Лев Толстой", 4.3, 1877)
        ))
    );
    
    Optional<Book> firstHighRated = findFirstHighRatedBook(genres);
    firstHighRated.ifPresent(book -> 
        System.out.println("Первая книга с рейтингом > 4.5: " + book.getTitle())
    );
}
```

---

## Задача 20: findAny + collectAndThen

**Бизнес описание проекта:**
Система управления рестораном. Поиск доступных столиков.

**Бизнес описание задачи:**
Необходимо найти любой доступный столик и вычислить среднюю вместимость всех столиков.

**Сущность с которой работаем с ломбоком:**
```java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Table {
    private Long id;
    private Integer capacity;
    private Boolean isAvailable;
    private String location;
}
```

**Метод в котором у нас в return идет стрим, который нужно дописать:**
```java
public Double findAnyAvailableTableAndCalculateAverageCapacity(List<Table> tables) {
    return tables.stream()
        // TODO: дописать логику поиска доступного столика и вычисления средней вместимости
        .collect(/* ваш код здесь */);
}
```

**Main с тест данными и вызовами метода:**
```java
public static void main(String[] args) {
    List<Table> tables = Arrays.asList(
        new Table(1L, 4, true, "У окна"),
        new Table(2L, 2, false, "В центре"),
        new Table(3L, 6, true, "В углу"),
        new Table(4L, 4, false, "У входа"),
        new Table(5L, 8, true, "VIP зона")
    );
    
    Double averageCapacity = findAnyAvailableTableAndCalculateAverageCapacity(tables);
    System.out.println("Средняя вместимость столиков: " + averageCapacity);
}
```
