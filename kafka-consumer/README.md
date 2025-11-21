# kafka-consumer

## How to run kafka-consumer
```bash
mvn clean spring-boot:run
```
Service runs on:
http://localhost:8081

## Environment variables (kafka-consumer only)

```
KAFKA_BOOTSTRAP=localhost:9092
APP_KAFKA_TOPIC=customer-topic
SPRING_KAFKA_CONSUMER_GROUP_ID=customer-consumer-group

MONGODB_URI=mongodb://localhost:27017/customerdb
```

## Example mongo requests

List all customers stored in MongoDB:
```bash
curl "http://localhost:8081/api/customers/mongo"
```
