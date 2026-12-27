package com.luutinhit.launcher6.leftpage.widgets;

import android.content.pm.LauncherApps;
import android.os.UserHandle;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1602e extends LauncherApps.Callback {
    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageAdded(String str, UserHandle userHandle) {
        AppSuggestionsWidget.O0();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageChanged(String str, UserHandle userHandle) {
        AppSuggestionsWidget.O0();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackageRemoved(String str, UserHandle userHandle) {
        AppSuggestionsWidget.O0();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z5) {
        AppSuggestionsWidget.O0();
    }

    @Override // android.content.pm.LauncherApps.Callback
    public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z5) {
        AppSuggestionsWidget.O0();
    }
}
