package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.eB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0596eB implements InterfaceC1122qB {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0901lA f11994a;

    /* renamed from: b, reason: collision with root package name */
    public final C1110q f11995b;

    public C0596eB(C1110q c1110q, AbstractC0901lA abstractC0901lA) {
        Gy gy = DA.f7609a;
        this.f11995b = c1110q;
        this.f11994a = abstractC0901lA;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final JA a() {
        AbstractC0901lA abstractC0901lA = this.f11994a;
        if (abstractC0901lA instanceof JA) {
            return ((JA) abstractC0901lA).n();
        }
        return ((HA) ((JA) abstractC0901lA).u(5, null)).d();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void b(Object obj) {
        this.f11995b.getClass();
        C1253tB c1253tB = ((JA) obj).zzt;
        if (c1253tB.e) {
            c1253tB.e = false;
        }
        Gy gy = DA.f7609a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void c(Object obj, byte[] bArr, int i6, int i7, C0413a2 c0413a2) {
        JA ja = (JA) obj;
        if (ja.zzt == C1253tB.f14231f) {
            ja.zzt = C1253tB.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void d(Object obj, Im im, CA ca) {
        this.f11995b.getClass();
        C1110q.l(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final int e(JA ja) {
        return ja.zzt.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void f(Object obj, Object obj2) {
        AbstractC1165rB.s(obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final int g(JA ja) {
        C1253tB c1253tB = ja.zzt;
        int i6 = c1253tB.f14235d;
        if (i6 == -1) {
            int i7 = 0;
            for (int i8 = 0; i8 < c1253tB.f14232a; i8++) {
                int i9 = c1253tB.f14233b[i8] >>> 3;
                AbstractC1296uA abstractC1296uA = (AbstractC1296uA) c1253tB.f14234c[i8];
                int Z5 = AA.Z(8);
                int Z6 = AA.Z(i9) + AA.Z(16);
                int Z7 = AA.Z(24);
                int h6 = abstractC1296uA.h();
                i7 += Z5 + Z5 + Z6 + Up.e(h6, h6, Z7);
            }
            c1253tB.f14235d = i7;
            return i7;
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void h(Object obj, Cl cl) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final boolean i(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final boolean j(JA ja, JA ja2) {
        if (!ja.zzt.equals(ja2.zzt)) {
            return false;
        }
        return true;
    }
}
