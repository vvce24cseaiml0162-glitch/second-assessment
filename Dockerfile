FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY src/calc.java src/calctest.java ./
RUN javac calc.java calctest.java
CMD ["java", "calc"]
