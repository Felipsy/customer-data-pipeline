# customer-data-pipeline

## How to run EVERYTHING

Start infrastructure:
```bash
docker compose up -d
```

Run customer-api:
```bash
cd customer-api
mvn clean spring-boot:run
```

Run kafka-consumer:
```bash
cd kafka-consumer
mvn clean spring-boot:run
```

## All required environment variables

```
SNOWFLAKE_URL=jdbc:snowflake://xy12345.us-east-1.snowflakecomputing.com
SNOWFLAKE_USER=DEMO_USER
SNOWFLAKE_PASSWORD=DEMO_PASSWORD
SNOWFLAKE_WAREHOUSE=COMPUTE_WH
SNOWFLAKE_DATABASE=SNOWFLAKE_SAMPLE_DATA
SNOWFLAKE_SCHEMA=TPCDS_SF100TCL

KAFKA_BOOTSTRAP=localhost:9092
APP_KAFKA_TOPIC=customer-topic

MONGODB_URI=mongodb://localhost:27017/customerdb
SPRING_KAFKA_CONSUMER_GROUP_ID=customer-consumer-group
```

## Full example requests

Publish a customer to Kafka:
```bash
curl "http://localhost:8080/api/customers/fetch/1"
```

List stored customers from MongoDB:
```bash
curl "http://localhost:8081/api/customers/mongo"
```

List paginated customers from Snowflake:
```bash
curl "http://localhost:8080/api/customers?page=1&size=20"
```
