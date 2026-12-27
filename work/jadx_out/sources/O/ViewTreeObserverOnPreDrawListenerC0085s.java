package O;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: O.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0085s implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final View f2287k;

    /* renamed from: l, reason: collision with root package name */
    public ViewTreeObserver f2288l;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f2289m;

    public ViewTreeObserverOnPreDrawListenerC0085s(View view, Runnable runnable) {
        this.f2287k = view;
        this.f2288l = view.getViewTreeObserver();
        this.f2289m = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            ViewTreeObserverOnPreDrawListenerC0085s viewTreeObserverOnPreDrawListenerC0085s = new ViewTreeObserverOnPreDrawListenerC0085s(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0085s);
            view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0085s);
            return;
        }
        throw new NullPointerException("view == null");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f2288l.isAlive();
        View view = this.f2287k;
        if (isAlive) {
            this.f2288l.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f2289m.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f2288l = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f2288l.isAlive();
        View view2 = this.f2287k;
        if (isAlive) {
            this.f2288l.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
