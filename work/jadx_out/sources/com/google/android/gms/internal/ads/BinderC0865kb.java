package com.google.android.gms.internal.ads;

import B1.C0035p;
import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2149e;

/* renamed from: com.google.android.gms.internal.ads.kb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0865kb extends AbstractBinderC1423x5 implements InterfaceC0691gb {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f12789l = 0;

    /* renamed from: k, reason: collision with root package name */
    public final RtbAdapter f12790k;

    public BinderC0865kb(RtbAdapter rtbAdapter) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        this.f12790k = rtbAdapter;
    }

    public static final void H3(String str) {
        E1.k.h("Server parameters: ".concat(String.valueOf(str)));
        try {
            new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            }
        } catch (JSONException unused) {
            E1.k.f();
            throw new RemoteException();
        }
    }

    public static final void I3(B1.V0 v02) {
        if (!v02.f351p) {
            E1.f fVar = C0035p.f435f.f436a;
            E1.f.l();
        }
    }

    public static final void J3(B1.V0 v02, String str) {
        String str2 = v02.f340E;
        try {
            new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0779ib abstractC1379w5;
        InterfaceC0429ab abstractC1379w52;
        InterfaceC0380Va abstractC1379w53;
        InterfaceC0779ib interfaceC0779ib = null;
        InterfaceC0380Va interfaceC0380Va = null;
        InterfaceC0516cb c0473bb = null;
        InterfaceC0392Xa c0386Wa = null;
        InterfaceC0603eb c0560db = null;
        InterfaceC0516cb c0473bb2 = null;
        InterfaceC0603eb c0560db2 = null;
        InterfaceC0429ab interfaceC0429ab = null;
        InterfaceC0392Xa c0386Wa2 = null;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 10) {
                            if (i6 != 11) {
                                switch (i6) {
                                    case 13:
                                        String readString = parcel.readString();
                                        String readString2 = parcel.readString();
                                        B1.V0 v02 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder = parcel.readStrongBinder();
                                        if (readStrongBinder != null) {
                                            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                                            if (queryLocalInterface instanceof InterfaceC0392Xa) {
                                                c0386Wa2 = (InterfaceC0392Xa) queryLocalInterface;
                                            } else {
                                                c0386Wa2 = new C0386Wa(readStrongBinder);
                                            }
                                        }
                                        InterfaceC0392Xa interfaceC0392Xa = c0386Wa2;
                                        InterfaceC0282Fa G32 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        B1.Y0 y02 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
                                        AbstractC1467y5.b(parcel);
                                        c1(readString, readString2, v02, A22, interfaceC0392Xa, G32, y02);
                                        parcel2.writeNoException();
                                        return true;
                                    case 14:
                                        String readString3 = parcel.readString();
                                        String readString4 = parcel.readString();
                                        B1.V0 v03 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder2 = parcel.readStrongBinder();
                                        if (readStrongBinder2 != null) {
                                            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                                            if (queryLocalInterface2 instanceof InterfaceC0429ab) {
                                                interfaceC0429ab = (InterfaceC0429ab) queryLocalInterface2;
                                            } else {
                                                abstractC1379w52 = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback", 0);
                                                InterfaceC0282Fa G33 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                                AbstractC1467y5.b(parcel);
                                                y1(readString3, readString4, v03, A23, abstractC1379w52, G33);
                                                parcel2.writeNoException();
                                                return true;
                                            }
                                        }
                                        abstractC1379w52 = interfaceC0429ab;
                                        InterfaceC0282Fa G332 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        y1(readString3, readString4, v03, A23, abstractC1379w52, G332);
                                        parcel2.writeNoException();
                                        return true;
                                    case 15:
                                        d2.b.A2(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(0);
                                        return true;
                                    case 16:
                                        String readString5 = parcel.readString();
                                        String readString6 = parcel.readString();
                                        B1.V0 v04 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder3 = parcel.readStrongBinder();
                                        if (readStrongBinder3 != null) {
                                            IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                                            if (queryLocalInterface3 instanceof InterfaceC0603eb) {
                                                c0560db2 = (InterfaceC0603eb) queryLocalInterface3;
                                            } else {
                                                c0560db2 = new C0560db(readStrongBinder3);
                                            }
                                        }
                                        InterfaceC0603eb interfaceC0603eb = c0560db2;
                                        InterfaceC0282Fa G34 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        Z2(readString5, readString6, v04, A24, interfaceC0603eb, G34);
                                        parcel2.writeNoException();
                                        return true;
                                    case 17:
                                        d2.b.A2(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(0);
                                        return true;
                                    case 18:
                                        String readString7 = parcel.readString();
                                        String readString8 = parcel.readString();
                                        B1.V0 v05 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder4 = parcel.readStrongBinder();
                                        if (readStrongBinder4 != null) {
                                            IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                                            if (queryLocalInterface4 instanceof InterfaceC0516cb) {
                                                c0473bb2 = (InterfaceC0516cb) queryLocalInterface4;
                                            } else {
                                                c0473bb2 = new C0473bb(readStrongBinder4);
                                            }
                                        }
                                        InterfaceC0516cb interfaceC0516cb = c0473bb2;
                                        InterfaceC0282Fa G35 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        h2(readString7, readString8, v05, A25, interfaceC0516cb, G35, null);
                                        parcel2.writeNoException();
                                        return true;
                                    case 19:
                                        parcel.readString();
                                        AbstractC1467y5.b(parcel);
                                        parcel2.writeNoException();
                                        return true;
                                    case 20:
                                        String readString9 = parcel.readString();
                                        String readString10 = parcel.readString();
                                        B1.V0 v06 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder5 = parcel.readStrongBinder();
                                        if (readStrongBinder5 != null) {
                                            IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                                            if (queryLocalInterface5 instanceof InterfaceC0603eb) {
                                                c0560db = (InterfaceC0603eb) queryLocalInterface5;
                                            } else {
                                                c0560db = new C0560db(readStrongBinder5);
                                            }
                                        }
                                        InterfaceC0603eb interfaceC0603eb2 = c0560db;
                                        InterfaceC0282Fa G36 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        y0(readString9, readString10, v06, A26, interfaceC0603eb2, G36);
                                        parcel2.writeNoException();
                                        return true;
                                    case C0898l7.zzm /* 21 */:
                                        String readString11 = parcel.readString();
                                        String readString12 = parcel.readString();
                                        B1.V0 v07 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A27 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder6 = parcel.readStrongBinder();
                                        if (readStrongBinder6 != null) {
                                            IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                                            if (queryLocalInterface6 instanceof InterfaceC0392Xa) {
                                                c0386Wa = (InterfaceC0392Xa) queryLocalInterface6;
                                            } else {
                                                c0386Wa = new C0386Wa(readStrongBinder6);
                                            }
                                        }
                                        InterfaceC0392Xa interfaceC0392Xa2 = c0386Wa;
                                        InterfaceC0282Fa G37 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        B1.Y0 y03 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
                                        AbstractC1467y5.b(parcel);
                                        U1(readString11, readString12, v07, A27, interfaceC0392Xa2, G37, y03);
                                        parcel2.writeNoException();
                                        return true;
                                    case 22:
                                        String readString13 = parcel.readString();
                                        String readString14 = parcel.readString();
                                        B1.V0 v08 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A28 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder7 = parcel.readStrongBinder();
                                        if (readStrongBinder7 != null) {
                                            IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                                            if (queryLocalInterface7 instanceof InterfaceC0516cb) {
                                                c0473bb = (InterfaceC0516cb) queryLocalInterface7;
                                            } else {
                                                c0473bb = new C0473bb(readStrongBinder7);
                                            }
                                        }
                                        InterfaceC0516cb interfaceC0516cb2 = c0473bb;
                                        InterfaceC0282Fa G38 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        C1119q8 c1119q8 = (C1119q8) AbstractC1467y5.a(parcel, C1119q8.CREATOR);
                                        AbstractC1467y5.b(parcel);
                                        h2(readString13, readString14, v08, A28, interfaceC0516cb2, G38, c1119q8);
                                        parcel2.writeNoException();
                                        return true;
                                    case 23:
                                        String readString15 = parcel.readString();
                                        String readString16 = parcel.readString();
                                        B1.V0 v09 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                                        InterfaceC1722a A29 = d2.b.A2(parcel.readStrongBinder());
                                        IBinder readStrongBinder8 = parcel.readStrongBinder();
                                        if (readStrongBinder8 != null) {
                                            IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                                            if (queryLocalInterface8 instanceof InterfaceC0380Va) {
                                                interfaceC0380Va = (InterfaceC0380Va) queryLocalInterface8;
                                            } else {
                                                abstractC1379w53 = new AbstractC1379w5(readStrongBinder8, "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback", 0);
                                                InterfaceC0282Fa G39 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                                AbstractC1467y5.b(parcel);
                                                O0(readString15, readString16, v09, A29, abstractC1379w53, G39);
                                                parcel2.writeNoException();
                                                return true;
                                            }
                                        }
                                        abstractC1379w53 = interfaceC0380Va;
                                        InterfaceC0282Fa G392 = AbstractBinderC0275Ea.G3(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        O0(readString15, readString16, v09, A29, abstractC1379w53, G392);
                                        parcel2.writeNoException();
                                        return true;
                                    case 24:
                                        d2.b.A2(parcel.readStrongBinder());
                                        AbstractC1467y5.b(parcel);
                                        parcel2.writeNoException();
                                        parcel2.writeInt(0);
                                        return true;
                                    default:
                                        return false;
                                }
                            }
                            parcel.createStringArray();
                            AbstractC1467y5.b(parcel);
                            parcel2.writeNoException();
                            return true;
                        }
                        d2.b.A2(parcel.readStrongBinder());
                        AbstractC1467y5.b(parcel);
                        parcel2.writeNoException();
                        return true;
                    }
                    InterfaceC0045u0 a6 = a();
                    parcel2.writeNoException();
                    AbstractC1467y5.e(parcel2, a6);
                    return true;
                }
                h();
                throw null;
            }
            c();
            throw null;
        }
        InterfaceC1722a A210 = d2.b.A2(parcel.readStrongBinder());
        String readString17 = parcel.readString();
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, creator);
        Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, creator);
        B1.Y0 y04 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
        IBinder readStrongBinder9 = parcel.readStrongBinder();
        if (readStrongBinder9 != null) {
            IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
            if (queryLocalInterface9 instanceof InterfaceC0779ib) {
                interfaceC0779ib = (InterfaceC0779ib) queryLocalInterface9;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder9, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback", 0);
                AbstractC1467y5.b(parcel);
                m0(A210, readString17, bundle, bundle2, y04, abstractC1379w5);
                parcel2.writeNoException();
                return true;
            }
        }
        abstractC1379w5 = interfaceC0779ib;
        AbstractC1467y5.b(parcel);
        m0(A210, readString17, bundle, bundle2, y04, abstractC1379w5);
        parcel2.writeNoException();
        return true;
    }

    public final void G3(B1.V0 v02) {
        Bundle bundle = v02.f358w;
        if (bundle != null && bundle.getBundle(this.f12790k.getClass().getName()) != null) {
            return;
        }
        new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean N(InterfaceC1722a interfaceC1722a) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.f, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void O0(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0380Va interfaceC0380Va, InterfaceC0282Fa interfaceC0282Fa) {
        try {
            C0922lo c0922lo = new C0922lo(13, interfaceC0380Va);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            rtbAdapter.loadRtbAppOpenAd(new Object(), c0922lo);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbAppOpenAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void R2(String str) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean U(InterfaceC1722a interfaceC1722a) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.g, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void U1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0392Xa interfaceC0392Xa, InterfaceC0282Fa interfaceC0282Fa, B1.Y0 y02) {
        try {
            C0922lo c0922lo = new C0922lo(11, interfaceC0392Xa);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            new C2149e(y02.f363k, y02.f367o, y02.f364l);
            rtbAdapter.loadRtbInterscrollerAd(new Object(), c0922lo);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbInterscrollerAd");
            throw new RemoteException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.m, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void Z2(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0603eb interfaceC0603eb, InterfaceC0282Fa interfaceC0282Fa) {
        try {
            O4 o42 = new O4(18, interfaceC0603eb);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            rtbAdapter.loadRtbRewardedAd(new Object(), o42);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbRewardedAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final InterfaceC0045u0 a() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final C0909lb c() {
        this.f12790k.getVersionInfo();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.g, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void c1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0392Xa interfaceC0392Xa, InterfaceC0282Fa interfaceC0282Fa, B1.Y0 y02) {
        try {
            O4 o42 = new O4(15, interfaceC0392Xa);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            new C2149e(y02.f363k, y02.f367o, y02.f364l);
            rtbAdapter.loadRtbBannerAd(new Object(), o42);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbBannerAd");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final C0909lb h() {
        this.f12790k.getSDKVersionInfo();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [G1.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [G1.k, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void h2(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0516cb interfaceC0516cb, InterfaceC0282Fa interfaceC0282Fa, C1119q8 c1119q8) {
        RtbAdapter rtbAdapter = this.f12790k;
        try {
            C0922lo c0922lo = new C0922lo(12, interfaceC0516cb);
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            rtbAdapter.loadRtbNativeAdMapper(new Object(), c0922lo);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message) && message.equals("Method is not found")) {
                try {
                    O4 o42 = new O4(17, interfaceC0516cb);
                    H3(str2);
                    G3(v02);
                    I3(v02);
                    J3(v02, str2);
                    rtbAdapter.loadRtbNativeAd(new Object(), o42);
                    return;
                } catch (Throwable th2) {
                    E1.k.f();
                    K.n(interfaceC1722a, th2, "adapter.loadRtbNativeAd");
                    throw new RemoteException();
                }
            }
            throw new RemoteException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x005a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object, I1.a] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void m0(InterfaceC1722a interfaceC1722a, String str, Bundle bundle, Bundle bundle2, B1.Y0 y02, InterfaceC0779ib interfaceC0779ib) {
        char c6;
        try {
            C0515ca c0515ca = new C0515ca(8);
            RtbAdapter rtbAdapter = this.f12790k;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1052618729:
                    if (str.equals("native")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 604727084:
                    if (str.equals("interstitial")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1167692200:
                    if (str.equals("app_open")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    new ArrayList().add(new T1.j(5));
                    new C2149e(y02.f363k, y02.f367o, y02.f364l);
                    rtbAdapter.collectSignals(new Object(), c0515ca);
                    return;
                case 6:
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Oa)).booleanValue()) {
                        new ArrayList().add(new T1.j(5));
                        new C2149e(y02.f363k, y02.f367o, y02.f364l);
                        rtbAdapter.collectSignals(new Object(), c0515ca);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.collectSignals");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void n0(String str, String str2, B1.V0 v02, d2.b bVar, Jn jn, InterfaceC0282Fa interfaceC0282Fa) {
        h2(str, str2, v02, bVar, jn, interfaceC0282Fa, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean q1(d2.b bVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.m, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void y0(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0603eb interfaceC0603eb, InterfaceC0282Fa interfaceC0282Fa) {
        try {
            O4 o42 = new O4(18, interfaceC0603eb);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            rtbAdapter.loadRtbRewardedInterstitialAd(new Object(), o42);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbRewardedInterstitialAd");
            throw new RemoteException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [G1.i, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void y1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0429ab interfaceC0429ab, InterfaceC0282Fa interfaceC0282Fa) {
        try {
            O4 o42 = new O4(16, interfaceC0429ab);
            RtbAdapter rtbAdapter = this.f12790k;
            H3(str2);
            G3(v02);
            I3(v02);
            J3(v02, str2);
            rtbAdapter.loadRtbInterstitialAd(new Object(), o42);
        } catch (Throwable th) {
            E1.k.f();
            K.n(interfaceC1722a, th, "adapter.loadRtbInterstitialAd");
            throw new RemoteException();
        }
    }
}
