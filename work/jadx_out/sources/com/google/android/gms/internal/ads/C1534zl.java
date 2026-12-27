package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.zl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1534zl implements InterfaceC1226sl {

    /* renamed from: a, reason: collision with root package name */
    public final long f15899a;

    /* renamed from: b, reason: collision with root package name */
    public final Yi f15900b;

    /* renamed from: c, reason: collision with root package name */
    public final BinderC1407wq f15901c;

    public C1534zl(long j6, Context context, Yi yi, C1308uf c1308uf, String str) {
        this.f15899a = j6;
        this.f15900b = yi;
        this.f15901c = (BinderC1407wq) ((C1430xC) new C0339Ob(c1308uf.f14827b, context, str).f9614m).e();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void a(B1.V0 v02) {
        try {
            this.f15901c.Z1(v02, new BinderC1402wl(this));
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void b() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void f() {
        BinderC1407wq binderC1407wq = this.f15901c;
        try {
            binderC1407wq.Z0(new BinderC1446xl(this));
            binderC1407wq.Y(new d2.b(null));
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}
