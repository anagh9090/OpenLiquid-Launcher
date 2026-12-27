package com.google.android.gms.internal.ads;

import P4.C0104l;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;
import m3.C1956d;

/* loaded from: classes.dex */
public final class Tx {

    /* renamed from: b, reason: collision with root package name */
    public static final Tx f10359b;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f10360a = new AtomicReference(new C1020ny(new C1956d(10)));

    static {
        try {
            Tx tx = new Tx();
            tx.f(new Fx(Jx.class, new C0931lx(17)));
            f10359b = tx;
        } catch (Exception e) {
            throw new C0104l(6, e);
        }
    }

    public final At a(C0758hy c0758hy) {
        C1020ny c1020ny = (C1020ny) this.f10360a.get();
        c1020ny.getClass();
        C0932ly c0932ly = new C0932ly(C0758hy.class, c0758hy.f12414b);
        HashMap hashMap = c1020ny.f13321b;
        if (hashMap.containsKey(c0932ly)) {
            return ((Cx) hashMap.get(c0932ly)).f7570b.c(c0758hy);
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No Key Parser for requested key type ", c0932ly.toString(), " available"));
    }

    public final AbstractC1193rw b(C0800iy c0800iy) {
        C1020ny c1020ny = (C1020ny) this.f10360a.get();
        c1020ny.getClass();
        C0932ly c0932ly = new C0932ly(C0800iy.class, c0800iy.f12559a);
        HashMap hashMap = c1020ny.f13323d;
        if (hashMap.containsKey(c0932ly)) {
            return ((Vx) hashMap.get(c0932ly)).f10747b.e(c0800iy);
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No Parameters Parser for requested key type ", c0932ly.toString(), " available"));
    }

    public final InterfaceC0888ky c(At at) {
        C1020ny c1020ny = (C1020ny) this.f10360a.get();
        c1020ny.getClass();
        C0976my c0976my = new C0976my(at.getClass(), C0758hy.class);
        HashMap hashMap = c1020ny.f13320a;
        if (hashMap.containsKey(c0976my)) {
            return ((Fx) hashMap.get(c0976my)).f8235b.a(at);
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No Key serializer for ", c0976my.toString(), " available"));
    }

    public final InterfaceC0888ky d(AbstractC1193rw abstractC1193rw) {
        C1020ny c1020ny = (C1020ny) this.f10360a.get();
        c1020ny.getClass();
        C0976my c0976my = new C0976my(abstractC1193rw.getClass(), C0800iy.class);
        HashMap hashMap = c1020ny.f13322c;
        if (hashMap.containsKey(c0976my)) {
            return ((Xx) hashMap.get(c0976my)).f10983b.d(abstractC1193rw);
        }
        throw new GeneralSecurityException(AbstractC1854a.o("No Key Format serializer for ", c0976my.toString(), " available"));
    }

    public final synchronized void e(Cx cx) {
        C1956d c1956d = new C1956d((C1020ny) this.f10360a.get());
        c1956d.f(cx);
        this.f10360a.set(new C1020ny(c1956d));
    }

    public final synchronized void f(Fx fx) {
        C1956d c1956d = new C1956d((C1020ny) this.f10360a.get());
        c1956d.g(fx);
        this.f10360a.set(new C1020ny(c1956d));
    }

    public final synchronized void g(Vx vx) {
        C1956d c1956d = new C1956d((C1020ny) this.f10360a.get());
        c1956d.h(vx);
        this.f10360a.set(new C1020ny(c1956d));
    }

    public final synchronized void h(Xx xx) {
        C1956d c1956d = new C1956d((C1020ny) this.f10360a.get());
        c1956d.k(xx);
        this.f10360a.set(new C1020ny(c1956d));
    }
}
