package com.google.android.gms.internal.ads;

import B1.InterfaceC0039r0;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.xq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1451xq extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final C1275tq f15450k;

    /* renamed from: l, reason: collision with root package name */
    public final C1187rq f15451l;

    /* renamed from: m, reason: collision with root package name */
    public final Fq f15452m;

    /* renamed from: n, reason: collision with root package name */
    public Jk f15453n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f15454o;

    public BinderC1451xq(C1275tq c1275tq, C1187rq c1187rq, Fq fq) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
        this.f15454o = false;
        this.f15450k = c1275tq;
        this.f15451l = c1187rq;
        this.f15452m = fq;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        AbstractC1379w5 abstractC1379w5;
        Bundle bundle;
        InterfaceC0306Ie interfaceC0306Ie;
        int i7 = 0;
        if (i6 != 1) {
            if (i6 != 2) {
                IInterface iInterface = null;
                if (i6 != 3) {
                    if (i6 != 34) {
                        switch (i6) {
                            case 5:
                                W1.w.b("isLoaded must be called on the main UI thread.");
                                boolean L32 = L3();
                                parcel2.writeNoException();
                                ClassLoader classLoader = AbstractC1467y5.f15509a;
                                parcel2.writeInt(L32 ? 1 : 0);
                                return true;
                            case 6:
                                r2(null);
                                parcel2.writeNoException();
                                return true;
                            case 7:
                                x0(null);
                                parcel2.writeNoException();
                                return true;
                            case 8:
                                j1(null);
                                parcel2.writeNoException();
                                return true;
                            case 9:
                                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                                AbstractC1467y5.b(parcel);
                                r2(A22);
                                parcel2.writeNoException();
                                return true;
                            case 10:
                                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                                AbstractC1467y5.b(parcel);
                                x0(A23);
                                parcel2.writeNoException();
                                return true;
                            case 11:
                                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                                AbstractC1467y5.b(parcel);
                                j1(A24);
                                parcel2.writeNoException();
                                return true;
                            case 12:
                                String G32 = G3();
                                parcel2.writeNoException();
                                parcel2.writeString(G32);
                                return true;
                            case 13:
                                String readString = parcel.readString();
                                AbstractC1467y5.b(parcel);
                                J3(readString);
                                parcel2.writeNoException();
                                return true;
                            case 14:
                                IBinder readStrongBinder = parcel.readStrongBinder();
                                if (readStrongBinder == null) {
                                    abstractC1379w5 = null;
                                } else {
                                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                                    if (queryLocalInterface instanceof B1.L) {
                                        abstractC1379w5 = (B1.L) queryLocalInterface;
                                    } else {
                                        abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.client.IAdMetadataListener", 0);
                                    }
                                }
                                AbstractC1467y5.b(parcel);
                                W1.w.b("setAdMetadataListener can only be called from the UI thread.");
                                C1187rq c1187rq = this.f15451l;
                                if (abstractC1379w5 == null) {
                                    c1187rq.f14015l.set(null);
                                } else {
                                    c1187rq.f14015l.set(new C1363vq(this, abstractC1379w5, 1));
                                }
                                parcel2.writeNoException();
                                return true;
                            case 15:
                                W1.w.b("getAdMetadata can only be called from the UI thread.");
                                Jk jk = this.f15453n;
                                if (jk != null) {
                                    bundle = jk.b();
                                } else {
                                    bundle = new Bundle();
                                }
                                parcel2.writeNoException();
                                AbstractC1467y5.d(parcel2, bundle);
                                return true;
                            case 16:
                                IBinder readStrongBinder2 = parcel.readStrongBinder();
                                if (readStrongBinder2 != null) {
                                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                                    if (queryLocalInterface2 instanceof C1217sc) {
                                        iInterface = (C1217sc) queryLocalInterface2;
                                    } else {
                                        iInterface = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener", 0);
                                    }
                                }
                                AbstractC1467y5.b(parcel);
                                W1.w.b("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
                                this.f15451l.f14020q.set(iInterface);
                                parcel2.writeNoException();
                                return true;
                            case 17:
                                parcel.readString();
                                AbstractC1467y5.b(parcel);
                                parcel2.writeNoException();
                                return true;
                            case 18:
                                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                                AbstractC1467y5.b(parcel);
                                K3(A25);
                                parcel2.writeNoException();
                                return true;
                            case 19:
                                String readString2 = parcel.readString();
                                AbstractC1467y5.b(parcel);
                                I3(readString2);
                                parcel2.writeNoException();
                                return true;
                            case 20:
                                Jk jk2 = this.f15453n;
                                if (jk2 != null && (interfaceC0306Ie = (InterfaceC0306Ie) jk2.f8914k.get()) != null && !interfaceC0306Ie.D0()) {
                                    i7 = 1;
                                }
                                parcel2.writeNoException();
                                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                                parcel2.writeInt(i7);
                                return true;
                            case C0898l7.zzm /* 21 */:
                                InterfaceC0039r0 f6 = f();
                                parcel2.writeNoException();
                                AbstractC1467y5.e(parcel2, f6);
                                return true;
                            default:
                                return false;
                        }
                    }
                    boolean f7 = AbstractC1467y5.f(parcel);
                    AbstractC1467y5.b(parcel);
                    synchronized (this) {
                        W1.w.b("setImmersiveMode must be called on the main UI thread.");
                        this.f15454o = f7;
                    }
                    parcel2.writeNoException();
                    return true;
                }
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    if (queryLocalInterface3 instanceof C1261tc) {
                        iInterface = (C1261tc) queryLocalInterface3;
                    } else {
                        iInterface = new C1261tc(readStrongBinder3);
                    }
                }
                AbstractC1467y5.b(parcel);
                W1.w.b("setRewardedVideoAdListener can only be called from the UI thread.");
                this.f15451l.f14018o.set(iInterface);
                parcel2.writeNoException();
                return true;
            }
            u();
            parcel2.writeNoException();
            return true;
        }
        C1305uc c1305uc = (C1305uc) AbstractC1467y5.a(parcel, C1305uc.CREATOR);
        AbstractC1467y5.b(parcel);
        H3(c1305uc);
        parcel2.writeNoException();
        return true;
    }

    public final synchronized String G3() {
        Bh bh;
        Jk jk = this.f15453n;
        if (jk != null && (bh = jk.f10207f) != null) {
            return bh.f7342k;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0045, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14499P4)).booleanValue() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (java.util.regex.Pattern.matches(r1, r0) != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.K, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void H3(C1305uc c1305uc) {
        W1.w.b("loadAd must be called on the main UI thread.");
        String str = c1305uc.f14790l;
        String str2 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14488N4);
        if (str2 != null && str != null) {
            try {
            } catch (RuntimeException e) {
                A1.r.f67A.g.i("NonagonUtil.isPatternMatched", e);
            }
        }
        if (L3()) {
        }
        ?? obj = new Object();
        this.f15453n = null;
        C1275tq c1275tq = this.f15450k;
        c1275tq.f14354h.f8657o.f1772l = 1;
        c1275tq.a(c1305uc.f14789k, c1305uc.f14790l, obj, new Yi(22, this));
    }

    public final synchronized void I3(String str) {
        W1.w.b("#008 Must be called on the main UI thread.: setCustomData");
        this.f15452m.f8226b = str;
    }

    public final synchronized void J3(String str) {
        W1.w.b("setUserId must be called on the main UI thread.");
        this.f15452m.f8225a = str;
    }

    public final synchronized void K3(InterfaceC1722a interfaceC1722a) {
        try {
            W1.w.b("showAd must be called on the main UI thread.");
            if (this.f15453n != null) {
                Activity activity = null;
                if (interfaceC1722a != null) {
                    Object U22 = d2.b.U2(interfaceC1722a);
                    if (U22 instanceof Activity) {
                        activity = (Activity) U22;
                    }
                }
                this.f15453n.c(activity, this.f15454o);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean L3() {
        Jk jk = this.f15453n;
        if (jk != null) {
            if (!jk.f8919p.f11485l.get()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized InterfaceC0039r0 f() {
        Jk jk;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue() && (jk = this.f15453n) != null) {
            return jk.f10207f;
        }
        return null;
    }

    public final synchronized void j1(InterfaceC1722a interfaceC1722a) {
        W1.w.b("destroy must be called on the main UI thread.");
        Context context = null;
        this.f15451l.f14015l.set(null);
        if (this.f15453n != null) {
            if (interfaceC1722a != null) {
                context = (Context) d2.b.U2(interfaceC1722a);
            }
            Qh qh = this.f15453n.f10205c;
            qh.getClass();
            qh.g1(new C0533cs(context, 4));
        }
    }

    public final synchronized void r2(InterfaceC1722a interfaceC1722a) {
        Context context;
        W1.w.b("pause must be called on the main UI thread.");
        if (this.f15453n != null) {
            if (interfaceC1722a == null) {
                context = null;
            } else {
                context = (Context) d2.b.U2(interfaceC1722a);
            }
            Qh qh = this.f15453n.f10205c;
            qh.getClass();
            qh.g1(new C0533cs(context, 3));
        }
    }

    public final synchronized void u() {
        K3(null);
    }

    public final synchronized void x0(InterfaceC1722a interfaceC1722a) {
        Context context;
        W1.w.b("resume must be called on the main UI thread.");
        if (this.f15453n != null) {
            if (interfaceC1722a == null) {
                context = null;
            } else {
                context = (Context) d2.b.U2(interfaceC1722a);
            }
            Qh qh = this.f15453n.f10205c;
            qh.getClass();
            qh.g1(new C0441an(context, 2));
        }
    }
}
