package com.google.android.gms.internal.ads;

import android.view.View;

/* renamed from: com.google.android.gms.internal.ads.no, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1010no implements A1.f, InterfaceC0880kq {

    /* renamed from: k, reason: collision with root package name */
    public Object f13299k;

    public synchronized W2.a a(C0339Ob c0339Ob, Yi yi, InterfaceC1442xh interfaceC1442xh) {
        C0653fh e;
        try {
            if (interfaceC1442xh != null) {
                this.f13299k = interfaceC1442xh;
            } else {
                this.f13299k = (InterfaceC1442xh) yi.K((InterfaceC0836jq) c0339Ob.f9614m).c();
            }
            e = ((InterfaceC1442xh) this.f13299k).e();
        } catch (Throwable th) {
            throw th;
        }
        return e.a(e.b());
    }

    @Override // A1.f
    /* renamed from: e */
    public synchronized void mo8e() {
        A1.f fVar = (A1.f) this.f13299k;
        if (fVar != null) {
            fVar.mo8e();
        }
    }

    @Override // A1.f
    public synchronized void f() {
        A1.f fVar = (A1.f) this.f13299k;
        if (fVar != null) {
            fVar.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* bridge */ /* synthetic */ W2.a g(C0339Ob c0339Ob, Yi yi) {
        return a(c0339Ob, yi, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public Object j() {
        InterfaceC1442xh interfaceC1442xh;
        synchronized (this) {
            interfaceC1442xh = (InterfaceC1442xh) this.f13299k;
        }
        return interfaceC1442xh;
    }

    @Override // A1.f
    public synchronized void p(View view) {
        A1.f fVar = (A1.f) this.f13299k;
        if (fVar != null) {
            fVar.p(view);
        }
    }
}
