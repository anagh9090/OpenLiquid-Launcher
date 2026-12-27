package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class X1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f10886a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10887b;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public X1(String str, String str2) {
        this.f10886a = AbstractC1230sp.a(str);
        this.f10887b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && X1.class == obj.getClass()) {
            X1 x12 = (X1) obj;
            if (AbstractC1230sp.c(this.f10886a, x12.f10886a) && AbstractC1230sp.c(this.f10887b, x12.f10887b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f10887b.hashCode() * 31;
        String str = this.f10886a;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }
}
