package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.ext.SdkExtensions;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.view.Window;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.logging.Logger;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.td, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1262td implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f14296k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f14297l;

    public /* synthetic */ CallableC1262td(int i6, Object obj) {
        this.f14296k = i6;
        this.f14297l = obj;
    }

    private final Object a() {
        int i6 = 0;
        Po po = (Po) this.f14297l;
        po.getClass();
        String str = null;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.v6)).booleanValue() && "requester_type_2".equals(com.bumptech.glide.d.n0(po.f9780c.f8777d))) {
            C1208sA c1208sA = AbstractC1296uA.f14710l;
            C1252tA c1252tA = new C1252tA();
            try {
                Hz hz = (Hz) Bt.c(Ct.f(Rx.f10035b.a())).f7414b;
                try {
                    int a6 = hz.a(null);
                    Logger logger = AA.f7166m;
                    if (a6 > 4096) {
                        a6 = 4096;
                    }
                    C1516zA c1516zA = new C1516zA(c1252tA, a6);
                    hz.t(c1516zA);
                    if (c1516zA.f15757q > 0) {
                        c1516zA.s0();
                    }
                    c1252tA.close();
                } catch (Throwable th) {
                    c1252tA.close();
                    throw th;
                }
            } catch (IOException | GeneralSecurityException e) {
                com.google.android.gms.ads.internal.util.E.k("Failed to generate key".concat(e.toString()));
                A1.r.f67A.g.i("CryptoUtils.generateKey", e);
            }
            str = Base64.encodeToString(c1252tA.a().c(), 11);
            synchronized (c1252tA) {
                c1252tA.f14227l.clear();
                c1252tA.f14228m = 0;
                c1252tA.f14230o = 0;
            }
        }
        return new Qo(str, i6);
    }

    private final Object b() {
        B1.r rVar;
        String str;
        boolean z5;
        No no = (No) this.f14297l;
        Pl pl = (Pl) no.f9499c;
        synchronized (pl) {
            C1161r7 c1161r7 = AbstractC1293u7.Y7;
            rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && pl.f()) {
                long j6 = pl.f9762q;
                A1.r.f67A.f75j.getClass();
                if (j6 < System.currentTimeMillis() / 1000) {
                    pl.f9760o = "{}";
                    pl.f9762q = Long.MAX_VALUE;
                    str = "";
                } else if (!pl.f9760o.equals("{}")) {
                    str = pl.f9760o;
                }
            }
            str = "";
        }
        boolean g = pl.g();
        boolean j7 = A1.r.f67A.f78m.j();
        Pl pl2 = (Pl) no.f9499c;
        boolean z6 = false;
        if (pl2.f9761p != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (pl2.f9768w < ((Long) rVar.f444c.a(AbstractC1293u7.t8)).longValue()) {
            z6 = true;
        }
        return new C1143qp(str, g, j7, z5, z6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14436E2)).booleanValue() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        r9 = com.google.android.gms.internal.ads.C0491bt.f(r0);
        r12 = ((java.lang.Long) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14508R2)).longValue();
        r14 = A1.r.f67A.g.d().r();
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008b, code lost:
    
        monitor-enter(com.google.android.gms.internal.ads.C0491bt.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008e, code lost:
    
        r5 = r9.a(null, null, r12, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
    
        monitor-exit(com.google.android.gms.internal.ads.C0491bt.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
    
        if (((java.lang.Boolean) r6.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14442F2)).booleanValue() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00eb, code lost:
    
        r0 = com.google.android.gms.internal.ads.C0534ct.g(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0103, code lost:
    
        if (((E1.a) r1.e).f1052m < ((java.lang.Integer) r6.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14486N2)).intValue()) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0105, code lost:
    
        r3 = r0.f(((java.lang.Long) r6.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14514S2)).longValue(), A1.r.f67A.g.d().r());
        r5 = ((android.content.SharedPreferences) r0.f11263f.f12062l).getBoolean("paidv2_publisher_option", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0131, code lost:
    
        r7 = ((android.content.SharedPreferences) r0.f11263f.f12062l).getBoolean("paidv2_user_option", true);
        r6 = r5;
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0130, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        if (((java.lang.Boolean) r6.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14452H2)).booleanValue() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0064, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14447G2)).booleanValue() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Uo uo = (Uo) this.f14297l;
        uo.getClass();
        try {
            Context context = (Context) uo.f10471d;
            boolean b2 = ((Iq) uo.f10470c).b();
            A1.e eVar = new A1.e(6);
            A1.e eVar2 = new A1.e(6);
            if (b2) {
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14458I2)).booleanValue()) {
                    return new C1406wp(true);
                }
            }
            if (!b2) {
            }
            if (b2) {
            }
            C1161r7 c1161r7 = AbstractC1293u7.f14491O2;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                if (((E1.a) uo.e).f1052m < ((Integer) rVar.f444c.a(AbstractC1293u7.f14486N2)).intValue()) {
                    C0534ct.g(context).h();
                }
            }
            if (!b2) {
            }
            if (b2) {
            }
            A1.e eVar3 = eVar2;
            boolean z5 = true;
            boolean z6 = true;
            return new C1406wp(eVar, eVar3, z5, z6, b2);
        } catch (IOException e) {
            A1.r.f67A.g.i("PerAppIdSignal", e);
            return new C1406wp(((Iq) uo.f10470c).b());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:16|(3:18|(1:21)|22)|23|(22:83|84|(1:86)|88|26|27|28|(18:30|31|32|33|34|35|(3:38|(3:41|(11:44|45|46|(1:72)(1:50)|51|(8:63|64|(1:68)|70|(1:56)(1:62)|(1:58)(1:61)|59|60)(1:53)|54|(0)(0)|(0)(0)|59|60)(1:43)|39)|73)|74|46|(1:48)|72|51|(0)(0)|54|(0)(0)|(0)(0)|59|60)|79|35|(3:38|(1:39)|73)|74|46|(0)|72|51|(0)(0)|54|(0)(0)|(0)(0)|59|60)|25|26|27|28|(0)|79|35|(0)|74|46|(0)|72|51|(0)(0)|54|(0)(0)|(0)(0)|59|60) */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x036c, code lost:
    
        if (r0.contains("banner") == false) goto L149;
     */
    /* JADX WARN: Incorrect condition in loop: B:20:0x00db */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0138 A[Catch: Exception -> 0x0154, TRY_LEAVE, TryCatch #7 {Exception -> 0x0154, blocks: (B:28:0x012c, B:30:0x0138), top: B:27:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:304:0x06ec -> B:292:0x06f8). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        long j6;
        boolean z5;
        int i6;
        int i7;
        int extensionVersion;
        int extensionVersion2;
        int i8;
        int i9;
        boolean z6;
        int intExtra;
        boolean z7;
        int intExtra2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str;
        String str2;
        String string;
        Bundle bundle;
        Integer num;
        Boolean bool;
        boolean z8;
        FrameLayout frameLayout;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Long l2;
        String str8;
        boolean z9;
        int i10;
        ActivityInfo activityInfo;
        String str9;
        String str10;
        List<ResolveInfo> queryIntentActivities;
        boolean z10;
        C1161r7 c1161r7;
        B1.r rVar;
        boolean z11;
        String str11;
        String string2;
        boolean z12;
        boolean z13;
        int i11;
        PackageInfo e;
        LocaleList localeList;
        int size;
        Locale locale;
        int i12;
        boolean z14;
        int i13;
        int i14;
        int i15 = -1;
        int i16 = 2;
        String str12 = null;
        int i17 = 1;
        int i18 = 0;
        switch (this.f14296k) {
            case 0:
                Context context = ((C1394wd) this.f14297l).e;
                int i19 = AbstractC1173rc.f13958a;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                ArrayList arrayList = new ArrayList();
                try {
                    PackageInfo e4 = c2.b.a(context).e(4096, context.getApplicationInfo().packageName);
                    if (e4.requestedPermissions != null && e4.requestedPermissionsFlags != null) {
                        while (true) {
                            String[] strArr = e4.requestedPermissions;
                            if (i18 < strArr.length) {
                                if ((e4.requestedPermissionsFlags[i18] & 2) != 0) {
                                    arrayList.add(strArr[i18]);
                                }
                                i18++;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                return arrayList;
            case 1:
                C0782ie c0782ie = (C0782ie) this.f14297l;
                return Boolean.valueOf(c0782ie.f12507m.s(c0782ie.f12508n, c0782ie.f12509o, c0782ie));
            case 2:
                C1483ye c1483ye = (C1483ye) this.f14297l;
                c1483ye.getClass();
                C0679g6 c0679g6 = A1.r.f67A.f74i;
                C0809j6 c0809j6 = c1483ye.f15558w;
                synchronized (c0679g6.f12240m) {
                    try {
                        j6 = -2;
                        if (((C0853k6) c0679g6.f12243p) != null) {
                            if (((C0767i6) c0679g6.f12241n).C()) {
                                try {
                                    C0853k6 c0853k6 = (C0853k6) c0679g6.f12243p;
                                    Parcel Q5 = c0853k6.Q();
                                    AbstractC1467y5.c(Q5, c0809j6);
                                    Parcel f0 = c0853k6.f0(Q5, 3);
                                    long readLong = f0.readLong();
                                    f0.recycle();
                                    j6 = readLong;
                                } catch (RemoteException unused2) {
                                    E1.k.f();
                                }
                            }
                        }
                    } finally {
                    }
                }
                return Long.valueOf(j6);
            case 3:
                CookieManager cookieManager = (CookieManager) this.f14297l;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14440F0));
            case 4:
                return ((Gm) this.f14297l).getWritableDatabase();
            case 5:
                return ((Qm) this.f14297l).getWritableDatabase();
            case 6:
                return a();
            case 7:
                Uo uo = (Uo) this.f14297l;
                uo.getClass();
                List<String> asList = Arrays.asList(((String) B1.r.f441d.f444c.a(AbstractC1293u7.h1)).split(";"));
                Bundle bundle2 = new Bundle();
                for (String str13 : asList) {
                    try {
                        Rq b2 = ((Yk) uo.f10470c).b(str13, new JSONObject());
                        b2.a();
                        boolean z15 = ((El) uo.f10471d).f7909b;
                        Bundle bundle3 = new Bundle();
                        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ia)).booleanValue();
                        InterfaceC0261Ca interfaceC0261Ca = b2.f10023a;
                        if (!booleanValue || z15) {
                            try {
                                C0909lb o5 = interfaceC0261Ca.o();
                                if (o5 != null) {
                                    try {
                                        bundle3.putString("sdk_version", o5.toString());
                                    } catch (Kq unused3) {
                                    }
                                }
                            } catch (Throwable th) {
                                throw new Exception(th);
                                break;
                            }
                        }
                        try {
                            C0909lb l5 = interfaceC0261Ca.l();
                            if (l5 != null) {
                                try {
                                    bundle3.putString("adapter_version", l5.toString());
                                } catch (Kq unused4) {
                                }
                            }
                            bundle2.putBundle(str13, bundle3);
                        } catch (Throwable th2) {
                            throw new Exception(th2);
                            break;
                        }
                    } catch (Kq unused5) {
                    }
                }
                Xo xo = new Xo(0, bundle2);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ia)).booleanValue()) {
                    ((Yo) uo.e).f11081b = xo;
                }
                return xo;
            case 8:
                ContentResolver contentResolver = (ContentResolver) this.f14297l;
                String string3 = Settings.Secure.getString(contentResolver, "advertising_id");
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new C0443ap(i18, string3, z5);
            case 9:
                Uo uo2 = (Uo) this.f14297l;
                return new C0487bp(((Iq) uo2.f10470c).f8781j, (E1.a) uo2.f10471d, ((C1482yd) uo2.e).g);
            case 10:
                E1.a aVar = (E1.a) ((No) this.f14297l).f9499c;
                C1161r7 c1161r72 = AbstractC1293u7.d9;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = B1.r.f441d.f444c;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                    try {
                        i7 = Build.VERSION.SDK_INT;
                    } catch (Exception e6) {
                        A1.r.f67A.g.i("AdUtil.getAdServicesExtensionVersion", e6);
                    }
                    if (i7 >= 30) {
                        extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                        if (extensionVersion2 > 3) {
                            i6 = SdkExtensions.getExtensionVersion(1000000);
                            return new C0705gp(Integer.valueOf(i6), 0);
                        }
                    }
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.g9)).booleanValue() && aVar.f1052m >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f9)).intValue() && i7 >= 31) {
                        extensionVersion = SdkExtensions.getExtensionVersion(31);
                        if (extensionVersion >= 9) {
                            i6 = SdkExtensions.getExtensionVersion(31);
                            return new C0705gp(Integer.valueOf(i6), 0);
                        }
                    }
                    i6 = 0;
                    return new C0705gp(Integer.valueOf(i6), 0);
                }
                return new C0705gp(null, 0);
            case 11:
                AudioManager audioManager = (AudioManager) ((Zo) this.f14297l).f11234c.getSystemService("audio");
                int mode = audioManager.getMode();
                boolean isMusicActive = audioManager.isMusicActive();
                boolean isSpeakerphoneOn = audioManager.isSpeakerphoneOn();
                int streamVolume = audioManager.getStreamVolume(3);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.X9)).booleanValue()) {
                    i8 = A1.r.f67A.e.z(audioManager);
                    i9 = audioManager.getStreamMaxVolume(3);
                } else {
                    i8 = -1;
                    i9 = -1;
                }
                int ringerMode = audioManager.getRingerMode();
                int streamVolume2 = audioManager.getStreamVolume(2);
                A1.r rVar2 = A1.r.f67A;
                return new C0749hp(mode, isMusicActive, isSpeakerphoneOn, streamVolume, i8, i9, ringerMode, streamVolume2, rVar2.f73h.a(), rVar2.f73h.d());
            case 12:
                Zo zo = (Zo) this.f14297l;
                zo.getClass();
                double d6 = -1.0d;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ya)).booleanValue()) {
                    BatteryManager batteryManager = (BatteryManager) zo.f11234c.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        d6 = batteryManager.getIntProperty(4) / 100.0d;
                    }
                    if (Build.VERSION.SDK_INT >= 23 && batteryManager != null) {
                        z7 = batteryManager.isCharging();
                        return new C0792ip(d6, z7);
                    }
                    Intent a6 = zo.a();
                    if (a6 == null || ((intExtra2 = a6.getIntExtra("status", -1)) != 2 && intExtra2 != 5)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                } else {
                    Intent a7 = zo.a();
                    if (a7 == null || ((intExtra = a7.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (a7 != null) {
                        d6 = a7.getIntExtra("level", -1) / a7.getIntExtra("scale", -1);
                    }
                }
                z7 = z6;
                return new C0792ip(d6, z7);
            case 13:
                Uo uo3 = (Uo) this.f14297l;
                Iq iq = (Iq) uo3.f10470c;
                C0439al c0439al = (C0439al) uo3.f10471d;
                c0439al.getClass();
                C1161r7 c1161r73 = AbstractC1293u7.f14437E3;
                B1.r rVar3 = B1.r.f441d;
                if (((Boolean) rVar3.f444c.a(c1161r73)).booleanValue() && (str = iq.f8778f) != null && (str2 = (String) uo3.e) != null) {
                    if (!c0439al.f11353d) {
                        c0439al.a();
                    }
                    Map map = (Map) c0439al.f11350a.get(str2);
                    if (map != null) {
                        JSONObject jSONObject3 = (JSONObject) map.get(str);
                        if (jSONObject3 != null) {
                            jSONObject = jSONObject3;
                        } else {
                            String k5 = L.k(c0439al.e, str, str2);
                            if (k5 != null) {
                                jSONObject = (JSONObject) map.get(k5);
                            }
                        }
                        if (((Boolean) rVar3.f444c.a(AbstractC1293u7.f14443F3)).booleanValue()) {
                            jSONObject2 = null;
                        } else {
                            jSONObject2 = c0439al.f11351b;
                        }
                        return new C0617ep(1, jSONObject, jSONObject2);
                    }
                }
                jSONObject = null;
                if (((Boolean) rVar3.f444c.a(AbstractC1293u7.f14443F3)).booleanValue()) {
                }
                return new C0617ep(1, jSONObject, jSONObject2);
            case 14:
                Zo zo2 = (Zo) this.f14297l;
                zo2.getClass();
                com.google.android.gms.ads.internal.util.J j8 = A1.r.f67A.f70c;
                C1161r7 c1161r74 = AbstractC1293u7.u5;
                B1.r rVar4 = B1.r.f441d;
                boolean booleanValue2 = ((Boolean) rVar4.f444c.a(c1161r74)).booleanValue();
                Context context2 = zo2.f11234c;
                String str14 = "";
                if (!booleanValue2) {
                    string = "";
                } else {
                    string = context2.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
                }
                C1161r7 c1161r75 = AbstractC1293u7.w5;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t72 = rVar4.f444c;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(c1161r75)).booleanValue()) {
                    str14 = context2.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "");
                }
                if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.v5)).booleanValue()) {
                    bundle = null;
                } else {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
                    bundle = new Bundle();
                    if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                        bundle.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
                    }
                    String[] strArr2 = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
                    while (i18 < 4) {
                        String str15 = strArr2[i18];
                        if (defaultSharedPreferences.contains(str15)) {
                            bundle.putString(str15, defaultSharedPreferences.getString(str15, null));
                        }
                        i18++;
                    }
                }
                return new Mo(string, str14, bundle, 1);
            case 15:
                Zo zo3 = (Zo) this.f14297l;
                zo3.getClass();
                com.google.android.gms.ads.internal.util.J j9 = A1.r.f67A.f70c;
                Object systemService = zo3.f11234c.getSystemService("display");
                if (systemService instanceof DisplayManager) {
                    num = Integer.valueOf(((DisplayManager) systemService).getDisplays().length);
                } else {
                    num = null;
                }
                return new C0705gp(num, 1);
            case 16:
                return new Jo(2, "requester_type_2".equals(com.bumptech.glide.d.n0(((Po) this.f14297l).f9780c.f8777d)));
            case 17:
                Uo uo4 = (Uo) this.f14297l;
                uo4.getClass();
                C1161r7 c1161r76 = AbstractC1293u7.l5;
                B1.r rVar5 = B1.r.f441d;
                boolean booleanValue3 = ((Boolean) rVar5.f444c.a(c1161r76)).booleanValue();
                Set set = (Set) uo4.e;
                if (booleanValue3 && (frameLayout = (FrameLayout) uo4.f10470c) != null && set.contains("banner")) {
                    return new C1099pp(Boolean.valueOf(frameLayout.isHardwareAccelerated()), 0);
                }
                if (((Boolean) rVar5.f444c.a(AbstractC1293u7.m5)).booleanValue() && set.contains("native")) {
                    Context context3 = (Context) uo4.f10471d;
                    if (context3 instanceof Activity) {
                        Activity activity = (Activity) context3;
                        Window window = activity.getWindow();
                        if (window != null && (window.getAttributes().flags & 16777216) != 0) {
                            bool = Boolean.TRUE;
                        } else {
                            try {
                                if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                bool = Boolean.valueOf(z8);
                            } catch (PackageManager.NameNotFoundException unused6) {
                                bool = null;
                            }
                        }
                        return new C1099pp(bool, 0);
                    }
                }
                return new C1099pp(null, 0);
            case 18:
                return b();
            case 19:
                Uo uo5 = (Uo) this.f14297l;
                ArrayList arrayList2 = ((Iq) uo5.f10470c).g;
                if (arrayList2 == null) {
                    return new So(2);
                }
                if (arrayList2.isEmpty()) {
                    return new So(3);
                }
                return new C0617ep(i16, uo5, arrayList2);
            case 20:
                No no = (No) this.f14297l;
                no.getClass();
                C1161r7 c1161r77 = AbstractC1293u7.f14707z4;
                B1.r rVar6 = B1.r.f441d;
                if (((Boolean) rVar6.f444c.a(c1161r77)).booleanValue()) {
                    C1161r7 c1161r78 = AbstractC1293u7.f14465J4;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t73 = rVar6.f444c;
                    if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(c1161r78)).booleanValue()) {
                        Set set2 = (Set) no.f9499c;
                        if (!set2.contains("rewarded")) {
                            if (!set2.contains("interstitial")) {
                                if (!set2.contains("native")) {
                                    break;
                                }
                            }
                        }
                    }
                    A1.r.f67A.f87v.getClass();
                    if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(c1161r77)).booleanValue()) {
                        str3 = null;
                    } else {
                        str3 = "a.1.4.10-google_20240110";
                    }
                    return new Qo(str3, i16);
                }
                return new Qo(null, i16);
            case C0898l7.zzm /* 21 */:
                return c();
            case 22:
                To to = (To) this.f14297l;
                C0562dd c0562dd = (C0562dd) to.f10339b;
                Context context4 = (Context) to.f10341d;
                if (!c0562dd.g(context4)) {
                    return new Cp(null, null, null, null, null);
                }
                String c6 = c0562dd.c(context4);
                if (c6 == null) {
                    str4 = "";
                } else {
                    str4 = c6;
                }
                String b6 = c0562dd.b(context4);
                if (b6 == null) {
                    str5 = "";
                } else {
                    str5 = b6;
                }
                String a8 = c0562dd.a(context4);
                if (a8 == null) {
                    str6 = "";
                } else {
                    str6 = a8;
                }
                if (true != c0562dd.g(context4)) {
                    str7 = null;
                } else {
                    str7 = "fa";
                }
                if ("TIME_OUT".equals(str5)) {
                    l2 = (Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14558a0);
                } else {
                    l2 = null;
                }
                if (str7 == null) {
                    str8 = "";
                } else {
                    str8 = str7;
                }
                return new Cp(str4, str5, str6, str8, l2);
            case 23:
                Uo uo6 = (Uo) this.f14297l;
                Context context5 = (Context) uo6.f10471d;
                boolean f6 = c2.b.a(context5).f();
                com.google.android.gms.ads.internal.util.J j10 = A1.r.f67A.f70c;
                boolean d7 = com.google.android.gms.ads.internal.util.J.d(context5);
                String str16 = ((E1.a) uo6.f10470c).f1050k;
                int myUid = Process.myUid();
                if (myUid != 0 && myUid != 1000) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                ApplicationInfo applicationInfo = context5.getApplicationInfo();
                if (applicationInfo == null) {
                    i10 = 0;
                } else {
                    i10 = applicationInfo.targetSdkVersion;
                }
                return new Dp(f6, d7, str16, z9, i10, e2.d.d(context5, ModuleDescriptor.MODULE_ID, false), e2.d.a(context5, ModuleDescriptor.MODULE_ID), (String) uo6.e);
            case 24:
                Zo zo4 = (Zo) this.f14297l;
                zo4.getClass();
                Bundle V5 = e5.b.V(zo4.f11234c, (String) B1.r.f441d.f444c.a(AbstractC1293u7.x5));
                if (V5.isEmpty()) {
                    return null;
                }
                return new Xo(4, V5);
            case 25:
                Context context6 = ((Zo) this.f14297l).f11234c;
                return new Ip(K.T(context6, "init_without_write"), K.T(context6, "crash_without_write"));
            case 26:
                Context context7 = ((Zo) this.f14297l).f11234c;
                PackageManager packageManager = context7.getPackageManager();
                Locale locale2 = Locale.getDefault();
                ResolveInfo resolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), 65536);
                ResolveInfo resolveActivity2 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), 65536);
                String country = locale2.getCountry();
                com.google.android.gms.ads.internal.util.J j11 = A1.r.f67A.f70c;
                E1.f fVar = C0035p.f435f.f436a;
                boolean l6 = E1.f.l();
                boolean g = a2.b.g(context7);
                boolean j12 = a2.b.j(context7);
                String language = locale2.getLanguage();
                ArrayList arrayList3 = new ArrayList();
                if (Build.VERSION.SDK_INT >= 24) {
                    localeList = LocaleList.getDefault();
                    for (int i20 = 0; i20 < size; i20++) {
                        locale = localeList.get(i20);
                        arrayList3.add(locale.getLanguage());
                    }
                    break;
                }
                ResolveInfo resolveActivity3 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), 65536);
                if (resolveActivity3 != null && (activityInfo = resolveActivity3.activityInfo) != null) {
                    try {
                        PackageInfo e7 = c2.b.a(context7).e(0, activityInfo.packageName);
                        if (e7 != null) {
                            str12 = e7.versionCode + "." + activityInfo.packageName;
                        }
                    } catch (PackageManager.NameNotFoundException unused7) {
                    }
                    str9 = null;
                    e = c2.b.a(context7).e(128, "com.android.vending");
                    if (e != null) {
                        try {
                            str10 = e.versionCode + "." + e.packageName;
                            i17 = 1;
                        } catch (Exception unused8) {
                            i17 = 1;
                            str10 = null;
                            String str17 = Build.FINGERPRINT;
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                            ResolveInfo resolveActivity4 = packageManager.resolveActivity(intent, 0);
                            queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
                            if (queryIntentActivities != null) {
                            }
                            z10 = false;
                            com.google.android.gms.ads.internal.util.J j13 = A1.r.f67A.f70c;
                            long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                            c1161r7 = AbstractC1293u7.sa;
                            rVar = B1.r.f441d;
                            if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            }
                            z11 = false;
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.wa)).booleanValue()) {
                            }
                            str11 = string2;
                            if (resolveActivity2 == null) {
                            }
                            if (resolveActivity == null) {
                            }
                            String str18 = Build.MODEL;
                            return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes, z11, str11, Build.VERSION.SDK_INT);
                        }
                        String str172 = Build.FINGERPRINT;
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                        ResolveInfo resolveActivity42 = packageManager.resolveActivity(intent2, 0);
                        queryIntentActivities = packageManager.queryIntentActivities(intent2, 65536);
                        if (queryIntentActivities != null && resolveActivity42 != null) {
                            for (i11 = 0; i11 < queryIntentActivities.size(); i11 += i17) {
                                if (resolveActivity42.activityInfo.name.equals(queryIntentActivities.get(i11).activityInfo.name)) {
                                    z10 = resolveActivity42.activityInfo.packageName.equals(At.g(context7));
                                    com.google.android.gms.ads.internal.util.J j132 = A1.r.f67A.f70c;
                                    long availableBytes2 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                                    c1161r7 = AbstractC1293u7.sa;
                                    rVar = B1.r.f441d;
                                    if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && com.google.android.gms.ads.internal.util.J.b(context7)) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.wa)).booleanValue()) {
                                        try {
                                            Bundle bundle4 = c2.b.a(context7).b(128, context7.getPackageName()).metaData;
                                            if (bundle4 != null && bundle4.containsKey("com.google.unity.ads.UNITY_VERSION")) {
                                                string2 = bundle4.getString("com.google.unity.ads.UNITY_VERSION");
                                            }
                                        } catch (PackageManager.NameNotFoundException unused9) {
                                        }
                                        str11 = null;
                                        if (resolveActivity2 == null) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (resolveActivity == null) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        String str182 = Build.MODEL;
                                        return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes2, z11, str11, Build.VERSION.SDK_INT);
                                    }
                                    string2 = "";
                                    str11 = string2;
                                    if (resolveActivity2 == null) {
                                    }
                                    if (resolveActivity == null) {
                                    }
                                    String str1822 = Build.MODEL;
                                    return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes2, z11, str11, Build.VERSION.SDK_INT);
                                }
                            }
                        }
                        z10 = false;
                        com.google.android.gms.ads.internal.util.J j1322 = A1.r.f67A.f70c;
                        long availableBytes22 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                        c1161r7 = AbstractC1293u7.sa;
                        rVar = B1.r.f441d;
                        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        }
                        z11 = false;
                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.wa)).booleanValue()) {
                        }
                        str11 = string2;
                        if (resolveActivity2 == null) {
                        }
                        if (resolveActivity == null) {
                        }
                        String str18222 = Build.MODEL;
                        return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes22, z11, str11, Build.VERSION.SDK_INT);
                    }
                    str10 = null;
                    String str1722 = Build.FINGERPRINT;
                    Intent intent22 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                    ResolveInfo resolveActivity422 = packageManager.resolveActivity(intent22, 0);
                    queryIntentActivities = packageManager.queryIntentActivities(intent22, 65536);
                    if (queryIntentActivities != null) {
                        while (i11 < queryIntentActivities.size()) {
                        }
                    }
                    z10 = false;
                    com.google.android.gms.ads.internal.util.J j13222 = A1.r.f67A.f70c;
                    long availableBytes222 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                    c1161r7 = AbstractC1293u7.sa;
                    rVar = B1.r.f441d;
                    if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    }
                    z11 = false;
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.wa)).booleanValue()) {
                    }
                    str11 = string2;
                    if (resolveActivity2 == null) {
                    }
                    if (resolveActivity == null) {
                    }
                    String str182222 = Build.MODEL;
                    return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes222, z11, str11, Build.VERSION.SDK_INT);
                }
                str9 = str12;
                e = c2.b.a(context7).e(128, "com.android.vending");
                if (e != null) {
                }
                str10 = null;
                String str17222 = Build.FINGERPRINT;
                Intent intent222 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                ResolveInfo resolveActivity4222 = packageManager.resolveActivity(intent222, 0);
                queryIntentActivities = packageManager.queryIntentActivities(intent222, 65536);
                if (queryIntentActivities != null) {
                }
                z10 = false;
                com.google.android.gms.ads.internal.util.J j132222 = A1.r.f67A.f70c;
                long availableBytes2222 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                c1161r7 = AbstractC1293u7.sa;
                rVar = B1.r.f441d;
                if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                }
                z11 = false;
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.wa)).booleanValue()) {
                }
                str11 = string2;
                if (resolveActivity2 == null) {
                }
                if (resolveActivity == null) {
                }
                String str1822222 = Build.MODEL;
                return new Jp(z13, z12, country, l6, g, j12, language, arrayList3, str9, str10, z10, availableBytes2222, z11, str11, Build.VERSION.SDK_INT);
            case 27:
                Context context8 = ((Zo) this.f14297l).f11234c;
                TelephonyManager telephonyManager = (TelephonyManager) context8.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                int phoneType = telephonyManager.getPhoneType();
                A1.r rVar7 = A1.r.f67A;
                com.google.android.gms.ads.internal.util.J j14 = rVar7.f70c;
                if (com.google.android.gms.ads.internal.util.J.a(context8, "android.permission.ACCESS_NETWORK_STATE")) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context8.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        int ordinal = activeNetworkInfo.getDetailedState().ordinal();
                        i14 = type;
                        i15 = ordinal;
                    } else {
                        i14 = -1;
                    }
                    i13 = i15;
                    i12 = i14;
                    z14 = connectivityManager.isActiveNetworkMetered();
                } else {
                    i12 = -2;
                    z14 = false;
                    i13 = -1;
                }
                return new Lp(networkOperator, i12, rVar7.e.B(context8), phoneType, z14, i13);
            default:
                String str19 = (String) ((Tv) this.f14297l).f10355k;
                Tv tv = Tv.f10353l;
                return new C1450xp(i17, str19, str12);
        }
    }

    public /* synthetic */ CallableC1262td(Tv tv) {
        this.f14296k = 28;
        Tv tv2 = Tv.f10353l;
        this.f14297l = tv;
    }
}
