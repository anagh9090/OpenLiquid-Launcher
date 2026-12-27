package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.appwidget.AppWidgetHostView;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.C0898l7;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.luutinhit.launcher6.y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1672y1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19630k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f19631l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f19632m;

    public /* synthetic */ RunnableC1672y1(int i6, Object obj, Object obj2) {
        this.f19630k = i6;
        this.f19632m = obj;
        this.f19631l = obj2;
    }

    private final void a() {
        synchronized (LauncherModel.f17123E) {
            try {
                HashSet hashSet = new HashSet();
                if (((Z4.x) this.f19631l).f4509a == 0) {
                    return;
                }
                w3.Q q5 = LauncherModel.f17124F;
                q5.getClass();
                int i6 = 0;
                int i7 = 0;
                while (i7 < q5.size()) {
                    int i8 = i7 + 1;
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i7);
                    if (abstractC1584i1 instanceof W2) {
                        W2 w22 = (W2) abstractC1584i1;
                        ComponentName g = w22.g();
                        if (w22.h(3) && g != null && ((String) ((Z4.x) this.f19631l).f4511c).equals(g.getPackageName())) {
                            Z4.x xVar = (Z4.x) this.f19631l;
                            w22.f17436J = xVar.f4510b;
                            int i9 = w22.f17435I | 4;
                            w22.f17435I = i9;
                            if (xVar.f4509a == 2) {
                                w22.f17435I = i9 & (-5);
                            }
                            hashSet.add(w22);
                        }
                    }
                    i7 = i8;
                }
                ArrayList arrayList = LauncherModel.f17126H;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    C1557b2 c1557b2 = (C1557b2) obj;
                    if (c1557b2.f17834C.getPackageName().equals((String) ((Z4.x) this.f19631l).f4511c)) {
                        c1557b2.f17836E = ((Z4.x) this.f19631l).f4510b;
                        hashSet.add(c1557b2);
                    }
                }
                if (!hashSet.isEmpty()) {
                    ((LauncherModel) this.f19632m).f17134n.d(new RunnableC1672y1(11, this, hashSet));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        ((ContentResolver) this.f19631l).delete(AbstractC1677z2.a(((P0) this.f19632m).f18357k), null, null);
        Object obj = LauncherModel.f17123E;
        synchronized (obj) {
            LauncherModel.f17124F.remove(((P0) this.f19632m).f18357k);
            LauncherModel.f17127I.remove(((P0) this.f19632m).f18357k);
            LauncherModel.f17125G.remove((P0) this.f19632m);
        }
        ((ContentResolver) this.f19631l).delete(AbstractC1677z2.f19645a, "container=" + ((P0) this.f19632m).f18357k, null);
        synchronized (obj) {
            try {
                ArrayList arrayList = ((P0) this.f19632m).f17265B;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    LauncherModel.f17124F.remove(((AbstractC1584i1) obj2).f18357k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        boolean z5;
        synchronized (LauncherModel.f17123E) {
            try {
                ArrayList arrayList = new ArrayList();
                com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                w3.Q q5 = LauncherModel.f17124F;
                q5.getClass();
                int i6 = 0;
                while (i6 < q5.size()) {
                    int i7 = i6 + 1;
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                    if (abstractC1584i1 instanceof W2) {
                        W2 w22 = (W2) abstractC1584i1;
                        ComponentName g = w22.g();
                        if (w22.h(3) && g != null && ((String) this.f19631l).equals(g.getPackageName())) {
                            if (w22.h(2)) {
                                X0 x02 = ((LauncherModel) this.f19632m).f17144x;
                                Intent intent = w22.f17438L;
                                if (w22.f17431E && w22.f18359m >= 0 && w22.f18367u >= 9) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                x02.B(w22, intent, b2, z5);
                            } else {
                                w22.i(((LauncherModel) this.f19632m).f17144x);
                            }
                            arrayList.add(w22);
                        }
                    }
                    i6 = i7;
                }
                if (!arrayList.isEmpty()) {
                    ((LauncherModel) this.f19632m).f17134n.d(new B3.g(this, arrayList, b2, 17));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        if (((RunnableC1645r2) this.f19632m).f19100l) {
            ArrayList arrayList = LauncherModel.f17122D;
            synchronized (arrayList) {
                arrayList.add((RunnableC1672y1) this.f19631l);
            }
            return;
        }
        LauncherModel.A((RunnableC1672y1) this.f19631l);
    }

    private final void e() {
        InterfaceC1597l2 n2 = ((RunnableC1645r2) this.f19632m).n((InterfaceC1597l2) this.f19631l);
        if (n2 != null) {
            n2.finishBindingItems();
        }
        ((RunnableC1645r2) this.f19632m).f19103o.getClass();
        int i6 = 0;
        ((RunnableC1645r2) this.f19632m).f19100l = false;
        ArrayList arrayList = LauncherModel.f17122D;
        if (!arrayList.isEmpty()) {
            synchronized (arrayList) {
                try {
                    int size = arrayList.size();
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        LauncherModel.A((Runnable) obj);
                    }
                    LauncherModel.f17122D.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        boolean z6;
        switch (this.f19630k) {
            case 0:
                Launcher launcher = ((ViewTreeObserverOnDrawListenerC1676z1) this.f19632m).f19644b;
                Workspace workspace = launcher.mWorkspace;
                if (workspace != null && workspace.getViewTreeObserver() != null) {
                    launcher.mWorkspace.getViewTreeObserver().removeOnDrawListener((ViewTreeObserverOnDrawListenerC1676z1) this.f19631l);
                    return;
                }
                return;
            case 1:
                ButtonDropTarget buttonDropTarget = (ButtonDropTarget) this.f19632m;
                buttonDropTarget.x((C1636p0) this.f19631l);
                buttonDropTarget.f16603m.C();
                buttonDropTarget.f16601k.exitSpringLoadedDragModeDelayed(true, 0, null);
                return;
            case 2:
                ((View) this.f19631l).setVisibility(0);
                Runnable runnable = (Runnable) this.f19632m;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((ValueAnimator) this.f19631l).removeUpdateListener((C1663w0) this.f19632m);
                return;
            case 4:
                FolderIcon folderIcon = (FolderIcon) this.f19632m;
                ArrayList arrayList = folderIcon.h1;
                W2 w22 = (W2) this.f19631l;
                arrayList.remove(w22);
                folderIcon.f16888R0.S(w22).setVisibility(0);
                folderIcon.invalidate();
                return;
            case 5:
                Launcher launcher2 = (Launcher) this.f19632m;
                handler = launcher2.mWorkerHandler;
                if (handler != null) {
                    List list = (List) this.f19631l;
                    if (list == null) {
                        handler2 = launcher2.mWorkerHandler;
                        handler2.obtainMessage(0).sendToTarget();
                        return;
                    }
                    Message message = new Message();
                    message.what = 1;
                    message.obj = list;
                    handler3 = launcher2.mWorkerHandler;
                    handler3.removeCallbacksAndMessages(null);
                    handler4 = launcher2.mWorkerHandler;
                    handler4.sendMessageDelayed(message, 500L);
                    return;
                }
                return;
            case 6:
                ((Launcher) this.f19632m).cancelShakingAnimation();
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) this.f19631l;
                widgetsContainerView.requestFocus();
                widgetsContainerView.setVisibility(0);
                widgetsContainerView.setPanelState(A3.e.f99k);
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.f19632m;
                AnimatorSet animatorSet = (AnimatorSet) this.f19631l;
                animatorSet.playTogether(arrayList2);
                animatorSet.start();
                return;
            case 8:
                ((Launcher) this.f19632m).bindFolders((w3.Q) this.f19631l);
                return;
            case 9:
                ((Launcher) this.f19632m).bindAppWidget((C1557b2) this.f19631l);
                return;
            case 10:
                ((Launcher) this.f19632m).bindRestoreItemsChange((HashSet) this.f19631l);
                return;
            case 11:
                InterfaceC1597l2 m5 = ((LauncherModel) ((RunnableC1672y1) this.f19632m).f19632m).m();
                if (m5 != null) {
                    m5.bindRestoreItemsChange((HashSet) this.f19631l);
                    return;
                }
                return;
            case 12:
                try {
                    ArrayList arrayList3 = (ArrayList) this.f19631l;
                    int size = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList3.get(i6);
                        i6++;
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                        long j6 = abstractC1584i1.f18357k;
                        ((ContentResolver) this.f19632m).delete(AbstractC1677z2.a(abstractC1584i1.f18357k), null, null);
                        synchronized (LauncherModel.f17123E) {
                            try {
                                int i7 = abstractC1584i1.f18358l;
                                if (i7 != 0 && i7 != 1) {
                                    if (i7 != 2) {
                                        if (i7 == 4 || i7 == 5) {
                                            LauncherModel.f17126H.remove(abstractC1584i1);
                                        }
                                    } else {
                                        LauncherModel.f17127I.remove(abstractC1584i1.f18357k);
                                        w3.Q q5 = LauncherModel.f17124F;
                                        q5.getClass();
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < q5.size()) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                int i9 = i8 + 1;
                                                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) q5.valueAt(i8);
                                                if (abstractC1584i12.f18359m == abstractC1584i1.f18357k) {
                                                    abstractC1584i1.toString();
                                                    abstractC1584i12.toString();
                                                }
                                                i8 = i9;
                                            } else {
                                                LauncherModel.f17125G.remove(abstractC1584i1);
                                            }
                                        }
                                    }
                                } else {
                                    LauncherModel.f17125G.remove(abstractC1584i1);
                                }
                                LauncherModel.f17124F.remove(abstractC1584i1.f18357k);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    th2.getMessage();
                    return;
                }
            case 13:
                b();
                return;
            case 14:
                a();
                return;
            case 15:
                c();
                return;
            case 16:
                C0846k c0846k = (C0846k) this.f19631l;
                c0846k.f12732h = new ArrayList();
                c0846k.f12733i = new ArrayList();
                c0846k.f12734j = new HashMap();
                HashSet hashSet = new HashSet();
                SharedPreferences sharedPreferences = (SharedPreferences) c0846k.f12731f;
                String str = (String) c0846k.g;
                Set<String> stringSet = sharedPreferences.getStringSet(str, null);
                boolean z7 = false;
                if (stringSet == null) {
                    z6 = false;
                } else {
                    hashSet.addAll(stringSet);
                    z6 = true;
                }
                for (com.luutinhit.launcher6.compat.f fVar : (List) this.f19632m) {
                    String packageName = fVar.b().getPackageName();
                    if (!hashSet.contains(packageName)) {
                        hashSet.add(packageName);
                        c0846k.d(fVar, fVar.c());
                        z7 = true;
                    }
                }
                if (z7) {
                    sharedPreferences.edit().putStringSet(str, hashSet).apply();
                    c0846k.a(z6);
                    return;
                }
                return;
            case 17:
                d();
                return;
            case 18:
                e();
                return;
            case 19:
                ((RunnableC1562d) this.f19631l).run();
                ((O2) this.f19632m).I();
                return;
            case 20:
                AppWidgetHostView appWidgetHostView = (AppWidgetHostView) this.f19631l;
                if (appWidgetHostView != null) {
                    appWidgetHostView.setVisibility(0);
                }
                Runnable runnable2 = (Runnable) this.f19632m;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case C0898l7.zzm /* 21 */:
                Workspace workspace2 = (Workspace) this.f19632m;
                boolean z8 = workspace2.f17231c0;
                F1.c cVar = (F1.c) this.f19631l;
                if (!z8) {
                    cVar.run();
                    return;
                } else {
                    workspace2.w1 = cVar;
                    return;
                }
            default:
                Workspace workspace3 = (Workspace) this.f19632m;
                workspace3.f17497o1 = false;
                workspace3.v1(false);
                RunnableC1672y1 runnableC1672y1 = (RunnableC1672y1) this.f19631l;
                if (runnableC1672y1 != null) {
                    runnableC1672y1.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1672y1(Object obj, Object obj2, int i6, boolean z5) {
        this.f19630k = i6;
        this.f19631l = obj;
        this.f19632m = obj2;
    }
}
