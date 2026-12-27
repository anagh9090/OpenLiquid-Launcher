package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.r7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1161r7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f13930a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13931b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13932c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13933d;
    public final /* synthetic */ int e;

    public C1161r7(int i6, String str, Object obj, Object obj2, int i7) {
        this.e = i7;
        this.f13930a = i6;
        this.f13931b = str;
        this.f13932c = obj;
        this.f13933d = obj2;
        ((ArrayList) B1.r.f441d.f442a.f9900l).add(this);
    }

    public static C1161r7 c(String str, int i6, int i7) {
        return new C1161r7(1, str, Integer.valueOf(i6), Integer.valueOf(i7), 1);
    }

    public static C1161r7 d(long j6, long j7, String str) {
        return new C1161r7(1, str, Long.valueOf(j6), Long.valueOf(j7), 2);
    }

    public static C1161r7 e(int i6, String str, Boolean bool, Boolean bool2) {
        return new C1161r7(i6, str, bool, bool2, 0);
    }

    public static C1161r7 f(String str, String str2, String str3) {
        return new C1161r7(1, str, str2, str3, 4);
    }

    public static void g() {
        ((ArrayList) B1.r.f441d.f442a.f9901m).add(f("gads:sdk_core_constants:experiment_id", null, null));
    }

    public final Object a(JSONObject jSONObject) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(jSONObject.optBoolean(this.f13931b, ((Boolean) h()).booleanValue()));
            case 1:
                return Integer.valueOf(jSONObject.optInt(this.f13931b, ((Integer) h()).intValue()));
            case 2:
                return Long.valueOf(jSONObject.optLong(this.f13931b, ((Long) h()).longValue()));
            case 3:
                return Float.valueOf((float) jSONObject.optDouble(this.f13931b, ((Float) h()).floatValue()));
            default:
                return jSONObject.optString(this.f13931b, (String) h());
        }
    }

    public final Object b(SharedPreferences sharedPreferences) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(sharedPreferences.getBoolean(this.f13931b, ((Boolean) h()).booleanValue()));
            case 1:
                return Integer.valueOf(sharedPreferences.getInt(this.f13931b, ((Integer) h()).intValue()));
            case 2:
                return Long.valueOf(sharedPreferences.getLong(this.f13931b, ((Long) h()).longValue()));
            case 3:
                return Float.valueOf(sharedPreferences.getFloat(this.f13931b, ((Float) h()).floatValue()));
            default:
                return sharedPreferences.getString(this.f13931b, (String) h());
        }
    }

    public final Object h() {
        if (B1.r.f441d.f444c.f14215s) {
            return this.f13933d;
        }
        return this.f13932c;
    }
}
