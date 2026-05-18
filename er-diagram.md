# 永鑫外卖系统ER图

```mermaid
erDiagram
    User {
        Long id PK
        String openid
        String name
        String phone
        String sex
        String idNumber
        String avatar
        LocalDateTime createTime
    }

    AddressBook {
        Long id PK
        Long userId FK
        String consignee
        String phone
        String sex
        String provinceCode
        String provinceName
        String cityCode
        String cityName
        String districtCode
        String districtName
        String detail
        String label
        Integer isDefault
    }

    Orders {
        Long id PK
        String number
        Integer status
        Long userId FK
        Long addressBookId FK
        LocalDateTime orderTime
        LocalDateTime checkoutTime
        Integer payMethod
        Integer payStatus
        BigDecimal amount
        String remark
        String userName
        String phone
        String address
        String consignee
        String cancelReason
        String rejectionReason
        LocalDateTime cancelTime
        LocalDateTime estimatedDeliveryTime
        Integer deliveryStatus
        LocalDateTime deliveryTime
        int packAmount
        int tablewareNumber
        Integer tablewareStatus
    }

    OrderDetail {
        Long id PK
        String name
        Long orderId FK
        Long dishId FK
        Long setmealId FK
        String dishFlavor
        Integer number
        BigDecimal amount
        String image
    }

    Dish {
        Long id PK
        String name
        Long categoryId FK
        BigDecimal price
        String image
        String description
        Integer status
        LocalDateTime createTime
        LocalDateTime updateTime
        Long createUser
        Long updateUser
    }

    Category {
        Long id PK
        Integer type
        String name
        Integer sort
        Integer status
        LocalDateTime createTime
        LocalDateTime updateTime
        Long createUser
        Long updateUser
    }

    DishFlavor {
        Long id PK
        Long dishId FK
        String name
        String value
    }

    Setmeal {
        Long id PK
        Long categoryId FK
        String name
        BigDecimal price
        Integer status
        String description
        String image
        LocalDateTime createTime
        LocalDateTime updateTime
        Long createUser
        Long updateUser
    }

    SetmealDish {
        Long id PK
        Long setmealId FK
        Long dishId FK
        String name
        BigDecimal price
        Integer copies
    }

    ShoppingCart {
        Long id PK
        String name
        Long userId FK
        Long dishId FK
        Long setmealId FK
        String dishFlavor
        Integer number
        BigDecimal amount
        String image
        LocalDateTime createTime
    }

    User ||--o{ AddressBook : has
    User ||--o{ Orders : places
    User ||--o{ ShoppingCart : owns
    AddressBook ||--o{ Orders : used_in
    Orders ||--o{ OrderDetail : contains
    Category ||--o{ Dish : contains
    Category ||--o{ Setmeal : contains
    Dish ||--o{ DishFlavor : has
    Dish ||--o{ OrderDetail : included_in
    Dish ||--o{ SetmealDish : part_of
    Dish ||--o{ ShoppingCart : added_to
    Setmeal ||--o{ OrderDetail : included_in
    Setmeal ||--o{ SetmealDish : consists_of
    Setmeal ||--o{ ShoppingCart : added_to
```