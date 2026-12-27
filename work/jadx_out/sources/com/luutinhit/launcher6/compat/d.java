package com.luutinhit.launcher6.compat;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import java.util.HashMap;
import java.util.List;
import w3.C2191m;

/* loaded from: classes.dex */
public final class d extends c {
    @Override // com.luutinhit.launcher6.compat.c
    public final boolean a(int i6, AppWidgetProviderInfo appWidgetProviderInfo, Bundle bundle) {
        ComponentName componentName;
        if (appWidgetProviderInfo != null && (componentName = appWidgetProviderInfo.provider) != null) {
            if ((appWidgetProviderInfo instanceof C1561c2) && ((C1561c2) appWidgetProviderInfo).f17849k) {
                return true;
            }
            boolean z5 = f3.f18260m;
            AppWidgetManager appWidgetManager = this.f17861a;
            if (z5) {
                return appWidgetManager.bindAppWidgetIdIfAllowed(i6, componentName, bundle);
            }
            return appWidgetManager.bindAppWidgetIdIfAllowed(i6, componentName);
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final C1561c2 b(ComponentName componentName, q qVar) {
        for (AppWidgetProviderInfo appWidgetProviderInfo : this.f17861a.getInstalledProviders()) {
            if (appWidgetProviderInfo.provider.equals(componentName)) {
                return C1561c2.c(this.f17862b, appWidgetProviderInfo);
            }
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final List c() {
        return this.f17861a.getInstalledProviders();
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final HashMap d() {
        HashMap hashMap = new HashMap();
        q b2 = q.b();
        for (AppWidgetProviderInfo appWidgetProviderInfo : this.f17861a.getInstalledProviders()) {
            hashMap.put(new C2191m(appWidgetProviderInfo.provider, b2), appWidgetProviderInfo);
        }
        return hashMap;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Bitmap e(C1561c2 c1561c2, Bitmap bitmap, int i6, int i7) {
        return bitmap;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final q h(C1561c2 c1561c2) {
        return q.b();
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Drawable i(C1561c2 c1561c2, X0 x02) {
        return x02.r(((AppWidgetProviderInfo) c1561c2).icon, ((AppWidgetProviderInfo) c1561c2).provider.getPackageName());
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final String j(C1561c2 c1561c2) {
        return f3.J(((AppWidgetProviderInfo) c1561c2).label);
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Drawable k(C1561c2 c1561c2) {
        return this.f17862b.getPackageManager().getDrawable(((AppWidgetProviderInfo) c1561c2).provider.getPackageName(), ((AppWidgetProviderInfo) c1561c2).previewImage, null);
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final boolean l(C1561c2 c1561c2, int i6, Launcher launcher, AppWidgetHost appWidgetHost, int i7) {
        Intent intent = new Intent("android.appwidget.action.APPWIDGET_CONFIGURE");
        intent.setComponent(((AppWidgetProviderInfo) c1561c2).configure);
        intent.putExtra("appWidgetId", i6);
        return f3.I(launcher, intent, i7);
    }
}
