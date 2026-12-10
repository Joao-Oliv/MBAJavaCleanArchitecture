# Imagem base com Java 25 e ferramentas de desenvolvimento
FROM mcr.microsoft.com/devcontainers/java:25

# (Opcional) Instale dependências do sistema operacional se seu projeto precisar
# RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
#     && apt-get -y install --no-install-recommends curl unzip

# Verifique se as versões estão corretas no build
RUN java -version && mvn -version