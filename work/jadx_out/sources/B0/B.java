package B0;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class B extends p {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f196k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f197l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f198m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ j f199n;

    public B(j jVar, ViewGroup viewGroup, View view, View view2) {
        this.f199n = jVar;
        this.f196k = viewGroup;
        this.f197l = view;
        this.f198m = view2;
    }

    @Override // B0.p, B0.n
    public final void b() {
        this.f196k.getOverlay().remove(this.f197l);
    }

    @Override // B0.n
    public final void c(o oVar) {
        this.f198m.setTag(R.id.save_overlay_view, null);
        this.f196k.getOverlay().remove(this.f197l);
        oVar.z(this);
    }

    @Override // B0.p, B0.n
    public final void d() {
        View view = this.f197l;
        if (view.getParent() == null) {
            this.f196k.getOverlay().add(view);
        } else {
            this.f199n.cancel();
        }
    }
}
