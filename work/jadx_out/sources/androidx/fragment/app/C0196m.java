package androidx.fragment.app;

import android.view.View;

/* renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0196m extends r {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ o f6159k;

    public C0196m(o oVar) {
        this.f6159k = oVar;
    }

    @Override // androidx.fragment.app.r
    public final View c(int i6) {
        o oVar = this.f6159k;
        View view = oVar.f6185P;
        if (view != null) {
            return view.findViewById(i6);
        }
        throw new IllegalStateException("Fragment " + oVar + " does not have a view");
    }

    @Override // androidx.fragment.app.r
    public final boolean d() {
        if (this.f6159k.f6185P != null) {
            return true;
        }
        return false;
    }
}
