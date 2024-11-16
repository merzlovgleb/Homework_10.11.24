 /*public class formatting_Task_1 {
        public void processOrder(Order order) {
            // Проверка, достаточно ли товара на складе
            if (!isStockAvailable(order)) {
                System.out.println("Недостаточно товара на складе");
                return;
            }

            // Вычисление общей стоимости заказа с учётом скидок
            double totalPrice = calculateTotalPrice(order);

            // Обновление информации о заказе
            updateOrder(order, totalPrice);

            // Уменьшение количества на складе
            reduceStock(order.getProduct(), order.getQuantity());

            // Отправка подтверждения заказа
            System.out.println("Заказ успешно обработан");
            sendConfirmationEmail(order);
        }

        // Метод для проверки наличия достаточного количества товара на складе
        private boolean isStockAvailable(Order order) {
            return order.getQuantity() <= getAvailableStock(order.getProduct());
        }

        // Метод для расчета общей стоимости с учётом скидок
        private double calculateTotalPrice(Order order) {
            double discount = getDiscount(order);
            return order.getQuantity() * order.getProduct().getPrice() * (1 - discount);
        }

        // Метод для определения скидки
        private double getDiscount(Order order) {
            return order.getQuantity() > 10 ? 0.1 : 0;
        }

        // Метод для обновления информации о заказе
        private void updateOrder(Order order, double totalPrice) {
            order.setTotalPrice(totalPrice);
            order.setStatus("Обработан");
        }

        // Метод для уменьшения количества товара на складе
        private void reduceStock(Product product, int quantity) {
            // Логика для уменьшения количества товара на складе
        }

        // Метод для получения доступного количества товара на складе
        private int getAvailableStock(Product product) {
            // Логика для получения количества товара на складе
            return 0; // Примерное значение
        }

        // Метод для отправки подтверждения заказа
        private void sendConfirmationEmail(Order order) {
            // Логика для отправки письма с подтверждением заказа
        }
    }
 */