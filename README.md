# Dart to Kotlin Conversion

This directory contains the Kotlin versions of all the Dart classes from the parent directory.

## Converted Files

1. **Enums.kt** - UserType and BookingStatus enums
2. **User.kt** - Base User class
3. **Admin.kt** - Admin class extending User
4. **Customer.kt** - Customer class extending User
5. **ServiceProvider.kt** - ServiceProvider class extending User
6. **ServiceCategory.kt** - ServiceCategory data class
7. **TimeSlot.kt** - TimeSlot data class
8. **Booking.kt** - Booking class
9. **Notification.kt** - Notification class
10. **Review.kt** - Review class

## Key Conversion Notes

### Dart → Kotlin Syntax Changes

1. **Enums**: 
   - Dart: `enum UserType { customer, serviceProvider, admin }`
   - Kotlin: `enum class UserType { CUSTOMER, SERVICE_PROVIDER, ADMIN }`

2. **Classes**:
   - Dart: `class User { }` with constructor parameters
   - Kotlin: `open class User(var userId: Int, ...)` with primary constructor

3. **Inheritance**:
   - Dart: `class Admin extends User`
   - Kotlin: `class Admin(...) : User(...)`

4. **Lists**:
   - Dart: `List<Booking>` → Kotlin: `MutableList<Booking>`
   - Immutable lists: `List<T>` (read-only)

5. **Nullable Types**:
   - Dart: `ServiceProvider?` → Kotlin: `ServiceProvider?`
   - Both languages support nullable types with similar syntax

6. **DateTime**:
   - Dart: `DateTime` → Kotlin: `LocalDateTime` (java.time package)

7. **String Interpolation**:
   - Dart: `'User $name'` → Kotlin: `"User $name"`
   - Kotlin uses double quotes for string templates

8. **Named Parameters**:
   - Dart: `required this.userId` → Kotlin: Constructor parameters directly
   - Default parameters: `var isActive: Boolean = true`

9. **Assert/Require**:
   - Dart: `assert(condition, 'message')` → Kotlin: `require(condition) { "message" }`

10. **Collections Operations**:
    - Dart: `.where()`, `.any()`, `.map()` 
    - Kotlin: `.filter()`, `.any()`, `.map()` (similar functional programming style)

11. **Getters**:
    - Dart: `Duration get duration => ...`
    - Kotlin: `val duration: Duration get() = ...`

12. **Switch/When**:
    - Dart: `switch (action) { case 'suspend': ... }`
    - Kotlin: `when (action) { "suspend" -> ... }`

## Important Notes

- All `.dart` imports are removed as Kotlin files in the same package don't need explicit imports
- `println()` is used instead of `print()` for console output
- `String.format()` is used for decimal formatting
- `LocalDateTime.now()` replaces `DateTime.now()`
- `Duration.between()` replaces `DateTime.difference()`
- `IllegalArgumentException` is used instead of `ArgumentError`
- Data classes automatically generate `equals()`, `hashCode()`, `toString()`, and `copy()` methods

## Usage

These Kotlin classes can be used in any Kotlin/JVM project. Make sure to include the java.time package for date/time operations:

```kotlin
import java.time.LocalDateTime
import java.time.Duration
```

## Dependencies

- Java 8+ (for java.time API)
- Kotlin Standard Library
