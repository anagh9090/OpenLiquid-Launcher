package com.luutinhit.launcher6;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.SQLException;
import android.graphics.Rect;
import android.os.DeadObjectException;
import android.os.TransactionTooLargeException;
import android.util.LongSparseArray;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import s3.C2119h;

/* loaded from: classes.dex */
public final class D1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16671k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f16672l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f16673m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f16674n;

    public D1(Workspace workspace, CellLayout cellLayout, boolean z5) {
        this.f16673m = workspace;
        this.f16674n = cellLayout;
        this.f16672l = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.luutinhit.launcher6.compat.q h6;
        String packageName;
        int i6 = 16;
        boolean z5 = this.f16672l;
        Object obj = this.f16674n;
        Object obj2 = this.f16673m;
        switch (this.f16671k) {
            case 0:
                Launcher launcher = (Launcher) obj2;
                if (z5) {
                    WidgetsContainerView widgetsContainerView = launcher.mWidgetsView;
                    if (widgetsContainerView != null) {
                        widgetsContainerView.setVisibility(8);
                        launcher.mWidgetsView.A();
                    }
                    launcher.showWorkspace(true, (Runnable) obj);
                    return;
                }
                launcher.exitSpringLoadedDragMode();
                return;
            case 1:
                Launcher launcher2 = (Launcher) obj2;
                LauncherModel launcherModel = (LauncherModel) obj;
                if (z5 && !launcherModel.f17143w.f24069h.isEmpty()) {
                    C2119h c2119h = launcherModel.f17143w;
                    c2119h.getClass();
                    launcherModel.f17134n.d(new B3.g(launcherModel, launcher2, new C2119h(c2119h), i6));
                }
                C2119h c2119h2 = launcherModel.f17143w;
                launcherModel.f17132l.getClass();
                Context context = T1.f17363i;
                c2119h2.getClass();
                Rect rect = f3.f18250a;
                try {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = com.luutinhit.launcher6.compat.c.f(context).c().iterator();
                    while (it.hasNext()) {
                        C1561c2 c6 = C1561c2.c(context, (AppWidgetProviderInfo) it.next());
                        ComponentName componentName = ((AppWidgetProviderInfo) c6).provider;
                        if (componentName != null && componentName.getPackageName().equals(context.getPackageName())) {
                            arrayList.add(0, c6);
                        } else {
                            arrayList.add(c6);
                        }
                    }
                    arrayList.addAll(context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.CREATE_SHORTCUT"), 0));
                    c2119h2.b(arrayList);
                } catch (Exception e) {
                    WeakReference weakReference = T1.f17362h;
                    if (!(e.getCause() instanceof TransactionTooLargeException) && !(e.getCause() instanceof DeadObjectException)) {
                        throw e;
                    }
                }
                C2119h c2119h3 = new C2119h(c2119h2);
                launcherModel.f17134n.d(new B3.g(launcherModel, launcher2, c2119h3, i6));
                l3 l3Var = T1.b().f17367c;
                ArrayList arrayList2 = c2119h3.f24069h;
                l3Var.getClass();
                Objects.toString(arrayList2);
                Rect rect2 = f3.f18250a;
                LongSparseArray longSparseArray = new LongSparseArray();
                int size = arrayList2.size();
                int i7 = 0;
                while (true) {
                    com.luutinhit.launcher6.compat.r rVar = l3Var.e;
                    if (i7 < size) {
                        Object obj3 = arrayList2.get(i7);
                        i7++;
                        if (obj3 instanceof ResolveInfo) {
                            h6 = com.luutinhit.launcher6.compat.q.b();
                            packageName = ((ResolveInfo) obj3).activityInfo.packageName;
                        } else {
                            C1561c2 c1561c2 = (C1561c2) obj3;
                            h6 = l3Var.f18442f.h(c1561c2);
                            packageName = ((AppWidgetProviderInfo) c1561c2).provider.getPackageName();
                        }
                        long f6 = rVar.f(h6);
                        HashSet hashSet = (HashSet) longSparseArray.get(f6);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            longSparseArray.put(f6, hashSet);
                        }
                        hashSet.add(packageName);
                    } else {
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        Cursor cursor = null;
                        try {
                            cursor = l3Var.g.i(null, new String[]{"profileId", "packageName", "lastUpdated", "version"}, null);
                            while (cursor.moveToNext()) {
                                long j6 = cursor.getLong(0);
                                String string = cursor.getString(1);
                                long j7 = cursor.getLong(2);
                                long j8 = cursor.getLong(3);
                                HashSet hashSet2 = (HashSet) longSparseArray.get(j6);
                                if (hashSet2 != null && hashSet2.contains(string)) {
                                    long[] b2 = l3Var.b(string);
                                    if (b2[0] == j8 && b2[1] == j7) {
                                    }
                                }
                                HashSet hashSet3 = (HashSet) longSparseArray2.get(j6);
                                if (hashSet3 == null) {
                                    hashSet3 = new HashSet();
                                    longSparseArray2.put(j6, hashSet3);
                                }
                                hashSet3.add(string);
                            }
                            for (int i8 = 0; i8 < longSparseArray2.size(); i8++) {
                                long keyAt = longSparseArray2.keyAt(i8);
                                com.luutinhit.launcher6.compat.q h7 = rVar.h(keyAt);
                                Iterator it2 = ((HashSet) longSparseArray2.valueAt(i8)).iterator();
                                while (it2.hasNext()) {
                                    l3Var.e((String) it2.next(), h7, keyAt);
                                }
                            }
                        } catch (SQLException unused) {
                            if (cursor == null) {
                                return;
                            }
                        } catch (Throwable th) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                        cursor.close();
                        return;
                    }
                }
                break;
            default:
                Workspace workspace = (Workspace) obj2;
                if (workspace.a1()) {
                    workspace.f17455H0.remove(-201L);
                    ArrayList arrayList3 = workspace.f17457I0;
                    if (arrayList3 != null) {
                        arrayList3.remove((Object) (-201L));
                        workspace.x1();
                    }
                    workspace.removeView((CellLayout) obj);
                    if (z5) {
                        workspace.t1();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public D1(LauncherModel launcherModel, boolean z5, Launcher launcher) {
        this.f16674n = launcherModel;
        this.f16672l = z5;
        this.f16673m = launcher;
    }

    public D1(Launcher launcher, boolean z5, Runnable runnable) {
        this.f16673m = launcher;
        this.f16672l = z5;
        this.f16674n = runnable;
    }
}
