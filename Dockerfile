FROM debian:stable-slim
COPY target/mongoboot mongoboot.bin
CMD mongoboot.bin