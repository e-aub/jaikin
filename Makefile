clean:
	rm -rf build

build:
	mkdir build
	javac -d build *.java

run: clean build
	java -cp build Jaikin

help:
	@echo "Available targets:"
	@echo "  build  - Compile and package the project"
	@echo "  run    - Build and run the application"
	@echo "  clean  - Remove build"
	@echo "  help   - Show this help message"
