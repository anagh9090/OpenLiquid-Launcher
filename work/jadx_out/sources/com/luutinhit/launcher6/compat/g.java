package com.luutinhit.launcher6.compat;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class g extends f {

    /* renamed from: a, reason: collision with root package name */
    public final ResolveInfo f17865a;

    /* renamed from: b, reason: collision with root package name */
    public final ActivityInfo f17866b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f17867c;

    /* renamed from: d, reason: collision with root package name */
    public final PackageManager f17868d;

    public g(Context context, ResolveInfo resolveInfo) {
        this.f17865a = resolveInfo;
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        this.f17866b = activityInfo;
        this.f17867c = new ComponentName(activityInfo.packageName, activityInfo.name);
        this.f17868d = context.getPackageManager();
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final ApplicationInfo a() {
        return this.f17866b.applicationInfo;
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final ComponentName b() {
        return this.f17867c;
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final long c() {
        try {
            PackageInfo packageInfo = this.f17868d.getPackageInfo(this.f17866b.packageName, 0);
            if (packageInfo == null) {
                return 0L;
            }
            return packageInfo.firstInstallTime;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.luutinhit.launcher6.compat.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable d(int i6) {
        Drawable drawable;
        ResolveInfo resolveInfo = this.f17865a;
        int iconResource = resolveInfo.getIconResource();
        PackageManager packageManager = this.f17868d;
        if (i6 != 0 && iconResource != 0) {
            try {
                drawable = packageManager.getResourcesForApplication(this.f17866b.applicationInfo).getDrawableForDensity(iconResource, i6);
            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
            }
            if (drawable == null) {
                drawable = resolveInfo.loadIcon(packageManager);
            }
            if (drawable != null) {
                return Resources.getSystem().getDrawableForDensity(R.mipmap.sym_def_app_icon, i6);
            }
            return drawable;
        }
        drawable = null;
        if (drawable == null) {
        }
        if (drawable != null) {
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final CharSequence e() {
        try {
            return this.f17865a.loadLabel(this.f17868d);
        } catch (SecurityException unused) {
            return "";
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final q f() {
        return q.b();
    }
}
