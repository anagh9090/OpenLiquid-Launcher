package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import k0.AbstractC1854a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.h9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0726h9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12349k;

    public /* synthetic */ C0726h9(int i6) {
        this.f12349k = i6;
    }

    private final void a(Object obj, Map map) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        if (map.keySet().contains("start")) {
            C0390We J2 = interfaceC0306Ie.J();
            synchronized (J2.f10823n) {
            }
            J2.f10815K++;
            J2.k0();
            return;
        }
        if (map.keySet().contains("stop")) {
            r4.f10815K--;
            interfaceC0306Ie.J().k0();
        } else if (map.keySet().contains("cancel")) {
            C0390We J5 = interfaceC0306Ie.J();
            C1073p6 c1073p6 = J5.f10821l;
            if (c1073p6 != null) {
                c1073p6.b(10005);
            }
            J5.f10814J = true;
            J5.f10833x = 10004;
            J5.f10834y = "Page loaded delay cancel.";
            J5.k0();
            J5.f10820k.destroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00db  */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.google.android.gms.internal.ads.pe, com.google.android.gms.internal.ads.Rd, com.google.android.gms.internal.ads.ue] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.gms.internal.ads.pe, com.google.android.gms.internal.ads.qe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(Object obj, Map map) {
        AbstractC1088pe abstractC1088pe;
        C0782ie c0782ie;
        AbstractC1088pe abstractC1088pe2;
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
        if (E1.k.j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            E1.k.d("Precache GMSG: ".concat(jSONObject.toString()));
        }
        C0824je c0824je = A1.r.f67A.f90y;
        if (map.containsKey("abort")) {
            if (!c0824je.c(interfaceC0306Ie)) {
                E1.k.h("Precache abort but no precache task running.");
                return;
            }
            return;
        }
        String str = (String) map.get("src");
        Integer c6 = c("periodicReportIntervalMs", map);
        c("exoPlayerRenderingIntervalMs", map);
        c("exoPlayerIdleIntervalMs", map);
        C0383Vd c0383Vd = new C0383Vd((String) map.get("flags"));
        C0782ie c0782ie2 = null;
        int i6 = 0;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        strArr2[i7] = jSONArray.getString(i7);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    E1.k.h("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (c0383Vd.f10685k) {
                ArrayList arrayList = c0824je.f12676k;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    c0782ie = (C0782ie) obj2;
                    if (c0782ie.f12506l == interfaceC0306Ie && str.equals(c0782ie.f12508n)) {
                        break;
                    }
                }
                c0782ie = null;
                if (c0782ie == null) {
                    E1.k.h("Precache task is already running.");
                    return;
                }
                if (interfaceC0306Ie.i() == null) {
                    E1.k.h("Precache requires a dependency provider.");
                    return;
                }
                Integer c7 = c("player", map);
                if (c7 == null) {
                    c7 = 0;
                }
                if (c6 != null) {
                    interfaceC0306Ie.F0(c6.intValue());
                }
                int intValue = c7.intValue();
                Object obj3 = interfaceC0306Ie.i().f22688m;
                if (intValue > 0) {
                    int i9 = C0258Be.f7315F.get();
                    if (i9 < c0383Vd.g) {
                        ?? abstractC1088pe3 = new AbstractC1088pe(interfaceC0306Ie);
                        C0258Be c0258Be = new C0258Be(interfaceC0306Ie.getContext(), c0383Vd, (InterfaceC0306Ie) abstractC1088pe3.f13556m.get(), null);
                        E1.k.g("ExoPlayerAdapter initialized.");
                        abstractC1088pe3.f14791n = c0258Be;
                        c0258Be.f7329t = abstractC1088pe3;
                        abstractC1088pe2 = abstractC1088pe3;
                    } else if (i9 < c0383Vd.f10678b) {
                        abstractC1088pe2 = new C1263te(interfaceC0306Ie, c0383Vd);
                    } else {
                        abstractC1088pe2 = new AbstractC1088pe(interfaceC0306Ie);
                    }
                } else {
                    ?? abstractC1088pe4 = new AbstractC1088pe(interfaceC0306Ie);
                    File cacheDir = abstractC1088pe4.f13554k.getCacheDir();
                    if (cacheDir == null) {
                        E1.k.h("Context.getCacheDir() returned null");
                    } else {
                        int i10 = Us.f10477a;
                        File file = new File(new File(cacheDir, "admobVideoStreams").getPath());
                        abstractC1088pe4.f13838n = file;
                        if (!file.isDirectory() && !file.mkdirs()) {
                            E1.k.h("Could not create preload cache directory at ".concat(String.valueOf(file.getAbsolutePath())));
                            abstractC1088pe4.f13838n = null;
                        } else if (!file.setReadable(true, false) || !file.setExecutable(true, false)) {
                            E1.k.h("Could not set cache file permissions at ".concat(String.valueOf(file.getAbsolutePath())));
                            abstractC1088pe4.f13838n = null;
                        }
                    }
                    abstractC1088pe2 = abstractC1088pe4;
                }
                new C0782ie(interfaceC0306Ie, abstractC1088pe2, str, strArr).e();
                abstractC1088pe = abstractC1088pe2;
            } else {
                ArrayList arrayList2 = c0824je.f12676k;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj4 = arrayList2.get(i11);
                    i11++;
                    c0782ie = (C0782ie) obj4;
                    if (c0782ie.f12506l == interfaceC0306Ie) {
                        break;
                    }
                }
                c0782ie = null;
                if (c0782ie == null) {
                }
            }
        } else {
            ArrayList arrayList3 = c0824je.f12676k;
            int size3 = arrayList3.size();
            while (true) {
                if (i6 >= size3) {
                    break;
                }
                Object obj5 = arrayList3.get(i6);
                i6++;
                C0782ie c0782ie3 = (C0782ie) obj5;
                if (c0782ie3.f12506l == interfaceC0306Ie) {
                    c0782ie2 = c0782ie3;
                    break;
                }
            }
            if (c0782ie2 != null) {
                abstractC1088pe = c0782ie2.f12507m;
            } else {
                E1.k.h("Precache must specify a source.");
                return;
            }
        }
        Integer c8 = c("minBufferMs", map);
        if (c8 != null) {
            abstractC1088pe.p(c8.intValue());
        }
        Integer c9 = c("maxBufferMs", map);
        if (c9 != null) {
            abstractC1088pe.o(c9.intValue());
        }
        Integer c10 = c("bufferForPlaybackMs", map);
        if (c10 != null) {
            abstractC1088pe.m(c10.intValue());
        }
        Integer c11 = c("bufferForPlaybackAfterRebufferMs", map);
        if (c11 != null) {
            abstractC1088pe.n(c11.intValue());
        }
    }

    public static final Integer c(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            E1.k.h("Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str)));
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(3:284|285|286)|(11:323|324|(10:290|(1:292)|293|(1:295)|296|(1:298)|299|(1:301)|302|(2:304|(1:306)))|307|308|309|(1:311)(1:319)|312|313|315|316)|288|(0)|307|308|309|(0)(0)|312|313|315|316|282) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:284|285|286|(11:323|324|(10:290|(1:292)|293|(1:295)|296|(1:298)|299|(1:301)|302|(2:304|(1:306)))|307|308|309|(1:311)(1:319)|312|313|315|316)|288|(0)|307|308|309|(0)(0)|312|313|315|316|282) */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x06c1, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x06ab, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x06ac, code lost:
    
        A1.r.f67A.g.i(r1.toString(), r0);
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06bc  */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.Object, com.google.android.gms.internal.ads.kt] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, Map map) {
        String str;
        boolean z5;
        String optString;
        String optString2;
        String optString3;
        String optString4;
        String optString5;
        String optString6;
        String optString7;
        Intent parseUri;
        ResolveInfo resolveInfo;
        boolean z6;
        JSONObject mo7b;
        JSONObject e;
        C1103pt c1103pt;
        C1103pt c1103pt2;
        C1103pt c1103pt3;
        String str2;
        String str3;
        C0363Sb c0363Sb;
        float parseFloat;
        int i6 = 2;
        boolean z7 = false;
        r5 = 0;
        int i7 = 0;
        int i8 = 1;
        switch (this.f12349k) {
            case 0:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                String str4 = (String) map.get("action");
                if ("tick".equals(str4)) {
                    String str5 = (String) map.get("label");
                    String str6 = (String) map.get("start_label");
                    String str7 = (String) map.get("timestamp");
                    if (TextUtils.isEmpty(str5)) {
                        E1.k.h("No label given for CSI tick.");
                        return;
                    }
                    if (TextUtils.isEmpty(str7)) {
                        E1.k.h("No timestamp given for CSI tick.");
                        return;
                    }
                    try {
                        long parseLong = Long.parseLong(str7);
                        A1.r rVar = A1.r.f67A;
                        rVar.f75j.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        rVar.f75j.getClass();
                        long elapsedRealtime = (parseLong - currentTimeMillis) + SystemClock.elapsedRealtime();
                        if (true == TextUtils.isEmpty(str6)) {
                            str6 = "native:view_load";
                        }
                        C1049oj o5 = interfaceC0306Ie.o();
                        HashMap hashMap = (HashMap) o5.f13419l;
                        C1425x7 c1425x7 = (C1425x7) hashMap.get(str6);
                        String[] strArr = {str5};
                        if (c1425x7 != null) {
                            ((C1513z7) o5.f13420m).c(c1425x7, elapsedRealtime, strArr);
                        }
                        hashMap.put(str5, new C1425x7(elapsedRealtime, null, null));
                        return;
                    } catch (NumberFormatException unused) {
                        E1.k.j(5);
                        return;
                    }
                }
                if ("experiment".equals(str4)) {
                    String str8 = (String) map.get("value");
                    if (TextUtils.isEmpty(str8)) {
                        E1.k.h("No value given for CSI experiment.");
                        return;
                    } else {
                        ((C1513z7) interfaceC0306Ie.o().f13420m).b("e", str8);
                        return;
                    }
                }
                if ("extra".equals(str4)) {
                    String str9 = (String) map.get("name");
                    String str10 = (String) map.get("value");
                    if (TextUtils.isEmpty(str10)) {
                        E1.k.h("No value given for CSI extra.");
                        return;
                    } else if (TextUtils.isEmpty(str9)) {
                        E1.k.h("No name given for CSI extra.");
                        return;
                    } else {
                        ((C1513z7) interfaceC0306Ie.o().f13420m).b(str9, str10);
                        return;
                    }
                }
                return;
            case 1:
                InterfaceC0306Ie interfaceC0306Ie2 = (InterfaceC0306Ie) obj;
                C0726h9 c0726h9 = AbstractC0900l9.f12892a;
                String str11 = (String) map.get("urls");
                if (TextUtils.isEmpty(str11)) {
                    E1.k.h("URLs missing in canOpenURLs GMSG.");
                    return;
                }
                String[] split = str11.split(",");
                HashMap hashMap2 = new HashMap();
                PackageManager packageManager = interfaceC0306Ie2.getContext().getPackageManager();
                for (String str12 : split) {
                    String[] split2 = str12.split(";", 2);
                    String trim = split2[0].trim();
                    if (split2.length > 1) {
                        str = split2[1].trim();
                    } else {
                        str = "android.intent.action.VIEW";
                    }
                    if (packageManager.resolveActivity(new Intent(str, Uri.parse(trim)), 65536) != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Boolean valueOf = Boolean.valueOf(z5);
                    hashMap2.put(str12, valueOf);
                    com.google.android.gms.ads.internal.util.E.k("/canOpenURLs;" + str12 + ";" + valueOf);
                }
                interfaceC0306Ie2.a("openableURLs", hashMap2);
                return;
            case 2:
                InterfaceC0306Ie interfaceC0306Ie3 = (InterfaceC0306Ie) obj;
                C0726h9 c0726h92 = AbstractC0900l9.f12892a;
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.r7)).booleanValue()) {
                    E1.k.h("canOpenAppGmsgHandler disabled.");
                    return;
                }
                String str13 = (String) map.get("package_name");
                if (TextUtils.isEmpty(str13)) {
                    E1.k.h("Package name missing in canOpenApp GMSG.");
                    return;
                }
                HashMap hashMap3 = new HashMap();
                if (interfaceC0306Ie3.getContext().getPackageManager().getLaunchIntentForPackage(str13) != null) {
                    z7 = true;
                }
                Boolean valueOf2 = Boolean.valueOf(z7);
                hashMap3.put(str13, valueOf2);
                com.google.android.gms.ads.internal.util.E.k("/canOpenApp;" + str13 + ";" + valueOf2);
                interfaceC0306Ie3.a("openableApp", hashMap3);
                return;
            case 3:
                InterfaceC0306Ie interfaceC0306Ie4 = (InterfaceC0306Ie) obj;
                C0726h9 c0726h93 = AbstractC0900l9.f12892a;
                String str14 = (String) map.get("tx");
                String str15 = (String) map.get("ty");
                String str16 = (String) map.get("td");
                try {
                    int parseInt = Integer.parseInt(str14);
                    int parseInt2 = Integer.parseInt(str15);
                    int parseInt3 = Integer.parseInt(str16);
                    L4 g02 = interfaceC0306Ie4.g0();
                    if (g02 != null) {
                        g02.f9146b.f(parseInt, parseInt2, parseInt3);
                        return;
                    }
                    return;
                } catch (NumberFormatException unused2) {
                    E1.k.h("Could not parse touch parameters from gmsg.");
                    return;
                }
            case 4:
                InterfaceC0306Ie interfaceC0306Ie5 = (InterfaceC0306Ie) obj;
                PackageManager packageManager2 = interfaceC0306Ie5.getContext().getPackageManager();
                try {
                    try {
                        JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                        JSONObject jSONObject = new JSONObject();
                        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                            try {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                                optString = jSONObject2.optString("id");
                                optString2 = jSONObject2.optString("u");
                                optString3 = jSONObject2.optString("i");
                                optString4 = jSONObject2.optString("m");
                                optString5 = jSONObject2.optString("p");
                                optString6 = jSONObject2.optString("c");
                                optString7 = jSONObject2.optString("intent_url");
                            } catch (JSONException unused3) {
                                E1.k.f();
                            }
                            if (!TextUtils.isEmpty(optString7)) {
                                try {
                                    parseUri = Intent.parseUri(optString7, 0);
                                } catch (URISyntaxException unused4) {
                                    "Error parsing the url: ".concat(String.valueOf(optString7));
                                    E1.k.f();
                                }
                                if (parseUri == null) {
                                    parseUri = new Intent();
                                    if (!TextUtils.isEmpty(optString2)) {
                                        parseUri.setData(Uri.parse(optString2));
                                    }
                                    if (!TextUtils.isEmpty(optString3)) {
                                        parseUri.setAction(optString3);
                                    }
                                    if (!TextUtils.isEmpty(optString4)) {
                                        parseUri.setType(optString4);
                                    }
                                    if (!TextUtils.isEmpty(optString5)) {
                                        parseUri.setPackage(optString5);
                                    }
                                    if (!TextUtils.isEmpty(optString6)) {
                                        String[] split3 = optString6.split("/", 2);
                                        if (split3.length == 2) {
                                            parseUri.setComponent(new ComponentName(split3[0], split3[1]));
                                        }
                                    }
                                }
                                Intent intent = parseUri;
                                resolveInfo = packageManager2.resolveActivity(intent, 65536);
                                if (resolveInfo == null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                jSONObject.put(optString, z6);
                            }
                            parseUri = null;
                            if (parseUri == null) {
                            }
                            Intent intent2 = parseUri;
                            resolveInfo = packageManager2.resolveActivity(intent2, 65536);
                            if (resolveInfo == null) {
                            }
                            jSONObject.put(optString, z6);
                        }
                        interfaceC0306Ie5.b("openableIntents", jSONObject);
                        return;
                    } catch (JSONException unused5) {
                        interfaceC0306Ie5.b("openableIntents", new JSONObject());
                        return;
                    }
                } catch (JSONException unused6) {
                    interfaceC0306Ie5.b("openableIntents", new JSONObject());
                    return;
                }
            case 5:
                InterfaceC0306Ie interfaceC0306Ie6 = (InterfaceC0306Ie) obj;
                C0726h9 c0726h94 = AbstractC0900l9.f12892a;
                String str17 = (String) map.get("u");
                if (str17 == null) {
                    E1.k.h("URL missing from httpTrack GMSG.");
                    return;
                } else {
                    new com.google.android.gms.ads.internal.util.w(interfaceC0306Ie6.getContext(), interfaceC0306Ie6.m().f1050k, str17).e();
                    return;
                }
            case 6:
                InterfaceC0306Ie interfaceC0306Ie7 = (InterfaceC0306Ie) obj;
                WindowManager windowManager = (WindowManager) interfaceC0306Ie7.getContext().getSystemService("window");
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i10 = displayMetrics.widthPixels;
                int i11 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                HashMap hashMap4 = new HashMap();
                ((View) interfaceC0306Ie7).getLocationInWindow(iArr);
                hashMap4.put("xInPixels", Integer.valueOf(iArr[0]));
                AbstractC1854a.r(iArr[1], hashMap4, "yInPixels", i10, "windowWidthInPixels");
                hashMap4.put("windowHeightInPixels", Integer.valueOf(i11));
                interfaceC0306Ie7.a("locationReady", hashMap4);
                E1.k.h("GET LOCATION COMPILED");
                return;
            case 7:
                InterfaceC0306Ie interfaceC0306Ie8 = (InterfaceC0306Ie) obj;
                InterfaceC1075p8 R5 = interfaceC0306Ie8.R();
                if (R5 != null && (mo7b = R5.mo7b()) != null) {
                    interfaceC0306Ie8.b("nativeAdViewSignalsReady", mo7b);
                    return;
                } else {
                    interfaceC0306Ie8.b("nativeAdViewSignalsReady", new JSONObject());
                    return;
                }
            case 8:
                InterfaceC0306Ie interfaceC0306Ie9 = (InterfaceC0306Ie) obj;
                InterfaceC1075p8 R6 = interfaceC0306Ie9.R();
                if (R6 != null && (e = R6.e()) != null) {
                    interfaceC0306Ie9.b("nativeClickMetaReady", e);
                    return;
                } else {
                    interfaceC0306Ie9.b("nativeClickMetaReady", new JSONObject());
                    return;
                }
            case 9:
                InterfaceC0306Ie interfaceC0306Ie10 = (InterfaceC0306Ie) obj;
                D1.m mVar = A1.r.f67A.f82q;
                Context context = interfaceC0306Ie10.getContext();
                synchronized (mVar) {
                    mVar.f876o = interfaceC0306Ie10;
                    if (!mVar.n(context)) {
                        mVar.l("Unable to bind", "on_play_store_bind");
                        return;
                    }
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("action", "fetch_completed");
                    mVar.k("on_play_store_bind", hashMap5);
                    return;
                }
            case 10:
                InterfaceC0306Ie interfaceC0306Ie11 = (InterfaceC0306Ie) obj;
                if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
                    com.google.android.gms.ads.internal.util.E.k("Missing App Id, cannot show LMD Overlay without it");
                    return;
                }
                ?? obj2 = new Object();
                obj2.f12849c = 8388691;
                byte b2 = (byte) (obj2.g | 1);
                obj2.f12850d = -1.0f;
                obj2.g = (byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8);
                obj2.f12848b = (String) map.get("appId");
                obj2.e = interfaceC0306Ie11.getWidth();
                obj2.g = (byte) (obj2.g | 16);
                IBinder windowToken = interfaceC0306Ie11.L().getWindowToken();
                if (windowToken != null) {
                    obj2.f12847a = windowToken;
                    if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
                        obj2.f12849c = Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY"));
                        obj2.g = (byte) (obj2.g | 1);
                    } else {
                        obj2.f12849c = 81;
                        obj2.g = (byte) (obj2.g | 1);
                    }
                    if (map.containsKey("verticalMargin")) {
                        obj2.f12850d = Float.parseFloat((String) map.get("verticalMargin"));
                        obj2.g = (byte) (obj2.g | 2);
                    } else {
                        obj2.f12850d = 0.02f;
                        obj2.g = (byte) (obj2.g | 2);
                    }
                    if (map.containsKey("enifd")) {
                        obj2.f12851f = (String) map.get("enifd");
                    }
                    try {
                        A1.r.f67A.f82q.m(interfaceC0306Ie11, obj2.a());
                        return;
                    } catch (NullPointerException e4) {
                        A1.r.f67A.g.i("DefaultGmsgHandlers.ShowLMDOverlay", e4);
                        com.google.android.gms.ads.internal.util.E.k("Missing parameters for LMD Overlay show request");
                        return;
                    }
                }
                throw new NullPointerException("Null windowToken");
            case 11:
                D1.m mVar2 = A1.r.f67A.f82q;
                if (mVar2.f873l && (c1103pt = (C1103pt) mVar2.f877p) != null) {
                    C1015nt o6 = mVar2.o();
                    I0.j jVar = (I0.j) mVar2.f878q;
                    C1190rt c1190rt = (C1190rt) c1103pt.f13715l;
                    C0363Sb c0363Sb2 = c1190rt.f14029a;
                    if (c0363Sb2 == null) {
                        C1190rt.f14027c.b("error: %s", "Play Store not found.");
                    } else {
                        c0363Sb2.m(new RunnableC1278tt(c0363Sb2, new RunnableC1000ne(c1190rt, o6, i8, jVar), 1));
                    }
                    mVar2.k("onLMDOverlayExpand", new HashMap());
                    return;
                }
                com.google.android.gms.ads.internal.util.E.k("LastMileDelivery not connected");
                return;
            case 12:
                D1.m mVar3 = A1.r.f67A.f82q;
                if (mVar3.f873l && (c1103pt2 = (C1103pt) mVar3.f877p) != null) {
                    C1015nt o7 = mVar3.o();
                    I0.j jVar2 = (I0.j) mVar3.f878q;
                    C1190rt c1190rt2 = (C1190rt) c1103pt2.f13715l;
                    C0363Sb c0363Sb3 = c1190rt2.f14029a;
                    if (c0363Sb3 == null) {
                        C1190rt.f14027c.b("error: %s", "Play Store not found.");
                    } else {
                        c0363Sb3.m(new RunnableC1278tt(c0363Sb3, new RunnableC1000ne(c1190rt2, o7, i6, jVar2), 1));
                    }
                    mVar3.k("onLMDOverlayCollapse", new HashMap());
                    return;
                }
                com.google.android.gms.ads.internal.util.E.k("LastMileDelivery not connected");
                return;
            case 13:
                D1.m mVar4 = A1.r.f67A.f82q;
                if (mVar4.f873l && (c1103pt3 = (C1103pt) mVar4.f877p) != null) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.za)).booleanValue() && !TextUtils.isEmpty((String) mVar4.f875n)) {
                        str2 = (String) mVar4.f875n;
                    } else {
                        String str18 = (String) mVar4.f874m;
                        if (str18 != null) {
                            str3 = str18;
                            str2 = null;
                            C0839jt c0839jt = new C0839jt(str3, str2);
                            I0.j jVar3 = (I0.j) mVar4.f878q;
                            C1190rt c1190rt3 = (C1190rt) c1103pt3.f13715l;
                            c0363Sb = c1190rt3.f14029a;
                            if (c0363Sb != null) {
                                C1190rt.f14027c.b("error: %s", "Play Store not found.");
                                return;
                            } else {
                                c0363Sb.m(new RunnableC1278tt(c0363Sb, new RunnableC1022o(c1190rt3, c0839jt, jVar3, 9), 1));
                                return;
                            }
                        }
                        mVar4.l("Missing session token and/or appId", "onLMDupdate");
                        str2 = null;
                    }
                    str3 = null;
                    C0839jt c0839jt2 = new C0839jt(str3, str2);
                    I0.j jVar32 = (I0.j) mVar4.f878q;
                    C1190rt c1190rt32 = (C1190rt) c1103pt3.f13715l;
                    c0363Sb = c1190rt32.f14029a;
                    if (c0363Sb != null) {
                    }
                } else {
                    com.google.android.gms.ads.internal.util.E.k("LastMileDelivery not connected");
                    return;
                }
                break;
            case 14:
                InterfaceC0306Ie interfaceC0306Ie12 = (InterfaceC0306Ie) obj;
                try {
                    C0491bt.f(interfaceC0306Ie12.getContext()).g();
                    C0534ct.g(interfaceC0306Ie12.getContext()).h();
                    return;
                } catch (IOException e6) {
                    A1.r.f67A.g.i("DefaultGmsgHandlers.ResetPaid", e6);
                    return;
                }
            case 15:
                InterfaceC0306Ie interfaceC0306Ie13 = (InterfaceC0306Ie) obj;
                try {
                    String str19 = (String) map.get("enabled");
                    if (!L.Q("true", str19) && !L.Q("false", str19)) {
                        return;
                    }
                    C0534ct.g(interfaceC0306Ie13.getContext()).f11263f.c(Boolean.valueOf(Boolean.parseBoolean(str19)), "paidv2_user_option");
                    return;
                } catch (IOException e7) {
                    A1.r.f67A.g.i("DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled", e7);
                    return;
                }
            case 16:
                InterfaceC0306Ie interfaceC0306Ie14 = (InterfaceC0306Ie) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject((String) map.get("args"));
                    Iterator<String> keys = jSONObject3.keys();
                    SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(interfaceC0306Ie14.getContext()).edit();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Object obj3 = jSONObject3.get(next);
                        if (obj3 instanceof Integer) {
                            edit.putInt(next, ((Integer) obj3).intValue());
                        } else if (obj3 instanceof Long) {
                            edit.putLong(next, ((Long) obj3).longValue());
                        } else if (obj3 instanceof Double) {
                            edit.putFloat(next, ((Double) obj3).floatValue());
                        } else if (obj3 instanceof Float) {
                            edit.putFloat(next, ((Float) obj3).floatValue());
                        } else if (obj3 instanceof Boolean) {
                            edit.putBoolean(next, ((Boolean) obj3).booleanValue());
                        } else if (obj3 instanceof String) {
                            edit.putString(next, (String) obj3);
                        }
                    }
                    edit.apply();
                    return;
                } catch (JSONException e8) {
                    A1.r.f67A.g.i("GMSG write local storage KV pairs handler", e8);
                    return;
                }
            case 17:
                InterfaceC0306Ie interfaceC0306Ie15 = (InterfaceC0306Ie) obj;
                try {
                    JSONArray jSONArray2 = new JSONArray((String) map.get("args"));
                    SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(interfaceC0306Ie15.getContext()).edit();
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        edit2.remove(jSONArray2.getString(i12));
                    }
                    edit2.apply();
                    return;
                } catch (JSONException e9) {
                    A1.r.f67A.g.i("GMSG clear local storage keys handler", e9);
                    return;
                }
            case 18:
                InterfaceC0306Ie interfaceC0306Ie16 = (InterfaceC0306Ie) obj;
                if (interfaceC0306Ie16.A() != null) {
                    ((Zp) interfaceC0306Ie16.A()).G3(3);
                }
                D1.b Z5 = interfaceC0306Ie16.Z();
                if (Z5 != null) {
                    Z5.b();
                    return;
                }
                D1.b G4 = interfaceC0306Ie16.G();
                if (G4 != null) {
                    G4.b();
                    return;
                } else {
                    E1.k.h("A GMSG tried to close something that wasn't an overlay.");
                    return;
                }
            case 19:
                ((InterfaceC0306Ie) obj).N0("1".equals(map.get("custom_close")));
                return;
            case 20:
                E1.k.g("Received log message: ".concat(String.valueOf((String) map.get("string"))));
                return;
            case C0898l7.zzm /* 21 */:
                InterfaceC1075p8 R7 = ((InterfaceC0306Ie) obj).R();
                if (R7 != null) {
                    R7.f();
                    return;
                }
                return;
            case 22:
                ((InterfaceC0306Ie) obj).D(!Boolean.parseBoolean((String) map.get("disabled")));
                return;
            case 23:
                InterfaceC0306Ie interfaceC0306Ie17 = (InterfaceC0306Ie) obj;
                String str20 = (String) map.get("action");
                if ("pause".equals(str20)) {
                    interfaceC0306Ie17.B();
                    return;
                } else {
                    if ("resume".equals(str20)) {
                        interfaceC0306Ie17.j();
                        return;
                    }
                    return;
                }
            case 24:
                a(obj, map);
                return;
            case 25:
                InterfaceC0306Ie interfaceC0306Ie18 = (InterfaceC0306Ie) obj;
                if (map.keySet().contains("start")) {
                    interfaceC0306Ie18.H0(true);
                }
                if (map.keySet().contains("stop")) {
                    interfaceC0306Ie18.H0(false);
                    return;
                }
                return;
            case 26:
                InterfaceC0306Ie interfaceC0306Ie19 = (InterfaceC0306Ie) obj;
                BinderC0378Ue u4 = interfaceC0306Ie19.u();
                if (u4 == null) {
                    try {
                        BinderC0378Ue binderC0378Ue = new BinderC0378Ue(interfaceC0306Ie19, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                        interfaceC0306Ie19.v(binderC0378Ue);
                        u4 = binderC0378Ue;
                    } catch (NullPointerException e10) {
                        e = e10;
                        E1.k.f();
                        A1.r.f67A.g.i("VideoMetaGmsgHandler.onGmsg", e);
                        return;
                    } catch (NumberFormatException e11) {
                        e = e11;
                        E1.k.f();
                        A1.r.f67A.g.i("VideoMetaGmsgHandler.onGmsg", e);
                        return;
                    }
                }
                float parseFloat2 = Float.parseFloat((String) map.get("duration"));
                boolean equals = "1".equals(map.get("muted"));
                float parseFloat3 = Float.parseFloat((String) map.get("currentTime"));
                int parseInt4 = Integer.parseInt((String) map.get("playbackState"));
                if (parseInt4 >= 0 && parseInt4 <= 3) {
                    i7 = parseInt4;
                }
                String str21 = (String) map.get("aspectRatio");
                if (TextUtils.isEmpty(str21)) {
                    parseFloat = 0.0f;
                } else {
                    parseFloat = Float.parseFloat(str21);
                }
                if (E1.k.j(3)) {
                    E1.k.d("Video Meta GMSG: currentTime : " + parseFloat3 + " , duration : " + parseFloat2 + " , isMuted : " + equals + " , playbackState : " + i7 + " , aspectRatio : " + str21);
                }
                u4.H3(parseFloat3, parseFloat2, i7, equals, parseFloat);
                return;
            case 27:
                b(obj, map);
                return;
            default:
                E1.k.d("Show native ad policy validator overlay.");
                ((InterfaceC0306Ie) obj).L().setVisibility(0);
                return;
        }
    }
}
