package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class P2 implements r3, InterfaceC1630n2 {

    /* renamed from: n, reason: collision with root package name */
    public static boolean f17273n = false;

    /* renamed from: o, reason: collision with root package name */
    public static P2 f17274o;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17275k;

    /* renamed from: l, reason: collision with root package name */
    public Object f17276l;

    /* renamed from: m, reason: collision with root package name */
    public Object f17277m;

    public /* synthetic */ P2() {
        this.f17275k = 2;
    }

    public static synchronized P2 c(PackageManager packageManager) {
        P2 p22;
        synchronized (P2.class) {
            try {
                if (!f17273n) {
                    Pair r5 = f3.r(packageManager, "com.luutinhit.launcher6.action.PARTNER_CUSTOMIZATION");
                    if (r5 != null) {
                        f17274o = new P2(0, (String) r5.first, (Resources) r5.second);
                    }
                    f17273n = true;
                }
                p22 = f17274o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p22;
    }

    public void a() {
        synchronized (((LinkedList) this.f17276l)) {
            ((LinkedList) this.f17276l).clear();
        }
    }

    public void b() {
        LinkedList linkedList = new LinkedList();
        synchronized (((LinkedList) this.f17276l)) {
            linkedList.addAll((LinkedList) this.f17276l);
            ((LinkedList) this.f17276l).clear();
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public void d(Runnable runnable) {
        synchronized (((LinkedList) this.f17276l)) {
            ((LinkedList) this.f17276l).add(runnable);
            if (((LinkedList) this.f17276l).size() == 1) {
                LinkedList linkedList = (LinkedList) this.f17276l;
                if (linkedList.size() > 0) {
                    ((HandlerC1551a0) this.f17277m).sendEmptyMessage(1);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1630n2
    public boolean g(P0 p02, AbstractC1584i1 abstractC1584i1, ComponentName componentName) {
        switch (this.f17275k) {
            case 4:
                if (componentName.getPackageName().equals((String) this.f17276l) && abstractC1584i1.f18356A.equals((com.luutinhit.launcher6.compat.q) this.f17277m)) {
                    return true;
                }
                return false;
            default:
                com.luutinhit.launcher6.compat.q qVar = abstractC1584i1.f18356A;
                ComponentName componentName2 = (ComponentName) this.f17276l;
                if (qVar == null) {
                    return componentName.equals(componentName2);
                }
                if (componentName.equals(componentName2) && abstractC1584i1.f18356A.equals((com.luutinhit.launcher6.compat.q) this.f17277m)) {
                    return true;
                }
                return false;
        }
    }

    @Override // com.luutinhit.launcher6.r3
    public boolean h(AbstractC1584i1 abstractC1584i1, View view, FolderIcon folderIcon) {
        boolean z5;
        View Q02;
        switch (this.f17275k) {
            case 1:
                if ((abstractC1584i1 instanceof W2) && (view instanceof BubbleTextView) && ((HashSet) this.f17276l).contains(abstractC1584i1)) {
                    W2 w22 = (W2) abstractC1584i1;
                    BubbleTextView bubbleTextView = (BubbleTextView) view;
                    Workspace workspace = (Workspace) this.f17277m;
                    workspace.getClass();
                    Objects.toString(bubbleTextView);
                    Drawable icon = bubbleTextView.getIcon();
                    boolean z6 = true;
                    if ((icon instanceof PreloadIconDrawable) && ((PreloadIconDrawable) icon).f17300i < 1.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    X0 x02 = workspace.f17488c1;
                    if (w22.h(3) == z5) {
                        z6 = false;
                    }
                    bubbleTextView.m0(w22, x02, z6);
                    if (folderIcon != null) {
                        folderIcon.invalidate();
                    }
                    long j6 = w22.f18359m;
                    if (j6 >= 0 && (Q02 = workspace.Q0(new com.google.android.gms.internal.ads.J(j6))) != null) {
                        Q02.invalidate();
                    }
                }
                return false;
            default:
                if (!((r3) this.f17276l).h(abstractC1584i1, view, folderIcon)) {
                    return false;
                }
                ((View[]) this.f17277m)[0] = view;
                return true;
        }
    }

    public /* synthetic */ P2(int i6, Object obj, Object obj2) {
        this.f17275k = i6;
        this.f17276l = obj;
        this.f17277m = obj2;
    }

    public /* synthetic */ P2(Object obj, Object obj2, int i6, boolean z5) {
        this.f17275k = i6;
        this.f17277m = obj;
        this.f17276l = obj2;
    }
}
