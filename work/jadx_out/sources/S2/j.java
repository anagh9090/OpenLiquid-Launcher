package S2;

import android.view.View;

/* loaded from: classes.dex */
public final class j implements View.OnLayoutChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f3071k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f3072l;

    public j(k kVar, View view) {
        this.f3072l = kVar;
        this.f3071k = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        View view2 = this.f3071k;
        if (view2.getVisibility() == 0) {
            this.f3072l.d(view2);
        }
    }
}
