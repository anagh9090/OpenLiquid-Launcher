package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f18798a = new ConcurrentHashMap();

    public static V a(Context context) {
        String str;
        Context applicationContext = context.getApplicationContext();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new U(applicationContext.getString(R.string.widget_notes_default_item_1), false));
        arrayList.add(new U(applicationContext.getString(R.string.widget_notes_default_item_2), true));
        arrayList.add(new U(applicationContext.getString(R.string.widget_notes_default_item_3), false));
        if (Launcher.isUseLiquidGlass) {
            str = "glass";
        } else {
            str = "yellow";
        }
        return new V("note", applicationContext.getString(R.string.widget_notes_default_title), applicationContext.getString(R.string.widget_notes_default_body), arrayList, str);
    }

    public static void b(Context context, int i6) {
        if (context != null && i6 > 0) {
            f18798a.remove(Integer.valueOf(i6));
            f3.f18262o.execute(new A(context.getApplicationContext(), i6, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f9 A[Catch: all -> 0x0109, TryCatch #0 {all -> 0x0109, blocks: (B:16:0x0049, B:19:0x00c0, B:22:0x00ce, B:26:0x00d7, B:28:0x00dd, B:30:0x00f1, B:34:0x00f3, B:36:0x00f9, B:37:0x0102), top: B:15:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static V c(Context context, int i6) {
        V a6;
        String str;
        ArrayList arrayList;
        JSONArray optJSONArray;
        if (i6 <= 0) {
            return a(context);
        }
        ConcurrentHashMap concurrentHashMap = f18798a;
        V v5 = (V) concurrentHashMap.get(Integer.valueOf(i6));
        if (v5 != null) {
            return v5.a();
        }
        Context applicationContext = context.getApplicationContext();
        String string = applicationContext.getSharedPreferences("notes_widget_prefs", 0).getString("notes_data_" + i6, null);
        if (TextUtils.isEmpty(string)) {
            a6 = a(applicationContext);
        } else {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String optString = jSONObject.optString("mode", "note");
                String optString2 = jSONObject.optString("title", applicationContext.getString(R.string.widget_notes_default_title));
                String optString3 = jSONObject.optString("body", "");
                String optString4 = jSONObject.optString("themeKey", "yellow");
                if (optString4 != null) {
                    char c6 = 65535;
                    switch (optString4.hashCode()) {
                        case -734239628:
                            if (optString4.equals("yellow")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case 3027034:
                            if (optString4.equals("blue")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case 3075958:
                            if (optString4.equals("dark")) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case 3441014:
                            if (optString4.equals("pink")) {
                                c6 = 3;
                                break;
                            }
                            break;
                        case 98436988:
                            if (optString4.equals("glass")) {
                                c6 = 4;
                                break;
                            }
                            break;
                        case 98619139:
                            if (optString4.equals("green")) {
                                c6 = 5;
                                break;
                            }
                            break;
                    }
                    switch (c6) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            str = optString4;
                            break;
                    }
                    arrayList = new ArrayList();
                    optJSONArray = jSONObject.optJSONArray("items");
                    if (optJSONArray != null) {
                        for (int i7 = 0; i7 < optJSONArray.length() && i7 < 6; i7++) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i7);
                            if (optJSONObject != null) {
                                arrayList.add(new U(optJSONObject.optString("text", ""), optJSONObject.optBoolean("checked", false)));
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(a(applicationContext).f18797d);
                    }
                    a6 = new V(optString, optString2, optString3, arrayList, str);
                }
                str = "yellow";
                arrayList = new ArrayList();
                optJSONArray = jSONObject.optJSONArray("items");
                if (optJSONArray != null) {
                }
                if (arrayList.isEmpty()) {
                }
                a6 = new V(optString, optString2, optString3, arrayList, str);
            } catch (Throwable unused) {
                a6 = a(applicationContext);
            }
        }
        concurrentHashMap.put(Integer.valueOf(i6), a6.a());
        return a6;
    }

    public static void d(Context context, int i6, V v5) {
        if (i6 <= 0) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        V a6 = v5.a();
        f18798a.put(Integer.valueOf(i6), a6);
        f3.f18262o.execute(new B(a6, applicationContext, i6, 1));
    }
}
