spring:
  application:
    name: ecommerce
  cloud:
    aws:
      region: us-east-1
      s3:
        bucket: ecommerce-bucket
      sns:
        topic: ecommerce-topic

server:
  port: 8080