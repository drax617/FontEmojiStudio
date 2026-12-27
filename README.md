# Font & Emoji Studio

Ek Android app jo **stylish fonts** aur **emoji** ko kisi bhi app mein type karne
deta hai — WhatsApp, Instagram, SMS, aur Vivo (Funtouch OS / OriginOS) ke
apne system apps mein bhi. Yeh **rooted aur non-rooted dono** Vivo phones par,
**kisi bhi Android version** par kaam karta hai.

## Yeh zFont jaisa system-font-replace kyun nahi karta

Vivo bina root ke poore system ka font (Settings/Contacts/Dialer ka font)
badalne ka koi official tarika nahi deta — Android 13+ ke Vivo phones par
purane third-party "font changer" apps bhi reliably kaam nahi karte, kyunki
Vivo ne woh raasta band kar diya hai. Isiliye yeh app ek alag, **hamesha
kaam karne wala** tarika use karta hai:

1. **Fonts tab** — apna text type karo, 20+ stylish Unicode font-styles mein
   turant preview dekho, ek tap mein copy karo, kahin bhi paste karo.
2. **Emoji tab** — categorized emoji, tap karke copy karo.
3. **Keyboard** (`Fancy Font Keyboard`) — ek real Android keyboard (IME) jo
   enable karne ke baad **directly** kisi bhi app ke text box mein stylish
   font aur emoji type kar deta hai. Isme font-style chips upar strip mein
   hain — jo style select karo, wahi letters type honge.

Android IME ek standard OS feature hai jise koi bhi OEM (Vivo included)
block nahi kar sakta — isiliye yeh approach reliable hai, jabki system-wide
font replacement hacks phone-model aur Android-version ke hisaab se tootate
rehte hain.

## Project kaise build karein

1. [Android Studio](https://developer.android.com/studio) (latest stable) install karo.
2. `File > Open` se is `FontEmojiStudio` folder ko kholo.
3. Gradle sync hone do (Android Studio khud Gradle wrapper bana/download kar
   lega agar nahi hai).
4. `Run ▶` dabao — apne Vivo phone ko USB se connect karo (USB debugging ON
   karke) ya emulator use karo.

## Phone par use kaise karein

1. App kholo → **Keyboard Setup** tab.
2. **"Enable Keyboard in Settings"** dabao → `Fancy Font Keyboard` ko ON karo.
3. Kisi bhi app (WhatsApp, SMS, etc.) mein text box par tap karo.
4. **"Switch Current Keyboard"** se (ya keyboard switch icon se) `Fancy Font
   Keyboard` select karo.
5. Upar strip se font style choose karo, type karo — stylish text seedha
   us app mein chala jaayega. 😊 button se emoji panel khulega.

## Project structure

```
app/src/main/java/com/fontemoji/studio/
  FontStyles.kt          – Unicode "fancy font" conversion tables
  EmojiData.kt            – categorized emoji lists
  MainActivity.kt          – tabs: Fonts / Emoji / Keyboard Setup
  ui/FontsFragment.kt      – live font-style preview + copy
  ui/EmojiFragment.kt      – emoji grid + copy
  ui/SetupFragment.kt      – opens system keyboard settings
  keyboard/FancyKeyboardService.kt – the actual IME (soft keyboard)
```

Koi bhi part aur customize karwana ho (naye font styles, zyada emoji, app
ka color/branding, ya naam badalna) — bas bata dena.
