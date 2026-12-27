package com.google.android.gms.internal.ads;

import B1.C0035p;
import B1.InterfaceC0045u0;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2149e;

/* renamed from: com.google.android.gms.internal.ads.Qa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0350Qa extends AbstractBinderC1423x5 implements InterfaceC0261Ca {

    /* renamed from: k, reason: collision with root package name */
    public final Object f9833k;

    /* renamed from: l, reason: collision with root package name */
    public Qq f9834l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1437xc f9835m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC1722a f9836n;

    public BinderC0350Qa() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    public static final boolean J3(B1.V0 v02) {
        if (!v02.f351p) {
            E1.f fVar = C0035p.f435f.f436a;
            if (!E1.f.l()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final String K3(B1.V0 v02, String str) {
        String str2 = v02.f340E;
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return str2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void C3(InterfaceC1722a interfaceC1722a, InterfaceC1437xc interfaceC1437xc, List list) {
        E1.k.h("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [G1.f, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void F2(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Requesting app open ad from adapter.");
            try {
                C0344Pa c0344Pa = new C0344Pa(this, interfaceC0282Fa, 2);
                I3(str, v02, null);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadAppOpenAd(new Object(), c0344Pa);
                return;
            } catch (Exception e) {
                E1.k.f();
                K.n(interfaceC1722a, e, "adapter.loadAppOpenAd");
                throw new RemoteException();
            }
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0282Fa c0268Da;
        InterfaceC0282Fa c0268Da2;
        InterfaceC0282Fa c0268Da3;
        InterfaceC0282Fa interfaceC0282Fa;
        InterfaceC0282Fa c0268Da4;
        InterfaceC1437xc abstractC1379w5;
        InterfaceC0282Fa c0268Da5;
        InterfaceC1437xc interfaceC1437xc;
        J8 j8;
        C0922lo c0922lo;
        InterfaceC0282Fa c0268Da6;
        H9 abstractC1379w52;
        InterfaceC0282Fa c0268Da7;
        InterfaceC0282Fa c0268Da8;
        InterfaceC0282Fa interfaceC0282Fa2 = null;
        switch (i6) {
            case 1:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                B1.Y0 y02 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
                B1.V0 v02 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString = parcel.readString();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    c0268Da = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface instanceof InterfaceC0282Fa) {
                        c0268Da = (InterfaceC0282Fa) queryLocalInterface;
                    } else {
                        c0268Da = new C0268Da(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                v3(A22, y02, v02, readString, null, c0268Da);
                parcel2.writeNoException();
                return true;
            case 2:
                InterfaceC1722a m5 = m();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, m5);
                return true;
            case 3:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v03 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString2 = parcel.readString();
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 == null) {
                    c0268Da2 = null;
                } else {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface2 instanceof InterfaceC0282Fa) {
                        c0268Da2 = (InterfaceC0282Fa) queryLocalInterface2;
                    } else {
                        c0268Da2 = new C0268Da(readStrongBinder2);
                    }
                }
                AbstractC1467y5.b(parcel);
                P1(A23, v03, readString2, null, c0268Da2);
                parcel2.writeNoException();
                return true;
            case 4:
                g0();
                parcel2.writeNoException();
                return true;
            case 5:
                n();
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                B1.Y0 y03 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
                B1.V0 v04 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 == null) {
                    interfaceC0282Fa = null;
                } else {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface3 instanceof InterfaceC0282Fa) {
                        c0268Da3 = (InterfaceC0282Fa) queryLocalInterface3;
                    } else {
                        c0268Da3 = new C0268Da(readStrongBinder3);
                    }
                    interfaceC0282Fa = c0268Da3;
                }
                AbstractC1467y5.b(parcel);
                v3(A24, y03, v04, readString3, readString4, interfaceC0282Fa);
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v05 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 == null) {
                    c0268Da4 = null;
                } else {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface4 instanceof InterfaceC0282Fa) {
                        c0268Da4 = (InterfaceC0282Fa) queryLocalInterface4;
                    } else {
                        c0268Da4 = new C0268Da(readStrongBinder4);
                    }
                }
                AbstractC1467y5.b(parcel);
                P1(A25, v05, readString5, readString6, c0268Da4);
                parcel2.writeNoException();
                return true;
            case 8:
                n1();
                parcel2.writeNoException();
                return true;
            case 9:
                L();
                parcel2.writeNoException();
                return true;
            case 10:
                InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v06 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                parcel.readString();
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    if (queryLocalInterface5 instanceof InterfaceC1437xc) {
                        abstractC1379w5 = (InterfaceC1437xc) queryLocalInterface5;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(readStrongBinder5, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 0);
                    }
                }
                String readString7 = parcel.readString();
                AbstractC1467y5.b(parcel);
                S0(A26, v06, abstractC1379w5, readString7);
                parcel2.writeNoException();
                return true;
            case 11:
                B1.V0 v07 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString8 = parcel.readString();
                AbstractC1467y5.b(parcel);
                G3(v07, readString8);
                parcel2.writeNoException();
                return true;
            case 12:
                Z();
                throw null;
            case 13:
                boolean J2 = J();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(J2 ? 1 : 0);
                return true;
            case 14:
                InterfaceC1722a A27 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v08 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 == null) {
                    c0268Da5 = null;
                } else {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface6 instanceof InterfaceC0282Fa) {
                        c0268Da5 = (InterfaceC0282Fa) queryLocalInterface6;
                    } else {
                        c0268Da5 = new C0268Da(readStrongBinder6);
                    }
                }
                C1119q8 c1119q8 = (C1119q8) AbstractC1467y5.a(parcel, C1119q8.CREATOR);
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                AbstractC1467y5.b(parcel);
                w2(A27, v08, readString9, readString10, c0268Da5, c1119q8, createStringArrayList);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 16:
                parcel2.writeNoException();
                ClassLoader classLoader3 = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 17:
                Bundle bundle = new Bundle();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, bundle);
                return true;
            case 18:
                Bundle bundle2 = new Bundle();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, bundle2);
                return true;
            case 19:
                Bundle bundle3 = new Bundle();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, bundle3);
                return true;
            case 20:
                B1.V0 v09 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString11 = parcel.readString();
                parcel.readString();
                AbstractC1467y5.b(parcel);
                G3(v09, readString11);
                parcel2.writeNoException();
                return true;
            case C0898l7.zzm /* 21 */:
                InterfaceC1722a A28 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                R0(A28);
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader4 = AbstractC1467y5.f15509a;
                parcel2.writeInt(0);
                return true;
            case 23:
                InterfaceC1722a A29 = d2.b.A2(parcel.readStrongBinder());
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
                    if (queryLocalInterface7 instanceof InterfaceC1437xc) {
                        interfaceC1437xc = (InterfaceC1437xc) queryLocalInterface7;
                    } else {
                        interfaceC1437xc = new AbstractC1379w5(readStrongBinder7, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener", 0);
                    }
                } else {
                    interfaceC1437xc = null;
                }
                ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                AbstractC1467y5.b(parcel);
                C3(A29, interfaceC1437xc, createStringArrayList2);
                throw null;
            case 24:
                Qq qq = this.f9834l;
                if (qq != null && (c0922lo = (C0922lo) qq.f9902n) != null) {
                    j8 = (J8) c0922lo.f13024l;
                } else {
                    j8 = null;
                }
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, j8);
                return true;
            case 25:
                boolean f6 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                r1(f6);
                parcel2.writeNoException();
                return true;
            case 26:
                InterfaceC0045u0 g = g();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, g);
                return true;
            case 27:
                InterfaceC0326Ma k5 = k();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, k5);
                return true;
            case 28:
                InterfaceC1722a A210 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v010 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString12 = parcel.readString();
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 == null) {
                    c0268Da6 = null;
                } else {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface8 instanceof InterfaceC0282Fa) {
                        c0268Da6 = (InterfaceC0282Fa) queryLocalInterface8;
                    } else {
                        c0268Da6 = new C0268Da(readStrongBinder8);
                    }
                }
                AbstractC1467y5.b(parcel);
                d1(A210, v010, readString12, c0268Da6);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                InterfaceC1722a A211 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                k2(A211);
                throw null;
            case 31:
                InterfaceC1722a A212 = d2.b.A2(parcel.readStrongBinder());
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 == null) {
                    abstractC1379w52 = null;
                } else {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
                    if (queryLocalInterface9 instanceof H9) {
                        abstractC1379w52 = (H9) queryLocalInterface9;
                    } else {
                        abstractC1379w52 = new AbstractC1379w5(readStrongBinder9, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback", 0);
                    }
                }
                ArrayList createTypedArrayList = parcel.createTypedArrayList(K9.CREATOR);
                AbstractC1467y5.b(parcel);
                s3(A212, abstractC1379w52, createTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 32:
                InterfaceC1722a A213 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v011 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString13 = parcel.readString();
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 == null) {
                    c0268Da7 = null;
                } else {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface10 instanceof InterfaceC0282Fa) {
                        c0268Da7 = (InterfaceC0282Fa) queryLocalInterface10;
                    } else {
                        c0268Da7 = new C0268Da(readStrongBinder10);
                    }
                }
                AbstractC1467y5.b(parcel);
                W0(A213, v011, readString13, c0268Da7);
                parcel2.writeNoException();
                return true;
            case 33:
                l();
                parcel2.writeNoException();
                ClassLoader classLoader5 = AbstractC1467y5.f15509a;
                parcel2.writeInt(0);
                return true;
            case 34:
                o();
                parcel2.writeNoException();
                ClassLoader classLoader6 = AbstractC1467y5.f15509a;
                parcel2.writeInt(0);
                return true;
            case 35:
                InterfaceC1722a A214 = d2.b.A2(parcel.readStrongBinder());
                B1.Y0 y04 = (B1.Y0) AbstractC1467y5.a(parcel, B1.Y0.CREATOR);
                B1.V0 v012 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 == null) {
                    c0268Da8 = null;
                } else {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface11 instanceof InterfaceC0282Fa) {
                        c0268Da8 = (InterfaceC0282Fa) queryLocalInterface11;
                    } else {
                        c0268Da8 = new C0268Da(readStrongBinder11);
                    }
                }
                AbstractC1467y5.b(parcel);
                V0(A214, y04, v012, readString14, readString15, c0268Da8);
                parcel2.writeNoException();
                return true;
            case 36:
                parcel2.writeNoException();
                ClassLoader classLoader7 = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 37:
                InterfaceC1722a A215 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                e3(A215);
                parcel2.writeNoException();
                return true;
            case 38:
                InterfaceC1722a A216 = d2.b.A2(parcel.readStrongBinder());
                B1.V0 v013 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                String readString16 = parcel.readString();
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    if (queryLocalInterface12 instanceof InterfaceC0282Fa) {
                        interfaceC0282Fa2 = (InterfaceC0282Fa) queryLocalInterface12;
                    } else {
                        interfaceC0282Fa2 = new C0268Da(readStrongBinder12);
                    }
                }
                AbstractC1467y5.b(parcel);
                F2(A216, v013, readString16, interfaceC0282Fa2);
                parcel2.writeNoException();
                return true;
            case 39:
                InterfaceC1722a A217 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                e1(A217);
                throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final boolean G() {
        return false;
    }

    public final void G3(B1.V0 v02, String str) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            d1(this.f9836n, v02, str, new BinderC0356Ra((G1.a) obj, this.f9835m));
            return;
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    public final void H3(B1.V0 v02) {
        Bundle bundle = v02.f358w;
        if (bundle != null && bundle.getBundle(this.f9833k.getClass().getName()) != null) {
            return;
        }
        new Bundle();
    }

    public final Bundle I3(String str, B1.V0 v02, String str2) {
        E1.k.d("Server parameters: ".concat(String.valueOf(str)));
        Bundle bundle = new Bundle();
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            bundle = bundle2;
        }
        if (this.f9833k instanceof AdMobAdapter) {
            bundle.putString("adJson", str2);
            if (v02 != null) {
                bundle.putInt("tagForChildDirectedTreatment", v02.f352q);
            }
        }
        bundle.remove("max_ad_content_rating");
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final boolean J() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.a) && !Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        if (this.f9835m != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void L() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.e)) {
            return;
        }
        ((G1.e) obj).onResume();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0302Ia P() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [G1.i, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void P1(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        HashSet hashSet;
        Object obj = this.f9833k;
        boolean z5 = obj instanceof MediationInterstitialAdapter;
        if (!z5 && !(obj instanceof G1.a)) {
            E1.k.h(MediationInterstitialAdapter.class.getCanonicalName() + " or " + G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        E1.k.d("Requesting interstitial ad from adapter.");
        if (z5) {
            try {
                MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
                List list = v02.f350o;
                Bundle bundle = null;
                if (list != null) {
                    hashSet = new HashSet(list);
                } else {
                    hashSet = null;
                }
                long j6 = v02.f347l;
                if (j6 != -1) {
                    new Date(j6);
                }
                boolean J32 = J3(v02);
                int i6 = v02.f352q;
                boolean z6 = v02.f337B;
                K3(v02, str);
                W4.a aVar = new W4.a(hashSet, J32, i6, z6);
                Bundle bundle2 = v02.f358w;
                if (bundle2 != null) {
                    bundle = bundle2.getBundle(mediationInterstitialAdapter.getClass().getName());
                }
                mediationInterstitialAdapter.requestInterstitialAd((Context) d2.b.U2(interfaceC1722a), new Qq(interfaceC0282Fa), I3(str, v02, str2), aVar, bundle);
                return;
            } catch (Throwable th) {
                E1.k.f();
                K.n(interfaceC1722a, th, "adapter.requestInterstitialAd");
                throw new RemoteException();
            }
        }
        if (obj instanceof G1.a) {
            try {
                C0344Pa c0344Pa = new C0344Pa(this, interfaceC0282Fa, 0);
                I3(str, v02, str2);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadInterstitialAd(new Object(), c0344Pa);
            } catch (Throwable th2) {
                E1.k.f();
                K.n(interfaceC1722a, th2, "adapter.loadInterstitialAd");
                throw new RemoteException();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void R0(InterfaceC1722a interfaceC1722a) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void S0(InterfaceC1722a interfaceC1722a, B1.V0 v02, InterfaceC1437xc interfaceC1437xc, String str) {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.a) && !Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        this.f9836n = interfaceC1722a;
        this.f9835m = interfaceC1437xc;
        interfaceC1437xc.Y2(new d2.b(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [G1.g, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void V0(InterfaceC1722a interfaceC1722a, B1.Y0 y02, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Requesting interscroller ad from adapter.");
            try {
                G1.a aVar = (G1.a) obj;
                C1049oj c1049oj = new C1049oj(7, interfaceC0282Fa, aVar);
                I3(str, v02, str2);
                H3(v02);
                J3(v02);
                K3(v02, str);
                int i6 = y02.f367o;
                int i7 = y02.f364l;
                C2149e c2149e = new C2149e(i6, i7);
                c2149e.f24272f = true;
                c2149e.g = i7;
                aVar.loadInterscrollerAd(new Object(), c1049oj);
                return;
            } catch (Exception e) {
                E1.k.f();
                K.n(interfaceC1722a, e, "adapter.loadInterscrollerAd");
                throw new RemoteException();
            }
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0308Ja W() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [G1.m, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void W0(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Requesting rewarded interstitial ad from adapter.");
            try {
                C0338Oa c0338Oa = new C0338Oa(this, interfaceC0282Fa, 2);
                I3(str, v02, null);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadRewardedInterstitialAd(new Object(), c0338Oa);
                return;
            } catch (Exception e) {
                K.n(interfaceC1722a, e, "adapter.loadRewardedInterstitialAd");
                throw new RemoteException();
            }
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void Z() {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.e("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [G1.m, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void d1(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Requesting rewarded ad from adapter.");
            try {
                C0338Oa c0338Oa = new C0338Oa(this, interfaceC0282Fa, 2);
                I3(str, v02, null);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadRewardedAd(new Object(), c0338Oa);
                return;
            } catch (Exception e) {
                E1.k.f();
                K.n(interfaceC1722a, e, "adapter.loadRewardedAd");
                throw new RemoteException();
            }
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void e1(InterfaceC1722a interfaceC1722a) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Show app open ad from adapter.");
            E1.k.e("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void e3(InterfaceC1722a interfaceC1722a) {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.a) && !(obj instanceof MediationInterstitialAdapter)) {
            E1.k.h(MediationInterstitialAdapter.class.getCanonicalName() + " or " + G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        if (obj instanceof MediationInterstitialAdapter) {
            g0();
        } else {
            E1.k.d("Show interstitial ad from adapter.");
            E1.k.e("Can not show null mediation interstitial ad.");
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC0045u0 g() {
        Object obj = this.f9833k;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable unused) {
                E1.k.f();
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void g0() {
        Object obj = this.f9833k;
        if (obj instanceof MediationInterstitialAdapter) {
            E1.k.d("Showing interstitial from adapter.");
            ((MediationInterstitialAdapter) obj).showInterstitial();
            return;
        }
        E1.k.h(MediationInterstitialAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void g1(B1.V0 v02, String str) {
        G3(v02, str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0289Ga i() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC0326Ma k() {
        com.google.ads.mediation.a aVar;
        Object obj = this.f9833k;
        if (obj instanceof MediationNativeAdapter) {
            Qq qq = this.f9834l;
            if (qq != null && (aVar = (com.google.ads.mediation.a) qq.f9901m) != null) {
                return new BinderC0368Ta(aVar);
            }
            return null;
        }
        boolean z5 = obj instanceof G1.a;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void k2(InterfaceC1722a interfaceC1722a) {
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            E1.k.d("Show rewarded ad from adapter.");
            E1.k.e("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        E1.k.h(G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0909lb l() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.a)) {
            return null;
        }
        ((G1.a) obj).getVersionInfo();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC1722a m() {
        Object obj = this.f9833k;
        if (obj instanceof MediationBannerAdapter) {
            return new d2.b(((MediationBannerAdapter) obj).getBannerView());
        }
        if (obj instanceof G1.a) {
            return new d2.b(null);
        }
        E1.k.h(MediationBannerAdapter.class.getCanonicalName() + " or " + G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void n() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.e)) {
            return;
        }
        ((G1.e) obj).onDestroy();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void n1() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.e)) {
            return;
        }
        ((G1.e) obj).onPause();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0909lb o() {
        Object obj = this.f9833k;
        if (!(obj instanceof G1.a)) {
            return null;
        }
        ((G1.a) obj).getSDKVersionInfo();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void r1(boolean z5) {
        Object obj = this.f9833k;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(z5);
                return;
            } catch (Throwable unused) {
                E1.k.f();
                return;
            }
        }
        E1.k.d(AbstractAdViewAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void s3(InterfaceC1722a interfaceC1722a, H9 h9, ArrayList arrayList) {
        char c6;
        Object obj = this.f9833k;
        if (obj instanceof G1.a) {
            C0515ca c0515ca = new C0515ca(7);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                String str = ((K9) obj2).f9042k;
                switch (str.hashCode()) {
                    case -1396342996:
                        if (str.equals("banner")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case -1052618729:
                        if (str.equals("native")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case -239580146:
                        if (str.equals("rewarded")) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case 604727084:
                        if (str.equals("interstitial")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case 1167692200:
                        if (str.equals("app_open")) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case 1778294298:
                        if (str.equals("app_open_ad")) {
                            c6 = 6;
                            break;
                        }
                        break;
                    case 1911491517:
                        if (str.equals("rewarded_interstitial")) {
                            c6 = 3;
                            break;
                        }
                        break;
                }
                c6 = 65535;
                switch (c6) {
                    case 6:
                        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Oa)).booleanValue()) {
                            break;
                        } else {
                            break;
                        }
                }
                arrayList2.add(new T1.j(5));
            }
            ((G1.a) obj).initialize((Context) d2.b.U2(interfaceC1722a), c0515ca, arrayList2);
            return;
        }
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [G1.g, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void v3(InterfaceC1722a interfaceC1722a, B1.Y0 y02, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        C2149e c2149e;
        HashSet hashSet;
        Object obj = this.f9833k;
        boolean z5 = obj instanceof MediationBannerAdapter;
        if (!z5 && !(obj instanceof G1.a)) {
            E1.k.h(MediationBannerAdapter.class.getCanonicalName() + " or " + G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        E1.k.d("Requesting banner ad from adapter.");
        boolean z6 = y02.f376x;
        int i6 = y02.f364l;
        int i7 = y02.f367o;
        if (z6) {
            C2149e c2149e2 = new C2149e(i7, i6);
            c2149e2.f24271d = true;
            c2149e2.e = i6;
            c2149e = c2149e2;
        } else {
            c2149e = new C2149e(y02.f363k, i7, i6);
        }
        if (z5) {
            try {
                MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
                List list = v02.f350o;
                Bundle bundle = null;
                if (list != null) {
                    hashSet = new HashSet(list);
                } else {
                    hashSet = null;
                }
                long j6 = v02.f347l;
                if (j6 != -1) {
                    new Date(j6);
                }
                boolean J32 = J3(v02);
                int i8 = v02.f352q;
                boolean z7 = v02.f337B;
                K3(v02, str);
                W4.a aVar = new W4.a(hashSet, J32, i8, z7);
                Bundle bundle2 = v02.f358w;
                if (bundle2 != null) {
                    bundle = bundle2.getBundle(mediationBannerAdapter.getClass().getName());
                }
                mediationBannerAdapter.requestBannerAd((Context) d2.b.U2(interfaceC1722a), new Qq(interfaceC0282Fa), I3(str, v02, str2), c2149e, aVar, bundle);
                return;
            } catch (Throwable th) {
                E1.k.f();
                K.n(interfaceC1722a, th, "adapter.requestBannerAd");
                throw new RemoteException();
            }
        }
        if (obj instanceof G1.a) {
            try {
                C0338Oa c0338Oa = new C0338Oa(this, interfaceC0282Fa, 0);
                I3(str, v02, str2);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadBannerAd(new Object(), c0338Oa);
            } catch (Throwable th2) {
                E1.k.f();
                K.n(interfaceC1722a, th2, "adapter.loadBannerAd");
                throw new RemoteException();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [G1.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [G1.k, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void w2(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa, C1119q8 c1119q8, ArrayList arrayList) {
        HashSet hashSet;
        Object obj = this.f9833k;
        boolean z5 = obj instanceof MediationNativeAdapter;
        if (!z5 && !(obj instanceof G1.a)) {
            E1.k.h(MediationNativeAdapter.class.getCanonicalName() + " or " + G1.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            throw new RemoteException();
        }
        E1.k.d("Requesting native ad from adapter.");
        if (z5) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list = v02.f350o;
                Bundle bundle = null;
                if (list != null) {
                    hashSet = new HashSet(list);
                } else {
                    hashSet = null;
                }
                long j6 = v02.f347l;
                if (j6 != -1) {
                    new Date(j6);
                }
                boolean J32 = J3(v02);
                int i6 = v02.f352q;
                boolean z6 = v02.f337B;
                K3(v02, str);
                C0362Sa c0362Sa = new C0362Sa(hashSet, J32, i6, c1119q8, arrayList, z6);
                Bundle bundle2 = v02.f358w;
                if (bundle2 != null) {
                    bundle = bundle2.getBundle(mediationNativeAdapter.getClass().getName());
                }
                this.f9834l = new Qq(interfaceC0282Fa);
                mediationNativeAdapter.requestNativeAd((Context) d2.b.U2(interfaceC1722a), this.f9834l, I3(str, v02, str2), c0362Sa, bundle);
                return;
            } catch (Throwable th) {
                E1.k.f();
                K.n(interfaceC1722a, th, "adapter.requestNativeAd");
                throw new RemoteException();
            }
        }
        if (obj instanceof G1.a) {
            try {
                C0344Pa c0344Pa = new C0344Pa(this, interfaceC0282Fa, 1);
                I3(str, v02, str2);
                H3(v02);
                J3(v02);
                K3(v02, str);
                ((G1.a) obj).loadNativeAdMapper(new Object(), c0344Pa);
            } catch (Throwable th2) {
                E1.k.f();
                K.n(interfaceC1722a, th2, "adapter.loadNativeAdMapper");
                String message = th2.getMessage();
                if (!TextUtils.isEmpty(message) && message.equals("Method is not found")) {
                    try {
                        C0338Oa c0338Oa = new C0338Oa(this, interfaceC0282Fa, 1);
                        I3(str, v02, str2);
                        H3(v02);
                        J3(v02);
                        K3(v02, str);
                        ((G1.a) obj).loadNativeAd(new Object(), c0338Oa);
                        return;
                    } catch (Throwable th3) {
                        E1.k.f();
                        K.n(interfaceC1722a, th3, "adapter.loadNativeAd");
                        throw new RemoteException();
                    }
                }
                throw new RemoteException();
            }
        }
    }

    public BinderC0350Qa(G1.a aVar) {
        this();
        this.f9833k = aVar;
    }

    public BinderC0350Qa(G1.e eVar) {
        this();
        this.f9833k = eVar;
    }
}
