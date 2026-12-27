package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class n implements g {

    /* renamed from: k, reason: collision with root package name */
    public final Context f5981k;

    /* renamed from: l, reason: collision with root package name */
    public final L.d f5982l;

    /* renamed from: m, reason: collision with root package name */
    public final T1.j f5983m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f5984n;

    /* renamed from: o, reason: collision with root package name */
    public Handler f5985o;

    /* renamed from: p, reason: collision with root package name */
    public ThreadPoolExecutor f5986p;

    /* renamed from: q, reason: collision with root package name */
    public ThreadPoolExecutor f5987q;

    /* renamed from: r, reason: collision with root package name */
    public e2.e f5988r;

    public n(Context context, L.d dVar) {
        T1.j jVar = o.f5989d;
        this.f5984n = new Object();
        com.bumptech.glide.d.j(context, "Context cannot be null");
        this.f5981k = context.getApplicationContext();
        this.f5982l = dVar;
        this.f5983m = jVar;
    }

    public final void a() {
        synchronized (this.f5984n) {
            try {
                this.f5988r = null;
                Handler handler = this.f5985o;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f5985o = null;
                ThreadPoolExecutor threadPoolExecutor = this.f5987q;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f5986p = null;
                this.f5987q = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.emoji2.text.g
    public final void b(e2.e eVar) {
        synchronized (this.f5984n) {
            this.f5988r = eVar;
        }
        c();
    }

    public final void c() {
        synchronized (this.f5984n) {
            try {
                if (this.f5988r == null) {
                    return;
                }
                if (this.f5986p == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f5987q = threadPoolExecutor;
                    this.f5986p = threadPoolExecutor;
                }
                this.f5986p.execute(new B3.l(5, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final L.i d() {
        try {
            T1.j jVar = this.f5983m;
            Context context = this.f5981k;
            L.d dVar = this.f5982l;
            jVar.getClass();
            Object[] objArr = {dVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            E1.h a6 = L.c.a(context, Collections.unmodifiableList(arrayList));
            int i6 = a6.f1070k;
            if (i6 == 0) {
                L.i[] iVarArr = (L.i[]) ((List) a6.f1071l).get(0);
                if (iVarArr != null && iVarArr.length != 0) {
                    return iVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException(AbstractC1854a.n(i6, "fetchFonts failed (", ")"));
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
