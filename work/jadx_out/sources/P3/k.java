package P3;

import B3.t;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.luutinhit.launcher6.f3;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f2532a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f2533b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f2534c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f2535d = new AtomicBoolean(false);

    public static Bitmap a(File file, int i6, Bitmap.Config config) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i7 = 1;
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                if (options.outWidth > 0 && options.outHeight > 0) {
                    if (i6 > 0) {
                        while (true) {
                            int i8 = i7 * 2;
                            if (options.outWidth / i8 < i6 && options.outHeight / i8 < i6) {
                                break;
                            }
                            i7 = i8;
                        }
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i7;
                    options2.inPreferredConfig = config;
                    fileInputStream = new FileInputStream(file);
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options2);
                        fileInputStream.close();
                        return decodeStream;
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static l b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("id", "");
        String optString2 = jSONObject.optString("file", "");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return null;
        }
        String optString3 = jSONObject.optString("title", "");
        if (TextUtils.isEmpty(optString3)) {
            optString3 = (String) i.c(optString2).f2524b;
        }
        String str = optString3;
        String optString4 = jSONObject.optString("category", "");
        if ((TextUtils.isEmpty(optString4) || "new".equals(optString4)) && (optString4 = (String) i.c(optString2).f2525c) == null) {
            if (jSONObject.optBoolean("isDarkPalette", false)) {
                optString4 = "dark";
            } else {
                optString4 = "liquid";
            }
        }
        String str2 = optString4;
        long optLong = jSONObject.optLong("discoveredAtMs", 0L);
        if (optLong <= 0) {
            optLong = i.c(optString2).f2523a;
            if (optLong <= 0) {
                optLong = System.currentTimeMillis();
            }
        }
        return new l(optString, 0, str, str2, 0, optString2, jSONObject.optInt("iconStyle", 3), jSONObject.optInt("glassStyle", 0), jSONObject.optInt("blurPercent", 68), jSONObject.optInt("blurStrengthPercent", 0), jSONObject.optInt("refractionHeightPercent", 50), jSONObject.optInt("refractionPercent", 62), jSONObject.optInt("highlightAngleDeg", 45), jSONObject.optInt("cornerRadiusPercent", 45), jSONObject.optInt("tintColor", -8331542), jSONObject.optInt("glassOverlayColor", -1), jSONObject.optInt("glassOverlayAlphaPercent", 14), jSONObject.optInt("iconSeasonalOverlay", 0), jSONObject.optInt("dockStyle", 0), 0, 0, jSONObject.optBoolean("isDarkPalette", true), jSONObject.optInt("accentStartColor", -11898971), jSONObject.optInt("accentEndColor", -15195594), optLong);
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0194, code lost:
    
        if (r10 == null) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v5, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(Context context, String str, String str2, int i6, Bitmap.Config config) {
        boolean z5;
        String str3;
        HttpURLConnection httpURLConnection;
        Context context2;
        ?? r18;
        Context context3;
        String contentType;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        File f6;
        Bitmap a6;
        Bitmap a7;
        boolean z6 = true;
        if (i6 > 0 && i6 <= 640) {
            z5 = true;
        } else {
            z5 = false;
        }
        File f7 = f(context, str, z5);
        long j6 = 1024;
        if (f7 != null && f7.exists() && f7.length() > 1024 && (a7 = a(f7, i6, config)) != null && !a7.isRecycled()) {
            return a7;
        }
        if (i6 > 0 && i6 <= 640 && (f6 = f(context, str, false)) != null && f6.exists() && f6.length() > 1024 && (a6 = a(f6, i6, config)) != null && !a6.isRecycled()) {
            return a6;
        }
        ?? r12 = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("https://lh3.googleusercontent.com/d/");
        sb.append(str2);
        if (i6 <= 0) {
            str3 = "=s0";
        } else {
            str3 = "=s" + Math.max(360, i6);
        }
        sb.append(str3);
        String sb2 = sb.toString();
        if (f7 == null) {
            return null;
        }
        File file = new File(f7.getParentFile(), f7.getName() + ".tmp");
        try {
            httpURLConnection = (HttpURLConnection) new URL(sb2).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)");
            } catch (Throwable th) {
                th = th;
                context = null;
            }
        } catch (Throwable th2) {
            th = th2;
            context = null;
            httpURLConnection = null;
        }
        if (httpURLConnection.getResponseCode() == 200 && ((contentType = httpURLConnection.getContentType()) == null || !contentType.toLowerCase(Locale.US).contains("text/html"))) {
            try {
                inputStream = httpURLConnection.getInputStream();
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th3) {
                    th = th3;
                    context = null;
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    file.delete();
                    th.getMessage();
                    context3 = context;
                    context2 = context;
                } catch (Throwable th5) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th5;
                }
            }
            try {
                try {
                    byte[] bArr = new byte[16384];
                    long j7 = 0;
                    while (true) {
                        int read = inputStream.read(bArr);
                        context = r12;
                        if (read != -1) {
                            try {
                                fileOutputStream.write(bArr, 0, read);
                                long j8 = j6;
                                j7 += read;
                                if (j7 > 12582912) {
                                    file.delete();
                                    fileOutputStream.close();
                                    break;
                                }
                                r12 = context;
                                j6 = j8;
                            } catch (Throwable th6) {
                                th = th6;
                                Throwable th7 = th;
                                try {
                                    fileOutputStream.close();
                                    throw th7;
                                } catch (Throwable th8) {
                                    th7.addSuppressed(th8);
                                    throw th7;
                                }
                            }
                        } else {
                            long j9 = j6;
                            fileOutputStream.flush();
                            if (j7 < j9) {
                                file.delete();
                                fileOutputStream.close();
                            } else {
                                fileOutputStream.close();
                                inputStream.close();
                                if (!file.renameTo(f7)) {
                                    if (f7.exists()) {
                                        f7.delete();
                                    }
                                    z6 = file.renameTo(f7);
                                    if (!z6) {
                                        file.delete();
                                    }
                                }
                                httpURLConnection.disconnect();
                                r18 = context;
                            }
                        }
                    }
                    inputStream.close();
                    context2 = context;
                    httpURLConnection.disconnect();
                    context3 = context2;
                    z6 = false;
                    r18 = context3;
                    if (!z6) {
                        return a(f7, i6, config);
                    }
                    return r18;
                } catch (Throwable th9) {
                    th = th9;
                    context = r12;
                }
            } catch (Throwable th10) {
                th = th10;
                Throwable th11 = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        throw th11;
                    } catch (Throwable th12) {
                        th11.addSuppressed(th12);
                        throw th11;
                    }
                }
                throw th11;
            }
        }
        httpURLConnection.disconnect();
        context3 = null;
        z6 = false;
        r18 = context3;
        if (!z6) {
        }
    }

    public static void d(Context context) {
        if (f2534c.compareAndSet(false, true)) {
            try {
                SharedPreferences x2 = e5.b.x(context.getApplicationContext());
                String string = x2.getString("ts_cached_drive_theme_index_v1", "");
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = jSONObject.optString(next, "");
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                            f2532a.put(next.toLowerCase(Locale.US), optString);
                        }
                    }
                }
                String string2 = x2.getString("ts_cached_drive_auto_themes_v1", "");
                if (!TextUtils.isEmpty(string2)) {
                    JSONArray jSONArray = new JSONArray(string2);
                    ArrayList arrayList = new ArrayList(jSONArray.length());
                    for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                        l b2 = b(jSONArray.optJSONObject(i6));
                        if (b2 != null) {
                            f2533b.put(b2.f2536a, b2);
                            arrayList.add(b2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        g.f(arrayList);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x007d, code lost:
    
        if (r1 == null) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinkedHashMap e() {
        HttpURLConnection httpURLConnection;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL("https://drive.google.com/embeddedfolderview?id=1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl").openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)");
            } catch (Throwable th) {
                th = th;
                try {
                    th.getMessage();
                } catch (Throwable th2) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (httpURLConnection.getResponseCode() == 200) {
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
                    byteArrayOutputStream.close();
                    inputStream.close();
                    httpURLConnection.disconnect();
                    str = byteArrayOutputStream2;
                    if (!TextUtils.isEmpty(str)) {
                        Matcher matcher = Pattern.compile("id=\"entry-([a-zA-Z0-9_-]{20,})\".*?<div class=\"flip-entry-title\">([^<]+)</div>", 32).matcher(str);
                        while (matcher.find()) {
                            String group = matcher.group(1);
                            String group2 = matcher.group(2);
                            if (!TextUtils.isEmpty(group) && !TextUtils.isEmpty(group2) && !"1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl".equals(group)) {
                                linkedHashMap.put(group2.trim(), group.trim());
                            }
                        }
                    }
                    return linkedHashMap;
                } finally {
                }
            } finally {
            }
        }
        httpURLConnection.disconnect();
        if (!TextUtils.isEmpty(str)) {
        }
        return linkedHashMap;
    }

    public static File f(Context context, String str, boolean z5) {
        String str2;
        try {
            File file = new File(context.getCacheDir(), "theme_studio_drive");
            if (!file.exists() && !file.mkdirs()) {
                return null;
            }
            String replaceAll = str.replaceAll("[^a-zA-Z0-9_-]", "_");
            StringBuilder sb = new StringBuilder();
            sb.append(replaceAll);
            if (z5) {
                str2 = "_preview.webp";
            } else {
                str2 = "_full.webp";
            }
            sb.append(str2);
            return new File(file, sb.toString());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g(String str) {
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.trim().toLowerCase(Locale.US);
            if (!lowerCase.endsWith(".md") && !lowerCase.endsWith(".txt") && !lowerCase.endsWith(".json") && !lowerCase.endsWith(".zip") && !lowerCase.endsWith(".pdf")) {
                if (lowerCase.endsWith(".webp") || lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || !lowerCase.contains(".")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static Bitmap h(Context context, l lVar, int i6, Bitmap.Config config) {
        String str;
        d(context);
        String str2 = lVar.f2536a;
        if (str2.startsWith("drive_") && str2.length() > 16) {
            str = str2.substring(6);
        } else {
            String lowerCase = lVar.a().toLowerCase(Locale.US);
            ConcurrentHashMap concurrentHashMap = f2532a;
            String str3 = (String) concurrentHashMap.get(lowerCase);
            if (!TextUtils.isEmpty(str3)) {
                str = str3;
            } else {
                if (!TextUtils.isEmpty("1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl")) {
                    LinkedHashMap e = e();
                    if (!e.isEmpty()) {
                        for (Map.Entry entry : e.entrySet()) {
                            concurrentHashMap.put(((String) entry.getKey()).toLowerCase(Locale.US), (String) entry.getValue());
                        }
                        j(context);
                        str = (String) concurrentHashMap.get(lowerCase);
                    }
                }
                str = null;
            }
        }
        return c(context, str2, str, i6, config);
    }

    public static void i(Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (l lVar : f2533b.values()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", lVar.f2536a);
                String str = lVar.f2538c;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("title", str);
                jSONObject.put("category", lVar.f2539d);
                jSONObject.put("discoveredAtMs", lVar.f2559z);
                jSONObject.put("file", lVar.a());
                jSONObject.put("iconStyle", lVar.f2541h);
                jSONObject.put("glassStyle", lVar.f2542i);
                jSONObject.put("blurPercent", lVar.f2543j);
                jSONObject.put("blurStrengthPercent", lVar.f2544k);
                jSONObject.put("refractionHeightPercent", lVar.f2545l);
                jSONObject.put("refractionPercent", lVar.f2546m);
                jSONObject.put("highlightAngleDeg", lVar.f2547n);
                jSONObject.put("cornerRadiusPercent", lVar.f2548o);
                jSONObject.put("tintColor", lVar.f2549p);
                jSONObject.put("glassOverlayColor", lVar.f2550q);
                jSONObject.put("glassOverlayAlphaPercent", lVar.f2551r);
                jSONObject.put("iconSeasonalOverlay", lVar.f2552s);
                jSONObject.put("dockStyle", lVar.f2553t);
                jSONObject.put("isDarkPalette", lVar.f2556w);
                jSONObject.put("accentStartColor", lVar.f2557x);
                jSONObject.put("accentEndColor", lVar.f2558y);
                jSONArray.put(jSONObject);
            }
            e5.b.x(context).edit().putString("ts_cached_drive_auto_themes_v1", jSONArray.toString()).apply();
        } catch (Throwable unused) {
        }
    }

    public static void j(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : f2532a.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            e5.b.x(context).edit().putString("ts_cached_drive_theme_index_v1", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
    }

    public static void k(Context context, Runnable runnable) {
        Context applicationContext = context.getApplicationContext();
        d(applicationContext);
        if (TextUtils.isEmpty("1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl") || !f2535d.compareAndSet(false, true)) {
            return;
        }
        f3.f18262o.execute(new t(4, applicationContext, runnable));
    }
}
