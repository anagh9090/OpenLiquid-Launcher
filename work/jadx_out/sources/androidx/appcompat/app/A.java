package androidx.appcompat.app;

import O.G;
import O.S;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class A extends e5.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4835k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C f4836l;

    public /* synthetic */ A(C c6, int i6) {
        this.f4835k = i6;
        this.f4836l = c6;
    }

    @Override // O.Y
    public final void a() {
        View view;
        C c6 = this.f4836l;
        switch (this.f4835k) {
            case 0:
                if (c6.f4868w && (view = c6.f4860o) != null) {
                    view.setTranslationY(0.0f);
                    c6.f4857l.setTranslationY(0.0f);
                }
                c6.f4857l.setVisibility(8);
                c6.f4857l.setTransitioning(false);
                c6.f4848A = null;
                g2.g gVar = c6.f4864s;
                if (gVar != null) {
                    gVar.M(c6.f4863r);
                    c6.f4863r = null;
                    c6.f4864s = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c6.f4856k;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = S.f2213a;
                    G.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                c6.f4848A = null;
                c6.f4857l.requestLayout();
                return;
        }
    }
}
