package com.luutinhit.launcher6.compat;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: d, reason: collision with root package name */
    public static final Object f17860d = new Object();
    public static c e;

    /* renamed from: a, reason: collision with root package name */
    public final AppWidgetManager f17861a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f17862b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f17863c = new ConcurrentHashMap();

    public c(Context context) {
        this.f17862b = context;
        this.f17861a = AppWidgetManager.getInstance(context);
    }

    public static c f(Context context) {
        c cVar;
        synchronized (f17860d) {
            try {
                if (e == null) {
                    if (f3.f18258k) {
                        e = new e(context.getApplicationContext());
                    } else {
                        e = new c(context.getApplicationContext());
                    }
                }
                cVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public abstract boolean a(int i6, AppWidgetProviderInfo appWidgetProviderInfo, Bundle bundle);

    public abstract C1561c2 b(ComponentName componentName, q qVar);

    public abstract List c();

    public abstract HashMap d();

    public abstract Bitmap e(C1561c2 c1561c2, Bitmap bitmap, int i6, int i7);

    public final C1561c2 g(int i6) {
        AppWidgetProviderInfo appWidgetProviderInfo;
        C1561c2 c1561c2;
        ConcurrentHashMap concurrentHashMap = this.f17863c;
        if (concurrentHashMap.containsKey(Integer.valueOf(i6)) && (c1561c2 = (C1561c2) concurrentHashMap.get(Integer.valueOf(i6))) != null) {
            return c1561c2;
        }
        try {
            appWidgetProviderInfo = this.f17861a.getAppWidgetInfo(i6);
        } catch (Exception e4) {
            e4.printStackTrace();
            appWidgetProviderInfo = null;
        }
        if (appWidgetProviderInfo == null) {
            return null;
        }
        C1561c2 c6 = C1561c2.c(this.f17862b, appWidgetProviderInfo);
        if (c6 != null) {
            concurrentHashMap.put(Integer.valueOf(i6), c6);
        }
        return c6;
    }

    public abstract q h(C1561c2 c1561c2);

    public abstract Drawable i(C1561c2 c1561c2, X0 x02);

    public abstract String j(C1561c2 c1561c2);

    public abstract Drawable k(C1561c2 c1561c2);

    public abstract boolean l(C1561c2 c1561c2, int i6, Launcher launcher, AppWidgetHost appWidgetHost, int i7);
}
