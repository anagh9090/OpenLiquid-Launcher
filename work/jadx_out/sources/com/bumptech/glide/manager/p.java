package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public final class p implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final d f6866p = new d(2);

    /* renamed from: k, reason: collision with root package name */
    public volatile com.bumptech.glide.o f6867k;

    /* renamed from: l, reason: collision with root package name */
    public final o f6868l;

    /* renamed from: m, reason: collision with root package name */
    public final C2039e f6869m = new C2044j(0);

    /* renamed from: n, reason: collision with root package name */
    public final i f6870n;

    /* renamed from: o, reason: collision with root package name */
    public final m f6871o;

    /* JADX WARN: Type inference failed for: r0v0, types: [r.e, r.j] */
    public p(o oVar) {
        i eVar;
        oVar = oVar == null ? f6866p : oVar;
        this.f6868l = oVar;
        this.f6871o = new m(oVar);
        if (g1.v.f21476f && g1.v.e) {
            eVar = new h();
        } else {
            eVar = new e(0);
        }
        this.f6870n = eVar;
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void b(List list, C2039e c2039e) {
        View view;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                androidx.fragment.app.o oVar = (androidx.fragment.app.o) it.next();
                if (oVar != null && (view = oVar.f6185P) != null) {
                    c2039e.put(view, oVar);
                    b(oVar.l().f6010c.w(), c2039e);
                }
            }
        }
    }

    public final com.bumptech.glide.o c(Context context) {
        if (context != null) {
            char[] cArr = s1.m.f23994a;
            if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return d((FragmentActivity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return c(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f6867k == null) {
                synchronized (this) {
                    try {
                        if (this.f6867k == null) {
                            this.f6867k = this.f6868l.build(com.bumptech.glide.c.b(context.getApplicationContext()), new T1.j(29), new d(1), context.getApplicationContext());
                        }
                    } finally {
                    }
                }
            }
            return this.f6867k;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public final com.bumptech.glide.o d(FragmentActivity fragmentActivity) {
        boolean z5;
        boolean z6;
        char[] cArr = s1.m.f23994a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return c(fragmentActivity.getApplicationContext());
        }
        if (!fragmentActivity.isDestroyed()) {
            this.f6870n.a(fragmentActivity);
            Activity a6 = a(fragmentActivity);
            if (a6 != null && a6.isFinishing()) {
                z6 = false;
            } else {
                z6 = true;
            }
            return this.f6871o.a(fragmentActivity, com.bumptech.glide.c.b(fragmentActivity.getApplicationContext()), fragmentActivity.f4779n, fragmentActivity.B(), z6);
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
