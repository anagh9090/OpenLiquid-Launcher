package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class XE {

    /* renamed from: a, reason: collision with root package name */
    public final String f10925a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10926b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10927c;

    public XE(String str, boolean z5, boolean z6) {
        this.f10925a = str;
        this.f10926b = z5;
        this.f10927c = z6;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == XE.class) {
                XE xe = (XE) obj;
                if (TextUtils.equals(this.f10925a, xe.f10925a) && this.f10926b == xe.f10926b && this.f10927c == xe.f10927c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f10925a.hashCode() + 31;
        int i7 = 1231;
        if (true != this.f10926b) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i8 = ((hashCode * 31) + i6) * 31;
        if (true != this.f10927c) {
            i7 = 1237;
        }
        return i8 + i7;
    }
}
