# Java Reflections Demo / Java 反射演示

This repository contains demo code for Java Reflection, covering basic reflection usage and how to implement dependency injection using reflection.  
Each class demonstrates different reflection techniques, including obtaining Class objects, accessing fields and methods (both static and instance), creating objects dynamically, type-safe casting, modifying private/final members, and simulating a simple DI framework.
本仓库包含 Java 反射的演示代码，包括反射的基础用法以及如何利用反射实现依赖注入。  
每个类演示了反射的不同用法，包括如何获取 Class 对象、访问字段和方法（静态和实例）、动态创建对象、类型安全转换，以及修改私有/最终成员。以及模拟 DI 框架。

---

## ✅ Video Links / 视频地址

* **YouTube:** https://www.youtube.com/watch?v=S1DfTUY-sSo
* **Bilibili:** [https://www.bilibili.com/video/BV1K4421w7zP/?vd_source=23b5db622da150259a2b5b6054b3e27a](https://www.bilibili.com/video/BV1K4421w7zP/?vd_source=23b5db622da150259a2b5b6054b3e27a)

---

## ✅ Features Demonstrated / 演示功能

| Class / 类名              | Concept / 概念                     | Description / 描述                                           |
| ------------------------- | ---------------------------------- | ------------------------------------------------------------ |
| `ReflectionBasicsDemo`    | Java Reflection / Java 反射        | Demonstrates obtaining Class objects, accessing fields/methods (static and instance), type-safe casting, dynamic object creation, and modifying private/final fields.<br>演示获取 Class 对象、访问字段/方法（静态和实例）、类型安全转换、动态实例化，以及修改私有/最终字段。 |
| `DependencyInjectionDemo` | Reflection-based DI / 反射依赖注入 | Shows how reflection can be used to simulate dependency injection, including manual injection, dynamic field access, and method invocation using annotations.<br>展示如何使用反射模拟依赖注入，包括手动注入、动态字段访问以及带注解方法调用。 |

---

## ✅ How to Run / 如何运行

### 1. Clone this repository / 克隆仓库

```bash
git clone https://github.com/yourname/java-reflection.git
cd java-reflection-demo
```

### 2. Compile and run / 编译运行

```bash
javac -d bin src/org/albertshen/*.java
java -cp bin org.albertshen.ReflectionBasicsDemo
java -cp bin org.albertshen.DependencyInjectionDemo
```

> Replace the main class with any demo class you want to run
> 根据需要运行不同演示类，替换 main 类即可

---

## ✅ How to Use / 如何使用

Each demo class contains a `main()` method that executes several examples:
每个演示类都包含 `main()` 方法，运行时会展示不同的功能示例。

**ReflectionBasicsDemo / 反射基础演示**

* `accessMembersNormally()` → Access static & instance fields/methods normally / 普通方式访问静态和实例字段、方法
* `getClassObjects()` → Obtaining `Class` objects (literal, instance, `Class.forName`) / 获取 Class 对象（类字面量、实例、Class.forName）
* `getDeclaredFields()`, `getPublicFields()`, `getSuperclassFields()` → Field introspection / 字段信息查看（声明字段、公有字段、父类字段）
* `getSpecificField()`, `nonExistentField()` → Access specific fields and handle exceptions / 访问指定字段并处理异常
* `staticField()`, `staticMethod()` → Access and invoke static fields/methods / 访问和调用静态字段/方法
* `createInstanceNoArg()`, `createInstanceWithParams()` → Dynamic instance creation / 动态创建对象（无参/有参构造）
* `runtimeTypeCheck()`, `typeSafeCast()` → Type checking & type-safe casting / 运行时类型检查与类型安全转换
* `accessInstanceField()`, `invokeInstanceMethod()`, `instanceFieldAndMethodAccess()` → Access/modify instance fields and invoke methods / 访问和修改实例字段并调用方法

**DependencyInjectionDemo / 依赖注入演示**

* `manualInjection()` → Manually wire dependencies without reflection / 手动创建对象并注入依赖
* `reflectionInjection()` → Dynamically inject dependencies using reflection and invoke annotated methods / 使用反射动态注入依赖并调用带注解方法

---

## ✅ Project Structure / 项目结构

```
src/org/albertshen/
 ├─ Address.java
 ├─ Autowired.java
 ├─ Bean.java
 ├─ Config.java
 ├─ Container.java
 ├─ Customer.java
 ├─ DependencyInjectionDemo.java
 ├─ Message.java
 ├─ MyAnnotation.java
 ├─ Order.java
 ├─ Person.java
 ├─ Printable.java
 ├─ ReflectionBasicsDemo.java
 └─ User.java
```

---

## ✅ Why This Project Exists / 项目目的

* To teach Java Reflection with clear, runnable examples
  通过可运行示例教学 Java 反射
* To demonstrate type-safe casting, dynamic method invocation, and field manipulation
  演示类型安全转换、动态方法调用以及字段操作
* To illustrate how dependency injection works and how reflection is used in frameworks like Spring
  演示依赖注入原理，以及反射在 Spring 等框架中的应用

---

## ✅ License / 许可

Feel free to use this code in tutorials, classrooms, and learning projects
可自由用于教程、课堂和学习项目
