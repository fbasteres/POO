FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Copiamos todo el proyecto
COPY . .

# Compilamos toda la carpeta src
RUN find src/main/java -name "*.java" > sources.txt \
    && javac @sources.txt -d out

# MAIN_CLASS lo pasas por variable, ejemplo: pc3.ejercicio1.Main
CMD sh -c "java -cp out $MAIN_CLASS"
