# استقرار نت بالگردی با Docker Compose

دو روش اجرا وجود دارد: روش H2 با دو سرویس بک‌اند و فرانت‌اند، و روش PostgreSQL با سه سرویس. برای سیستم داخلی تک‌سروره، روش H2 ساده‌تر است و دیتابیس آن به‌صورت فایل روی volume داکر نگهداری می‌شود تا با ری‌استارت کانتینر پاک نشود.

> **هشدار دسترسی:** در نسخهٔ فعلی صفحهٔ ورود و احراز هویت فعال نیست. سامانه را فقط روی شبکهٔ داخلیِ مورد اعتماد اجرا کنید و مستقیم روی اینترنت منتشر نکنید.

## پیش‌نیاز

- Docker Engine یا Docker Desktop
- Docker Compose نسخهٔ ۲ (`docker compose`)
- معماری پردازندهٔ یکسان بین سیستم سازندهٔ ایمیج و سیستم داخلی، مگر اینکه ایمیج چندمعماری ساخته شود.

## روش H2 برای سیستم داخلی

در این روش PostgreSQL اجرا نمی‌شود. بک‌اند با پروفایل `h2` بالا می‌آید، اما برخلاف اجرای محلی در IntelliJ که دیتابیس در حافظه است، در Docker فایل دیتابیس روی volume با نام `heli-h2-data` ذخیره می‌شود و داده‌ها بعد از ری‌استارت باقی می‌مانند.

در ریشهٔ پروژه، فایل تنظیمات را بسازید:

```cmd
copy .env.example .env
```

در `.env` برچسب نسخه را تنظیم کنید؛ برای تحویل مشخص بهتر است همان شناسهٔ کوتاه کامیت باشد:

```text
HELI_IMAGE_TAG=<commit>
```

ایمیج‌ها را بسازید:

```cmd
docker compose -f docker-compose.h2.yml build
```

سامانه را بالا بیاورید:

```cmd
docker compose -f docker-compose.h2.yml up -d
```

وضعیت سرویس‌ها را بررسی کنید:

```cmd
docker compose -f docker-compose.h2.yml ps
```

در اجرای اول، Flyway جدول‌ها و داده‌های نمونه را روی فایل H2 می‌سازد و ممکن است چند دقیقه طول بکشد. اگر بک‌اند بالا نیامد، لاگ آن را ببینید:

```cmd
docker compose -f docker-compose.h2.yml logs backend --tail 100
```

بعد در مرورگر `http://localhost` یا نام/IP سرور داخلی را باز کنید.

### انتقال نسخهٔ H2 به سیستم داخلی بدون اینترنت

بعد از بیلد و تست موفق روی سیستم دارای اینترنت، فقط دو ایمیج بک‌اند و فرانت‌اند را ذخیره کنید. در دستور زیر `<tag>` همان مقدار `HELI_IMAGE_TAG` است:

```cmd
docker save -o heli-images-h2.tar heli-backend:<tag> heli-frontend:<tag>
```

فایل‌های `heli-images-h2.tar`، `docker-compose.h2.yml` و `.env` را به سیستم داخلی ببرید. آنجا ایمیج‌ها را بارگذاری کنید:

```cmd
docker load -i heli-images-h2.tar
```

سپس بدون بیلد و دانلود اجرا کنید:

```cmd
docker compose -f docker-compose.h2.yml up -d --no-build
```

### بیلد بک‌اند در سیستم داخلی با `.m2` آماده

اگر سورس و مخزن محلی Maven را به سیستم داخلی برده‌اید، پوشهٔ `.m2` باید داخل پوشهٔ `backend` باشد و ساختارش دقیقاً این‌طور باشد:

```text
backend/
  .m2/
    repository/
      org/
      com/
      ...
```

یعنی فایل‌های وابستگی باید زیر `backend/.m2/repository` باشند، نه مستقیم زیر `backend/.m2`.

برای معرفی این مخزن به بیلد داکری بک‌اند، از فایل override آفلاین استفاده کنید:

```cmd
docker compose -f docker-compose.h2.yml -f docker-compose.h2.offline.yml build backend
```

این بیلد از `backend/Dockerfile.offline` استفاده می‌کند، مخزن `.m2/repository` را فقط هنگام بیلد mount می‌کند و Maven را با حالت آفلاین (`-o`) اجرا می‌کند؛ خود `.m2` داخل ایمیج نهایی قرار نمی‌گیرد.

بعد سامانه را اجرا کنید:

```cmd
docker compose -f docker-compose.h2.yml up -d --no-build
```

توجه: `.m2` فقط وابستگی‌های Maven بک‌اند را تأمین می‌کند. ایمیج‌های پایهٔ Docker مثل `maven:3.9-eclipse-temurin-23`، `eclipse-temurin:23-jre`، `node:14-alpine` و `nginx:alpine` و همچنین وابستگی‌های npm فرانت‌اند باید از قبل روی سیستم داخلی موجود باشند یا جداگانه منتقل شوند.

توقف بدون حذف داده:

```cmd
docker compose -f docker-compose.h2.yml down
```

دستور زیر volume و فایل دیتابیس H2 را هم حذف می‌کند؛ فقط برای شروع کاملاً تازه استفاده شود:

```cmd
docker compose -f docker-compose.h2.yml down -v
```

H2 برای اجرای تک‌سروره و داخلی مناسب است؛ برای چند نمونهٔ هم‌زمان بک‌اند یا بهره‌برداری سنگین چندکاربره، روش PostgreSQL انتخاب درست‌تری است. کنسول H2 به‌صورت پیش‌فرض در Docker خاموش است.

## روش PostgreSQL

## ساخت و اجرای اول روی سیستمی که اینترنت دارد

در ریشهٔ پروژه، فایل تنظیمات را بسازید:

```cmd
copy .env.example .env
```

در `.env` دست‌کم این دو مورد را تنظیم کنید:

- `POSTGRES_PASSWORD`: یک رمز واقعی و غیرپیش‌فرض
- `HELI_IMAGE_TAG`: برچسب نسخه؛ برای تحویل مشخص بهتر است همان شناسهٔ کوتاه کامیت باشد.

شناسهٔ کوتاه نسخهٔ فعلی:

```cmd
git rev-parse --short HEAD
```

سپس ایمیج‌ها را بسازید:

```cmd
docker compose build
```

سامانه را بالا بیاورید:

```cmd
docker compose up -d
```

وضعیت سرویس‌ها را بررسی کنید:

```cmd
docker compose ps
```

در اجرای اول، Flyway جدول‌ها و داده‌های نمونه را می‌سازد و ممکن است چند دقیقه طول بکشد. فرانت‌اند منتظر سالم‌شدن بک‌اند می‌ماند. اگر بک‌اند بالا نیامد، لاگ آن را ببینید:

```cmd
docker compose logs backend --tail 100
```

بعد در مرورگر آدرس زیر را باز کنید:

```text
http://localhost
```

اگر روی سرور داخلی اجرا می‌شود، به‌جای `localhost` نام یا IP همان سرور را بزنید.

## انتقال به سیستم داخلی بدون اینترنت

فقط بردن سورس و `docker-compose.yml` برای سیستم آفلاین کافی نیست؛ چون ساخت ایمیج به ایمیج‌های پایه و مخزن‌های Maven و npm نیاز دارد. اول روی سیستم دارای اینترنت بیلد و تست کنید، بعد هر سه ایمیج را در یک فایل ذخیره کنید. در دستور زیر `<tag>` همان مقدار `HELI_IMAGE_TAG` در `.env` است:

```cmd
docker save -o heli-images.tar postgres:16 heli-backend:<tag> heli-frontend:<tag>
```

این فایل‌ها را به سیستم داخلی ببرید:

- `heli-images.tar`
- `docker-compose.yml`
- `.env` تنظیم‌شده، با همان `HELI_IMAGE_TAG`

روی سیستم داخلی ایمیج‌ها را بارگذاری کنید:

```cmd
docker load -i heli-images.tar
```

سپس بدون تلاش برای بیلد یا دانلود، سامانه را اجرا کنید:

```cmd
docker compose up -d --no-build
```

وضعیت را بررسی کنید:

```cmd
docker compose ps
```

## پورت‌ها

- فرانت‌اند: پورت `80` روی همهٔ اینترفیس‌ها؛ با `FRONTEND_PORT` قابل تغییر است.
- بک‌اند: پیش‌فرض فقط `127.0.0.1:8080`؛ مرورگر از طریق Nginx به API می‌رسد و معمولاً نیازی به انتشار مستقیم بک‌اند نیست.
- PostgreSQL: پیش‌فرض فقط `127.0.0.1:5432`؛ آن را روی شبکه منتشر نکنید.

اگر پورت ۸۰ روی سرور داخلی اشغال است، در `.env` مثلاً `FRONTEND_PORT=8088` بگذارید و سامانه را با `http://<server>:8088` باز کنید.

## داده و به‌روزرسانی

دادهٔ PostgreSQL در volume با نام `heli-postgres-data` نگهداری می‌شود.

توقف سامانه بدون حذف داده:

```cmd
docker compose down
```

دستور زیر دیتابیس را هم حذف می‌کند؛ فقط وقتی استفاده شود که حذف کامل دادهٔ نمونه یا عملیاتی واقعاً مدنظر است:

```cmd
docker compose down -v
```

قبل از به‌روزرسانی نسخهٔ عملیاتی، از دیتابیس پشتیبان بگیرید:

```cmd
docker exec heli-postgres sh -c "pg_dump -U postgres -Fc heli_maintenance > /tmp/heli-backup.dump"
```

```cmd
docker cp heli-postgres:/tmp/heli-backup.dump .\heli-backup.dump
```

برای به‌روزرسانی آفلاین، ایمیج‌های نسخهٔ جدید را با برچسب جدید بسازید و منتقل کنید، `HELI_IMAGE_TAG` را در `.env` سیستم داخلی به برچسب جدید تغییر دهید و اجرا کنید:

```cmd
docker compose up -d --no-build
```

Flyway هنگام شروع بک‌اند، مایگریشن‌های جدید را روی همان volume اعمال می‌کند.
