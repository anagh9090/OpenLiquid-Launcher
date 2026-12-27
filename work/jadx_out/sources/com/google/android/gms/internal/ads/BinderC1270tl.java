package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.tl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1270tl extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final C0259Bf f14330k;

    /* renamed from: l, reason: collision with root package name */
    public final Yi f14331l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f14332m;

    public BinderC1270tl(C0259Bf c0259Bf, Yi yi) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.f14332m = new HashMap();
        this.f14330k = c0259Bf;
        this.f14331l = yi;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static B1.V0 G3(HashMap hashMap) {
        int i6;
        Bundle bundle;
        Bundle bundle2;
        char c6;
        Bundle bundle3 = new Bundle();
        ArrayList arrayList = new ArrayList();
        Bundle bundle4 = new Bundle();
        Bundle bundle5 = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = (String) hashMap.get("ad_request");
        boolean z5 = false;
        int i7 = -1;
        String str2 = null;
        int i8 = 60000;
        if (str == null) {
            return new B1.V0(8, -1L, bundle3, -1, arrayList, false, -1, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, -1, null, arrayList3, 60000, null, 0, 0L);
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            i6 = -1;
            while (jsonReader.hasNext()) {
                try {
                    String nextName = jsonReader.nextName();
                    switch (nextName.hashCode()) {
                        case -1289032093:
                            if (nextName.equals("extras")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case -839117230:
                            if (nextName.equals("isTestDevice")) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case -733436947:
                            if (nextName.equals("tagForUnderAgeOfConsent")) {
                                c6 = 4;
                                break;
                            }
                            break;
                        case -99890337:
                            if (nextName.equals("httpTimeoutMillis")) {
                                c6 = 6;
                                break;
                            }
                            break;
                        case 523149226:
                            if (nextName.equals("keywords")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case 597632527:
                            if (nextName.equals("maxAdContentRating")) {
                                c6 = 5;
                                break;
                            }
                            break;
                        case 1411582723:
                            if (nextName.equals("tagForChildDirectedTreatment")) {
                                c6 = 3;
                                break;
                            }
                            break;
                    }
                    c6 = 65535;
                    switch (c6) {
                        case 0:
                            jsonReader.beginObject();
                            Bundle bundle6 = new Bundle();
                            while (jsonReader.hasNext()) {
                                bundle6.putString(jsonReader.nextName(), jsonReader.nextString());
                            }
                            jsonReader.endObject();
                            bundle3 = bundle6;
                            break;
                        case 1:
                            jsonReader.beginArray();
                            ArrayList arrayList4 = new ArrayList();
                            while (jsonReader.hasNext()) {
                                arrayList4.add(jsonReader.nextString());
                            }
                            jsonReader.endArray();
                            arrayList = arrayList4;
                            break;
                        case 2:
                            z5 = jsonReader.nextBoolean();
                            break;
                        case 3:
                            if (jsonReader.nextBoolean()) {
                                i7 = 1;
                                break;
                            } else {
                                i7 = 0;
                                break;
                            }
                        case 4:
                            if (jsonReader.nextBoolean()) {
                                i6 = 1;
                                break;
                            } else {
                                i6 = 0;
                                break;
                            }
                        case 5:
                            String nextString = jsonReader.nextString();
                            if (!u1.l.f24277b.contains(nextString)) {
                                break;
                            } else {
                                str2 = nextString;
                                break;
                            }
                        case 6:
                            i8 = jsonReader.nextInt();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } catch (IOException unused) {
                    E1.k.d("Ad Request json was malformed, parsing ended early.");
                    int i9 = i6;
                    ArrayList arrayList5 = arrayList;
                    String str3 = str2;
                    int i10 = i8;
                    bundle = bundle4.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
                    if (bundle != null) {
                    }
                    return new B1.V0(8, -1L, bundle2, -1, arrayList5, z5, i7, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, i9, str3, arrayList3, i10, null, 0, 0L);
                }
            }
            jsonReader.endObject();
        } catch (IOException unused2) {
            i6 = -1;
        }
        int i92 = i6;
        ArrayList arrayList52 = arrayList;
        String str32 = str2;
        int i102 = i8;
        bundle = bundle4.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            bundle4.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
            bundle2 = bundle3;
        } else {
            bundle2 = bundle;
        }
        return new B1.V0(8, -1L, bundle2, -1, arrayList52, z5, i7, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, i92, str32, arrayList3, i102, null, 0, 0L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00c2, code lost:
    
        if (r6.equals("create_interstitial_ad") != false) goto L56;
     */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        char c6;
        boolean z5;
        HashMap hashMap = this.f14332m;
        char c7 = 0;
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            hashMap.clear();
        } else {
            String readString = parcel.readString();
            AbstractC1467y5.b(parcel);
            C1161r7 c1161r7 = AbstractC1293u7.Y8;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                com.google.android.gms.ads.internal.util.E.k("Received H5 gmsg: ".concat(String.valueOf(readString)));
                Uri parse = Uri.parse(readString);
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                HashMap l2 = com.google.android.gms.ads.internal.util.J.l(parse);
                String str = (String) l2.get("action");
                if (TextUtils.isEmpty(str)) {
                    E1.k.d("H5 gmsg did not contain an action");
                } else {
                    int hashCode = str.hashCode();
                    if (hashCode != 579053441) {
                        if (hashCode == 871091088 && str.equals("initialize")) {
                            c6 = 0;
                        }
                        c6 = 65535;
                    } else {
                        if (str.equals("dispose_all")) {
                            c6 = 1;
                        }
                        c6 = 65535;
                    }
                    Yi yi = this.f14331l;
                    if (c6 != 0) {
                        if (c6 != 1) {
                            String str2 = (String) l2.get("obj_id");
                            try {
                                Objects.requireNonNull(str2);
                                long parseLong = Long.parseLong(str2);
                                switch (str.hashCode()) {
                                    case -1790951212:
                                        if (str.equals("show_interstitial_ad")) {
                                            c7 = 2;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    case -1266374734:
                                        if (str.equals("show_rewarded_ad")) {
                                            c7 = 5;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    case -257098725:
                                        if (str.equals("load_rewarded_ad")) {
                                            c7 = 4;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    case 393881811:
                                        break;
                                    case 585513149:
                                        if (str.equals("load_interstitial_ad")) {
                                            c7 = 1;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    case 1671767583:
                                        if (str.equals("dispose")) {
                                            c7 = 6;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    case 2109237041:
                                        if (str.equals("create_rewarded_ad")) {
                                            c7 = 3;
                                            break;
                                        }
                                        c7 = 65535;
                                        break;
                                    default:
                                        c7 = 65535;
                                        break;
                                }
                                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                                z5 = true;
                                C0259Bf c0259Bf = this.f14330k;
                                switch (c7) {
                                    case 0:
                                        if (hashMap.size() >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Z8)).intValue()) {
                                            E1.k.h("Could not create H5 ad, too many existing objects");
                                            yi.s0(parseLong);
                                            break;
                                        } else {
                                            Long valueOf = Long.valueOf(parseLong);
                                            if (hashMap.containsKey(valueOf)) {
                                                E1.k.d("Could not create H5 ad, object ID already exists");
                                                yi.s0(parseLong);
                                                break;
                                            } else {
                                                String str3 = (String) l2.get("ad_unit");
                                                if (TextUtils.isEmpty(str3)) {
                                                    E1.k.h("Could not create H5 ad, missing ad unit id");
                                                    yi.s0(parseLong);
                                                    break;
                                                } else {
                                                    C0259Bf c0259Bf2 = c0259Bf.f7339d;
                                                    Long valueOf2 = Long.valueOf(parseLong);
                                                    str3.getClass();
                                                    C0431ad c0431ad = new C0431ad(c0259Bf.f7338c, c0259Bf2, valueOf2, str3);
                                                    long longValue = ((Long) c0431ad.f11332l).longValue();
                                                    C0259Bf c0259Bf3 = (C0259Bf) c0431ad.f11335o;
                                                    hashMap.put(valueOf, new C1358vl(longValue, c0259Bf3.f7336a, new Yi(6, c0259Bf3.f7337b), (C1308uf) c0431ad.f11334n, (String) c0431ad.f11333m));
                                                    yi.getClass();
                                                    C0679g6 c0679g6 = new C0679g6("creation");
                                                    c0679g6.f12238k = Long.valueOf(parseLong);
                                                    c0679g6.f12240m = "nativeObjectCreated";
                                                    yi.t0(c0679g6);
                                                    com.google.android.gms.ads.internal.util.E.k("Created H5 interstitial #" + parseLong + " with ad unit " + str3);
                                                    break;
                                                }
                                            }
                                        }
                                    case 1:
                                        InterfaceC1226sl interfaceC1226sl = (InterfaceC1226sl) hashMap.get(Long.valueOf(parseLong));
                                        if (interfaceC1226sl == null) {
                                            E1.k.d("Could not load H5 ad, object ID does not exist");
                                            yi.getClass();
                                            C0679g6 c0679g62 = new C0679g6("interstitial");
                                            c0679g62.f12238k = Long.valueOf(parseLong);
                                            c0679g62.f12240m = "onNativeAdObjectNotAvailable";
                                            yi.t0(c0679g62);
                                            break;
                                        } else {
                                            interfaceC1226sl.a(G3(l2));
                                            break;
                                        }
                                    case 2:
                                        InterfaceC1226sl interfaceC1226sl2 = (InterfaceC1226sl) hashMap.get(Long.valueOf(parseLong));
                                        if (interfaceC1226sl2 == null) {
                                            E1.k.d("Could not show H5 ad, object ID does not exist");
                                            yi.getClass();
                                            C0679g6 c0679g63 = new C0679g6("interstitial");
                                            c0679g63.f12238k = Long.valueOf(parseLong);
                                            c0679g63.f12240m = "onNativeAdObjectNotAvailable";
                                            yi.t0(c0679g63);
                                            break;
                                        } else {
                                            interfaceC1226sl2.f();
                                            break;
                                        }
                                    case 3:
                                        if (hashMap.size() >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Z8)).intValue()) {
                                            E1.k.h("Could not create H5 ad, too many existing objects");
                                            yi.s0(parseLong);
                                            break;
                                        } else {
                                            Long valueOf3 = Long.valueOf(parseLong);
                                            if (hashMap.containsKey(valueOf3)) {
                                                E1.k.d("Could not create H5 ad, object ID already exists");
                                                yi.s0(parseLong);
                                                break;
                                            } else {
                                                String str4 = (String) l2.get("ad_unit");
                                                if (TextUtils.isEmpty(str4)) {
                                                    E1.k.h("Could not create H5 ad, missing ad unit id");
                                                    yi.s0(parseLong);
                                                    break;
                                                } else {
                                                    C0259Bf c0259Bf4 = c0259Bf.f7339d;
                                                    Long valueOf4 = Long.valueOf(parseLong);
                                                    str4.getClass();
                                                    C0431ad c0431ad2 = new C0431ad(c0259Bf.f7338c, c0259Bf4, valueOf4, str4);
                                                    long longValue2 = ((Long) c0431ad2.f11332l).longValue();
                                                    C0259Bf c0259Bf5 = (C0259Bf) c0431ad2.f11335o;
                                                    hashMap.put(valueOf3, new C1534zl(longValue2, c0259Bf5.f7336a, new Yi(6, c0259Bf5.f7337b), (C1308uf) c0431ad2.f11334n, (String) c0431ad2.f11333m));
                                                    yi.getClass();
                                                    C0679g6 c0679g64 = new C0679g6("creation");
                                                    c0679g64.f12238k = Long.valueOf(parseLong);
                                                    c0679g64.f12240m = "nativeObjectCreated";
                                                    yi.t0(c0679g64);
                                                    com.google.android.gms.ads.internal.util.E.k("Created H5 rewarded #" + parseLong + " with ad unit " + str4);
                                                    break;
                                                }
                                            }
                                        }
                                    case 4:
                                        InterfaceC1226sl interfaceC1226sl3 = (InterfaceC1226sl) hashMap.get(Long.valueOf(parseLong));
                                        if (interfaceC1226sl3 == null) {
                                            E1.k.d("Could not load H5 ad, object ID does not exist");
                                            yi.getClass();
                                            C0679g6 c0679g65 = new C0679g6("rewarded");
                                            c0679g65.f12238k = Long.valueOf(parseLong);
                                            c0679g65.f12240m = "onNativeAdObjectNotAvailable";
                                            yi.t0(c0679g65);
                                            break;
                                        } else {
                                            interfaceC1226sl3.a(G3(l2));
                                            break;
                                        }
                                    case 5:
                                        InterfaceC1226sl interfaceC1226sl4 = (InterfaceC1226sl) hashMap.get(Long.valueOf(parseLong));
                                        if (interfaceC1226sl4 == null) {
                                            E1.k.d("Could not show H5 ad, object ID does not exist");
                                            yi.getClass();
                                            C0679g6 c0679g66 = new C0679g6("rewarded");
                                            c0679g66.f12238k = Long.valueOf(parseLong);
                                            c0679g66.f12240m = "onNativeAdObjectNotAvailable";
                                            yi.t0(c0679g66);
                                            break;
                                        } else {
                                            interfaceC1226sl4.f();
                                            break;
                                        }
                                    case 6:
                                        Long valueOf5 = Long.valueOf(parseLong);
                                        InterfaceC1226sl interfaceC1226sl5 = (InterfaceC1226sl) hashMap.get(valueOf5);
                                        if (interfaceC1226sl5 == null) {
                                            E1.k.d("Could not dispose H5 ad, object ID does not exist");
                                            break;
                                        } else {
                                            interfaceC1226sl5.b();
                                            hashMap.remove(valueOf5);
                                            com.google.android.gms.ads.internal.util.E.k("Disposed H5 ad #" + parseLong);
                                            break;
                                        }
                                    default:
                                        E1.k.d("H5 gmsg contained invalid action: ".concat(str));
                                        break;
                                }
                            } catch (NullPointerException | NumberFormatException unused) {
                                z5 = true;
                                E1.k.d("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str2)));
                            }
                        } else {
                            z5 = true;
                            Iterator it = hashMap.values().iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1226sl) it.next()).b();
                            }
                            hashMap.clear();
                        }
                    } else {
                        z5 = true;
                        hashMap.clear();
                        yi.getClass();
                        yi.t0(new C0679g6("initialize"));
                    }
                    parcel2.writeNoException();
                    return z5;
                }
            }
        }
        z5 = true;
        parcel2.writeNoException();
        return z5;
    }
}
