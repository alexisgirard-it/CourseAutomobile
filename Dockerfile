FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY src ./src

RUN mkdir -p build/classes && javac -encoding UTF-8 -d build/classes $(find src -name "*.java")

CMD ["java", "-cp", "build/classes", "partie1.Main", "--auto"]
