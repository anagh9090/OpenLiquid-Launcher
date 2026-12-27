package com.google.android.gms.internal.ads;

import B1.C0047v0;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Te, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0372Te implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ BinderC0378Ue f10316k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f10317l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f10318m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f10319n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f10320o;

    public /* synthetic */ RunnableC0372Te(BinderC0378Ue binderC0378Ue, int i6, int i7, boolean z5, boolean z6) {
        this.f10316k = binderC0378Ue;
        this.f10317l = i6;
        this.f10318m = i7;
        this.f10319n = z5;
        this.f10320o = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        C0047v0 c0047v0;
        C0047v0 c0047v02;
        C0047v0 c0047v03;
        BinderC0378Ue binderC0378Ue = this.f10316k;
        int i7 = this.f10317l;
        int i8 = this.f10318m;
        boolean z10 = this.f10319n;
        boolean z11 = this.f10320o;
        synchronized (binderC0378Ue.f10441l) {
            try {
                boolean z12 = binderC0378Ue.f10446q;
                boolean z13 = false;
                if (!z12 && i8 == 1) {
                    i8 = 1;
                    i6 = 1;
                    z5 = true;
                } else {
                    i6 = i8;
                    z5 = false;
                }
                if (i7 != i8) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6 && i6 == 1) {
                    z7 = true;
                    i6 = 1;
                } else {
                    z7 = false;
                }
                if (z6 && i6 == 2) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z6 && i6 == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z12 || z5) {
                    z13 = true;
                }
                binderC0378Ue.f10446q = z13;
                if (z5) {
                    try {
                        C0047v0 c0047v04 = binderC0378Ue.f10445p;
                        if (c0047v04 != null) {
                            c0047v04.d();
                        }
                    } catch (RemoteException e) {
                        E1.k.i("#007 Could not call remote method.", e);
                    }
                }
                if (z7 && (c0047v03 = binderC0378Ue.f10445p) != null) {
                    c0047v03.s2(c0047v03.Q(), 2);
                }
                if (z8 && (c0047v02 = binderC0378Ue.f10445p) != null) {
                    c0047v02.h();
                }
                if (z9) {
                    C0047v0 c0047v05 = binderC0378Ue.f10445p;
                    if (c0047v05 != null) {
                        c0047v05.a();
                    }
                    binderC0378Ue.f10440k.c0();
                }
                if (z10 != z11 && (c0047v0 = binderC0378Ue.f10445p) != null) {
                    Parcel Q5 = c0047v0.Q();
                    ClassLoader classLoader = AbstractC1467y5.f15509a;
                    Q5.writeInt(z11 ? 1 : 0);
                    c0047v0.s2(Q5, 5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
