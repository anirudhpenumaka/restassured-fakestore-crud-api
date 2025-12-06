#  FakeStore API – CRUD Test Cases

This document contains all test scenarios automated using RestAssured + TestNG.

---

##  GET Product (GET /products/{id})

**Precondition:** Use `realProductId = 1`  
FakeStore has stable product IDs (1–20)

### ✔ Validations:
| Test Step | Expected Result |
|-----------|-----------------|
| Send GET /products/1 | Status = 200 |
| Validate product ID | id = 1 |
| Validate response JSON | Contains title, price, category |

---

##  UPDATE Product (PUT /products/{id})

**Depends on:** GET Product Test

### ✔ Validations:
| Test Step | Expected Result |
|-----------|-----------------|
| PUT /products/1 | Status = 200 |
| Send update payload | title → “Updated Product Name” |
| Validate response | Updated title returned |
| Validate ID | Still = 1 |

---

##  DELETE Product (DELETE /products/{id})

**Depends on:** UPDATE Test

### ✔ Validations:
| Test Step | Expected Result |
|-----------|-----------------|
| DELETE /products/1 | Status = 200 |
| Validate ID | id = 1 |
| Validate response | Returns same object (FakeStore behavior) |

---

##  CREATE Product (POST /products)

**Independent Test**  
FakeStore **returns 201** and mock id but does NOT actually store product.

### ✔ Validations:
| Test Step | Expected Result |
|-----------|-----------------|
| POST /products | Status = 201 |
| Validate title | “Automation Product” |
| Extract “id” | Save to `createdProductId` |
| JSON fields present | title, price, description |

---

##  Notes
- FakeStore does **not** save created products: POST → 201, but cannot GET that ID  
- Therefore POST is validated independently  
- GET / PUT / DELETE use a *real existing product ID*  
- This is the correct automation strategy for this API

