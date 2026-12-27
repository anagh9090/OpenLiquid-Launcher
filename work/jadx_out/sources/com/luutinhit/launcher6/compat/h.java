package com.luutinhit.launcher6.compat;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class h extends f {

    /* renamed from: a, reason: collision with root package name */
    public final LauncherActivityInfo f17869a;

    public h(LauncherActivityInfo launcherActivityInfo) {
        this.f17869a = launcherActivityInfo;
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final ApplicationInfo a() {
        try {
            return this.f17869a.getApplicationInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final ComponentName b() {
        return this.f17869a.getComponentName();
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final long c() {
        try {
            return this.f17869a.getFirstInstallTime();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final Drawable d(int i6) {
        try {
            return this.f17869a.getIcon(i6);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final CharSequence e() {
        try {
            return this.f17869a.getLabel();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.luutinhit.launcher6.compat.f
    public final q f() {
        return q.a(this.f17869a.getUser());
    }
}
