# customer-api

## How to run customer-api
```bash
mvn clean spring-boot:run
```
Service runs on:
http://localhost:8080

## Environment variables (customer-api only)

```
SNOWFLAKE_URL=jdbc:snowflake://xy12345.us-east-1.snowflakecomputing.com
SNOWFLAKE_USER=DEMO_USER
SNOWFLAKE_PASSWORD=DEMO_PASSWORD
SNOWFLAKE_WAREHOUSE=COMPUTE_WH
SNOWFLAKE_DATABASE=SNOWFLAKE_SAMPLE_DATA
SNOWFLAKE_SCHEMA=TPCDS_SF100TCL

KAFKA_BOOTSTRAP=localhost:9092
APP_KAFKA_TOPIC=customer-topic
```

## Example customer-api requests

Get paginated customers:
```bash
curl "http://localhost:8080/api/customers?page=1&size=20"
```

Fetch customer by ID and publish to Kafka:
```bash
curl "http://localhost:8080/api/customers/fetch/1"
```
