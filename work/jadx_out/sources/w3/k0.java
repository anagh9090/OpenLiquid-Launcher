package w3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f24797a;

    public k0(Context context) {
        this.f24797a = e5.b.x(context);
    }

    public static String a(int i6, boolean z5) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (z5) {
            str = "widget_label_custom_";
        } else {
            str = "widget_label_";
        }
        sb.append(str);
        sb.append(i6);
        return sb.toString();
    }

    public final boolean b(String str) {
        return this.f24797a.getBoolean(str, false);
    }

    public final ArrayList c(String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList(TextUtils.split(this.f24797a.getString(str, ""), "‚‗‚")));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) obj)));
        }
        return arrayList2;
    }

    public final HashSet d(String str) {
        return new HashSet(Arrays.asList(TextUtils.split(this.f24797a.getString(str, ""), "‚‗‚")));
    }

    public final ArrayList e(String str) {
        return new ArrayList(Arrays.asList(TextUtils.split(this.f24797a.getString(str, ""), "‚‗‚")));
    }

    public final String f(String str) {
        return this.f24797a.getString(str, "");
    }

    public final void g(String str, boolean z5) {
        this.f24797a.edit().putBoolean(str, z5).apply();
    }

    public final void h(int i6, String str) {
        this.f24797a.edit().putInt(str, i6).apply();
    }

    public final void i(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f24797a.edit().putString(str, str2).apply();
    }

    public final void j(String str, ArrayList arrayList) {
        this.f24797a.edit().putString(str, TextUtils.join("‚‗‚", (String[]) arrayList.toArray(new String[0]))).apply();
    }

    public final void k(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f24797a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public final void l(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f24797a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
