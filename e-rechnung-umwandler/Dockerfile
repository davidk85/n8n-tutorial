# E-Rechnung-Umwandler für Folge 29: Mustang (Apache 2.0) aus dem offiziellen Release auf GitHub, dazu ein kleiner
# HTTP-Dienst (Umwandler.java). POST /ubl mit ZUGFeRD-PDF, XRechnung CII oder UBL, Antwort ist immer UBL-XML.
FROM eclipse-temurin:21-jdk AS build
ARG MUSTANG=2.26.0
WORKDIR /opt/umwandler
ADD https://github.com/ZUGFeRD/mustangproject/releases/download/core-${MUSTANG}/Mustang-CLI-${MUSTANG}.jar mustang.jar
COPY Umwandler.java .
RUN javac -cp mustang.jar -d classes Umwandler.java

FROM eclipse-temurin:21-jre
WORKDIR /opt/umwandler
COPY --from=build /opt/umwandler/mustang.jar /opt/umwandler/classes ./
EXPOSE 8080
CMD ["java", "-cp", "mustang.jar:.", "Umwandler"]
