package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class Sn {

    /* renamed from: a, reason: collision with root package name */
    public final String f10237a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10238b;

    /* renamed from: c, reason: collision with root package name */
    public int f10239c;

    /* renamed from: d, reason: collision with root package name */
    public long f10240d;
    public final Integer e;

    public Sn(String str, String str2, int i6, long j6, Integer num) {
        this.f10237a = str;
        this.f10238b = str2;
        this.f10239c = i6;
        this.f10240d = j6;
        this.e = num;
    }

    public final String toString() {
        Integer num;
        String str = this.f10237a + "." + this.f10239c + "." + this.f10240d;
        String str2 = this.f10238b;
        if (!TextUtils.isEmpty(str2)) {
            str = Up.o(str, ".", str2);
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14666s1)).booleanValue() && (num = this.e) != null && !TextUtils.isEmpty(str2)) {
            return str + "." + num;
        }
        return str;
    }
}
