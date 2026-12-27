package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1518zC implements InterfaceC1474yC, InterfaceC1342vC {

    /* renamed from: b, reason: collision with root package name */
    public static final C1518zC f15759b = new C1518zC(null);

    /* renamed from: a, reason: collision with root package name */
    public final Object f15760a;

    public C1518zC(Object obj) {
        this.f15760a = obj;
    }

    public static C1518zC a(Object obj) {
        Ct.n(obj, "instance cannot be null");
        return new C1518zC(obj);
    }

    public static C1518zC b(Object obj) {
        if (obj == null) {
            return f15759b;
        }
        return new C1518zC(obj);
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        return this.f15760a;
    }
}
