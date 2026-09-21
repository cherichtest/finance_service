FROM ubuntu:latest
LABEL authors="dmitriychernenko"

ENTRYPOINT ["top", "-b"]