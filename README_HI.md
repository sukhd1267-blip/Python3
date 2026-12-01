# Python Runner – Class 12 RBSE

यह Android Studio का शुरुआती प्रोजेक्ट है। इसमें Chaquopy के माध्यम से Android ऐप के अंदर Python रन होता है।

## शामिल सुविधाएँ
- Python कोड एडिटर
- Run और Clear
- Output और Error स्क्रीन
- `input()` के लिए अलग इनपुट बॉक्स (हर उत्तर नई लाइन में)
- 20 शुरुआती/पाठ्यक्रम-आधारित Python उदाहरण: Functions/मूल Python, Recursion, Text/Binary/CSV File Handling, Stack, Queue, Searching, Sorting और Exception Handling
- Python रनटाइम ऐप के साथ पैक होता है; कोड चलाने के लिए इंटरनेट की आवश्यकता नहीं होनी चाहिए।

## APK कैसे बनाएँ
1. कंप्यूटर पर Android Studio और JDK 17 स्थापित करें।
2. इस ZIP को Extract करें।
3. Android Studio में `PythonRunner_RBSE12` फ़ोल्डर खोलें।
4. Gradle Sync पूरा होने दें (पहली बार dependencies डाउनलोड करने के लिए इंटरनेट चाहिए)।
5. फोन में USB debugging चालू करके Run दबाएँ, या Build > Build APK(s) चुनें।

## महत्वपूर्ण
- यह Android Studio source project है, तैयार APK नहीं।
- Android SDK/Gradle build environment के बिना इस पैकेज में APK compile नहीं किया गया है।
- कुछ फाइल प्रोग्राम ऐप के private storage में चलेंगे; Android sandbox के कारण वे फोन के Downloads फ़ोल्डर में अपने-आप नहीं दिखेंगे।
- Python का `input()` इनपुट बॉक्स में पहले से दिए गए जवाबों को क्रम से पढ़ता है; रन के दौरान interactive prompt नहीं खुलता।
- दिए गए उदाहरण RBSE Class 12 के प्रमुख practical topics पर आधारित starter set हैं। अपनी practical notebook/teacher की सूची के अनुसार और प्रोग्राम जोड़े जा सकते हैं।

## नया UI अपडेट
- Landscape में बाईं ओर folders/sidebar, बीच में program list और दाईं ओर editor।
- Landscape में सबसे ऊपर दाईं ओर बड़ा RUN बटन।
- Portrait में सरल editor और ऊपर RUN बटन।
- Save dialog और ऐप के अंदर saved programs की सूची।
- Error output में Python traceback, line number, error type, message और सामान्य सुझाव।
- सेव किए गए प्रोग्राम ऐप के private preferences में रहते हैं; अभी फोन के साझा Documents/Downloads में export नहीं होते।
