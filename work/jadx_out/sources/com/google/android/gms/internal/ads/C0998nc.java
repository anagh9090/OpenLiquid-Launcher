package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.nc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0998nc {

    /* renamed from: a, reason: collision with root package name */
    public int f13252a;

    /* renamed from: b, reason: collision with root package name */
    public int f13253b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13254c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13255d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13256f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f13257h;

    /* renamed from: i, reason: collision with root package name */
    public final String f13258i;

    /* renamed from: j, reason: collision with root package name */
    public final String f13259j;

    /* renamed from: k, reason: collision with root package name */
    public final float f13260k;

    /* renamed from: l, reason: collision with root package name */
    public final int f13261l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13262m;

    /* renamed from: n, reason: collision with root package name */
    public final String f13263n;

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(1:3)(1:34)|4|(1:6)|7|(3:28|29|(7:31|10|11|12|(1:14)|16|(2:20|21)(1:23)))|9|10|11|12|(0)|16|(1:24)(3:18|20|21)) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c A[Catch: Exception -> 0x00b3, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b3, blocks: (B:12:0x008e, B:14:0x009c), top: B:11:0x008e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0998nc(Context context) {
        ActivityInfo activityInfo;
        PackageInfo e;
        String str;
        Resources resources;
        DisplayMetrics displayMetrics;
        PackageInfo e4;
        PackageManager packageManager = context.getPackageManager();
        AbstractC1293u7.a(context);
        c(context);
        e(context);
        d(context);
        Locale locale = Locale.getDefault();
        this.f13254c = b(packageManager, "geo:0,0?q=donuts") != null;
        this.f13255d = b(packageManager, "http://www.google.com") != null;
        this.e = locale.getCountry();
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        E1.f fVar = C0035p.f435f.f436a;
        this.f13256f = E1.f.l();
        this.g = a2.b.g(context);
        this.f13257h = a2.b.j(context);
        this.f13258i = locale.getLanguage();
        ResolveInfo b2 = b(packageManager, "market://details?id=com.google.android.gms.ads");
        String str2 = null;
        if (b2 != null && (activityInfo = b2.activityInfo) != null) {
            try {
                e = c2.b.a(context).e(0, activityInfo.packageName);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (e != null) {
                str = e.versionCode + "." + activityInfo.packageName;
                this.f13259j = str;
                e4 = c2.b.a(context).e(128, "com.android.vending");
                if (e4 != null) {
                    str2 = e4.versionCode + "." + e4.packageName;
                }
                this.f13263n = str2;
                resources = context.getResources();
                if (resources == null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    this.f13260k = displayMetrics.density;
                    this.f13261l = displayMetrics.widthPixels;
                    this.f13262m = displayMetrics.heightPixels;
                }
                return;
            }
        }
        str = null;
        this.f13259j = str;
        e4 = c2.b.a(context).e(128, "com.android.vending");
        if (e4 != null) {
        }
        this.f13263n = str2;
        resources = context.getResources();
        if (resources == null) {
            return;
        }
        this.f13260k = displayMetrics.density;
        this.f13261l = displayMetrics.widthPixels;
        this.f13262m = displayMetrics.heightPixels;
    }

    public static ResolveInfo b(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th) {
            A1.r.f67A.g.i("DeviceInfo.getResolveInfo", th);
            return null;
        }
    }

    public final C1042oc a() {
        return new C1042oc(this.f13254c, this.f13255d, this.e, this.f13256f, this.g, this.f13257h, this.f13258i, this.f13259j, this.f13263n, this.f13252a, this.f13253b, this.f13260k, this.f13261l, this.f13262m);
    }

    public final void c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                audioManager.getMode();
                audioManager.isMusicActive();
                audioManager.isSpeakerphoneOn();
                audioManager.getStreamVolume(3);
                audioManager.getRingerMode();
                audioManager.getStreamVolume(2);
            } catch (Throwable th) {
                A1.r.f67A.g.i("DeviceInfo.gatherAudioInfo", th);
            }
        }
    }

    public final void d(Context context) {
        Intent registerReceiver;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y9)).booleanValue() && Build.VERSION.SDK_INT >= 33) {
            registerReceiver = context.registerReceiver(null, intentFilter, 4);
        } else {
            registerReceiver = context.registerReceiver(null, intentFilter);
        }
        if (registerReceiver != null) {
            registerReceiver.getIntExtra("status", -1);
            registerReceiver.getIntExtra("level", -1);
            registerReceiver.getIntExtra("scale", -1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002a, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.J7)).booleanValue() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        telephonyManager.getNetworkOperator();
        int i6 = 0;
        if (a2.b.f()) {
        }
        i6 = telephonyManager.getNetworkType();
        this.f13253b = i6;
        telephonyManager.getPhoneType();
        this.f13252a = -2;
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        if (com.google.android.gms.ads.internal.util.J.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.f13252a = activeNetworkInfo.getType();
                activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.f13252a = -1;
            }
            connectivityManager.isActiveNetworkMetered();
        }
    }

    public C0998nc(Context context, C1042oc c1042oc) {
        AbstractC1293u7.a(context);
        c(context);
        e(context);
        d(context);
        String str = Build.FINGERPRINT;
        String str2 = Build.DEVICE;
        C7.a(context);
        this.f13254c = c1042oc.f13380a;
        this.f13255d = c1042oc.f13381b;
        this.e = c1042oc.f13382c;
        this.f13256f = c1042oc.f13383d;
        this.g = c1042oc.e;
        this.f13257h = c1042oc.f13384f;
        this.f13258i = c1042oc.g;
        this.f13259j = c1042oc.f13385h;
        this.f13263n = c1042oc.f13386i;
        this.f13260k = c1042oc.f13389l;
        this.f13261l = c1042oc.f13390m;
        this.f13262m = c1042oc.f13391n;
    }
}
