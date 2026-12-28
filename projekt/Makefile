DIR ?= /home/vodyanitsa/Documents/images

cat:
	@cat Makefile

build:
	mkdir -p bin
	javac -encoding UTF-8 -d bin htmlGenerator/src/*.java

run: build
	java -cp bin Main "$(DIR)"

open:
	xdg-open "$(DIR)/index.html" >/dev/null 2>&1 &

clear:
	find "$(DIR)" -type f -name '*.html' -exec rm -f {} \;

clean: clear
