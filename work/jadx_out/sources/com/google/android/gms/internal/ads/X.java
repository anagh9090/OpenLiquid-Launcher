package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
public final class X implements F {

    /* renamed from: a, reason: collision with root package name */
    public final int f10880a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10881b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10882c;

    /* renamed from: d, reason: collision with root package name */
    public int f10883d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public H f10884f;
    public InterfaceC0455b0 g;

    public X(String str, int i6, int i7) {
        this.f10880a = i6;
        this.f10881b = i7;
        this.f10882c = str;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        if (j6 == 0 || this.e == 1) {
            this.e = 1;
            this.f10883d = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final int h(G g, J j6) {
        int i6 = this.e;
        if (i6 != 1) {
            if (i6 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        InterfaceC0455b0 interfaceC0455b0 = this.g;
        interfaceC0455b0.getClass();
        int d6 = interfaceC0455b0.d(g, 1024, true);
        if (d6 == -1) {
            this.e = 2;
            this.g.e(0L, 1, this.f10883d, 0, null);
            this.f10883d = 0;
            return 0;
        }
        this.f10883d += d6;
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.google.android.gms.internal.ads.V] */
    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f10884f = h6;
        InterfaceC0455b0 r5 = h6.r(1024, 4);
        this.g = r5;
        S s4 = new S();
        s4.b(this.f10882c);
        r5.c(new A0(s4));
        this.f10884f.q();
        this.f10884f.t(new Object());
        this.e = 1;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        boolean z5;
        int i6 = this.f10881b;
        int i7 = this.f10880a;
        if (i7 != -1 && i6 != -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        C0660fo c0660fo = new C0660fo(i6);
        ((B) g).D(c0660fo.f12171a, 0, i6, false);
        if (c0660fo.y() == i7) {
            return true;
        }
        return false;
    }
}
