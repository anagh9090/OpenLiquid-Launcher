package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1430xC implements CC, InterfaceC1342vC {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f15283c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile CC f15284a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f15285b = f15283c;

    public C1430xC(CC cc) {
        this.f15284a = cc;
    }

    public static InterfaceC1342vC a(CC cc) {
        if (cc instanceof InterfaceC1342vC) {
            return (InterfaceC1342vC) cc;
        }
        return new C1430xC(cc);
    }

    public static C1430xC b(CC cc) {
        if (cc instanceof C1430xC) {
            return (C1430xC) cc;
        }
        return new C1430xC(cc);
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Object obj;
        Object obj2 = this.f15285b;
        Object obj3 = f15283c;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f15285b;
                    if (obj == obj3) {
                        obj = this.f15284a.e();
                        Object obj4 = this.f15285b;
                        if (obj4 != obj3 && obj4 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f15285b = obj;
                        this.f15284a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
