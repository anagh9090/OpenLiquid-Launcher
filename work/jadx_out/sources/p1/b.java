package p1;

import android.graphics.drawable.Drawable;
import s1.m;

/* loaded from: classes.dex */
public abstract class b implements f {

    /* renamed from: k, reason: collision with root package name */
    public final int f23422k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23423l;

    /* renamed from: m, reason: collision with root package name */
    public o1.c f23424m;

    public b() {
        if (m.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f23422k = Integer.MIN_VALUE;
            this.f23423l = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    @Override // p1.f
    public final void c(o1.c cVar) {
        this.f23424m = cVar;
    }

    @Override // p1.f
    public final void f(o1.f fVar) {
        fVar.l(this.f23422k, this.f23423l);
    }

    @Override // p1.f
    public final o1.c i() {
        return this.f23424m;
    }

    @Override // com.bumptech.glide.manager.k
    public final void a() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }

    @Override // p1.f
    public void d(Drawable drawable) {
    }

    @Override // p1.f
    public final void g(o1.f fVar) {
    }

    @Override // p1.f
    public final void h(Drawable drawable) {
    }
}
