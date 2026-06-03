# BT2 Payment Logging

## 1. Tạo database

```sql
CREATE DATABASE bt2_payment_logging;
```

## 2. Tạo user

```txt
POST http://localhost:8080/api/users
```

```json
{
  "username": "duy",
  "email": "duy@example.com"
}
```

## 3. Tạo account

```txt
POST http://localhost:8080/api/accounts
```

```json
{
  "userId": 1,
  "balance": 1000000
}
```

## 4. Tạo order

```txt
POST http://localhost:8080/api/orders
```

```json
{
  "userId": 1,
  "totalAmount": 500000
}
```

## 5. Thanh toán thành công - INFO

```txt
POST http://localhost:8080/api/payment/pay
```

```json
{
  "orderId": 1,
  "userId": 1,
  "amount": 500000
}
```

Log mong đợi:

```txt
INFO Payment successfully: orderId=1, userId=1, amount=500000.0, remainingBalance=500000.0, status=PAID
```

## 6. Lỗi nghiệp vụ - WARN

### Order không thuộc user

```json
{
  "orderId": 1,
  "userId": 2,
  "amount": 500000
}
```

### Order đã PAID

Gọi thanh toán lại order đã thanh toán.

### Không đủ tiền

```json
{
  "orderId": 1,
  "userId": 1,
  "amount": 999999
}
```

## 7. Giả lập lỗi hệ thống - ERROR

```json
{
  "orderId": 1,
  "userId": 1,
  "amount": 9999
}
```

Log mong đợi có Stack Trace vì dùng:

```java
log.error("System error while processing payment: orderId={}, userId={}, amount={}", orderId, userId, amount, e);
```

## 8. Ghi chú kỹ thuật

- `@Transactional` nằm tại `PaymentServiceImpl.pay()`.
- Nếu trừ tiền thành công nhưng cập nhật order lỗi, transaction sẽ rollback toàn bộ.
- Log thành công dùng `log.info()`.
- Lỗi nghiệp vụ dùng `log.warn()`.
- Lỗi hệ thống dùng `log.error(..., e)`.
- Không dùng `System.out.println()`.
