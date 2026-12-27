package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import d2.InterfaceC1722a;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.d9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0551d9 extends AbstractBinderC1423x5 implements T8 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11757k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11758l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0551d9(int i6, Object obj) {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        this.f11757k = i6;
        this.f11758l = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0420a9 abstractC1379w5;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                abstractC1379w5 = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
                if (queryLocalInterface instanceof InterfaceC0420a9) {
                    abstractC1379w5 = (InterfaceC0420a9) queryLocalInterface;
                } else {
                    abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd", 0);
                }
            }
            AbstractC1467y5.b(parcel);
            q2(abstractC1379w5);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:6|7|8|9|10|11|12|13|14|15|16|17|18|(2:19|20)|(4:(20:64|23|24|25|26|27|28|29|30|31|(1:33)|35|36|37|(1:39)|41|(2:43|f4)|51|52|54)|51|52|54)|22|23|24|25|26|27|28|29|30|31|(0)|35|36|37|(0)|41|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:6|7|8|9|10|11|12|13|14|15|16|17|18|(2:19|20)|(20:64|23|24|25|26|27|28|29|30|31|(1:33)|35|36|37|(1:39)|41|(2:43|f4)|51|52|54)|22|23|24|25|26|27|28|29|30|31|(0)|35|36|37|(0)|41|(0)|51|52|54) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(20:64|23|24|25|26|27|28|29|30|31|(1:33)|35|36|37|(1:39)|41|(2:43|f4)|51|52|54)|22|23|24|25|26|27|28|29|30|31|(0)|35|36|37|(0)|41|(0)|51|52|54) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c7, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ab, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009a, code lost:
    
        E1.k.f();
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x008f, code lost:
    
        E1.k.f();
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6 A[Catch: RemoteException -> 0x00ab, TRY_LEAVE, TryCatch #7 {RemoteException -> 0x00ab, blocks: (B:31:0x00a0, B:33:0x00a6), top: B:30:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf A[Catch: RemoteException -> 0x00c7, TRY_LEAVE, TryCatch #10 {RemoteException -> 0x00c7, blocks: (B:37:0x00b9, B:39:0x00bf), top: B:36:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.google.ads.mediation.a] */
    @Override // com.google.android.gms.internal.ads.T8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q2(InterfaceC0420a9 interfaceC0420a9) {
        String str;
        String str2;
        String str3;
        String str4;
        Double d6;
        InterfaceC1722a l2;
        double a6;
        switch (this.f11757k) {
            case 0:
                C0031n c0031n = new C0031n(interfaceC0420a9);
                com.google.ads.mediation.d dVar = (com.google.ads.mediation.d) this.f11758l;
                dVar.getClass();
                ?? obj = new Object();
                obj.f6913l = new Bundle();
                InterfaceC0420a9 interfaceC0420a92 = (InterfaceC0420a9) c0031n.f429l;
                Object obj2 = null;
                try {
                    str = interfaceC0420a92.u();
                } catch (RemoteException unused) {
                    E1.k.f();
                    str = null;
                }
                obj.f6904a = str;
                obj.f6905b = (ArrayList) c0031n.f430m;
                try {
                    str2 = interfaceC0420a92.n();
                } catch (RemoteException unused2) {
                    E1.k.f();
                    str2 = null;
                }
                obj.f6906c = str2;
                obj.f6907d = (C1514z8) c0031n.f431n;
                try {
                    str3 = interfaceC0420a92.p();
                } catch (RemoteException unused3) {
                    E1.k.f();
                    str3 = null;
                }
                obj.e = str3;
                try {
                    str4 = interfaceC0420a92.m();
                } catch (RemoteException unused4) {
                    E1.k.f();
                    str4 = null;
                }
                obj.f6908f = str4;
                try {
                    a6 = interfaceC0420a92.a();
                } catch (RemoteException unused5) {
                    E1.k.f();
                }
                try {
                    if (a6 != -1.0d) {
                        d6 = Double.valueOf(a6);
                        obj.g = d6;
                        String str5 = interfaceC0420a92.w();
                        obj.f6909h = str5;
                        String str6 = interfaceC0420a92.F();
                        obj.f6910i = str6;
                        l2 = interfaceC0420a92.l();
                        if (l2 != null) {
                            obj2 = d2.b.U2(l2);
                        }
                        obj.f6912k = obj2;
                        obj.f6914m = true;
                        obj.f6915n = true;
                        m2.h hVar = (m2.h) c0031n.f432o;
                        if (interfaceC0420a92.g() != null) {
                            hVar.h0(interfaceC0420a92.g());
                        }
                        obj.f6911j = hVar;
                        Qq qq = (Qq) ((G1.l) dVar.f6921m);
                        qq.getClass();
                        W1.w.b("#008 Must be called on the main UI thread.");
                        E1.k.d("Adapter called onAdLoaded.");
                        qq.f9901m = obj;
                        if (!(((AbstractAdViewAdapter) dVar.f6920l) instanceof AdMobAdapter)) {
                            Object obj3 = new Object();
                            new BinderC0332Na();
                            synchronized (obj3) {
                            }
                        }
                        ((InterfaceC0282Fa) qq.f9900l).n();
                        return;
                    }
                    ((InterfaceC0282Fa) qq.f9900l).n();
                    return;
                } catch (RemoteException e) {
                    E1.k.i("#007 Could not call remote method.", e);
                    return;
                }
                d6 = null;
                obj.g = d6;
                String str52 = interfaceC0420a92.w();
                obj.f6909h = str52;
                String str62 = interfaceC0420a92.F();
                obj.f6910i = str62;
                l2 = interfaceC0420a92.l();
                if (l2 != null) {
                }
                obj.f6912k = obj2;
                obj.f6914m = true;
                obj.f6915n = true;
                m2.h hVar2 = (m2.h) c0031n.f432o;
                if (interfaceC0420a92.g() != null) {
                }
                obj.f6911j = hVar2;
                Qq qq2 = (Qq) ((G1.l) dVar.f6921m);
                qq2.getClass();
                W1.w.b("#008 Must be called on the main UI thread.");
                E1.k.d("Adapter called onAdLoaded.");
                qq2.f9901m = obj;
                if (!(((AbstractAdViewAdapter) dVar.f6920l) instanceof AdMobAdapter)) {
                }
            default:
                C1304ub c1304ub = new C1304ub(interfaceC0420a9);
                Qq qq3 = (Qq) this.f11758l;
                ((Vl) qq3.f9900l).G3((String) qq3.f9901m, c1304ub, (String) qq3.f9902n);
                return;
        }
    }
}
