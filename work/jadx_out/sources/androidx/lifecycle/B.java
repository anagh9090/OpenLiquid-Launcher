package androidx.lifecycle;

import android.os.Handler;

/* loaded from: classes.dex */
public final class B implements r {

    /* renamed from: s, reason: collision with root package name */
    public static final B f6236s = new B();

    /* renamed from: k, reason: collision with root package name */
    public int f6237k;

    /* renamed from: l, reason: collision with root package name */
    public int f6238l;

    /* renamed from: o, reason: collision with root package name */
    public Handler f6241o;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6239m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6240n = true;

    /* renamed from: p, reason: collision with root package name */
    public final t f6242p = new t(this);

    /* renamed from: q, reason: collision with root package name */
    public final B3.l f6243q = new B3.l(6, this);

    /* renamed from: r, reason: collision with root package name */
    public final R0.f f6244r = new R0.f(29, this);

    public final void b() {
        int i6 = this.f6238l + 1;
        this.f6238l = i6;
        if (i6 == 1) {
            if (this.f6239m) {
                this.f6242p.d(EnumC0209l.ON_RESUME);
                this.f6239m = false;
            } else {
                Handler handler = this.f6241o;
                I4.d.b(handler);
                handler.removeCallbacks(this.f6243q);
            }
        }
    }

    @Override // androidx.lifecycle.r
    public final t u() {
        return this.f6242p;
    }
}
