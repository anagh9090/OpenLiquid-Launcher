package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class EC implements CC {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7887c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile InterfaceC1474yC f7888a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f7889b;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.CC, java.lang.Object, com.google.android.gms.internal.ads.EC] */
    public static CC a(InterfaceC1474yC interfaceC1474yC) {
        if (!(interfaceC1474yC instanceof EC) && !(interfaceC1474yC instanceof C1430xC)) {
            ?? obj = new Object();
            obj.f7889b = f7887c;
            obj.f7888a = interfaceC1474yC;
            return obj;
        }
        return interfaceC1474yC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Object obj = this.f7889b;
        if (obj == f7887c) {
            InterfaceC1474yC interfaceC1474yC = this.f7888a;
            if (interfaceC1474yC == null) {
                return this.f7889b;
            }
            Object e = interfaceC1474yC.e();
            this.f7889b = e;
            this.f7888a = null;
            return e;
        }
        return obj;
    }
}
