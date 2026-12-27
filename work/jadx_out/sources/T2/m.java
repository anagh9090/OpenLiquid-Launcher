package T2;

import O.G;
import O.S;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import l.ViewOnKeyListenerC1872B;
import l.ViewOnKeyListenerC1878e;

/* loaded from: classes.dex */
public final class m implements View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3237k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3238l;

    public /* synthetic */ m(int i6, Object obj) {
        this.f3237k = i6;
        this.f3238l = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object obj = this.f3238l;
        switch (this.f3237k) {
            case 0:
                ((p) obj).f();
                return;
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = S.f2213a;
                G.c(view2);
                return;
            case 2:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f3237k) {
            case 0:
                p pVar = (p) this.f3238l;
                AccessibilityManager accessibilityManager = pVar.f3252q;
                if (accessibilityManager != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new P.b(pVar.f3246k));
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                ViewOnKeyListenerC1878e viewOnKeyListenerC1878e = (ViewOnKeyListenerC1878e) this.f3238l;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC1878e.f22148H;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC1878e.f22148H = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1878e.f22148H.removeGlobalOnLayoutListener(viewOnKeyListenerC1878e.f22158s);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            default:
                ViewOnKeyListenerC1872B viewOnKeyListenerC1872B = (ViewOnKeyListenerC1872B) this.f3238l;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC1872B.f22116y;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC1872B.f22116y = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1872B.f22116y.removeGlobalOnLayoutListener(viewOnKeyListenerC1872B.f22110s);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
