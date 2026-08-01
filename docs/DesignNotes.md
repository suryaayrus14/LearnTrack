# Design Notes

## 1. Why did I use ArrayList instead of an array?

- I used `ArrayList` instead of an array because the number of students, courses, and enrollments is not fixed. The administrator can add or remove records at any time, so it is difficult to decide the size of an array in advance.

- `ArrayList` provides dynamic resizing, allowing elements to be added and removed without managing the array size manually. It also offers useful built-in methods such as `add()`, `remove()`, `get()`, and `size()`, making the code simpler and easier to maintain.

---

## 2. Where did I use static members and why?

- I used static members in the `IdGenerator` utility class to generate unique IDs for Students, Courses, and Enrollments.

- The ID counters are declared as `static` because they should be shared across all objects. If they were instance variables, each object would maintain its own counter, resulting in duplicate IDs.

- Using `static` ensures that there is only one copy of each counter throughout the application, allowing every newly created object to receive a unique ID.

---

## 3. Where did I use inheritance and what did I gain from it?

- I used inheritance by making the `Student` and `Trainer` classes extend the `Person` class.

This represents an **IS-A** relationship:

- A Student is a Person.
- A Trainer is a Person.

- The common attributes such as ID, name, email, and active status are defined once in the `Person` class and inherited by both subclasses.

### Benefits of using inheritance

- Reduced code duplication.
- Improved code reusability.
- Easier maintenance, since common changes need to be made only in the `Person` class.
- Better organization by keeping shared attributes and behavior in a common superclass.