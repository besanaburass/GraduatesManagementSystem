# Graduates Management System 🎓

نظام متكامل لإدارة بيانات الخريجين باستخدام هندسة الخدمات المصغرة.

## 📋 وصف المشروع
نظام إدارة الخريجين هو تطبيق ويب متكامل يوفر حلاً شاملاً لإدارة بيانات الخريجين ومتابعة مساراتهم المهنية وإنجازاتهم الأكاديمية وبناء شبكة تواصل بينهم.

## 🏗️ البنية المعمارية
- **Graduate Service**: إدارة البيانات الأساسية للخريجين (Port: 8081)
- **Achievements Service**: تسجيل الإنجازات الأكاديمية (Port: 8082)  
- **Career Service**: متابعة المسار الوظيفي (Port: 8083)
- **Network Service**: إدارة شبكة الخريجين (Port: 8084)

## 🛠️ التقنيات المستخدمة
- **Backend**: Spring Boot 3.x, Java 17
- **Database**: MySQL
- **Messaging**: (اختياري) RabbitMQ, Apache Kafka
- **Containerization**: Docker
- **CI/CD**: GitHub Actions

## 🚀 Quick Start

### المتطلبات الأساسية
- Java 17+
- Maven 3.8+
- MySQL 8.0+
- Docker (اختياري)

### التنصيب والتشغيل محليًا
1) استنساخ المستودع:
```bash
git clone https://github.com/[username]/GraduatesManagementSystem.git
cd GraduatesManagementSystem
```

2) إنشاء قواعد البيانات:
```sql
CREATE DATABASE graduates_db;
CREATE DATABASE achievements_db;
CREATE DATABASE careers_db;
CREATE DATABASE network_db;
```

3) تشغيل الخدمات (مثال Graduate Service):
```bash
cd graduate-service
mvn spring-boot:run
```

> كرر خطوة التشغيل لكل خدمة داخل مجلدها.

### 📡 APIs المتاحة (مختصر)
**Graduate Service**
- `GET /api/graduates` — استرجاع جميع الخريجين  
- `POST /api/graduates` — إضافة خريج جديد  
- `GET /api/graduates/{id}` — استرجاع خريج محدد

**Achievements Service**
- `GET /api/achievements/graduate/{graduateId}` — إنجازات خريج محدد  
- `POST /api/achievements` — إضافة إنجاز جديد

**Career Service**
- `GET /api/careers/graduate/{graduateId}` — الوظائف/المسار الوظيفي لخريج  
- `POST /api/careers` — إضافة سجل وظيفي

**Network Service**
- `GET /api/network/{graduateId}/connections` — قائمة الاتصالات لخريج  
- `POST /api/network/connect` — إنشاء اتصال

## 🐳 Docker
تشغيل MySQL والخدمات باستخدام docker-compose:
```bash
docker compose up --build
```

## 🤝 المساهمة
1) Fork المشروع  
2) إنشاء فرع للميزة الجديدة  
3) Commit للتغييرات  
4) Push إلى الفرع  
5) فتح طلب دمج (PR)

## 📞 التواصل
- الاسم: بيسان رشاد أبوراس  
- الرقم الجامعي: 220213308  
- البريد الإلكتروني: [اكتبيه هنا]

## 📄 الرخصة
هذا المشروع مرخص تحت رخصة MIT.
