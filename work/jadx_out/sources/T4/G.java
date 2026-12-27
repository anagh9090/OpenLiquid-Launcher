package T4;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class G implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final B f3337k;

    /* renamed from: l, reason: collision with root package name */
    public final y f3338l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3339m;

    /* renamed from: n, reason: collision with root package name */
    public final String f3340n;

    /* renamed from: o, reason: collision with root package name */
    public final n f3341o;

    /* renamed from: p, reason: collision with root package name */
    public final p f3342p;

    /* renamed from: q, reason: collision with root package name */
    public final J f3343q;

    /* renamed from: r, reason: collision with root package name */
    public final G f3344r;

    /* renamed from: s, reason: collision with root package name */
    public final G f3345s;

    /* renamed from: t, reason: collision with root package name */
    public final G f3346t;

    /* renamed from: u, reason: collision with root package name */
    public final long f3347u;

    /* renamed from: v, reason: collision with root package name */
    public final long f3348v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.h f3349w;

    public G(F f6) {
        this.f3337k = f6.f3326a;
        this.f3338l = f6.f3327b;
        this.f3339m = f6.f3328c;
        this.f3340n = f6.f3329d;
        this.f3341o = f6.e;
        o oVar = f6.f3330f;
        oVar.getClass();
        this.f3342p = new p(oVar);
        this.f3343q = f6.g;
        this.f3344r = f6.f3331h;
        this.f3345s = f6.f3332i;
        this.f3346t = f6.f3333j;
        this.f3347u = f6.f3334k;
        this.f3348v = f6.f3335l;
        this.f3349w = f6.f3336m;
    }

    public final String a(String str) {
        String c6 = this.f3342p.c(str);
        if (c6 != null) {
            return c6;
        }
        return null;
    }

    public final boolean c() {
        int i6 = this.f3339m;
        if (i6 >= 200 && i6 < 300) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        J j6 = this.f3343q;
        if (j6 != null) {
            j6.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, T4.F] */
    public final F g() {
        ?? obj = new Object();
        obj.f3326a = this.f3337k;
        obj.f3327b = this.f3338l;
        obj.f3328c = this.f3339m;
        obj.f3329d = this.f3340n;
        obj.e = this.f3341o;
        obj.f3330f = this.f3342p.e();
        obj.g = this.f3343q;
        obj.f3331h = this.f3344r;
        obj.f3332i = this.f3345s;
        obj.f3333j = this.f3346t;
        obj.f3334k = this.f3347u;
        obj.f3335l = this.f3348v;
        obj.f3336m = this.f3349w;
        return obj;
    }

    public final String toString() {
        return "Response{protocol=" + this.f3338l + ", code=" + this.f3339m + ", message=" + this.f3340n + ", url=" + this.f3337k.f3316a + '}';
    }
}
