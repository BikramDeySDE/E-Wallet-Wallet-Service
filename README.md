# E-Wallet-Wallet-Service
Wallet Service for E-Wallet Application created by Bikram Dey

# Zipkin Configuration
1. Update RestTeamplate Bean in Main Class : 
```
@Bean
@LoadBalanced
//RestTemplateBuilder --> automatically configured to share the traceid to another microservice
public RestTemplate getTemplate( RestTemplateBuilder templateBuilder ) {
  return templateBuilder.build();
}
```
2. Download Zipkin jar : https://github.com/albin-trainer/jbdl87/tree/main/zipkin
3. To start zipkin : (run on terminal)
```
set path=C:\Program Files\Java\jdk-17\bin
java -jar zipkin-server-3.4.2-exec.jar
```
4. add dependencies to the client services :
```
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-observation</artifactId>
</dependency>
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-tracing-bridge-otel</artifactId>
</dependency>
<dependency>
  <groupId>io.opentelemetry</groupId>
  <artifactId>opentelemetry-exporter-zipkin</artifactId>
</dependency>
```
5. application.properties
```
# zipkin
otel.traces.exporter=zipkin
otel.exporter.zipkin.endpoint=http://localhost:9411/api/v2/spans
# For Logging
management.endpoints.web.exposure.include=health,info,metrics,loggers,beans,env,mappings,trace,httptrace
logging.pattern.level=%5p [${spring.application.name:},%X{traceId:-},%X{spanId:-}]
```
