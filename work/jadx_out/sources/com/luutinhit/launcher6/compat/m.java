package com.luutinhit.launcher6.compat;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Rect;
import android.os.Bundle;
import com.luutinhit.launcher6.LauncherModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class m extends j {
    public LauncherApps e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f17877f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, android.content.pm.LauncherApps$Callback, com.luutinhit.launcher6.compat.l] */
    @Override // com.luutinhit.launcher6.compat.j
    public final void a(LauncherModel launcherModel) {
        ?? callback = new LauncherApps.Callback();
        callback.f17876a = launcherModel;
        synchronized (this.f17877f) {
            this.f17877f.put(launcherModel, callback);
        }
        this.e.registerCallback(callback);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final List b(String str, q qVar) {
        List<LauncherActivityInfo> activityList = this.e.getActivityList(str, qVar.f17880a);
        if (activityList.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(activityList.size());
        Iterator<LauncherActivityInfo> it = activityList.iterator();
        while (it.hasNext()) {
            arrayList.add(new h(it.next()));
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final boolean e(ComponentName componentName, q qVar) {
        return this.e.isActivityEnabled(componentName, qVar.f17880a);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final boolean f(String str, q qVar) {
        return this.e.isPackageEnabled(str, qVar.f17880a);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final f g(Intent intent, q qVar) {
        LauncherActivityInfo resolveActivity = this.e.resolveActivity(intent, qVar.f17880a);
        if (resolveActivity != null) {
            return new h(resolveActivity);
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final void h(ComponentName componentName, q qVar) {
        this.e.startAppDetailsActivity(componentName, qVar.f17880a, null, null);
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final void i(ComponentName componentName, q qVar, Rect rect, Bundle bundle) {
        this.e.startMainActivity(componentName, qVar.f17880a, rect, bundle);
    }
}
