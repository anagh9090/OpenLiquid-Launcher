package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Sx {

    /* renamed from: b, reason: collision with root package name */
    public static final Sx f10256b = new Sx();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f10257a = new AtomicReference(new C0626ey(new C0620es(3)));

    public final Class a() {
        HashMap hashMap = ((C0626ey) this.f10257a.get()).f12076b;
        if (hashMap.containsKey(InterfaceC0756hw.class)) {
            return ((InterfaceC0714gy) hashMap.get(InterfaceC0756hw.class)).b();
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No input primitive class for ", InterfaceC0756hw.class.toString(), " available"));
    }

    public final Object b(At at, Class cls) {
        C0626ey c0626ey = (C0626ey) this.f10257a.get();
        c0626ey.getClass();
        C0582dy c0582dy = new C0582dy(at.getClass(), cls);
        HashMap hashMap = c0626ey.f12075a;
        if (hashMap.containsKey(c0582dy)) {
            return ((Zx) hashMap.get(c0582dy)).f11276c.a(at);
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No PrimitiveConstructor for ", c0582dy.toString(), " available"));
    }

    public final synchronized void c(Zx zx) {
        C0620es c0620es = new C0620es((C0626ey) this.f10257a.get());
        c0620es.a(zx);
        this.f10257a.set(new C0626ey(c0620es));
    }

    public final synchronized void d(InterfaceC0714gy interfaceC0714gy) {
        C0620es c0620es = new C0620es((C0626ey) this.f10257a.get());
        Class e = interfaceC0714gy.e();
        HashMap hashMap = (HashMap) c0620es.f12062l;
        if (hashMap.containsKey(e)) {
            InterfaceC0714gy interfaceC0714gy2 = (InterfaceC0714gy) hashMap.get(e);
            if (!interfaceC0714gy2.equals(interfaceC0714gy) || !interfaceC0714gy.equals(interfaceC0714gy2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(e.toString()));
            }
        } else {
            hashMap.put(e, interfaceC0714gy);
        }
        this.f10257a.set(new C0626ey(c0620es));
    }
}
