FROM eclipse-temurin:24
COPY target/devop.jar second-devop.jar
CMD [ "java","-jar","second-devop.jar" ]