package com.luutinhit.launcher6.compat;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.graphics.Rect;
import android.os.Bundle;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.RunnableC1657u2;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static j f17870a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f17871b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f17872c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static j f17873d;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.luutinhit.launcher6.compat.j, java.lang.Object, com.luutinhit.launcher6.compat.k] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.luutinhit.launcher6.compat.j, java.lang.Object, com.luutinhit.launcher6.compat.m] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.luutinhit.launcher6.compat.LauncherAppsCompatV16$PackageMonitor] */
    public static j c(Context context) {
        j jVar;
        synchronized (f17871b) {
            try {
                if (f17870a == null) {
                    if (f3.f18258k) {
                        Context applicationContext = context.getApplicationContext();
                        ?? obj = new Object();
                        obj.f17877f = new HashMap();
                        obj.e = (LauncherApps) applicationContext.getSystemService("launcherapps");
                        f17870a = obj;
                    } else {
                        Context applicationContext2 = context.getApplicationContext();
                        final ?? obj2 = new Object();
                        obj2.g = new ArrayList();
                        obj2.e = applicationContext2.getPackageManager();
                        obj2.f17874f = applicationContext2;
                        obj2.f17875h = new BroadcastReceiver() { // from class: com.luutinhit.launcher6.compat.LauncherAppsCompatV16$PackageMonitor
                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context2, Intent intent) {
                                String action = intent.getAction();
                                q b2 = q.b();
                                boolean equals = "android.intent.action.PACKAGE_CHANGED".equals(action);
                                k kVar = k.this;
                                int i6 = 0;
                                if (!equals && !"android.intent.action.PACKAGE_REMOVED".equals(action) && !"android.intent.action.PACKAGE_ADDED".equals(action)) {
                                    if ("android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE".equals(action)) {
                                        intent.getBooleanExtra("android.intent.extra.REPLACING", !f3.f18259l);
                                        String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_package_list");
                                        ArrayList k5 = kVar.k();
                                        int size = k5.size();
                                        while (i6 < size) {
                                            Object obj3 = k5.get(i6);
                                            i6++;
                                            LauncherModel launcherModel = (LauncherModel) ((i) obj3);
                                            launcherModel.getClass();
                                            Objects.toString(b2);
                                            LauncherModel.h(new RunnableC1657u2(launcherModel, 2, stringArrayExtra, b2));
                                        }
                                        return;
                                    }
                                    if ("android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE".equals(action)) {
                                        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                                        String[] stringArrayExtra2 = intent.getStringArrayExtra("android.intent.extra.changed_package_list");
                                        ArrayList k6 = kVar.k();
                                        int size2 = k6.size();
                                        while (i6 < size2) {
                                            Object obj4 = k6.get(i6);
                                            i6++;
                                            LauncherModel launcherModel2 = (LauncherModel) ((i) obj4);
                                            launcherModel2.getClass();
                                            Objects.toString(b2);
                                            if (!booleanExtra) {
                                                LauncherModel.h(new RunnableC1657u2(launcherModel2, 4, stringArrayExtra2, b2));
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                                boolean booleanExtra2 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                                if (schemeSpecificPart != null && schemeSpecificPart.length() != 0) {
                                    if ("android.intent.action.PACKAGE_CHANGED".equals(action)) {
                                        ArrayList k7 = kVar.k();
                                        int size3 = k7.size();
                                        while (i6 < size3) {
                                            Object obj5 = k7.get(i6);
                                            i6++;
                                            LauncherModel launcherModel3 = (LauncherModel) ((i) obj5);
                                            launcherModel3.getClass();
                                            Objects.toString(b2);
                                            LauncherModel.h(new RunnableC1657u2(launcherModel3, 2, new String[]{schemeSpecificPart}, b2));
                                        }
                                        return;
                                    }
                                    if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                                        if (!booleanExtra2) {
                                            ArrayList k8 = kVar.k();
                                            int size4 = k8.size();
                                            while (i6 < size4) {
                                                Object obj6 = k8.get(i6);
                                                i6++;
                                                LauncherModel launcherModel4 = (LauncherModel) ((i) obj6);
                                                launcherModel4.getClass();
                                                Objects.toString(b2);
                                                LauncherModel.h(new RunnableC1657u2(launcherModel4, 3, new String[]{schemeSpecificPart}, b2));
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if ("android.intent.action.PACKAGE_ADDED".equals(action)) {
                                        if (!booleanExtra2) {
                                            ArrayList k9 = kVar.k();
                                            int size5 = k9.size();
                                            while (i6 < size5) {
                                                Object obj7 = k9.get(i6);
                                                i6++;
                                                LauncherModel launcherModel5 = (LauncherModel) ((i) obj7);
                                                launcherModel5.getClass();
                                                Objects.toString(b2);
                                                LauncherModel.h(new RunnableC1657u2(launcherModel5, 1, new String[]{schemeSpecificPart}, b2));
                                            }
                                            return;
                                        }
                                        ArrayList k10 = kVar.k();
                                        int size6 = k10.size();
                                        while (i6 < size6) {
                                            Object obj8 = k10.get(i6);
                                            i6++;
                                            LauncherModel launcherModel6 = (LauncherModel) ((i) obj8);
                                            launcherModel6.getClass();
                                            Objects.toString(b2);
                                            LauncherModel.h(new RunnableC1657u2(launcherModel6, 2, new String[]{schemeSpecificPart}, b2));
                                        }
                                    }
                                }
                            }
                        };
                        f17870a = obj2;
                    }
                }
                jVar = f17870a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.luutinhit.launcher6.compat.j, java.lang.Object] */
    public static j d(Context context) {
        j jVar;
        synchronized (f17872c) {
            try {
                if (f17873d == null) {
                    if (f3.f18258k) {
                        f17873d = new p(context);
                    } else {
                        f17873d = new Object();
                    }
                }
                jVar = f17873d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public abstract void a(LauncherModel launcherModel);

    public abstract List b(String str, q qVar);

    public abstract boolean e(ComponentName componentName, q qVar);

    public abstract boolean f(String str, q qVar);

    public abstract f g(Intent intent, q qVar);

    public abstract void h(ComponentName componentName, q qVar);

    public abstract void i(ComponentName componentName, q qVar, Rect rect, Bundle bundle);

    public abstract HashMap j();
}
