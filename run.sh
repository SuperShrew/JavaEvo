#!/bin/bash
# Simple script to compile and run Processing sketches
CORE="processing-4.3/core/library/core.jar"
javac -cp ".:$CORE" $1.java && java -cp ".:$CORE" $1
