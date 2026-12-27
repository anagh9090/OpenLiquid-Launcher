package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SF extends AbstractC0519ce {
    public static final Object g = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final long f10114b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10115c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10116d;
    public final C1337v7 e;

    /* renamed from: f, reason: collision with root package name */
    public final R4 f10117f;

    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        List list = Collections.EMPTY_LIST;
        Iu iu2 = Iu.f8795o;
        P5 p5 = P5.f9694a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C1072p5(uri, iu2);
        }
        new C3();
        Z8 z8 = Z8.f11111y;
    }

    public SF(long j6, long j7, boolean z5, C1337v7 c1337v7, R4 r42) {
        this.f10114b = j6;
        this.f10115c = j7;
        this.f10116d = z5;
        c1337v7.getClass();
        this.e = c1337v7;
        this.f10117f = r42;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int a(Object obj) {
        if (g.equals(obj)) {
            return 0;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int b() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int c() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5) {
        Object obj;
        K.m(i6, 1);
        if (z5) {
            obj = g;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        C0591e6 c0591e6 = C0591e6.f11984b;
        c0292Gd.b(null, obj2, 0, this.f10114b, false);
        return c0292Gd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0353Qd e(int i6, C0353Qd c0353Qd, long j6) {
        K.m(i6, 1);
        Object obj = C0353Qd.f9838m;
        c0353Qd.a(this.e, this.f10116d, false, this.f10117f, this.f10115c);
        return c0353Qd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final Object f(int i6) {
        K.m(i6, 1);
        return g;
    }
}
