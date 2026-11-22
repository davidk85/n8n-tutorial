# KoSIT-Validator (Apache 2.0) mit der offiziellen XRechnung-Konfiguration, für die E-Rechnung-Folgen (n8n 28–30).
# Aus den Releases auf GitHub gebaut, kein fremdes Image. Daemon-Modus: POST mit der Rechnung (XML) an /, Antwort ist
# der Prüfbericht; Statuscode 200 = annehmbar, 406 = abgelehnt.
FROM eclipse-temurin:21-jre
ARG VALIDATOR=1.6.3
ARG CONFIG=xrechnung-3.0.2-validator-configuration-2026-08-31
ARG CONFIG_TAG=v2026-08-31
WORKDIR /opt/validator
ADD https://github.com/itplr-kosit/validator/releases/download/v${VALIDATOR}/validator-${VALIDATOR}-standalone.jar validator.jar
ADD https://github.com/itplr-kosit/validator-configuration-xrechnung/releases/download/${CONFIG_TAG}/${CONFIG}.zip config.zip
RUN apt-get update && apt-get install -y --no-install-recommends unzip && rm -rf /var/lib/apt/lists/* \
  && mkdir config && unzip -q config.zip -d config && rm config.zip
EXPOSE 8080
CMD ["java", "-jar", "validator.jar", "-s", "config/scenarios.xml", "-r", "config", "-D", "-H", "0.0.0.0", "-P", "8080"]
