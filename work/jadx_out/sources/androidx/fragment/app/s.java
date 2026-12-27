package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f6223k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ t f6224l;

    public s(t tVar, H h6) {
        this.f6224l = tVar;
        this.f6223k = h6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        H h6 = this.f6223k;
        h6.k();
        C0191h.f((ViewGroup) h6.f6073c.f6185P.getParent(), this.f6224l.f6225k.z()).e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
