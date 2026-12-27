package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.eF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0600eF implements PF {

    /* renamed from: a, reason: collision with root package name */
    public final PF f12002a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12003b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0644fF f12004c;

    public C0600eF(C0644fF c0644fF, PF pf) {
        this.f12004c = c0644fF;
        this.f12002a = pf;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final boolean a() {
        if (!this.f12004c.o() && this.f12002a.a()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final int b(long j6) {
        if (this.f12004c.o()) {
            return -3;
        }
        return this.f12002a.b(j6);
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final int c(C0620es c0620es, YB yb, int i6) {
        C0644fF c0644fF = this.f12004c;
        if (c0644fF.o()) {
            return -3;
        }
        if (this.f12003b) {
            yb.f13330b = 4;
            return -4;
        }
        long e = c0644fF.e();
        int c6 = this.f12002a.c(c0620es, yb, i6);
        if (c6 == -5) {
            A0 a02 = (A0) c0620es.f12061k;
            a02.getClass();
            int i7 = 0;
            int i8 = a02.f7115D;
            int i9 = a02.f7114C;
            if (i9 == 0) {
                if (i8 == 0) {
                    return -5;
                }
                i9 = 0;
            }
            if (c0644fF.f12116o == Long.MIN_VALUE) {
                i7 = i8;
            }
            S s4 = new S(a02);
            s4.f10038B = i9;
            s4.f10039C = i7;
            c0620es.f12061k = new A0(s4);
            return -5;
        }
        long j6 = c0644fF.f12116o;
        if (j6 != Long.MIN_VALUE && ((c6 == -4 && yb.g >= j6) || (c6 == -3 && e == Long.MIN_VALUE && !yb.f11032f))) {
            yb.j();
            yb.f13330b = 4;
            this.f12003b = true;
            return -4;
        }
        return c6;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final void j() {
        this.f12002a.j();
    }
}
