package B0;

import android.view.ViewGroup;

/* renamed from: B0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0004e extends p {

    /* renamed from: k, reason: collision with root package name */
    public boolean f220k = false;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f221l;

    public C0004e(ViewGroup viewGroup) {
        this.f221l = viewGroup;
    }

    @Override // B0.p, B0.n
    public final void b() {
        com.bumptech.glide.d.g0(this.f221l, false);
    }

    @Override // B0.n
    public final void c(o oVar) {
        if (!this.f220k) {
            com.bumptech.glide.d.g0(this.f221l, false);
        }
        oVar.z(this);
    }

    @Override // B0.p, B0.n
    public final void d() {
        com.bumptech.glide.d.g0(this.f221l, true);
    }

    @Override // B0.p, B0.n
    public final void e() {
        com.bumptech.glide.d.g0(this.f221l, false);
        this.f220k = true;
    }
}
