# AI Usage Log (`AI_LOG.md`)

## Session Metadata
- **Date:** December 7, 2026
- **Course / Assignment:** 261200 Object-Oriented Programming — Lecture 05 & Lab 05 (Inheritance & Code Reuse)
- **AI Model Used:** Gemini (Google)
- **Purpose:** Understanding Lecture 05/Lab 05 slides, designing OOP class hierarchy to avoid duplicate code, clarifying Java syntax (`extends`, `implements`, `@Override`, `abstract`, `instanceof`), and refining `Lab05.java` test cases.

---

## Prompt History & AI Interactions

### 1. Lecture & Lab Slide Summary
- **Prompt 1:** `สรุปสไลด์นี้มา`
  - **AI Response:** Summarized Lecture 05 (Inheritance, access modifiers, conformance, abstract classes, multiple inheritance/diamond problem) and Lab 05 (override resolution, `super`, `Object` class, `final`, `record`, and Lab 05 requirements/deadlines).
- **Prompt 2:** `อธิบายทีละหน้าแบบละเอียดดีกว่า`
  - **AI Response:** Provided a slide-by-slide breakdown of slides 1–38.

### 2. Clarifying Lab 05 Requirements
- **Prompt 3:** `คือlabเขาให้เราสร้างแค่interfaceหรอแล้วclass lab05ต้องทำยังไงเพราะยังไม่ได้implement intefaceเลย`
  - **AI Response:** Clarified that Lab 05 requires creating concrete/abstract classes that `implements` the interfaces designed in Lab 04 (at least 2 RPG character types and 2 accessory types) without duplicate code, and writing `Lab05.java` to demonstrate character interactions.

### 3. Architecture & Polymorphism Design
- **Prompt 4:** `คือถ้าอิงจากinterfaceที่ผมออกแบบมาคือผมต้องสร้างinterface character แล้ว extend ไป bryson sheep charmeloen กับ accessorie ที่ มีsubtype bangle bootแต่ปัญหาที่คิดว่าจะเจอคือผมจะเรียกพว getAttackBonus() canEvadeMud()ยังไงเพราะตอนเราเอาไปใส่ให้characterเราไม่สามารถรู้ได้ว่ามันคือbangleหรือboot` *(Attached image of Lab 04 interface design)*
  - **AI Response:** Explained two approaches:
    1. **Polymorphic dispatch via `applyStat(Character owner)` / `removeStat(Character owner)`** (Recommended): `Character.equip()` delegates stat modification to the `Accessory` itself so `Character` does not need to know whether the item is a `Bangle` or `Boot`.
    2. **Runtime type checking via `instanceof`** (Pattern matching in Java 16+).
- **Prompt 5:** `มา`
  - **AI Response:** Provided an example structure showing `BaseCharacter` (abstract class), `BrysonCharacter`, `SheepCharacter`, `BaseAccessory` (abstract class), `PowerBangle`, `MudBoot`, and a sample `Lab05.java`.

### 4. File Organization & Java Syntax Clarifications
- **Prompt 6:** `เราควรแยกไฟล์กี่ไฟล์ในการแบ่งทำinterfaceกับclassทั้งหมด`
  - **AI Response:** Explained Java's 1 public class/interface per `.java` file rule (15 files total for 3 characters + 2 accessories + abstract base classes + `Lab05.java`, or 13 files if implementing 2 characters).
- **Prompt 7:** `@Override ต้องเขียนทุกทีตอนimplementในclassเลยหรอกับตอนแก้จากsuperclassใข่ไหม`
  - **AI Response:** Clarified that `@Override` is optional technically, but best practice for both overriding superclass methods and implementing interface methods to catch signature typos at compile time.
- **Prompt 8:** `public abstract class BaseAccessory implements Accessory มันคือ abstract classที่เอาไว้ละmethodอะไรบางอย่างที่จะเกิดขึ้นในsub typeใช่ไหม`
  - **AI Response:** Explained the two roles of `abstract class`: leaving abstract methods for subclasses to implement, and preventing direct instantiation of generic base classes (`new BaseAccessory()`).

### 5. Conceptual Review & Design Refinement (User-Led Implementation)
- **Prompt 9:** `ผมอยากให้คุณเป็นตัวช่วยในการทำงานนี้มากกว่าทำแทนเพราะฉนั้นขอคำแนะนำในขอบเขตนี้คือผมต้องสร้างinterface Character ที่มีsubtype Bryson Sheep Chameloen interface Accessory ที่มีsubtype bangle bootหลังจากนั้นimplement class baseCharacterเพื่อลดความซ้ำซ้อนของพวกconstructerและ methodโดยรวมและอาจสร้างmethodเพิ่มเพื่อจัดการกับการapply statและimplement classสัตว์ทั้งสามตตัวแล้วก็สร้างBaseAccessoryในกรณีเดียวกันและimplement SpikeBangle MudBootไรงี้เเล้วพอตอนapply statก็เรียกจากAccessoryแต่ละตัวแต่ที่ยังงงคือทำไมต้องเช็คinstaceof BaseCharacter อยู่แล้วก็method addWeightทำไมไม่เรียกทีเดียวในพวกMudBoot SpikeBangle`
  - **AI Response:** Validated the user's architecture and explained:
    - Why `instanceof BaseCharacter` is needed if stat-mutating methods are only in `BaseCharacter` and not in `interface Character` (due to static typing of `Character owner`).
    - Why putting weight logic in `BaseAccessory` (or `BaseCharacter.equip`) avoids duplicating `weight` handling across `SpikeBangle`, `MudBoot`, and future accessories.
- **Prompt 10:** `implementเราสามารถสร้างmethodเพิ่มกี่อย่างก็ได้ขอแค่ทำงานได้ตามinterfaceใช่ไหม`
  - **AI Response:** Confirmed yes, while noting static type visibility limits when referencing objects by their interface type, and recommended appropriate access modifiers (`private`, `protected`, `public`).
- **Prompt 11:** `BrysonCharacter extends BaseCharacter implements Bryson extendsเอาไว้ใช้กับinterfaceไม่ใช่หรอ`
  - **AI Response:** Clarified `extends` (same type: class-to-class, interface-to-interface) vs. `implements` (class-to-interface), and keyword ordering.
- **Prompt 12:** `BrysonCharacterควรรับค่าstatไหมหรือกำหนดเลย`
  - **AI Response:** Compared hardcoding default stats in constructor vs. parameterized constructors vs. constructor overloading.
- **Prompt 13:** `getSpeedBonus()จะเรียกใช้ยังไง`
  - **AI Response:** Explained calling `getSpeedBonus()` internally inside `MudBoot.applyStat()`, externally on a `Boot`/`MudBoot` reference, or via `instanceof Boot` on an `Accessory` reference.
- **Prompt 14:** `ตั้งชื่อclassที่implementเหมือนinterfaceไม่ได้หรอ`
  - **AI Response:** Explained why class and interface names cannot collide in the same package/directory, and suggested naming conventions (`*Impl`, `*Character`, `SpikeBangle`, `MudBoot`).

### 6. Testing & `Lab05.java` Review
- **Prompt 15:** User shared their draft `Lab05.java` and asked `เทสให้ดูเท่านี้พอไหม`
  - **AI Response:** Reviewed the test harness and suggested 4 improvements: testing `unequip()`, printing stats before/after equip/unequip, testing `bryson.titanForm()`, and fixing spacing in `IO.println` strings.
- **Prompt 16:** `เขียนเพิ่มมา`
  - **AI Response:** Generated an updated `Lab05.java` incorporating the 4 suggested test additions.

---

## Summary of Changes & Artifacts Discussed

| Component / File | Role | AI Contribution Level |
| :--- | :--- | :--- |
| `Character.java`, `Bryson.java`, `Sheep.java`, `Chameleon.java` | RPG Character interfaces | Designed by user in Lab 04 |
| `Accessory.java`, `Bangle.java`, `Boot.java` | Accessory interfaces | Designed by user in Lab 04 |
| `BaseCharacter.java`, `BaseAccessory.java` | Abstract base classes for code reuse | Architecture & boilerplate guidance by AI; implemented by user |
| `BrysonCharacter.java`, `SheepCharacter.java`, `ChameleonCharacter.java` | Concrete character implementations | Concept & constructor guidance by AI; implemented by user |
| `SpikeBangle.java`, `MudBoot.java` | Concrete accessory implementations | `applyStat`/`removeStat` pattern guidance by AI; implemented by user |
| `Lab05.java` | Main test driver demonstrating interactions | Initial draft by user; expanded with `unequip()`, `titanForm()`, and before/after stat prints by AI |

---

## Verification & Audit Notes
- All code and design choices were reviewed against **261200 Lecture 05 & Lab 05** requirements (avoiding duplicate code via `abstract class`, `protected`, and `super`).
- The user explicitly directed the AI to act as a conceptual guide rather than writing the entire codebase, except for expanding `Lab05.java` upon explicit request.
