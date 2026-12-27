package B;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import t3.C2133c;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

/* loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f189k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f190l;

    public /* synthetic */ g(int i6, Object obj) {
        this.f189k = i6;
        this.f190l = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f189k) {
            case 0:
                ((CoordinatorLayout) this.f190l).i(0);
                return true;
            case 1:
                H2.i iVar = (H2.i) this.f190l;
                float rotation = iVar.f1494s.getRotation();
                if (iVar.f1490o != rotation) {
                    iVar.f1490o = rotation;
                    iVar.p();
                    return true;
                }
                return true;
            default:
                C2133c c2133c = (C2133c) this.f190l;
                c2133c.h();
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = c2133c.f24127F;
                if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.isAttachedToWindow() && !c2133c.f24137l) {
                    c2133c.d();
                }
                return true;
        }
    }
}
