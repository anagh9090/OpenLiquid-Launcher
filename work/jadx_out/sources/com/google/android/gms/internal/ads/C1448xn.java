package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.content.Context;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.xn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1448xn implements Rg, InterfaceC0786ij {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0747hn f15445k;

    public /* synthetic */ C1448xn(C0747hn c0747hn) {
        this.f15445k = c0747hn;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        Object obj = this.f15445k.f12393b;
        try {
            ((Rq) obj).b(z5);
            try {
                ((Rq) obj).f10023a.k2(new d2.b(context));
            } catch (Throwable th) {
                throw new Exception(th);
            }
        } catch (Kq e) {
            throw new Exception(e.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.Rg
    public InterfaceC0045u0 b() {
        try {
            return ((InterfaceC0691gb) this.f15445k.f12393b).a();
        } catch (RemoteException e) {
            throw new Exception(e);
        }
    }
}
