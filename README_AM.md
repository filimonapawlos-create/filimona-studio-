# FILIMONA STUDIO — Android 15

ይህ የAndroid Studio ፕሮጀክት ምንጭ ኮድ ነው። APK አይደለም፤ APK ለማውጣት Android Studio ያስፈልጋል።

## 1. Android APK ማዘጋጀት
1. Android Studio ይጫኑ።
2. ይህን ፕሮጀክት ከZIP ውስጥ አውጥተው `FILIMONA_STUDIO` ፎልደርን Open ያድርጉ።
3. Gradle Sync እስኪጨርስ ይጠብቁ።
4. `Build > Build Bundle(s) / APK(s) > Build APK(s)` ይምረጡ።
5. የሚወጣው APK በ `app/build/outputs/apk/debug/app-debug.apk` ይገኛል።

## 2. AI Backend
AI በቀጥታ ከአፑ አይሰራም፤ የAPI ቁልፍ በAPK ውስጥ ማስቀመጥ ደህንነቱ የተጠበቀ አይደለም። Backend በHTTPS ላይ deploy ያድርጉ።

```bash
cd backend
npm install
export OPENAI_API_KEY="YOUR_SECRET_KEY"
npm start
```

ከዚያ `MainActivity.kt` ውስጥ `API_URL` ን በእርስዎ HTTPS backend አድራሻ ይቀይሩ። የAPI ቁልፉን ለማንም አያጋሩ።

## 3. የተካተቱ ባህሪያት
- Amharic, English, Tigrinya የቋንቋ ምርጫ
- ፊልም፣ ቲያትር፣ ውይይት፣ የታሪክ ስክሪፕት ምድቦች
- ዘመናዊ ኢትዮጵያዊ ቀለም እና የባህል አነሳሽ ንድፍ
- Online AI backend ግንኙነት

ይህ የመጀመሪያ MVP ነው። የምስል ሎጎ፣ የመምህሩ ፎቶ እና የሙሉ ምርት ማተሚያ ሂደት በተጨማሪ መጨመር ይቻላል።


## 4. የባለቤቱ ፎቶ
የተላከው ፎቶ `app/src/main/res/drawable-nodpi/owner_portrait.jpg` ውስጥ ተካትቷል፤ በመነሻ ስክሪኑ ላይ በወርቃማ ዙሪያ ይታያል።

## 5. ተጨማሪ የዲዛይንና አጠቃቀም ማሻሻያዎች
- የባለቤቱ ፎቶ በመነሻ ስክሪን ላይ በዙር ቅርጽ ይታያል።
- የFILIMONA STUDIO የAndroid adaptive launcher icon ተጨምሯል።
- ፈጣን የስክሪፕት ሀሳብ ምርጫዎችና ውጤት ኮፒ ማድረጊያ ተጨምረዋል።

**ግልጽ ማስታወሻ:** ይህ የሚገነባ Android source project ነው። APK ለማውጣት Android Studio/Android SDK እና AI እንዲሰራ የራስዎ HTTPS backend ማዋቀር ያስፈልጋል።


## 6. ኮምፒውተር ሳይኖር በስልክ ብቻ APK ለማውጣት
ይህ ፕሮጀክት GitHub Actions የCloud Build workflow ተጨምሮበታል። የሚያስፈልገው GitHub አካውንትና የስልክ ኢንተርኔት ብቻ ነው።

1. በስልክ Chrome ውስጥ https://github.com ይክፈቱና ይግቡ።
2. አዲስ repository ይፍጠሩ፤ ስሙ `filimona-studio` ይሁን።
3. የZIP ፋይሉን ይክፈቱ፤ ውስጡ ያሉትን ፋይሎችና `.github` ፎልደር ወደ repository ያስገቡ።
4. በGitHub ውስጥ `Actions` ይክፈቱ፤ `Build FILIMONA STUDIO APK` workflow ይምረጡ፤ `Run workflow` ይጫኑ።
5. Build ሲጠናቀቅ የworkflow run ገጽ ግርጌ ያለው `Artifacts` ስር `FILIMONA-STUDIO-APK` ያውርዱ።
6. Artifact ZIP ውስጥ `app-debug.apk` ይኖራል፤ ይህን በAndroid ስልክ ላይ ይጫኑ።

**ማስታወሻ:** GitHub Actions በCloud ይገነባዋል፤ እኔ ከዚህ ቻት ውስጥ የGitHub አካውንትዎን መፍጠር ወይም ፋይሎቹን በእርስዎ ምትክ ማስገባት አልችልም። AI ባህሪው ለመስራት በMainActivity.kt ያለው `API_URL` በእውነተኛ HTTPS backend መቀየርና backend ማስኬድ አለበት።
