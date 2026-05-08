# Build Guide

## Prerequisites

### System Requirements
- **Java**: JDK 17+ (Download from [oracle.com](https://www.oracle.com/java/technologies/downloads/))
- **Gradle**: 7.0+ (Usually included via wrapper)
- **Git**: For version control
- **RAM**: 2GB+ for building

### Verify Installation

```bash
java -version
gradle --version
git --version
```

## Setup Instructions

### 1. Clone Repository

```bash
git clone https://github.com/likekyle01/LIKE-Client-V1.git
cd LIKE-Client-V1
```

### 2. Environment Setup

#### Windows
```bash
# Set JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
```

#### macOS/Linux
```bash
# Set JAVA_HOME
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
export PATH=$JAVA_HOME/bin:$PATH
```

### 3. Build Configuration

Edit `gradle.properties`:

```properties
# Set Java version
org.gradle.java.home=/path/to/jdk-17

# Allocate RAM (adjust based on your system)
org.gradle.jvmargs=-Xmx2G
```

## Build Commands

### Clean Build
```bash
./gradlew clean
```

### Compile
```bash
./gradlew classes
```

### Build JAR
```bash
./gradlew build
```

### Full Build (Clean + Build)
```bash
./gradlew clean build
```

### Run Client (Dev Environment)
```bash
./gradlew runClient
```

### Generate Sources
```bash
./gradlew genSources
```

## Build Output

Successful builds produce:

```
build/
├── libs/
│   ├── LIKE-Client-V1-1.0.0.jar          ← Use this
│   ├── LIKE-Client-V1-1.0.0-sources.jar
│   └── LIKE-Client-V1-1.0.0-javadoc.jar
├── classes/
├── resources/
└── ...
```

## Troubleshooting

### Build Fails: "Java version mismatch"
**Solution**: Check Java version and JAVA_HOME:
```bash
java -version
echo $JAVA_HOME  # Linux/macOS
echo %JAVA_HOME%  # Windows
```

### Build Fails: "Gradle not found"
**Solution**: Use gradlew wrapper:
```bash
./gradlew --version  # Linux/macOS
gradle.bat --version  # Windows
```

### Build Fails: "Out of memory"
**Solution**: Increase heap size in gradle.properties:
```properties
org.gradle.jvmargs=-Xmx4G  # Increase to 4GB
```

### Build Fails: "Mixin errors"
**Solution**: Ensure AP processor is enabled:
```bash
./gradlew build -x test --debug
```

### Slow Build
**Solution**: Use build cache:
```bash
./gradlew build --build-cache
```

## Testing

### Run Unit Tests
```bash
./gradlew test
```

### Run Client in Debug Mode
```bash
./gradlew runClient --debug
```

## Installation

### Development
1. Run `./gradlew runClient`
2. Client launches automatically

### Production
1. Copy `build/libs/LIKE-Client-V1-1.0.0.jar` to `.minecraft/mods/`
2. Launch Minecraft with Fabric profile

## IDE Setup

### IntelliJ IDEA
1. Open project
2. Run `./gradlew idea`
3. Import generated IDEA files
4. Set Project SDK to Java 17

### Eclipse
1. Run `./gradlew eclipse`
2. Import into Eclipse
3. Configure build path

### VS Code
1. Install Extension Pack for Java
2. Open project
3. Run `./gradlew build`

## Gradle Tasks

### Available Tasks
```bash
./gradlew tasks
```

### Common Tasks
- `build` - Assemble and test
- `clean` - Delete build directory
- `test` - Run tests
- `runClient` - Run Minecraft client
- `genSources` - Generate source mappings
- `genRuns` - Generate run configurations

## Performance Optimization

### Faster Builds
```bash
# Use parallel builds
./gradlew build --parallel

# Use build cache
./gradlew build --build-cache

# Skip tests
./gradlew build -x test
```

### Daemon Mode (faster subsequent builds)
```bash
./gradlew build --daemon
```

## Publishing

### Create Release JAR
```bash
./gradlew build
cp build/libs/LIKE-Client-V1-1.0.0.jar LIKE-Client-V1-release.jar
```

### Sign JAR (Optional)
```bash
jarsigner -keystore keystore.jks LIKE-Client-V1-release.jar alias
```

## CI/CD Integration

### GitHub Actions
Create `.github/workflows/build.yml`:

```yaml
name: Build
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: 17
      - run: ./gradlew build
```

## Version Management

Update version in `gradle.properties`:
```properties
mod_version=1.0.1
```

Then rebuild:
```bash
./gradlew clean build
```

## Additional Resources

- [Fabric Documentation](https://fabricmc.net/wiki/)
- [Gradle Documentation](https://docs.gradle.org/)
- [Mixin Documentation](https://github.com/SpongePowered/Mixin/wiki)
- [Minecraft Wiki](https://minecraft.wiki/)
