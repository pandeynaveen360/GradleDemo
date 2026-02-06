# Setup of basic gradle using cli:
```agsl
gradle init --use-defaults --type java-application
```

The above command will setup a basic gradle project

```agls
./gradlew build
```
To prepare a jar which is executable, you need to setup manifest property in`build.gradle`to identify what is the main class to execute
```groovy
jar {
    manifest {
        attributes (
                'Main-Class': 'org.example.Main'
        )
    }
}
```

The above command can build your project

```aiignore
./gradlew jar
```

The above command creates a new jar files in `build/lips` folder

```agls
java -jar build/lips/filename.jar
```

The above command will execute your code