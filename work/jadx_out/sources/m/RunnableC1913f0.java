package m;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: m.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1913f0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22509k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractViewOnTouchListenerC1915g0 f22510l;

    public /* synthetic */ RunnableC1913f0(AbstractViewOnTouchListenerC1915g0 abstractViewOnTouchListenerC1915g0, int i6) {
        this.f22509k = i6;
        this.f22510l = abstractViewOnTouchListenerC1915g0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22509k) {
            case 0:
                ViewParent parent = this.f22510l.f22515n.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                AbstractViewOnTouchListenerC1915g0 abstractViewOnTouchListenerC1915g0 = this.f22510l;
                abstractViewOnTouchListenerC1915g0.a();
                View view = abstractViewOnTouchListenerC1915g0.f22515n;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC1915g0.e()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC1915g0.f22518q = true;
                    return;
                }
                return;
        }
    }
}
