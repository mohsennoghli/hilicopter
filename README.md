# نت بالگردی — اسکلت پروژه (Milestone 1)

**صاحب پروژه:** محسن نقی‌پور (mohsennoghli)

سامانه نگهداری و تعمیرات بالگرد، بر اساس استاندارد جهانی (سری فرم‌های DA 2408 و زنجیره AMP ← کارت فعالیت ← حکم کار ← تحویل به خدمت CRS).

## استک

- بک‌اند: Java 17 + Spring Boot 3.2.5 + PostgreSQL 16 + Spring Data JPA + Flyway
- فرانت: Angular 10.2 + TypeScript 3.9
- استقرار: Docker Compose روی یک سرور (postgres + backend + frontend)

## پیش‌نیازها

- Docker Desktop (برای اجرای کامل با یک دستور)
- یا جداگانه: JDK 17 + Maven 3.9 و Node 14 (برای Angular 10)

## اجرای سریع با Docker

```cmd
copy .env.example .env
docker compose up --build
```

اولین بیلد کمی طول می‌کشد (دانلود ایمیج‌های Postgres و Maven و Node). بعد مرورگر را باز کنید و بروید به `http://localhost` — صفحه Unit Item با دو بالگرد نمونه (HELI-001 و HELI-002) دیده می‌شود. بک‌اند روی پورت 8080 و فرانت روی پورت 80 است.

کاربر اول سامانه: `mohsennoghli` (محسن نقی‌پور، نقش ADMIN) از اول در دیتابیس سید شده است؛ ورود و رمز عبور در مایلستون ۲ (احراز هویت با JWT) اضافه می‌شود.

## اجرای جداگانه (بدون Docker)

بک‌اند (از پوشه `backend`):

```cmd
mvn spring-boot:run
```

قبلش Postgres باید بالا باشد و دیتابیس `heli_maintenance` ساخته شده باشد؛ Flyway خودش جدول‌ها و داده نمونه را می‌سازد.

فرانت (از پوشه `frontend`):

```cmd
npm install
npm start
```

بعد بروید به `http://localhost:4200` (پراکسی `/api` به بک‌اند روی 8080 وصل می‌شود).

## API

| متد | مسیر | توضیح |
| --- | --- | --- |
| GET | /api/unit-items | فهرست بالگردها (Unit Item) |
| GET | /api/unit-items/search?q= | جستجو با کد / سریال / نوع |
| GET | /api/unit-items/{id} | جزئیات بالگرد + درخت مجموعه‌ها |
| GET | /api/unit-items/{id}/logbook | لاگ‌بوک بالگرد |
| GET | /api/unit-items/{id}/history | سوابق تاریخی بالگرد |
| GET/POST | /api/defects | فهرست و ثبت عیب (فرم -13) |
| GET | /api/defects/recurring | عیب‌های تکرارشونده (فرم -14) |
| GET/POST/PATCH | /api/work-orders | حکم کار (2408) + تغییر وضعیت |
| GET | /api/programs?helicopterId= | برنامه‌های بالگرد (فرم -16) |
| GET | /api/activity-cards | کارت‌های فعالیت |

## داده نمونه

- بالگرد HELI-001 از نوع UH-60 (سریال 90-00234، وضعیت AIRWORTHY، 1240.5 ساعت) + بالگرد HELI-002 به‌عنوان اهداکننده قطعه (GROUNDED)
- مجموعه‌ها: بدنه، موتور T700، سر روتور اصلی، روتور دم
- قطعات: تیغه روتور اصلی (عمر 3000 ساعت، TSN فعلی 1240.5)، بیرینگ تغییر گام (1500 ساعت)، کنترل سوخت موتور
- یک عیب باز (نشت پمپ هیدرولیک، ATA 29)، یک عیب تکرارشونده (3 بار)، یک حکم کار WO-0001 در حال انجام، یک کنیبالیزیشن CANN-0001

## ساختار پروژه

```
helicopter-maintenance-skeleton/
  docker-compose.yml   .env.example   README.md
  backend/    (Spring Boot — pom.xml, src/main/java/ir/negahdar/heli, Flyway V1+V2)
  frontend/   (Angular 10 — src/app: unit-item-list, unit-item-detail, defect-list, work-order-list)
```

## مرحله بعد (Milestone 2 — پیشنهاد)

1. ورود و امنیت (Spring Security + JWT، با جدول‌های users/roles)
2. فرم ثبت عیب (-13) در فرانت + تبدیل عیب به حکم کار
3. تولید خودکار حکم کار از برنامه‌ها (زمان‌بندی PM)
4. ثبت قطعات زیرمجموعه با سریال و عمر (صفحه Parts) + هشدار نزدیک شدن به حد عمر
5. کنیبالیزیشن و Carry Forward در فرانت
6. ایمپورت اکسل تجهیزات
