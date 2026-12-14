# اجرای محلی نت بالگردی بدون Docker و بدون اینترنت

این روش برای سیستمی است که سورس پروژه به آن منتقل شده و اینترنت ندارد. بک‌اند با H2 فایل‌محور اجرا می‌شود و فرانت‌اند با Angular Dev Server بالا می‌آید.

## پیش‌نیازهای سیستم داخلی

- JDK 17 یا جدیدتر؛ اسکریپت بک‌اند نسخهٔ جاوای Maven را تشخیص می‌دهد و اگر فقط Java 17 باشد، پروژه را با هدف Java 17 می‌سازد. نصب Java 23 برای اجرای محلی لازم نیست.
- Maven 3.9 یا سازگار، در `PATH`
- Node 14 برای Angular 10
- مخزن محلی Maven شامل همهٔ وابستگی‌های بک‌اند
- پوشهٔ کامل `frontend/node_modules`؛ بدون اینترنت و بدون این پوشه، `npm install` ممکن نیست.

## جای `.m2`

یکی از این سه حالت پشتیبانی می‌شود:

```text
backend/.m2/repository/org/...
```

یا:

```text
.m2/repository/org/...
```

در ریشهٔ پروژه، یا مخزن پیش‌فرض کاربر:

```text
C:\Users\<user>\.m2\repository\org\...
```

اسکریپت بک‌اند اول `backend/.m2/repository`، بعد `.m2/repository` در ریشهٔ پروژه و در نهایت مخزن پیش‌فرض کاربر را انتخاب می‌کند.

## اجرای بک‌اند

در ریشهٔ پروژه اجرا کنید:

```cmd
run-backend-h2-file.bat
```

این اسکریپت Maven را آفلاین اجرا می‌کند، jar می‌سازد و بک‌اند را با پروفایل `h2-file` بالا می‌آورد. دادهٔ H2 در پوشهٔ زیر ذخیره می‌شود و با بستن و اجرای دوباره پاک نمی‌شود:

```text
backend/data/
```

آدرس بک‌اند:

```text
http://localhost:8080
```

## اجرای فرانت‌اند

در یک پنجرهٔ CMD دوم، در ریشهٔ پروژه اجرا کنید:

```cmd
run-frontend-local.bat
```

اگر Node قابل حمل در مسیر زیر باشد، اسکریپت خودش همان را انتخاب می‌کند:

```text
C:\node14\node-v14.21.3-win-x64\node.exe
```

بعد در مرورگر باز کنید:

```text
http://localhost:4200
```

اگر از سیستم دیگری در شبکهٔ داخلی وصل می‌شوید، به‌جای `localhost` نام یا IP سیستم اجراکننده را بزنید و پورت `4200` را در فایروال باز کنید.

## اجرای دستی بک‌اند

اگر اسکریپت را ندارید و `.m2` داخل `backend` است، دستورها را جدا جدا اجرا کنید:

```cmd
cd backend
```

```cmd
mvn -o -Dmaven.repo.local=.m2\repository -Djava.version=17 clean package -DskipTests
```

```cmd
java -jar target\heli-maintenance-0.1.0.jar --spring.profiles.active=h2 --spring.datasource.url="jdbc:h2:file:./data/heli_maintenance;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
```

اگر `.m2` در ریشهٔ پروژه است، در دستور Maven مسیر را این‌طور بدهید:

```cmd
mvn -o -Dmaven.repo.local=..\.m2\repository -Djava.version=17 clean package -DskipTests
```

## اجرای دستی فرانت‌اند

```cmd
cd frontend
```

```cmd
C:\node14\node-v14.21.3-win-x64\node.exe node_modules\@angular\cli\bin\ng serve --proxy-config proxy.conf.json --host 0.0.0.0 --port 4200
```

## نکته‌ها

- برای توقف هر سرویس در همان پنجره `Ctrl+C` بزنید.
- برای پشتیبان‌گیری از داده، اول بک‌اند را متوقف کنید و بعد پوشهٔ `backend/data` را کپی کنید.
- حذف پوشهٔ `backend/data` یعنی شروع دیتابیس از صفر و ساخته‌شدن دوبارهٔ داده‌های نمونه.
- `.m2` فقط وابستگی‌های Maven بک‌اند را تأمین می‌کند؛ برای فرانت‌اند، `node_modules` کامل لازم است.
- در نسخهٔ فعلی احراز هویت فعال نیست؛ سامانه را فقط روی شبکهٔ داخلی مورد اعتماد اجرا کنید.
