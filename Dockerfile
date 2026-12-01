FROM eclipse-temurin:25.0.5.1_2-jdk-noble

USER root

RUN mkdir -p /opt/recipes
WORKDIR /opt/recipes
COPY ./target/out/jvm/scala-3.10.1/recipes/universal/stage ./
EXPOSE 8080 8080
ENTRYPOINT ["./bin/recipes"]
