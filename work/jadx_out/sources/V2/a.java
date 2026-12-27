package V2;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f3762k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f3763l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ G2.a f3764m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f3765n;

    public a(ExpandableBehavior expandableBehavior, View view, int i6, G2.a aVar) {
        this.f3765n = expandableBehavior;
        this.f3762k = view;
        this.f3763l = i6;
        this.f3764m = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f3762k;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f3765n;
        if (expandableBehavior.f16465a == this.f3763l) {
            Object obj = this.f3764m;
            expandableBehavior.s((View) obj, view, ((FloatingActionButton) obj).f16259y.f1278k, false);
        }
        return false;
    }
}
