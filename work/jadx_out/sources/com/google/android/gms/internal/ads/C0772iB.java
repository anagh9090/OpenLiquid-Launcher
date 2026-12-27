package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.ads.iB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0772iB {

    /* renamed from: c, reason: collision with root package name */
    public static final C0772iB f12463c = new C0772iB();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f12465b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final O4 f12464a = new O4(1);

    public final InterfaceC1122qB a(Class cls) {
        Gy gy;
        InterfaceC1122qB B5;
        Charset charset = RA.f9955a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f12465b;
            InterfaceC1122qB interfaceC1122qB = (InterfaceC1122qB) concurrentHashMap.get(cls);
            if (interfaceC1122qB == null) {
                O4 o42 = this.f12464a;
                o42.getClass();
                C1110q c1110q = AbstractC1165rB.f13937a;
                JA.class.isAssignableFrom(cls);
                C0858kB s4 = ((C1103pt) o42.f9559l).s(cls);
                if ((s4.f12765d & 2) == 2) {
                    C1110q c1110q2 = AbstractC1165rB.f13937a;
                    Gy gy2 = DA.f7609a;
                    B5 = new C0596eB(c1110q2, s4.f12762a);
                } else {
                    int i6 = AbstractC0640fB.f12104a;
                    int i7 = XA.f10921a;
                    C1110q c1110q3 = AbstractC1165rB.f13937a;
                    if (s4.a() - 1 != 1) {
                        gy = DA.f7609a;
                    } else {
                        gy = null;
                    }
                    int i8 = AbstractC0422aB.f11305a;
                    B5 = C0553dB.B(s4, c1110q3, gy);
                }
                InterfaceC1122qB interfaceC1122qB2 = (InterfaceC1122qB) concurrentHashMap.putIfAbsent(cls, B5);
                if (interfaceC1122qB2 == null) {
                    return B5;
                }
                return interfaceC1122qB2;
            }
            return interfaceC1122qB;
        }
        throw new NullPointerException("messageType");
    }
}
