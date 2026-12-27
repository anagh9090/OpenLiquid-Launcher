package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.v7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1337v7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14940a;

    /* renamed from: b, reason: collision with root package name */
    public final C1072p5 f14941b;

    /* renamed from: c, reason: collision with root package name */
    public final R4 f14942c;

    /* renamed from: d, reason: collision with root package name */
    public final Z8 f14943d;
    public final C0415a4 e;

    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        List list = Collections.EMPTY_LIST;
        P5 p5 = P5.f9694a;
        new C3();
        Z8 z8 = Z8.f11111y;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ C1337v7(String str, C0415a4 c0415a4, C1072p5 c1072p5, R4 r42, Z8 z8) {
        P5 p5 = P5.f9694a;
        this.f14940a = str;
        this.f14941b = c1072p5;
        this.f14942c = r42;
        this.f14943d = z8;
        this.e = c0415a4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1337v7) {
                C1337v7 c1337v7 = (C1337v7) obj;
                String str = c1337v7.f14940a;
                String str2 = this.f14940a;
                int i6 = AbstractC1230sp.f14158a;
                if (str2.equals(str) && this.e.equals(c1337v7.e) && AbstractC1230sp.c(this.f14941b, c1337v7.f14941b) && this.f14942c.equals(c1337v7.f14942c) && AbstractC1230sp.c(this.f14943d, c1337v7.f14943d)) {
                    P5 p5 = P5.f9694a;
                    if (p5.equals(p5)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f14940a.hashCode() * 31;
        C1072p5 c1072p5 = this.f14941b;
        if (c1072p5 != null) {
            i6 = c1072p5.hashCode();
        } else {
            i6 = 0;
        }
        return (this.f14943d.hashCode() + ((this.e.hashCode() + ((this.f14942c.hashCode() + ((hashCode + i6) * 31)) * 31)) * 31)) * 31;
    }
}
