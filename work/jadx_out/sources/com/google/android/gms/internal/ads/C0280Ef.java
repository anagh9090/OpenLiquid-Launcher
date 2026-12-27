package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ef, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0280Ef {

    /* renamed from: b, reason: collision with root package name */
    public static final C0280Ef f7899b;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1191ru f7900a;

    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        f7899b = new C0280Ef(Iu.f8795o);
        Integer.toString(0, 36);
    }

    public C0280Ef(AbstractC1191ru abstractC1191ru) {
        this.f7900a = AbstractC1191ru.m(abstractC1191ru);
    }

    public final boolean a(int i6) {
        int i7 = 0;
        while (true) {
            AbstractC1191ru abstractC1191ru = this.f7900a;
            if (i7 >= abstractC1191ru.size()) {
                return false;
            }
            C0252Af c0252Af = (C0252Af) abstractC1191ru.get(i7);
            boolean[] zArr = c0252Af.e;
            int length = zArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if (zArr[i8]) {
                    if (c0252Af.f7182b.f14106c == i6) {
                        return true;
                    }
                } else {
                    i8++;
                }
            }
            i7++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0280Ef.class == obj.getClass()) {
            return this.f7900a.equals(((C0280Ef) obj).f7900a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7900a.hashCode();
    }
}
