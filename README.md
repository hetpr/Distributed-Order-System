# Distributed Order Management System

## Introduction
We have implemented event-driven distrbuted system that simulate order managment system using Java Springboot, Apache-camel and Saga design pattern.

## Project Design
![Screenshot 2024-01-20 at 6 02 54 PM](https://github.com/ahmadalammar/orders-managment/assets/17546520/12b88c1f-bc0f-47a4-ad56-0f10edf9a6b3)


## Installation Guide
* Start management servers (kafka-server and LRA coordinator)
  `cd management`
  `docker-compose up -d`

* Run `order-service`, `customer-service`, `payment-service`.

* Create a new order :
```
curl --location 'http://localhost:9901/api/v1/order' \
--header 'Content-Type: application/json' \
--data '{
    "id":"123",
    "itemName": "new item"
}'
```
* Get Order details :
```
curl --location 'http://localhost:9901/api/v1/order/123'
```