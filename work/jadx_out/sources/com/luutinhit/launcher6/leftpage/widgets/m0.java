package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f18916a = {"LOCAL", "America/New_York", "Europe/London", "Asia/Tokyo"};

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f18917b = new ConcurrentHashMap();

    public static void a(Context context, int i6) {
        if (context != null && i6 > 0) {
            f18917b.remove(Integer.valueOf(i6));
            f3.f18262o.execute(new A(context.getApplicationContext(), i6, 2));
        }
    }

    public static String b(Context context, String str) {
        int i6;
        if (!TextUtils.isEmpty(str) && !"LOCAL".equalsIgnoreCase(str)) {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf >= 0 && (i6 = lastIndexOf + 1) < str.length()) {
                str = str.substring(i6);
            }
            return str.replace('_', ' ');
        }
        return context.getString(R.string.widget_world_clock_local);
    }

    public static String[] c(Context context, int i6) {
        String[] strArr = f18916a;
        if (i6 <= 0) {
            return (String[]) strArr.clone();
        }
        ConcurrentHashMap concurrentHashMap = f18917b;
        String[] strArr2 = (String[]) concurrentHashMap.get(Integer.valueOf(i6));
        if (strArr2 != null) {
            return (String[]) strArr2.clone();
        }
        String string = context.getApplicationContext().getSharedPreferences("world_clock_widget_prefs", 0).getString("world_clock_slots_" + i6, null);
        String[] strArr3 = (String[]) strArr.clone();
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i7 = 0; i7 < 4; i7++) {
                    if (i7 >= jSONArray.length()) {
                        break;
                    }
                    String optString = jSONArray.optString(i7, "");
                    if (!TextUtils.isEmpty(optString)) {
                        strArr3[i7] = optString;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        concurrentHashMap.put(Integer.valueOf(i6), (String[]) strArr3.clone());
        return strArr3;
    }
}
