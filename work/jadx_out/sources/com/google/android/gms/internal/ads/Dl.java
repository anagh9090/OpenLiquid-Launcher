package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class Dl extends AbstractBinderC1423x5 implements H9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f7809k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f7810l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f7811m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1320ur f7812n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0264Cd f7813o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ El f7814p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dl(El el, Object obj, String str, long j6, InterfaceC1320ur interfaceC1320ur, C0264Cd c0264Cd) {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        this.f7809k = obj;
        this.f7810l = str;
        this.f7811m = j6;
        this.f7812n = interfaceC1320ur;
        this.f7813o = c0264Cd;
        this.f7814p = el;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            if (i6 != 3) {
                return false;
            }
            String readString = parcel.readString();
            AbstractC1467y5.b(parcel);
            G3(readString);
        } else {
            c();
        }
        parcel2.writeNoException();
        return true;
    }

    public final void G3(String str) {
        synchronized (this.f7809k) {
            El el = this.f7814p;
            String str2 = this.f7810l;
            A1.r.f67A.f75j.getClass();
            el.d(str2, (int) (SystemClock.elapsedRealtime() - this.f7811m), str, false);
            this.f7814p.f7917l.a(this.f7810l, "error");
            this.f7814p.f7920o.j(this.f7810l, "error");
            RunnableC1540zr runnableC1540zr = this.f7814p.f7921p;
            InterfaceC1320ur interfaceC1320ur = this.f7812n;
            interfaceC1320ur.B(str);
            interfaceC1320ur.g(false);
            runnableC1540zr.b(interfaceC1320ur.o());
            this.f7813o.b(Boolean.FALSE);
        }
    }

    public final void c() {
        synchronized (this.f7809k) {
            El el = this.f7814p;
            String str = this.f7810l;
            A1.r.f67A.f75j.getClass();
            el.d(str, (int) (SystemClock.elapsedRealtime() - this.f7811m), "", true);
            this.f7814p.f7917l.c(this.f7810l);
            this.f7814p.f7920o.H(this.f7810l);
            RunnableC1540zr runnableC1540zr = this.f7814p.f7921p;
            InterfaceC1320ur interfaceC1320ur = this.f7812n;
            interfaceC1320ur.g(true);
            runnableC1540zr.b(interfaceC1320ur.o());
            this.f7813o.b(Boolean.TRUE);
        }
    }
}
