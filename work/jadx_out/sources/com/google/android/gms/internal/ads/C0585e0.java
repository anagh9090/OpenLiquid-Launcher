package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0585e0 implements InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11931k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11932l;

    public synchronized void a() {
        boolean z5 = false;
        while (!this.f11932l) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z5 = true;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void b() {
        this.f11932l = false;
    }

    public synchronized boolean c() {
        if (this.f11932l) {
            return false;
        }
        this.f11932l = true;
        notifyAll();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        InterfaceC1399wi interfaceC1399wi = (InterfaceC1399wi) obj;
        switch (this.f11931k) {
            case 1:
                interfaceC1399wi.l(this.f11932l);
                return;
            default:
                interfaceC1399wi.n0(this.f11932l);
                return;
        }
    }

    public /* synthetic */ C0585e0(int i6, boolean z5) {
        this.f11931k = i6;
        this.f11932l = z5;
    }
}
