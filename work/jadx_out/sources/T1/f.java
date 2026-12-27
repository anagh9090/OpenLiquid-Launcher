package T1;

import W1.w;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.google.android.renderscript.R;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final int f3188a;

    /* renamed from: b, reason: collision with root package name */
    public static final f f3189b;

    /* JADX WARN: Type inference failed for: r0v2, types: [T1.f, java.lang.Object] */
    static {
        AtomicBoolean atomicBoolean = i.f3192a;
        f3188a = 12451000;
        f3189b = new Object();
    }

    public static int a(Context context) {
        AtomicBoolean atomicBoolean = i.f3192a;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public Intent b(int i6, Context context, String str) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && a2.b.h(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(f3188a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(c2.b.a(context).e(0, context.getPackageName()).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String sb2 = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int c(Context context, int i6) {
        boolean z5;
        PackageInfo packageInfo;
        int i7;
        boolean z6;
        Bundle bundle;
        AtomicBoolean atomicBoolean = i.f3192a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
        }
        boolean z7 = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !i.f3193b.get()) {
            synchronized (w.f3927a) {
                try {
                    if (!w.f3928b) {
                        w.f3928b = true;
                        try {
                            bundle = c2.b.a(context).b(128, context.getPackageName()).metaData;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            w.f3929c = bundle.getInt("com.google.android.gms.version");
                        }
                    }
                } finally {
                }
            }
            int i8 = w.f3929c;
            if (i8 != 0) {
                if (i8 != 12451000) {
                    throw new IllegalStateException("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected " + f3188a + " but found " + i8 + ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                }
            } else {
                throw new GooglePlayServicesMissingManifestValueException();
            }
        }
        if (!a2.b.h(context)) {
            if (a2.b.e == null) {
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a2.b.e = Boolean.valueOf(z6);
            }
            if (!a2.b.e.booleanValue()) {
                z5 = true;
                if (i6 < 0) {
                    String packageName = context.getPackageName();
                    PackageManager packageManager = context.getPackageManager();
                    int i9 = 9;
                    if (z5) {
                        try {
                            packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
                        } catch (PackageManager.NameNotFoundException unused3) {
                            String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing.");
                        }
                    } else {
                        packageInfo = null;
                    }
                    try {
                        PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
                        j.n(context);
                        if (!j.w(packageInfo2)) {
                            String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid.");
                        } else {
                            if (z5) {
                                w.e(packageInfo);
                                if (!j.w(packageInfo)) {
                                    String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid.");
                                }
                            }
                            if (z5 && packageInfo != null && !packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                                String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services.");
                            } else {
                                int i10 = packageInfo2.versionCode;
                                int i11 = -1;
                                if (i10 == -1) {
                                    i7 = -1;
                                } else {
                                    i7 = i10 / 1000;
                                }
                                if (i6 != -1) {
                                    i11 = i6 / 1000;
                                }
                                if (i7 < i11) {
                                    i9 = 2;
                                } else {
                                    ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                                    if (applicationInfo == null) {
                                        try {
                                            applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                        } catch (PackageManager.NameNotFoundException unused4) {
                                            String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info.");
                                            i9 = 1;
                                            if (i9 != 18) {
                                            }
                                            if (!z7) {
                                            }
                                        }
                                    }
                                    i9 = !applicationInfo.enabled ? 3 : 0;
                                }
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused5) {
                        String.valueOf(packageName).concat(" requires Google Play services, but they are missing.");
                    }
                    if (i9 != 18) {
                        if (i9 == 1) {
                            z7 = i.b(context);
                        } else {
                            z7 = false;
                        }
                    }
                    if (!z7) {
                        return 18;
                    }
                    return i9;
                }
                throw new IllegalArgumentException();
            }
        }
        z5 = false;
        if (i6 < 0) {
        }
    }
}
