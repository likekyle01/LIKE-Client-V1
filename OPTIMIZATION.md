# FPS Optimization Guide

## Client-Side Optimizations

### 1. Module Selection

**Disable Heavy Modules**:
- Xray (block scanning is expensive)
- ESP (entity rendering)
- Tracers (render calculations)
- Fullbright (brightness calculations)

**Lightweight Modules**:
- Sprint
- Reach
- Velocity
- AutoTotem

### 2. Render Optimization

#### Entity Rendering
```java
// Cache entity lists
private static List<Entity> cachedEntities = new ArrayList<>();

// Update cache every N ticks
if (tickCounter++ % 10 == 0) {
    cachedEntities = world.getEntities();
}
```

#### Distance Culling
```java
private static final double MAX_RENDER_DISTANCE = 256;

if (entity.distanceTo(player) > MAX_RENDER_DISTANCE) {
    return; // Skip rendering
}
```

#### Batch Rendering
```java
// Group similar renders
MatrixStack matrices = context.getMatrices();
matrices.push();

for (Entity entity : entitiesToRender) {
    renderEntity(context, entity);
}

matrices.pop();
```

### 3. Code Optimization

#### Reduce Allocations
```java
// Bad - creates new ArrayList every frame
public void render() {
    List<Entity> entities = new ArrayList<>(world.getEntities());
}

// Good - reuse list
private final List<Entity> entityList = new ArrayList<>();

public void render() {
    entityList.clear();
    entityList.addAll(world.getEntities());
}
```

#### Cache Calculations
```java
// Bad - calculates every frame
public void render() {
    float health = player.getHealth();
    // 100 times in this method
}

// Good - calculate once
private float cachedHealth;

public void onTick(TickEvent event) {
    cachedHealth = player.getHealth();
}
```

#### Use Primitives
```java
// Bad - boxing overhead
List<Integer> numbers = new ArrayList<>();
for (int i = 0; i < 1000; i++) {
    numbers.add(i); // Boxing!
}

// Good - primitive array
int[] numbers = new int[1000];
for (int i = 0; i < 1000; i++) {
    numbers[i] = i;
}
```

### 4. Event System Optimization

#### Event Handler Selection
```java
// Only listen to events you need
@EventManager.Subscribe
public void onTick(TickEvent event) {
    if (!isEnabled()) return; // Early exit
}
```

#### Batch Processing
```java
private int tickCounter = 0;

@EventManager.Subscribe
public void onTick(TickEvent event) {
    if (tickCounter++ % 5 != 0) return; // Only every 5 ticks
    // Heavy operation
}
```

### 5. GUI Optimization

#### Lazy Rendering
```java
public void render(DrawContext context, int mouseX, int mouseY) {
    if (!needsRedraw) return; // Skip unchanged UI
    
    // Render...
    needsRedraw = false;
}
```

#### Texture Binding
```java
// Bad - bind/unbind every frame
for (Panel panel : panels) {
    bindTexture(panel.getTexture());
    panel.render();
    unbindTexture();
}

// Good - batch by texture
Map<Texture, List<Panel>> byTexture = new HashMap<>();
for (Map.Entry<Texture, List<Panel>> entry : byTexture.entrySet()) {
    bindTexture(entry.getKey());
    for (Panel panel : entry.getValue()) {
        panel.render();
    }
    unbindTexture();
}
```

### 6. Memory Management

#### Object Pooling
```java
private static final Queue<Vector3f> vectorPool = new LinkedList<>();

public static Vector3f getVector() {
    return vectorPool.isEmpty() ? new Vector3f() : vectorPool.poll();
}

public static void returnVector(Vector3f v) {
    vectorPool.offer(v);
}
```

#### GC Tuning
Increase heap size in launcher:
```
-Xmx2G -XX:+UseG1GC -XX:MaxGCPauseMillis=200
```

### 7. Mixin Optimization

#### Targeted Injection
```java
// Only inject where needed
@Inject(method = "tick", at = @At("HEAD"))
private void onTickHead(CallbackInfo ci) {
    // Only if necessary
    if (shouldIntercept()) {
        // Handle
    }
}
```

### 8. Network Optimization

#### Packet Batching
```java
private Queue<Packet<?>> packetQueue = new LinkedList<>();
private int sendCounter = 0;

public void onTick(TickEvent event) {
    if (sendCounter++ % 5 == 0) {
        sendBatchedPackets();
    }
}
```

## Minecraft Settings

### Video Settings
- **Render Distance**: 8-12 chunks
- **Max Framerate**: 60-144 FPS
- **Graphics**: Fast
- **Particles**: Decreased
- **Smooth Lighting**: Off
- **GUI Scale**: 2x
- **Brightness**: 100%

### Advanced Settings
- **Use VSync**: Off (for max FPS)
- **Anisotropic Filtering**: Off
- **Mipmap Levels**: Off
- **Entity Shadows**: Off

## System Optimization

### Java Arguments
```
-Xmx2G -Xms1G -XX:+UseG1GC -XX:MaxGCPauseMillis=200 -XX:+UnlockExperimentalVMOptions -XX:G1NewCollectionPercentThreshold=35
```

### OS Optimization
- Close background applications
- Disable Discord overlay
- Disable Windows Game Bar
- Update GPU drivers
- Disable fullscreen optimizations

## Profiling

### Use JFR (Java Flight Recorder)
```bash
java -XX:StartFlightRecording=delay=20s,duration=60s,filename=recording.jfr
```

### Analyze with JMC
- Open recording in Java Mission Control
- Check CPU usage
- Check memory allocation
- Check GC pauses

## Performance Checklist

- [ ] Remove unused modules
- [ ] Cache frequently used values
- [ ] Reduce entity iteration
- [ ] Batch render calls
- [ ] Minimize allocations
- [ ] Use primitive types
- [ ] Profile code regularly
- [ ] Update Java/GPU drivers
- [ ] Allocate sufficient RAM
- [ ] Use optimized video settings

## Benchmarking

### Measure FPS Impact
1. Disable all modules
2. Record baseline FPS
3. Enable one module
4. Measure FPS decrease
5. Note impact (% decrease)

### Module Optimization
Target modules should:
- Decrease FPS by <5% when enabled
- Use <10MB memory
- Complete in <1ms per tick

## Expected Performance

### High-End PC (RTX 3070+, i7+)
- **Baseline**: 200+ FPS
- **With Client**: 150+ FPS
- **All Modules**: 100+ FPS

### Mid-Range PC (GTX 1060, i5)
- **Baseline**: 100-150 FPS
- **With Client**: 80-120 FPS
- **All Modules**: 60+ FPS

### Low-End PC (GTX 1050, i3)
- **Baseline**: 60-80 FPS
- **With Client**: 50-70 FPS
- **Selective Modules**: 30-60 FPS
