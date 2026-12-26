ContactsApp

تطبيق أندرويد بسيط لإدارة جهات الاتصال (Contacts Management App)، عملته بلغة Java على Android Studio ضمن متطلبات المساق. التطبيق بيدعم الثيم الداكن (Dark Mode) مع اللون الأخضر، وبسمح بإضافة وتعديل وحذف جهات الاتصال وحفظها محلياً على الجهاز.

المزايا الأساسية (Feature
- Add / Edit / Delete Contacts: إضافة جهة اتصال جديدة (الاسم، رقم الهاتف، الإيميل، وملاحظة)، وتعديلها أو حذفها بسهولة من شاشة DetailsActivity.
- Room Database: تخزين البيانات محلياً باستخدام Room (مبنية فوق SQLite) عشان البيانات ما تروح لما يتسكر التطبيق.
- Linear & Grid View: إمكانية التبديل بين عرض القائمة العادية (LinearLayoutManager) وعرض الشبكة (GridLayoutManager) عن طريق الـ SwitchMaterial أعلى الشاشة.
- Save Layout Preference: حفظ آخر وضع عرض اختاره المستخدم باستخدام SharedPreferences (LayoutPrefs)، يعني لو سكرت التطبيق وفتحته بضل على نفس الوضع.
- Consistent Ordering: استخدام ORDER BY في استعلام قاعدة البيانات عشان ترتيب الأسماء يضل ثابت في الحالتين.
- Call & Email Intents: أزرار مباشرة لفتح تطبيق الاتصال أو إرسال إيميل لجهة الاتصال.
- Dark Green UI: تصميم مريح للعين بخلفية داكنة #121212 وألوان خضراء #1E8E3E.

هيكلة المشروع (Project Structure & Architecture)

استخدمت في المشروع نمط MVVM لتنظيم الكود وفصل الواجهة عن البيانات:

- data/
  - Contact.java: يمثل الجدول (@Entity) في قاعدة البيانات.
  - ContactDao.java: واجهة الاستعلامات (@Dao) وفيها أوامر @Insert و@Update و@Delete و@Query.
  - AppDatabase.java: إنشاء قاعدة البيانات باستخدام نمط Singleton.
- repository/: لتنفيذ عمليات الإضافة والتعديل والحذف في الخلفية (Background Thread) عشان التطبيق ما يعلق.
- viewmodel/: ربط البيانات مع الواجهة باستخدام LiveData بحيث أي تغيير ينعكس فوراً على الشاشة.
- adapter/: ContactAdapter لعرض البيانات داخل الـ RecyclerView.
- utils/: كلاس LayoutPrefs لحفظ حالة الـ Switch (Linear / Grid).

الفيديو التوضيحي والـ
https://drive.google.com/file/d/16C-ku0IDU6vr4ZElvZAREVAQULTZ6jAs/view?usp=sharing

///////////////////////////////////////////////////////////////////////////////////////////////

APK:https://drive.google.com/file/d/12AEM5_QxAznUGqARAphOCf7Ik1vTgRLG/view?usp=sharing

