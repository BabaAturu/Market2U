# 🔐 How to Create Admin and Seller Accounts

## Step-by-Step Instructions:

### **Step 1: Register Users Through the App**

Open your Market2U app and register these 3 accounts:

1. **Admin Account**
   - Name: `Admin User`
   - Email: `admin@market2u.com`
   - Password: `admin123`

2. **Seller Account**
   - Name: `Seller User`
   - Email: `seller@market2u.com`
   - Password: `seller123`

3. **Customer Account** (optional)
   - Name: `Customer User`
   - Email: `customer@market2u.com`
   - Password: `customer123`

---

### **Step 2: Assign Roles in Database**

After registering, open MySQL and run these commands:

```bash
# Open MySQL command line
mysql -u root -p

# Select your database
USE market2u_db;

# Assign roles
UPDATE users SET role = 'admin' WHERE email = 'admin@market2u.com';
UPDATE users SET role = 'seller' WHERE email = 'seller@market2u.com';
UPDATE users SET role = 'customer' WHERE email = 'customer@market2u.com';

# Verify
SELECT id, name, email, role FROM users;
```

**OR** run the SQL file:
```bash
mysql -u root -p market2u_db < assign_roles.sql
```

---

### **Step 3: Test the Accounts**

1. **Logout** from the app
2. **Login** with one of the accounts above
3. Go to **"My Account"** tab
4. You should see:
   - **Admin** → "Admin Panel" button
   - **Seller** → "Seller Dashboard" button
   - **Customer** → No dashboard buttons

---

## 🎯 Quick Summary:

| Email | Password | Role | Dashboard Access |
|-------|----------|------|------------------|
| admin@market2u.com | admin123 | Admin | Admin Panel |
| seller@market2u.com | seller123 | Seller | Seller Dashboard |
| customer@market2u.com | customer123 | Customer | None |

---

## ⚡ Alternative: Use Existing Users

If you already have registered users, just update their roles:

```sql
-- Check your existing users
SELECT id, name, email, role FROM users;

-- Make one admin (replace with your email)
UPDATE users SET role = 'admin' WHERE email = 'your_email@example.com';

-- Make one seller (replace with your email)
UPDATE users SET role = 'seller' WHERE email = 'another_email@example.com';
```

That's it! 🚀
