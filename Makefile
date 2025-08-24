clean:
	rm -rf build

build:
	mkdir build
	javac -d build *.java

run: clean build
	java -cp build Jaikin

dependencies:
	./install_maven.sh

help:
	@echo "Available targets:"
	@echo "  build  - Compile and package the project"
	@echo "  run    - Build and run the application"
	@echo "  clean  - Remove build artifacts"
	@echo "  help   - Show this help message"
