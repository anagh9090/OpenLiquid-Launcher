package androidx.fragment.app;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class p extends r implements androidx.lifecycle.N, androidx.lifecycle.r, E {

    /* renamed from: k, reason: collision with root package name */
    public final FragmentActivity f6213k;

    /* renamed from: l, reason: collision with root package name */
    public final FragmentActivity f6214l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f6215m;

    /* renamed from: n, reason: collision with root package name */
    public final B f6216n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f6217o;

    public p(FragmentActivity fragmentActivity) {
        this.f6217o = fragmentActivity;
        Handler handler = new Handler();
        this.f6216n = new B();
        this.f6213k = fragmentActivity;
        this.f6214l = fragmentActivity;
        this.f6215m = handler;
    }

    @Override // androidx.fragment.app.r
    public final View c(int i6) {
        return this.f6217o.findViewById(i6);
    }

    @Override // androidx.fragment.app.r
    public final boolean d() {
        Window window = this.f6217o.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.N
    public final androidx.lifecycle.M t() {
        return this.f6217o.t();
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t u() {
        return this.f6217o.f6050B;
    }

    @Override // androidx.fragment.app.E
    public final void b() {
    }
}
