# Etapa de build: Java 24 + Maven
FROM eclipse-temurin:21.0.8_9-jdk AS build

ARG MAVEN_VERSION=3.9.7
ARG USER_HOME_DIR="/root"
ARG MAVEN_HOME="/opt/maven"

# Instala Maven
RUN apt-get update && \
    apt-get install -y curl && \
    curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz | tar -xz -C /opt && \
    ln -s /opt/apache-maven-${MAVEN_VERSION} ${MAVEN_HOME} && \
    ln -s ${MAVEN_HOME}/bin/mvn /usr/bin/mvn

ENV MAVEN_HOME=${MAVEN_HOME}
ENV PATH=${MAVEN_HOME}/bin:${PATH}

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -Pprod -DskipTests

# Etapa de runtime: solo Java 21
FROM eclipse-temurin:21.0.8_9-jdk

# Instala la librería nativa de Tomcat en la imagen de runtime
RUN apt-get update && \
    apt-get install -y libtcnative-1 && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 3000

ENTRYPOINT ["java", "-jar", "app.jar", "--spring-boot.run.jvmArguments=-XX:+UseContainerSupport -XX:MaxRAMPercentage=90.0 -XX:+UseG1GC"]
