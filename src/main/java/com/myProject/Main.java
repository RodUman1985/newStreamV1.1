package com.myProject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    // ========== ЗАДАЧА 1: Группировка заказов по статусу с фильтрацией дорогих заказов ==========
    
    /*
    УСЛОВИЕ: Сгруппировать заказы по статусу, исключив заказы дешевле 1000 рублей, 
    отсортировав их по дате создания
    */
    
    // DTO для задачи 1
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Order {
        private Long id;
        private String customerName;
        private OrderStatus status;
        private Double totalAmount;
        private LocalDateTime orderDate;
    }

    public enum OrderStatus {
        PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }
    
    // Решение задачи 1
    public static Map<OrderStatus, List<Order>> groupOrdersByStatus(List<Order> orders) {
        return orders.stream()
                .filter(order -> order.getTotalAmount() >= 1000)
                .collect(Collectors.groupingBy(
                        Order::getStatus,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(Order::getOrderDate))
                                        .collect(Collectors.toList())
                        ))
                );
    }

    // ========== ЗАДАЧА 2: Средняя стоимость продаж с фильтрацией и округлением ==========
    
    /*
    УСЛОВИЕ: Найти среднюю стоимость продаж среди товаров дороже 5000 рублей, 
    исключив товары с количеством меньше 2, и округлить результат до двух знаков
    */
    
    // DTO для задачи 2
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Sale {
        private Long id;
        private String productName;
        private Double price;
        private Integer quantity;
        private LocalDate saleDate;
    }
    
    // Решение задачи 2
    public static Double calculateAverageSalePrice(List<Sale> sales) {
        return sales.stream()
                .filter(sale -> sale.getPrice() > 5000)
                .filter(sale -> sale.getQuantity() >= 2)
                .mapToDouble(Sale::getPrice)
                .average().stream()
                .map(avg -> (double) Math.round(avg * 100) / 100)
                .findFirst()
                .orElse(0);
    }

    // ========== ЗАДАЧА 3: Извлечение длинных слов из документов ==========
    
    /*
    УСЛОВИЕ: Извлечь все слова длиннее 5 символов из всех документов, 
    исключив слова содержащие цифры, и создать список уникальных слов
    */
    
    // DTO для задачи 3
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Document {
        private Long id;
        private String title;
        private List<String> paragraphs;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Word {
        private String text;
        private Integer length;
    }
    
    // Решение задачи 3
    public static List<Word> extractAllWords(List<Document> documents) {
        return documents.stream()
                .flatMap(document -> document.getParagraphs().stream())
                .flatMap(paragraph -> Arrays.stream(paragraph.split("\\s+")))
                .map(String::trim)
                .filter(word -> word.length() > 5)
                .filter(word -> !word.matches(".*\\d.*"))
                .map(word -> new Word(word, word.length()))
                .distinct()
                .collect(Collectors.toList());
    }

    // ========== ЗАДАЧА 4: Максимальная зарплата по отделам с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Сгруппировать сотрудников по отделам, исключив сотрудников с зарплатой меньше 50000,
    отсортировав по дате найма, и найти максимальную зарплату в каждом отделе
    */
    
    // DTO для задачи 4
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Employee {
        private Long id;
        private String name;
        private String department;
        private Double salary;
        private LocalDate hireDate;
    }
    
    // Решение задачи 4
    public static Map<String, Double> findMaxSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
                .filter(employee -> employee.getSalary() > 50000)
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(Employee::getHireDate))
                                        .mapToDouble(Employee::getSalary)
                                        .max()
                                        .orElse(0)
                        )
                ));
    }

    // ========== ЗАДАЧА 5: Подсчет активных задач по исполнителям ==========
    
    /*
    УСЛОВИЕ: Извлечь всех исполнителей из задач со статусом IN_PROGRESS или TODO,
    исключив задачи с пустыми списками исполнителей, и сгруппировать их по количеству задач
    */
    
    // DTO для задачи 5
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Project {
        private Long id;
        private String name;
        private List<Task> tasks;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Task {
        private Long id;
        private String title;
        private List<String> assignees;
        private TaskStatus status;
    }

    public enum TaskStatus {
        TODO, IN_PROGRESS, DONE
    }
    
    // Решение задачи 5
    public static Map<String, Long> countTasksByAssignee(List<Project> projects) {
        return projects.stream()
                .flatMap(project -> project.getTasks().stream())
                .filter(task -> task.getStatus() != TaskStatus.DONE)
                .filter(task -> task.getAssignees() != null && !task.getAssignees().isEmpty())
                .flatMap(task -> task.getAssignees().stream())
                .collect(Collectors.groupingBy(
                        assignee -> assignee,
                        Collectors.counting()
                ));
    }

    // ========== ЗАДАЧА 6: Поиск самого продуктивного автора среди современных книг ==========
    
    /*
    УСЛОВИЕ: Извлечь всех авторов из книг, изданных после 2010 года,
    исключив книги с пустыми списками авторов, и найти автора с наибольшим количеством книг
    */
    
    // DTO для задачи 6
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Book {
        private Long id;
        private String title;
        private List<String> authors;
        private Integer year;
        private String genre;
    }
    
    // Решение задачи 6
    public static String findMostProductiveAuthor(List<Book> books) {
        return books.stream()
                .filter(book -> book.getYear() > 2010)
                .filter(book -> book.getAuthors() != null && !book.getAuthors().isEmpty())
                .flatMap(book -> book.getAuthors().stream())
                .collect(Collectors.groupingBy(
                        author -> author,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Не найден автор");
    }

    // ========== ЗАДАЧА 7: Поиск самой продаваемой категории среди дорогих товаров ==========
    
    /*
    УСЛОВИЕ: Извлечь все товары из заказов, исключив товары дешевле 1000 рублей,
    сгруппировать их по категориям и найти категорию с наибольшим количеством проданных единиц
    */
    
    // DTO для задачи 7
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OrderWithItems {
        private Long id;
        private String customerName;
        private List<OrderItem> items;
        private LocalDateTime orderDate;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OrderItem {
        private Long productId;
        private String productName;
        private String category;
        private Integer quantity;
        private Double price;
    }
    
    // Решение задачи 7
    public static String findBestSellingCategory(List<OrderWithItems> orders) {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .filter(item -> item.getPrice() > 1000)
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        Collectors.summingInt(OrderItem::getQuantity)
                )).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Категория не найденна");
    }

    // ========== ЗАДАЧА 8: Разделение студентов по среднему баллу с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Разделить студентов на две группы: тех, кто имеет средний балл выше 4.0,
    исключив студентов с посещаемостью меньше 80%, отсортировав по группе
    */
    
    // DTO для задачи 8
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Student {
        private Long id;
        private String name;
        private String group;
        private Double averageGrade;
        private Integer attendance;
    }
    
    // Решение задачи 8
    public static Map<Boolean, List<Student>> partitionStudentsByGrade(List<Student> students) {
        return students.stream()
                .filter(student -> student.getAverageGrade() != 0)
                .filter(student -> student.getAttendance() >= 80)
                .collect(Collectors.partitioningBy(
                        student -> student.getAverageGrade() > 4.0,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(Student::getGroup))
                                        .collect(Collectors.toList())
                        ))
                );
    }

    // ========== ЗАДАЧА 9: Общая стоимость товаров на складе с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Вычислить общую стоимость товаров на складе, исключив товары с нулевым количеством,
    отсортировав по убыванию цены, и взяв только топ-10 самых дорогих товаров
    */
    
    // DTO для задачи 9
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Product {
        private Long id;
        private String name;
        private Double price;
        private Integer quantity;
        private String category;
    }
    
    // Решение задачи 9
    public static Double calculateTotalInventoryValue(List<Product> products) {
        return products.stream()
                .filter(product -> product.getQuantity() > 0)
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .limit(10)
                .mapToDouble(product -> product.getPrice() * product.getQuantity())
                .sum();
    }

    // ========== ЗАДАЧА 10: Группировка названий блюд по типу с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Сгруппировать заказы по типу блюда, исключив блюда дешевле 200 рублей,
    отсортировав по цене, и получить только названия блюд в каждой группе
    */
    
    // DTO для задачи 10
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RestaurantOrder {
        private Long id;
        private String dishName;
        private String dishType;
        private Double price;
        private LocalDateTime orderTime;
    }
    
    // Решение задачи 10
    public static Map<String, List<String>> groupDishNamesByType(List<RestaurantOrder> orders) {
        return orders.stream()
                .filter(order -> order.getPrice() >= 200)
                .collect(Collectors.groupingBy(
                        RestaurantOrder::getDishType,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(RestaurantOrder::getPrice))
                                        .map(RestaurantOrder::getDishName)
                                        .collect(Collectors.toList())
                        )
                ));
    }

    // ========== ЗАДАЧА 11: Средняя продолжительность длинных тренировок с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Найти среднюю продолжительность тренировок, которые длились более 60 минут,
    исключив тренировки типа "Бег", отсортировав по продолжительности
    */
    
    // DTO для задачи 11
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Workout {
        private Long id;
        private String clientName;
        private String workoutType;
        private Integer durationMinutes;
        private LocalDate workoutDate;
    }
    
    // Решение задачи 11
    public static Double calculateAverageLongWorkoutDuration(List<Workout> workouts) {
        return workouts.stream()
                .filter(workout->workout.getDurationMinutes() > 60)
                .filter(workout->!workout.getWorkoutType().equals("Бег"))
                .sorted(Comparator.comparing(Workout::getDurationMinutes))
                .peek(System.out::println)
                .mapToInt(Workout::getDurationMinutes)
                .average()
                .orElse(0);
    }

    // ========== ЗАДАЧА 12: Группировка книг по жанру с сортировкой по рейтингу и фильтрацией ==========
    
    /*
    УСЛОВИЕ: Сгруппировать книги по жанру, исключив книги с рейтингом ниже 4.0,
    отсортировав их по рейтингу в убывающем порядке
    */
    
    // DTO для задачи 12
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class BookWithRating {
        private Long id;
        private String title;
        private String author;
        private String genre;
        private Double rating;
        private Integer year;
    }
    
    // Решение задачи 12
    public static Map<String, List<BookWithRating>> groupBooksByGenreSortedByRating(List<BookWithRating> books) {
        return books.stream()
                .filter(book-> book.getRating() >=4)
                .collect(Collectors.groupingBy(
                        BookWithRating::getGenre,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list->list.stream()
                                        .sorted(Comparator.comparing(BookWithRating::getRating).reversed())
                                        .collect(Collectors.toList())
                        )
                ));
    }

    // ========== ЗАДАЧА 13: Извлечение уникальных тегов с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Извлечь все уникальные теги из постов, исключив теги короче 3 символов,
    отсортировав по алфавиту, и взяв только первые 20 тегов
    */
    
    // DTO для задачи 13
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Post {
        private Long id;
        private String content;
        private List<String> tags;
        private LocalDateTime createdAt;
    }
    
    // Решение задачи 13
    public static List<String> extractUniqueTags(List<Post> posts) {
        return posts.stream().flatMap(post->post.getTags().stream())
                .filter(tag->tag.length()>3)
                .distinct()
                .sorted()
                .limit(20)
                .collect(Collectors.toList());
    }

    // ========== ЗАДАЧА 14: Средняя цена топ-3 товаров с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Найти среднюю цену среди 3 самых дорогих товаров, исключив товары с количеством продаж меньше 10,
    отсортировав по цене в убывающем порядке
    */
    
    // DTO для задачи 14
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ExpensiveProduct {
        private Long id;
        private String name;
        private Double price;
        private String category;
        private Integer salesCount;
    }
    
    // Решение задачи 14
    public static Double calculateAveragePriceOfTop3Products(List<ExpensiveProduct> products) {
        return products.stream()
                .filter(p -> p.getPrice() != null)
                .filter(p -> p.getSalesCount() != null && p.getSalesCount() >= 10)
                .sorted(Comparator.comparing(ExpensiveProduct::getPrice).reversed())
                .limit(3)
                .mapToDouble(ExpensiveProduct::getPrice)
                .average()
                .orElse(0.0);
    }

    // ========== ЗАДАЧА 15: Группировка участников с пропуском и фильтрацией ==========
    
    /*
    УСЛОВИЕ: Сгруппировать участников по категории, исключив первых 2 участников,
    отфильтровав участников с баллом меньше 70, отсортировав по баллу
    */
    
    // DTO для задачи 15
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Participant {
        private Long id;
        private String name;
        private String category;
        private Integer score;
        private Integer rank;
    }
    
    // Решение задачи 15
    public static Map<String, List<Participant>> groupParticipantsByCategorySkippingFirst2(List<Participant> participants) {
        return participants.stream()
                .skip(2)
                .filter(participant -> participant.getScore() >= 70)
                .sorted(Comparator.comparing(Participant::getScore))
                .collect(Collectors.groupingBy(
                        Participant::getCategory
                ));
    }

    // ========== ЗАДАЧА 16: Проверка наличия критических задач с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Проверить, есть ли хотя бы одна критическая задача в активных проектах,
    исключив задачи со статусом DONE, отсортировав по приоритету
    */
    
    // DTO для задачи 16
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ProjectWithTasks {
        private Long id;
        private String name;
        private List<TaskWithPriority> tasks;
        private String status;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TaskWithPriority {
        private Long id;
        private String title;
        private String priority;
        private String status;
    }
    
    // Решение задачи 16
    public static Boolean hasAnyCriticalTask(List<ProjectWithTasks> projects) {
        return projects.stream()
                .filter(project -> "ACTIVE".equals(project.getStatus()))
                .flatMap(project -> project.getTasks().stream())
                .filter(task -> !"DONE".equals(task.getStatus()))
                .sorted(Comparator.comparing(TaskWithPriority::getPriority))
                .anyMatch(task -> "CRITICAL".equals(task.getPriority()));
    }

    // ========== ЗАДАЧА 17: Проверка качества и средняя оценка с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Проверить, все ли товары соответствуют стандартам, исключив товары с оценкой ниже 7.0,
    отсортировав по оценке, и если да, то вычислить среднюю оценку качества
    */
    
    // DTO для задачи 17
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class QualityProduct {
        private Long id;
        private String name;
        private Double qualityScore;
        private Boolean meetsStandards;
        private String category;
    }
    
    // Решение задачи 17
    public static Double checkAllProductsAndCalculateAverageQuality(List<QualityProduct> products) {
        boolean allMeetStandards = products.stream()
                .allMatch(QualityProduct::getMeetsStandards);
        if (allMeetStandards) {
            return products.stream()
                    .filter(product -> product.getQualityScore() >= 7.0)
                    .sorted(Comparator.comparing(QualityProduct::getQualityScore))
                    .mapToDouble(QualityProduct::getQualityScore)
                    .average()
                    .orElse(0.0);
        } else {
            return 0.0;
        }
    }

    // ========== ЗАДАЧА 18: Группировка пользователей без администраторов с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Сгруппировать пользователей по отделам, исключив тех, у кого есть административные права,
    отфильтровав только активных пользователей, отсортировав по имени
    */
    
    // DTO для задачи 18
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserWithPermissions {
        private Long id;
        private String name;
        private String department;
        private List<String> permissions;
        private Boolean isActive;
    }
    
    // Решение задачи 18
    public static Map<String, List<UserWithPermissions>> groupUsersByDepartmentExcludingAdmins(List<UserWithPermissions> users) {
       return users.stream()
               .filter(user -> user.getIsActive().equals(Boolean.TRUE))
               .filter(user -> !user.getPermissions().contains("admin"))
               .sorted(Comparator.comparing(UserWithPermissions::getName))
               .collect(Collectors.groupingBy(
                   UserWithPermissions::getDepartment
               ));
    }

    // ========== ЗАДАЧА 19: Поиск первой книги с высоким рейтингом с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Найти первую книгу с рейтингом выше 4.5 из всех жанров, исключив книги старше 1950 года,
    отсортировав по году издания в убывающем порядке
    */
    
    // DTO для задачи 19
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Genre {
        private String name;
        private List<BookWithRating> books;
    }
    
    // Решение задачи 19
    public static Optional<BookWithRating> findFirstHighRatedBook(List<Genre> genres) {
       return genres.stream()
               .flatMap( genre -> genre.getBooks().stream())
               .filter(book->book.getYear() >= 1950)
               .filter(book->book.getRating() > 4.5)
               .sorted(Comparator.comparing(BookWithRating::getYear).reversed())
               .findFirst();
    }

    // ========== ЗАДАЧА 20: Поиск столика и средняя вместимость с фильтрацией ==========
    
    /*
    УСЛОВИЕ: Найти любой доступный столик с вместимостью больше 4 человек,
    отсортировав по вместимости, и вычислить среднюю вместимость всех столиков
    */
    
    // DTO для задачи 20
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Table {
        private Long id;
        private Integer capacity;
        private Boolean isAvailable;
        private String location;
    }
    
    // Решение задачи 20
    public static Double findAnyAvailableTableAndCalculateAverageCapacity(List<Table> tables) {
        Optional<Table> availableTable = tables.stream()
                .filter(Table::getIsAvailable)
                .filter(table -> table.getCapacity() > 4)
                .sorted(Comparator.comparing(Table::getCapacity))
                .findAny();
        double averageCapacity = tables.stream()
                .mapToInt(Table::getCapacity)
                .average()
                .orElse(0.0);
        return availableTable.isPresent() ? averageCapacity : null;
    }

    // ========== ТЕСТОВЫЕ МЕТОДЫ ==========
    
    public static void main(String[] args) {
        System.out.println("=== ТЕСТИРОВАНИЕ ЗАДАЧ ПО СТРИМАМ JAVA ===\n");

        // Запуск всех задач
        testTask1();
        testTask2();
        testTask3();
        testTask4();
        testTask5();
        testTask6();
        testTask7();
        testTask8();
        testTask9();
        testTask10();
        testTask11();
        testTask12();
        testTask13();
        testTask14();
        testTask15();
        testTask16();
        testTask17();
        testTask18();
        testTask19();
        testTask20();
    }

    // ========== ТЕСТ ЗАДАЧИ 1 ==========
    private static void testTask1() {
        System.out.println("ЗАДАЧА 1: Группировка заказов по статусу с фильтрацией дорогих заказов");
        List<Order> orders = Arrays.asList(
                new Order(1L, "Иван Петров", OrderStatus.PENDING, 1500.0, LocalDateTime.now().minusDays(1)),
                new Order(2L, "Мария Сидорова", OrderStatus.PROCESSING, 2300.0, LocalDateTime.now().minusDays(2)),
                new Order(3L, "Алексей Козлов", OrderStatus.SHIPPED, 1800.0, LocalDateTime.now().minusDays(3)),
                new Order(4L, "Елена Волкова", OrderStatus.DELIVERED, 3200.0, LocalDateTime.now().minusDays(4)),
                new Order(5L, "Дмитрий Соколов", OrderStatus.PENDING, 950.0, LocalDateTime.now().minusDays(5)), // Должен быть исключен (<1000)
                new Order(6L, "Анна Морозова", OrderStatus.CANCELLED, 2100.0, LocalDateTime.now().minusDays(6)),
                new Order(7L, "Петр Иванов", OrderStatus.PROCESSING, 500.0, LocalDateTime.now().minusDays(7)) // Должен быть исключен (<1000)
        );

        try {
            Map<OrderStatus, List<Order>> groupedOrders = groupOrdersByStatus(orders);
            groupedOrders.forEach((status, orderList) -> {
                System.out.println(status + ": " + orderList.size() + " заказов");
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 2 ==========
    private static void testTask2() {
        System.out.println("ЗАДАЧА 2: Средняя стоимость продаж с фильтрацией и округлением");
        List<Sale> sales = Arrays.asList(
                new Sale(1L, "Ноутбук", 45000.0, 1, LocalDate.now()), // Должен быть исключен (количество <2)
                new Sale(2L, "Мышь", 1200.0, 2, LocalDate.now()), // Должен быть исключен (цена <5000)
                new Sale(3L, "Клавиатура", 3500.0, 1, LocalDate.now()), // Должен быть исключен (цена <5000)
                new Sale(4L, "Монитор", 25000.0, 1, LocalDate.now()), // Должен быть исключен (количество <2)
                new Sale(5L, "Коврик", 500.0, 3, LocalDate.now()), // Должен быть исключен (цена <5000)
                new Sale(6L, "Телефон", 15000.0, 2, LocalDate.now()), // Подходит
                new Sale(7L, "Планшет", 12000.0, 3, LocalDate.now()), // Подходит
                new Sale(8L, "Наушники", 8000.0, 1, LocalDate.now()) // Должен быть исключен (количество <2)
        );

        try {
            Double averagePrice = calculateAverageSalePrice(sales);
            System.out.println("Средняя цена продажи: " + averagePrice);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 3 ==========
    private static void testTask3() {
        System.out.println("ЗАДАЧА 3: Извлечение длинных слов из документов");
        List<Document> documents = Arrays.asList(
                new Document(1L, "Документ 1", Arrays.asList("Привет мир", "Java программирование", "Код123")), // "Код123" должен быть исключен (содержит цифры)
                new Document(2L, "Документ 2", Arrays.asList("Стримы в Java", "Функциональное программирование", "Тест")), // "Тест" должен быть исключен (<5 символов)
                new Document(3L, "Документ 3", Arrays.asList("Коллекции и стримы", "Лямбда выражения", "Алгоритмы2024")), // "Алгоритмы2024" должен быть исключен (содержит цифры)
                new Document(4L, "Документ 4", Arrays.asList("Машинное обучение", "Искусственный интеллект", "Нейронные сети"))
        );

        try {
            List<Word> words = extractAllWords(documents);
            words.forEach(word -> System.out.println(word.getText() + " (длина: " + word.getLength() + ")"));
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 4 ==========
    private static void testTask4() {
        System.out.println("ЗАДАЧА 4: Максимальная зарплата по отделам с фильтрацией");
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Иван Петров", "IT", 80000.0, LocalDate.of(2020, 1, 15)), // Подходит
                new Employee(2L, "Мария Сидорова", "HR", 60000.0, LocalDate.of(2019, 3, 20)), // Подходит
                new Employee(3L, "Алексей Козлов", "IT", 95000.0, LocalDate.of(2021, 6, 10)), // Подходит
                new Employee(4L, "Елена Волкова", "Finance", 70000.0, LocalDate.of(2018, 9, 5)), // Подходит
                new Employee(5L, "Дмитрий Соколов", "IT", 75000.0, LocalDate.of(2022, 2, 28)), // Подходит
                new Employee(6L, "Анна Морозова", "HR", 55000.0, LocalDate.of(2020, 11, 12)), // Подходит
                new Employee(7L, "Петр Иванов", "IT", 45000.0, LocalDate.of(2023, 1, 1)), // Должен быть исключен (<50000)
                new Employee(8L, "Светлана Козлова", "HR", 30000.0, LocalDate.of(2023, 2, 1)) // Должен быть исключен (<50000)
        );

        try {
            Map<String, Double> maxSalaries = findMaxSalaryByDepartment(employees);
            maxSalaries.forEach((department, maxSalary) -> {
                System.out.println(department + ": " + maxSalary);
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 5 ==========
    private static void testTask5() {
        System.out.println("ЗАДАЧА 5: Подсчет активных задач по исполнителям");
        List<Project> projects = Arrays.asList(
                new Project(1L, "Проект А", Arrays.asList(
                        new Task(1L, "Задача 1", Arrays.asList("Иван", "Мария"), TaskStatus.TODO), // Подходит
                        new Task(2L, "Задача 2", Arrays.asList("Алексей"), TaskStatus.IN_PROGRESS), // Подходит
                        new Task(3L, "Задача 3", Arrays.asList(), TaskStatus.TODO) // Должна быть исключена (пустой список)
                )),
                new Project(2L, "Проект Б", Arrays.asList(
                        new Task(4L, "Задача 4", Arrays.asList("Мария", "Елена"), TaskStatus.DONE), // Должна быть исключена (DONE)
                        new Task(5L, "Задача 5", Arrays.asList("Иван"), TaskStatus.TODO), // Подходит
                        new Task(6L, "Задача 6", Arrays.asList("Петр"), TaskStatus.IN_PROGRESS) // Подходит
                ))
        );

        try {
            Map<String, Long> taskCounts = countTasksByAssignee(projects);
            taskCounts.forEach((assignee, count) -> {
                System.out.println(assignee + ": " + count + " задач");
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 6 ==========
    private static void testTask6() {
        System.out.println("ЗАДАЧА 6: Поиск самого продуктивного автора среди современных книг");
        List<Book> books = Arrays.asList(
                new Book(1L, "Java для начинающих", Arrays.asList("Иван Петров"), 2020, "Программирование"), // Подходит (после 2010)
                new Book(2L, "Алгоритмы и структуры данных", Arrays.asList("Мария Сидорова", "Алексей Козлов"), 2019, "Программирование"), // Подходит (после 2010)
                new Book(3L, "Продвинутый Java", Arrays.asList("Иван Петров"), 2021, "Программирование"), // Подходит (после 2010)
                new Book(4L, "Базы данных", Arrays.asList("Елена Волкова"), 2020, "IT"), // Подходит (после 2010)
                new Book(5L, "Веб-разработка", Arrays.asList("Иван Петров", "Дмитрий Соколов"), 2022, "Программирование"), // Подходит (после 2010)
                new Book(6L, "Старая книга", Arrays.asList("Петр Иванов"), 2005, "История"), // Должна быть исключена (до 2010)
                new Book(7L, "Книга без автора", Arrays.asList(), 2015, "Наука") // Должна быть исключена (пустой список авторов)
        );

        try {
            String mostProductiveAuthor = findMostProductiveAuthor(books);
            System.out.println("Самый продуктивный автор: " + mostProductiveAuthor);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 7 ==========
    private static void testTask7() {
        System.out.println("ЗАДАЧА 7: Поиск самой продаваемой категории среди дорогих товаров");
        List<OrderWithItems> orders = Arrays.asList(
                new OrderWithItems(1L, "Иван Петров", Arrays.asList(
                        new OrderItem(1L, "Ноутбук", "Электроника", 1, 45000.0), // Подходит (>1000)
                        new OrderItem(2L, "Мышь", "Электроника", 2, 1200.0) // Подходит (>1000)
                ), LocalDateTime.now()),
                new OrderWithItems(2L, "Мария Сидорова", Arrays.asList(
                        new OrderItem(3L, "Книга Java", "Книги", 1, 1500.0), // Подходит (>1000)
                        new OrderItem(4L, "Ручка", "Канцелярия", 5, 50.0) // Должна быть исключена (<1000)
                ), LocalDateTime.now()),
                new OrderWithItems(3L, "Алексей Козлов", Arrays.asList(
                        new OrderItem(5L, "Телефон", "Электроника", 1, 30000.0), // Подходит (>1000)
                        new OrderItem(6L, "Чехол", "Аксессуары", 2, 800.0) // Должна быть исключена (<1000)
                ), LocalDateTime.now())
        );

        try {
            String bestCategory = findBestSellingCategory(orders);
            System.out.println("Самая продаваемая категория: " + bestCategory);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 8 ==========
    private static void testTask8() {
        System.out.println("ЗАДАЧА 8: Разделение студентов по среднему баллу с фильтрацией");
        List<Student> students = Arrays.asList(
                new Student(1L, "Иван Петров", "ИТ-21", 4.5, 95), // Подходит (посещаемость >80%)
                new Student(2L, "Мария Сидорова", "ИТ-21", 3.8, 88), // Подходит (посещаемость >80%)
                new Student(3L, "Алексей Козлов", "ИТ-22", 4.2, 92), // Подходит (посещаемость >80%)
                new Student(4L, "Елена Волкова", "ИТ-22", 3.5, 85), // Подходит (посещаемость >80%)
                new Student(5L, "Дмитрий Соколов", "ИТ-21", 4.8, 98), // Подходит (посещаемость >80%)
                new Student(6L, "Петр Иванов", "ИТ-23", 4.0, 75), // Должен быть исключен (посещаемость <80%)
                new Student(7L, "Анна Смирнова", "ИТ-23", 3.9, 70) // Должен быть исключен (посещаемость <80%)
        );

        try {
            Map<Boolean, List<Student>> partitioned = partitionStudentsByGrade(students);
            System.out.println("Отличники (средний балл > 4.0): " + partitioned.get(true).size());
            System.out.println("Остальные: " + partitioned.get(false).size());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 9 ==========
    private static void testTask9() {
        System.out.println("ЗАДАЧА 9: Общая стоимость товаров на складе с фильтрацией");
        List<Product> products = Arrays.asList(
                new Product(1L, "Ноутбук", 45000.0, 5, "Электроника"), // Подходит (количество >0)
                new Product(2L, "Мышь", 1200.0, 20, "Электроника"), // Подходит (количество >0)
                new Product(3L, "Клавиатура", 3500.0, 15, "Электроника"), // Подходит (количество >0)
                new Product(4L, "Монитор", 25000.0, 8, "Электроника"), // Подходит (количество >0)
                new Product(5L, "Коврик", 500.0, 50, "Аксессуары"), // Подходит (количество >0)
                new Product(6L, "Телефон", 30000.0, 0, "Электроника"), // Должен быть исключен (количество =0)
                new Product(7L, "Планшет", 20000.0, 0, "Электроника"), // Должен быть исключен (количество =0)
                new Product(8L, "Часы", 15000.0, 3, "Аксессуары"), // Подходит (количество >0)
                new Product(9L, "Наушники", 8000.0, 2, "Аксессуары"), // Подходит (количество >0)
                new Product(10L, "Клавиатура", 2000.0, 1, "Периферия"), // Подходит (количество >0)
                new Product(11L, "Мышь", 800.0, 1, "Периферия"), // Подходит (количество >0)
                new Product(12L, "Коврик", 300.0, 1, "Периферия") // Подходит (количество >0)
        );

        try {
            Double totalValue = calculateTotalInventoryValue(products);
            System.out.println("Общая стоимость товаров на складе: " + totalValue);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 10 ==========
    private static void testTask10() {
        System.out.println("ЗАДАЧА 10: Группировка названий блюд по типу с фильтрацией");
        List<RestaurantOrder> orders = Arrays.asList(
            new RestaurantOrder(1L, "Борщ", "Супы", 250.0, LocalDateTime.now()), // Подходит (>200)
            new RestaurantOrder(2L, "Стейк", "Мясо", 800.0, LocalDateTime.now()), // Подходит (>200)
            new RestaurantOrder(3L, "Салат Цезарь", "Салаты", 300.0, LocalDateTime.now()), // Подходит (>200)
            new RestaurantOrder(4L, "Куриный суп", "Супы", 200.0, LocalDateTime.now()), // Должно быть исключено (=200)
            new RestaurantOrder(5L, "Рыба на гриле", "Рыба", 600.0, LocalDateTime.now()), // Подходит (>200)
            new RestaurantOrder(6L, "Хлеб", "Выпечка", 50.0, LocalDateTime.now()), // Должно быть исключено (<200)
            new RestaurantOrder(7L, "Суп", "Супы", 150.0, LocalDateTime.now()) // Должно быть исключено (<200)
        );
        
        try {
            Map<String, List<String>> groupedDishes = groupDishNamesByType(orders);
            groupedDishes.forEach((type, dishNames) -> {
                System.out.println(type + ": " + dishNames);
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 11 ==========
    private static void testTask11() {
        System.out.println("ЗАДАЧА 11: Средняя продолжительность длинных тренировок с фильтрацией");
        List<Workout> workouts = Arrays.asList(
            new Workout(1L, "Иван Петров", "Силовая", 90, LocalDate.now()), // Подходит (>60, не "Бег")
            new Workout(2L, "Мария Сидорова", "Кардио", 45, LocalDate.now()), // Должна быть исключена (<60)
            new Workout(3L, "Алексей Козлов", "Йога", 75, LocalDate.now()), // Подходит (>60, не "Бег")
            new Workout(4L, "Елена Волкова", "Плавание", 120, LocalDate.now()), // Подходит (>60, не "Бег")
            new Workout(5L, "Дмитрий Соколов", "Бег", 30, LocalDate.now()), // Должна быть исключена (<60)
            new Workout(6L, "Петр Иванов", "Бег", 90, LocalDate.now()), // Должна быть исключена (тип "Бег")
            new Workout(7L, "Анна Смирнова", "Пилатес", 80, LocalDate.now()) // Подходит (>60, не "Бег")
        );
        
        try {
            Double averageDuration = calculateAverageLongWorkoutDuration(workouts);
            System.out.println("Средняя продолжительность длинных тренировок: " + averageDuration + " минут");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 12 ==========
    private static void testTask12() {
        System.out.println("ЗАДАЧА 12: Группировка книг по жанру с сортировкой по рейтингу и фильтрацией");
        List<BookWithRating> books = Arrays.asList(
            new BookWithRating(1L, "1984", "Джордж Оруэлл", "Антиутопия", 4.5, 1949), // Подходит (рейтинг >4.0)
            new BookWithRating(2L, "Война и мир", "Лев Толстой", "Классика", 4.8, 1869), // Подходит (рейтинг >4.0)
            new BookWithRating(3L, "Гарри Поттер", "Джоан Роулинг", "Фэнтези", 4.7, 1997), // Подходит (рейтинг >4.0)
            new BookWithRating(4L, "Мастер и Маргарита", "Михаил Булгаков", "Классика", 4.6, 1967), // Подходит (рейтинг >4.0)
            new BookWithRating(5L, "Властелин колец", "Джон Толкин", "Фэнтези", 4.9, 1954), // Подходит (рейтинг >4.0)
            new BookWithRating(6L, "Плохая книга", "Автор", "Детектив", 3.5, 2020), // Должна быть исключена (рейтинг <4.0)
            new BookWithRating(7L, "Еще хуже", "Автор2", "Роман", 2.8, 2021) // Должна быть исключена (рейтинг <4.0)
        );
        
        try {
            Map<String, List<BookWithRating>> groupedBooks = groupBooksByGenreSortedByRating(books);
            groupedBooks.forEach((genre, bookList) -> {
                System.out.println(genre + ":");
                bookList.forEach(book -> System.out.println("  " + book.getTitle() + " (рейтинг: " + book.getRating() + ")"));
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 13 ==========
    private static void testTask13() {
        System.out.println("ЗАДАЧА 13: Извлечение уникальных тегов с фильтрацией");
        List<Post> posts = Arrays.asList(
            new Post(1L, "Красивый закат", Arrays.asList("природа", "фото", "закат"), LocalDateTime.now()), // "фото" должно быть исключено (<3 символа)
            new Post(2L, "Новая книга", Arrays.asList("книги", "чтение", "литература"), LocalDateTime.now()), // Все подходят (>3 символа)
            new Post(3L, "Прогулка в парке", Arrays.asList("природа", "прогулка", "отдых"), LocalDateTime.now()), // Все подходят (>3 символа)
            new Post(4L, "Готовлю ужин", Arrays.asList("готовка", "еда", "рецепт"), LocalDateTime.now()), // "еда" должно быть исключено (<3 символа)
            new Post(5L, "Короткие теги", Arrays.asList("а", "б", "в", "г", "д", "е", "ж", "з", "и", "й", "к", "л", "м", "н", "о", "п", "р", "с", "т", "у", "ф", "х", "ц", "ч", "ш", "щ", "ъ", "ы", "ь", "э", "ю", "я"), LocalDateTime.now()) // Все должны быть исключены (<3 символа)
        );
        
        try {
            List<String> uniqueTags = extractUniqueTags(posts);
            System.out.println("Уникальные теги: " + uniqueTags);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 14 ==========
    private static void testTask14() {
        System.out.println("ЗАДАЧА 14: Средняя цена топ-3 товаров с фильтрацией");
        List<ExpensiveProduct> products = Arrays.asList(
            new ExpensiveProduct(1L, "Ноутбук", 45000.0, "Электроника", 15), // Подходит (продажи >10)
            new ExpensiveProduct(2L, "Телефон", 35000.0, "Электроника", 25), // Подходит (продажи >10)
            new ExpensiveProduct(3L, "Планшет", 25000.0, "Электроника", 20), // Подходит (продажи >10)
            new ExpensiveProduct(4L, "Наушники", 8000.0, "Аксессуары", 50), // Подходит (продажи >10)
            new ExpensiveProduct(5L, "Часы", 15000.0, "Аксессуары", 30), // Подходит (продажи >10)
            new ExpensiveProduct(6L, "Клавиатура", 3000.0, "Периферия", 40), // Подходит (продажи >10)
            new ExpensiveProduct(7L, "Мышь", 2000.0, "Периферия", 5), // Должна быть исключена (продажи <10)
            new ExpensiveProduct(8L, "Коврик", 1000.0, "Аксессуары", 8) // Должна быть исключена (продажи <10)
        );
        
        try {
            Double averagePrice = calculateAveragePriceOfTop3Products(products);
            System.out.println("Средняя цена топ-3 товаров: " + averagePrice);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 15 ==========
    private static void testTask15() {
        System.out.println("ЗАДАЧА 15: Группировка участников с пропуском и фильтрацией");
        List<Participant> participants = Arrays.asList(
            new Participant(1L, "Иван Петров", "Профессионалы", 95, 1), // Должен быть пропущен (первые 2)
            new Participant(2L, "Мария Сидорова", "Любители", 88, 2), // Должна быть пропущена (первые 2)
            new Participant(3L, "Алексей Козлов", "Профессионалы", 92, 3), // Подходит (балл >70)
            new Participant(4L, "Елена Волкова", "Любители", 85, 4), // Подходит (балл >70)
            new Participant(5L, "Дмитрий Соколов", "Профессионалы", 90, 5), // Подходит (балл >70)
            new Participant(6L, "Петр Иванов", "Любители", 65, 6), // Должен быть исключен (балл <70)
            new Participant(7L, "Анна Смирнова", "Профессионалы", 60, 7) // Должна быть исключена (балл <70)
        );
        
        try {
            Map<String, List<Participant>> grouped = groupParticipantsByCategorySkippingFirst2(participants);
            grouped.forEach((category, participantList) -> {
                System.out.println(category + ": " + participantList.size() + " участников");
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 16 ==========
    private static void testTask16() {
        System.out.println("ЗАДАЧА 16: Проверка наличия критических задач с фильтрацией");
        List<ProjectWithTasks> projects = Arrays.asList(
            new ProjectWithTasks(1L, "Проект А", Arrays.asList(
                new TaskWithPriority(1L, "Задача 1", "HIGH", "TODO"), // Должна быть исключена (не CRITICAL)
                new TaskWithPriority(2L, "Задача 2", "MEDIUM", "IN_PROGRESS") // Должна быть исключена (не CRITICAL)
            ), "ACTIVE"),
            new ProjectWithTasks(2L, "Проект Б", Arrays.asList(
                new TaskWithPriority(3L, "Задача 3", "LOW", "DONE"), // Должна быть исключена (DONE)
                new TaskWithPriority(4L, "Задача 4", "CRITICAL", "TODO") // Подходит (CRITICAL, не DONE)
            ), "ACTIVE"),
            new ProjectWithTasks(3L, "Проект В", Arrays.asList(
                new TaskWithPriority(5L, "Задача 5", "CRITICAL", "DONE") // Должна быть исключена (DONE)
            ), "ACTIVE")
        );
        
        try {
            Boolean hasCritical = hasAnyCriticalTask(projects);
            System.out.println("Есть критические задачи: " + hasCritical);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 17 ==========
    private static void testTask17() {
        System.out.println("ЗАДАЧА 17: Проверка качества и средняя оценка с фильтрацией");
        List<QualityProduct> products = Arrays.asList(
            new QualityProduct(1L, "Товар 1", 8.5, true, "Электроника"), // Подходит (оценка >7.0)
            new QualityProduct(2L, "Товар 2", 9.2, true, "Электроника"), // Подходит (оценка >7.0)
            new QualityProduct(3L, "Товар 3", 7.8, true, "Одежда"), // Подходит (оценка >7.0)
            new QualityProduct(4L, "Товар 4", 8.9, true, "Одежда"), // Подходит (оценка >7.0)
            new QualityProduct(5L, "Товар 5", 6.5, true, "Электроника"), // Должен быть исключен (оценка <7.0)
            new QualityProduct(6L, "Товар 6", 5.0, true, "Одежда") // Должен быть исключен (оценка <7.0)
        );
        
        try {
            Double averageQuality = checkAllProductsAndCalculateAverageQuality(products);
            System.out.println("Средняя оценка качества: " + averageQuality);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 18 ==========
    private static void testTask18() {
        System.out.println("ЗАДАЧА 18: Группировка пользователей без администраторов с фильтрацией");
        List<UserWithPermissions> users = Arrays.asList(
            new UserWithPermissions(1L, "Иван Петров", "IT", Arrays.asList("read", "write"), true), // Подходит (нет admin, активен)
            new UserWithPermissions(2L, "Мария Сидорова", "HR", Arrays.asList("admin", "read"), true), // Должна быть исключена (есть admin)
            new UserWithPermissions(3L, "Алексей Козлов", "IT", Arrays.asList("read"), true), // Подходит (нет admin, активен)
            new UserWithPermissions(4L, "Елена Волкова", "Finance", Arrays.asList("read", "write"), true), // Подходит (нет admin, активен)
            new UserWithPermissions(5L, "Дмитрий Соколов", "IT", Arrays.asList("admin", "read", "write"), true), // Должен быть исключен (есть admin)
            new UserWithPermissions(6L, "Петр Иванов", "IT", Arrays.asList("read"), false), // Должен быть исключен (неактивен)
            new UserWithPermissions(7L, "Анна Смирнова", "HR", Arrays.asList("read", "write"), true) // Подходит (нет admin, активен)
        );
        
        try {
            Map<String, List<UserWithPermissions>> grouped = groupUsersByDepartmentExcludingAdmins(users);
            grouped.forEach((department, userList) -> {
                System.out.println(department + ": " + userList.size() + " пользователей");
            });
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 19 ==========
    private static void testTask19() {
        System.out.println("ЗАДАЧА 19: Поиск первой книги с высоким рейтингом с фильтрацией");
        List<Genre> genres = Arrays.asList(
            new Genre("Фантастика", Arrays.asList(
                new BookWithRating(1L, "Дюна", "Фрэнк Герберт", "Фантастика", 4.2, 1965), // Должна быть исключена (рейтинг <4.5)
                new BookWithRating(2L, "Основание", "Айзек Азимов", "Фантастика", 4.6, 1951) // Должна быть исключена (год <1950)
            )),
            new Genre("Классика", Arrays.asList(
                new BookWithRating(3L, "Война и мир", "Лев Толстой", "Классика", 4.8, 1869), // Должна быть исключена (год <1950)
                new BookWithRating(4L, "Анна Каренина", "Лев Толстой", "Классика", 4.3, 1877) // Должна быть исключена (год <1950)
            )),
            new Genre("Современная литература", Arrays.asList(
                new BookWithRating(5L, "Современная книга", "Автор", "Современная литература", 4.7, 2020), // Подходит (рейтинг >4.5, год >1950)
                new BookWithRating(6L, "Еще одна книга", "Автор2", "Современная литература", 4.9, 2015) // Подходит (рейтинг >4.5, год >1950)
            ))
        );
        
        try {
            Optional<BookWithRating> firstHighRated = findFirstHighRatedBook(genres);
            firstHighRated.ifPresent(book -> 
                System.out.println("Первая книга с рейтингом > 4.5: " + book.getTitle())
            );
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }

    // ========== ТЕСТ ЗАДАЧИ 20 ==========
    private static void testTask20() {
        System.out.println("ЗАДАЧА 20: Поиск столика и средняя вместимость с фильтрацией");
        List<Table> tables = Arrays.asList(
            new Table(1L, 4, true, "У окна"), // Должен быть исключен (вместимость <=4)
            new Table(2L, 2, false, "В центре"), // Должен быть исключен (недоступен)
            new Table(3L, 6, true, "В углу"), // Подходит (доступен, вместимость >4)
            new Table(4L, 4, false, "У входа"), // Должен быть исключен (недоступен)
            new Table(5L, 8, true, "VIP зона"), // Подходит (доступен, вместимость >4)
            new Table(6L, 10, true, "Большой зал"), // Подходит (доступен, вместимость >4)
            new Table(7L, 3, true, "Малый столик") // Должен быть исключен (вместимость <=4)
        );
        
        try {
            Double averageCapacity = findAnyAvailableTableAndCalculateAverageCapacity(tables);
            System.out.println("Средняя вместимость столиков: " + averageCapacity);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();
    }
}