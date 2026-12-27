package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.w7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1381w7 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1381w7 f15112b = new C1381w7(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1381w7 f15113c = new C1381w7(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C1381w7 f15114d = new C1381w7(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15115a;

    public /* synthetic */ C1381w7(int i6) {
        this.f15115a = i6;
    }

    public static final String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < str.length() && str.charAt(i7) == ',') {
            i7++;
        }
        while (length > 0) {
            int i8 = length - 1;
            if (str.charAt(i8) != ',') {
                break;
            }
            length = i8;
        }
        if (length < i7) {
            return null;
        }
        if (i7 == 0) {
            if (length == str.length()) {
                return str;
            }
        } else {
            i6 = i7;
        }
        return str.substring(i6, length);
    }

    public final String a(String str, String str2) {
        switch (this.f15115a) {
            case 0:
                return str2;
            case 1:
                if (str == null) {
                    return str2;
                }
                return str;
            default:
                String b2 = b(str);
                String b6 = b(str2);
                if (TextUtils.isEmpty(b2)) {
                    return b6;
                }
                if (!TextUtils.isEmpty(b6)) {
                    return Up.o(b2, ",", b6);
                }
                return b2;
        }
    }
}
