package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.c9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0507c9 extends AbstractBinderC1423x5 implements P8 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Qq f11607k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0507c9(Qq qq) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
        this.f11607k = qq;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        J8 i8;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                i8 = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                if (queryLocalInterface instanceof J8) {
                    i8 = (J8) queryLocalInterface;
                } else {
                    i8 = new I8(readStrongBinder);
                }
            }
            AbstractC1467y5.b(parcel);
            n3(i8);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.P8
    public final void n3(J8 j8) {
        C0922lo c0922lo;
        String str;
        Qq qq = this.f11607k;
        com.google.ads.mediation.d dVar = (com.google.ads.mediation.d) qq.f9900l;
        synchronized (qq) {
            c0922lo = (C0922lo) qq.f9902n;
            if (c0922lo == null) {
                c0922lo = new C0922lo(j8);
                qq.f9902n = c0922lo;
            }
        }
        Qq qq2 = (Qq) ((G1.l) dVar.f6921m);
        qq2.getClass();
        W1.w.b("#008 Must be called on the main UI thread.");
        try {
            str = ((J8) c0922lo.f13024l).d();
        } catch (RemoteException unused) {
            E1.k.f();
            str = null;
        }
        E1.k.d("Adapter called onAdLoaded with template id ".concat(String.valueOf(str)));
        qq2.f9902n = c0922lo;
        try {
            ((InterfaceC0282Fa) qq2.f9900l).n();
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}
