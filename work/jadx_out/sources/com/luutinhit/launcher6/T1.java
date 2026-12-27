package com.luutinhit.launcher6;

import android.content.ContentProvider;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.ConfigMonitor;
import g3.C1771d;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class T1 {

    /* renamed from: h, reason: collision with root package name */
    public static WeakReference f17362h = new WeakReference(null);

    /* renamed from: i, reason: collision with root package name */
    public static Context f17363i;

    /* renamed from: j, reason: collision with root package name */
    public static T1 f17364j;

    /* renamed from: a, reason: collision with root package name */
    public final LauncherModel f17365a;

    /* renamed from: b, reason: collision with root package name */
    public final X0 f17366b;

    /* renamed from: c, reason: collision with root package name */
    public final l3 f17367c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17368d;
    public volatile C1576g1 e;

    /* renamed from: f, reason: collision with root package name */
    public C1771d f17369f;
    public WeakReference g = new WeakReference(null);

    public T1() {
        Context context = f17363i;
        if (context != null) {
            this.e = new C1576g1(context);
            X0 x02 = new X0(f17363i, this.e);
            this.f17366b = x02;
            this.f17367c = new l3(f17363i, x02);
            String string = f17363i.getString(R.string.app_filter_class);
            if (!TextUtils.isEmpty(string)) {
                try {
                    AbstractC1854a.s(Class.forName(string).getDeclaredConstructor(null).newInstance(null));
                } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
            LauncherModel launcherModel = new LauncherModel(this, this.f17366b);
            this.f17365a = launcherModel;
            com.luutinhit.launcher6.compat.j.c(f17363i).a(launcherModel);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
            intentFilter.addAction("android.search.action.GLOBAL_SEARCH_ACTIVITY_CHANGED");
            intentFilter.addAction("android.intent.action.MANAGED_PROFILE_ADDED");
            intentFilter.addAction("android.intent.action.MANAGED_PROFILE_REMOVED");
            intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
            intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
            intentFilter.addAction("android.intent.action.PROFILE_ADDED");
            intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
            intentFilter.addAction("android.intent.action.PROFILE_AVAILABLE");
            intentFilter.addAction("android.intent.action.PROFILE_UNAVAILABLE");
            intentFilter.addAction("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
            intentFilter.addAction("com.luutinhit.launcherios.ACTION_RELOAD_ICON");
            intentFilter.addAction("com.luutinhit.launcherios.ACTION_UPDATE_LABEL");
            intentFilter.addAction("com.luutinhit.launcherios.ACTION_UPDATE_CATEGORY");
            android.support.v4.media.session.i.D(f17363i, launcherModel, intentFilter, null, 2);
            com.luutinhit.launcher6.compat.r.e(f17363i).a();
            ConfigMonitor configMonitor = new ConfigMonitor(f17363i);
            boolean z5 = f3.f18256i;
            Context context2 = configMonitor.f19212a;
            if (z5) {
                context2.registerReceiver(configMonitor, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"), 2);
            } else {
                context2.registerReceiver(configMonitor, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
            }
            IntentFilter intentFilter2 = new IntentFilter("android.intent.action.WALLPAPER_CHANGED");
            intentFilter2.addAction("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
            android.support.v4.media.session.i.D(f17363i, new WallpaperChangedReceiver(), intentFilter2, null, 2);
            return;
        }
        throw new IllegalStateException("LauncherAppState inited before app context set");
    }

    public static T1 b() {
        if (f17364j == null) {
            f17364j = new T1();
        }
        return f17364j;
    }

    public static LauncherProvider e() {
        return (LauncherProvider) f17362h.get();
    }

    public final synchronized boolean a(Launcher launcher) {
        C1576g1 c1576g1 = this.e;
        if (c1576g1 != null && !c1576g1.b(launcher)) {
            return false;
        }
        f(launcher);
        return true;
    }

    public final C1576g1 c() {
        return this.e;
    }

    public final Launcher d() {
        return (Launcher) this.g.get();
    }

    public final synchronized void f(Launcher launcher) {
        this.e = new C1576g1(launcher);
        C1555b0.f17769n0 = -1.0f;
        Workspace.f17439X1 = null;
        Workspace.f17440Y1 = null;
    }

    public final LauncherModel g(Launcher launcher) {
        C1771d c1771d;
        if (e() == null && launcher != null) {
            try {
                ContentProviderClient acquireContentProviderClient = launcher.getContentResolver().acquireContentProviderClient("com.luutinhit.launcherios.settings");
                if (acquireContentProviderClient != null) {
                    try {
                        ContentProvider localContentProvider = acquireContentProviderClient.getLocalContentProvider();
                        if (localContentProvider instanceof LauncherProvider) {
                            f17362h = new WeakReference((LauncherProvider) localContentProvider);
                        }
                    } finally {
                    }
                }
                if (acquireContentProviderClient != null) {
                    Up.s(acquireContentProviderClient);
                }
            } catch (Throwable unused) {
            }
        }
        LauncherProvider e = e();
        e.f17149k = launcher;
        e.f17150l.f19343o = launcher;
        LauncherModel launcherModel = this.f17365a;
        launcherModel.getClass();
        Objects.toString(launcher);
        synchronized (launcherModel.f17133m) {
            launcherModel.D();
            launcherModel.f17141u = new WeakReference(launcher);
        }
        if (launcher != null && f3.f18258k) {
            c1771d = new C1771d(launcher);
        } else {
            c1771d = null;
        }
        this.f17369f = c1771d;
        return this.f17365a;
    }
}
