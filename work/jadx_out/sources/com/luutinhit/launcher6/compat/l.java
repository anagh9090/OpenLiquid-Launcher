package com.luutinhit.launcher6.compat;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.RunnableC1657u2;
import java.util.Objects;

/* loaded from: classes.dex */
public final class l extends LauncherApps.Callback {

    /* renamed from: a, reason: collision with root package name */
    public LauncherModel f17876a;

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageAdded(String str, UserHandle userHandle) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 1, new String[]{str}, a6));
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageChanged(String str, UserHandle userHandle) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 2, new String[]{str}, a6));
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageRemoved(String str, UserHandle userHandle) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 3, new String[]{str}, a6));
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z5) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 2, strArr, a6));
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesSuspended(String[] strArr, UserHandle userHandle) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 5, strArr, a6));
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z5) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        if (!z5) {
            LauncherModel.h(new RunnableC1657u2(launcherModel, 4, strArr, a6));
        }
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnsuspended(String[] strArr, UserHandle userHandle) {
        q a6 = q.a(userHandle);
        LauncherModel launcherModel = this.f17876a;
        launcherModel.getClass();
        Objects.toString(a6);
        LauncherModel.h(new RunnableC1657u2(launcherModel, 6, strArr, a6));
    }
}
