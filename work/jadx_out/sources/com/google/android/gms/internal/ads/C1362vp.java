package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.vp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1362vp implements Gp, Fp {

    /* renamed from: a, reason: collision with root package name */
    public final ApplicationInfo f15045a;

    /* renamed from: b, reason: collision with root package name */
    public final PackageInfo f15046b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f15047c;

    /* renamed from: d, reason: collision with root package name */
    public final C0788il f15048d;

    public C1362vp(ApplicationInfo applicationInfo, PackageInfo packageInfo, Context context, C0788il c0788il) {
        this.f15045a = applicationInfo;
        this.f15046b = packageInfo;
        this.f15047c = context;
        this.f15048d = c0788il;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Integer valueOf;
        InstallSourceInfo installSourceInfo;
        String installingPackageName;
        String initiatingPackageName;
        Context context = this.f15047c;
        Bundle bundle = (Bundle) obj;
        ApplicationInfo applicationInfo = this.f15045a;
        String str = applicationInfo.packageName;
        String str2 = null;
        PackageInfo packageInfo = this.f15046b;
        if (packageInfo == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(packageInfo.versionCode);
        }
        bundle.putString("pn", str);
        C0788il c0788il = this.f15048d;
        if (valueOf != null) {
            bundle.putInt("vc", valueOf.intValue());
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14530V1)).booleanValue()) {
                c0788il.a("vc", valueOf.toString());
            }
        }
        if (packageInfo != null) {
            str2 = packageInfo.versionName;
        }
        if (str2 != null) {
            bundle.putString("vnm", str2);
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14530V1)).booleanValue()) {
                c0788il.a("vn", str2);
            }
        }
        try {
            String str3 = applicationInfo.packageName;
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            Context context2 = c2.b.a(context).f1829l;
            bundle.putString("dl", String.valueOf(context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str3, 0))));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Kb)).booleanValue()) {
                try {
                    installSourceInfo = context.getPackageManager().getInstallSourceInfo(str);
                    if (installSourceInfo != null) {
                        installingPackageName = installSourceInfo.getInstallingPackageName();
                        if (!TextUtils.isEmpty(installingPackageName)) {
                            bundle.putString("ins_pn", installingPackageName);
                        } else {
                            com.google.android.gms.ads.internal.util.E.k("No installing package name found");
                        }
                        initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                        if (!TextUtils.isEmpty(initiatingPackageName)) {
                            bundle.putString("ini_pn", initiatingPackageName);
                        } else {
                            com.google.android.gms.ads.internal.util.E.k("No initiating package name found");
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    A1.r.f67A.g.i("PackageInfoSignalsource.compose", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 29;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        return At.Q(this);
    }
}
