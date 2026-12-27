package com.luutinhit.launcher6;

import android.animation.Animator;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.util.Pair;
import android.view.View;
import com.luutinhit.launcher6.util.DeleteCircleView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import w3.C2194p;

/* renamed from: com.luutinhit.launcher6.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1648s1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19108k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f19109l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f19110m;

    public /* synthetic */ RunnableC1648s1(int i6, Object obj, Object obj2) {
        this.f19108k = i6;
        this.f19109l = obj;
        this.f19110m = obj2;
    }

    private final void a() {
        Intent intent;
        ComponentName component;
        final LauncherModel launcherModel = (LauncherModel) this.f19109l;
        final RunnableC1668x1 runnableC1668x1 = (RunnableC1668x1) this.f19110m;
        HandlerThread handlerThread = LauncherModel.f17119A;
        w3.M.N();
        C2194p.c();
        launcherModel.f17144x.D();
        final HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        final ArrayList arrayList = new ArrayList();
        synchronized (LauncherModel.f17123E) {
            try {
                w3.Q q5 = LauncherModel.f17124F;
                q5.getClass();
                int i6 = 0;
                while (i6 < q5.size()) {
                    int i7 = i6 + 1;
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                    if (abstractC1584i1 instanceof W2) {
                        W2 w22 = (W2) abstractC1584i1;
                        if (abstractC1584i1.f18358l == 0 && abstractC1584i1.f18356A != null) {
                            w22.i(launcherModel.f17144x);
                            ArrayList arrayList2 = (ArrayList) hashMap.get(w22.f18356A);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                hashMap.put(w22.f18356A, arrayList2);
                            }
                            arrayList2.add(w22);
                        }
                    }
                    i6 = i7;
                }
                for (int i8 = 0; i8 < ((ArrayList) launcherModel.f17142v.f429l).size(); i8++) {
                    C1558c c1558c = (C1558c) ((ArrayList) launcherModel.f17142v.f429l).get(i8);
                    if (c1558c != null && c1558c.f18356A != null && (intent = c1558c.f17839B) != null && (component = intent.getComponent()) != null) {
                        HashSet hashSet = (HashSet) hashMap2.get(c1558c.f18356A);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            hashMap2.put(c1558c.f18356A, hashSet);
                        }
                        hashSet.add(component.getPackageName());
                    }
                }
                for (Map.Entry entry : hashMap2.entrySet()) {
                    launcherModel.f17142v.o((HashSet) entry.getValue(), (com.luutinhit.launcher6.compat.q) entry.getKey(), arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final InterfaceC1597l2 m5 = launcherModel.m();
        launcherModel.f17134n.d(new Runnable() { // from class: com.luutinhit.launcher6.j2
            @Override // java.lang.Runnable
            public final void run() {
                HandlerThread handlerThread2 = LauncherModel.f17119A;
                LauncherModel launcherModel2 = LauncherModel.this;
                FastBitmapDrawable.j();
                InterfaceC1597l2 m6 = launcherModel2.m();
                if (m6 != null && m5 == m6) {
                    ArrayList arrayList3 = new ArrayList(0);
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        m6.bindShortcutsChanged((ArrayList) entry2.getValue(), arrayList3, (com.luutinhit.launcher6.compat.q) entry2.getKey());
                    }
                    ArrayList arrayList4 = arrayList;
                    if (!arrayList4.isEmpty()) {
                        m6.bindAppsUpdated(arrayList4);
                    }
                }
                runnableC1668x1.run();
            }
        });
    }

    private final void b() {
        P2 p22 = (P2) this.f19109l;
        Bitmap bitmap = (Bitmap) this.f19110m;
        synchronized (((l3) p22.f17277m).f18439b) {
            ((l3) p22.f17277m).f18439b.add(bitmap);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19108k) {
            case 0:
                String str = Launcher.USER_HAS_MIGRATED;
                Launcher launcher = (Launcher) this.f19109l;
                launcher.getClass();
                com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                Workspace workspace = launcher.mWorkspace;
                workspace.getClass();
                Objects.toString(b2);
                HashSet hashSet = new HashSet(1);
                String str2 = (String) this.f19110m;
                hashSet.add(str2);
                Launcher launcher2 = workspace.f17487b1;
                HandlerThread handlerThread = LauncherModel.f17119A;
                Objects.toString(launcher2);
                Objects.toString(b2);
                Objects.toString(b2);
                LauncherModel.g(launcher2, LauncherModel.i(LauncherModel.f17124F, new P2(4, str2, b2)));
                workspace.q1(hashSet, b2);
                return;
            case 1:
                ((R0) this.f19109l).dispatchDraw((Canvas) this.f19110m);
                return;
            case 2:
                Launcher.f((Launcher) this.f19109l, (Pair) this.f19110m);
                return;
            case 3:
                HandlerThread handlerThread2 = LauncherModel.f17119A;
                LauncherModel launcherModel = (LauncherModel) this.f19109l;
                launcherModel.getClass();
                int i6 = 5;
                launcherModel.f17134n.d(new RunnableC1648s1(i6, (W1) this.f19110m, new ArrayList((ArrayList) launcherModel.f17142v.f429l)));
                return;
            case 4:
                a();
                return;
            case 5:
                HandlerThread handlerThread3 = LauncherModel.f17119A;
                W1 w1 = (W1) this.f19109l;
                Launcher.h((Launcher) w1.f17426b, (com.luutinhit.launcher6.appslibrary.n) w1.f17427c, (ArrayList) this.f19110m);
                return;
            case 6:
                int i7 = LauncherRootView.f17151q;
                ((LauncherRootView) this.f19109l).dispatchDraw((Canvas) this.f19110m);
                return;
            case 7:
                T2 t22 = (T2) this.f19109l;
                View view = (View) this.f19110m;
                if (view instanceof BubbleTextView) {
                    ((BubbleTextView) view).f16589i1.b(8, true);
                } else if (view instanceof C1553a2) {
                    DeleteCircleView deleteCircleView = ((C1553a2) view).f17569r;
                    Objects.toString(deleteCircleView);
                    if (deleteCircleView != null) {
                        deleteCircleView.b(8, true);
                    }
                }
                V2 v22 = t22.f17371l;
                Animator animator = (Animator) v22.f17414x.get(view);
                if (animator != null) {
                    animator.cancel();
                }
                Animator animator2 = (Animator) v22.f17415y.get(view);
                if (animator2 != null) {
                    animator2.start();
                    return;
                }
                return;
            case 8:
                b();
                return;
            default:
                j3 j3Var = (j3) this.f19109l;
                Bitmap bitmap = (Bitmap) this.f19110m;
                synchronized (j3Var.f18417i.f18439b) {
                    j3Var.f18417i.f18439b.add(bitmap);
                }
                return;
        }
    }
}
