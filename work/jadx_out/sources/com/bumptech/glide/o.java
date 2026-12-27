package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.manager.q;
import com.bumptech.glide.manager.w;
import com.bumptech.glide.manager.x;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class o implements ComponentCallbacks2, com.bumptech.glide.manager.k {

    /* renamed from: u, reason: collision with root package name */
    public static final o1.e f6892u = (o1.e) ((o1.e) new o1.a().h(Bitmap.class)).s();

    /* renamed from: k, reason: collision with root package name */
    public final c f6893k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f6894l;

    /* renamed from: m, reason: collision with root package name */
    public final com.bumptech.glide.manager.j f6895m;

    /* renamed from: n, reason: collision with root package name */
    public final w f6896n;

    /* renamed from: o, reason: collision with root package name */
    public final q f6897o;

    /* renamed from: p, reason: collision with root package name */
    public final x f6898p;

    /* renamed from: q, reason: collision with root package name */
    public final A3.h f6899q;

    /* renamed from: r, reason: collision with root package name */
    public final com.bumptech.glide.manager.b f6900r;

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f6901s;

    /* renamed from: t, reason: collision with root package name */
    public o1.e f6902t;

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bumptech.glide.manager.k, com.bumptech.glide.manager.b] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.bumptech.glide.manager.j] */
    public o(c cVar, com.bumptech.glide.manager.j jVar, q qVar, Context context) {
        boolean z5;
        ?? r02;
        w wVar = new w(1);
        com.bumptech.glide.manager.d dVar = cVar.f6760p;
        this.f6898p = new x();
        A3.h hVar = new A3.h(28, this);
        this.f6899q = hVar;
        this.f6893k = cVar;
        this.f6895m = jVar;
        this.f6897o = qVar;
        this.f6896n = wVar;
        this.f6894l = context;
        Context applicationContext = context.getApplicationContext();
        n nVar = new n(this, wVar);
        dVar.getClass();
        if (android.support.v4.media.session.i.f(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Log.isLoggable("ConnectivityMonitor", 3);
        if (z5) {
            r02 = new com.bumptech.glide.manager.c(applicationContext, nVar);
        } else {
            r02 = new Object();
        }
        this.f6900r = r02;
        synchronized (cVar.f6761q) {
            if (!cVar.f6761q.contains(this)) {
                cVar.f6761q.add(this);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
        char[] cArr = s1.m.f23994a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            s1.m.f().post(hVar);
        } else {
            jVar.f(this);
        }
        jVar.f(r02);
        this.f6901s = new CopyOnWriteArrayList(cVar.f6757m.e);
        v(cVar.f6757m.a());
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void a() {
        this.f6898p.a();
        t();
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void b() {
        u();
        this.f6898p.b();
    }

    public l k(Class cls) {
        return new l(this.f6893k, this, cls, this.f6894l);
    }

    public l l() {
        return k(Bitmap.class).a(f6892u);
    }

    public l m() {
        return k(Drawable.class);
    }

    public final void n(View view) {
        o(new m(view));
    }

    public final void o(p1.f fVar) {
        if (fVar != null) {
            boolean w5 = w(fVar);
            o1.c i6 = fVar.i();
            if (!w5) {
                c cVar = this.f6893k;
                synchronized (cVar.f6761q) {
                    try {
                        ArrayList arrayList = cVar.f6761q;
                        int size = arrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            if (((o) obj).w(fVar)) {
                                return;
                            }
                        }
                        if (i6 != null) {
                            fVar.c(null);
                            i6.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void onDestroy() {
        this.f6898p.onDestroy();
        p();
        w wVar = this.f6896n;
        ArrayList e = s1.m.e((Set) wVar.f6888n);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            wVar.a((o1.c) obj);
        }
        ((HashSet) wVar.f6886l).clear();
        this.f6895m.g(this);
        this.f6895m.g(this.f6900r);
        s1.m.f().removeCallbacks(this.f6899q);
        this.f6893k.f(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
    }

    public final synchronized void p() {
        try {
            ArrayList e = s1.m.e(this.f6898p.f6889k);
            int size = e.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = e.get(i6);
                i6++;
                o((p1.f) obj);
            }
            this.f6898p.f6889k.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public l q(Uri uri) {
        return m().W(uri);
    }

    public l r(Integer num) {
        return m().X(num);
    }

    public l s(String str) {
        return m().Y(str);
    }

    public final synchronized void t() {
        w wVar = this.f6896n;
        wVar.f6887m = true;
        ArrayList e = s1.m.e((Set) wVar.f6888n);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            o1.c cVar = (o1.c) obj;
            if (cVar.isRunning()) {
                cVar.f();
                ((HashSet) wVar.f6886l).add(cVar);
            }
        }
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f6896n + ", treeNode=" + this.f6897o + "}";
    }

    public final synchronized void u() {
        w wVar = this.f6896n;
        int i6 = 0;
        wVar.f6887m = false;
        ArrayList e = s1.m.e((Set) wVar.f6888n);
        int size = e.size();
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            o1.c cVar = (o1.c) obj;
            if (!cVar.j() && !cVar.isRunning()) {
                cVar.g();
            }
        }
        ((HashSet) wVar.f6886l).clear();
    }

    public synchronized void v(o1.e eVar) {
        this.f6902t = (o1.e) ((o1.e) eVar.clone()).b();
    }

    public final synchronized boolean w(p1.f fVar) {
        o1.c i6 = fVar.i();
        if (i6 == null) {
            return true;
        }
        if (this.f6896n.a(i6)) {
            this.f6898p.f6889k.remove(fVar);
            fVar.c(null);
            return true;
        }
        return false;
    }
}
