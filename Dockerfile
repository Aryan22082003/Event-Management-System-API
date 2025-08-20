# Use a Maven image that includes JDK 17
FROM maven:3.9.6-eclipse-temurin-21

# Set the working directory inside the container
WORKDIR /app

# Copy the pom.xml file to download dependencies first (for caching)
COPY pom.xml .

# Download all project dependencies
RUN mvn dependency:go-offline

# Copy the rest of your project's source code
COPY src ./src

# Set the default command to run tests when the container starts
ENTRYPOINT ["mvn", "test"]