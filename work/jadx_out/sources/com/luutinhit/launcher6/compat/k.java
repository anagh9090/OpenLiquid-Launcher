package com.luutinhit.launcher6.compat;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w3.j0;

/* loaded from: classes.dex */
public final class k extends j {
    public PackageManager e;

    /* renamed from: f, reason: collision with root package name */
    public Context f17874f;
    public ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public LauncherAppsCompatV16$PackageMonitor f17875h;

    @Override // com.luutinhit.launcher6.compat.j
    public final synchronized void a(LauncherModel launcherModel) {
        if (!this.g.contains(launcherModel)) {
            this.g.add(launcherModel);
            if (this.g.size() == 1) {
                l();
            }
        }
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final List b(String str, q qVar) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = this.e.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList(queryIntentActivities.size());
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (it.hasNext()) {
            arrayList.add(new g(this.f17874f, it.next()));
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final boolean e(ComponentName componentName, q qVar) {
        try {
            ActivityInfo activityInfo = this.e.getActivityInfo(componentName, 0);
            if (activityInfo != null) {
                if (activityInfo.isEnabled()) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final boolean f(String str, q qVar) {
        return j0.r(this.e, str, 0);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final f g(Intent intent, q qVar) {
        ResolveInfo resolveActivity = this.e.resolveActivity(intent, 0);
        if (resolveActivity != null) {
            return new g(this.f17874f, resolveActivity);
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final void h(ComponentName componentName, q qVar) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", componentName.getPackageName(), null));
        intent.setFlags(276856832);
        this.f17874f.startActivity(intent, null);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final void i(ComponentName componentName, q qVar, Rect rect, Bundle bundle) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setComponent(componentName);
        intent.setSourceBounds(rect);
        intent.addFlags(268435456);
        this.f17874f.startActivity(intent, bundle);
    }

    public final synchronized ArrayList k() {
        return new ArrayList(this.g);
    }

    public final void l() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        boolean z5 = f3.f18256i;
        LauncherAppsCompatV16$PackageMonitor launcherAppsCompatV16$PackageMonitor = this.f17875h;
        Context context = this.f17874f;
        if (z5) {
            context.registerReceiver(launcherAppsCompatV16$PackageMonitor, intentFilter, 2);
        } else {
            context.registerReceiver(launcherAppsCompatV16$PackageMonitor, intentFilter);
        }
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE");
        intentFilter2.addAction("android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE");
        if (z5) {
            context.registerReceiver(launcherAppsCompatV16$PackageMonitor, intentFilter2, 2);
        } else {
            context.registerReceiver(launcherAppsCompatV16$PackageMonitor, intentFilter2);
        }
    }
}
