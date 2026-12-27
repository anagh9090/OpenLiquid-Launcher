package x3;

import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;

/* renamed from: x3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2237e implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public boolean f25033k;

    /* renamed from: l, reason: collision with root package name */
    public final int f25034l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ OverScrollLayout f25035m;

    public RunnableC2237e(OverScrollLayout overScrollLayout) {
        ViewConfiguration viewConfiguration;
        this.f25035m = overScrollLayout;
        viewConfiguration = overScrollLayout.configuration;
        this.f25034l = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    @Override // java.lang.Runnable
    public final void run() {
        OverScroller overScroller;
        boolean z5;
        OverScroller overScroller2;
        if (!this.f25033k) {
            OverScrollLayout overScrollLayout = this.f25035m;
            overScroller = overScrollLayout.flingScroller;
            if (overScroller.computeScrollOffset()) {
                z5 = overScrollLayout.canOverScrollVertical;
                boolean z6 = true;
                if (!z5 ? !(!overScrollLayout.k() || !overScrollLayout.l()) : !(!overScrollLayout.j() || !overScrollLayout.m())) {
                    z6 = false;
                }
                overScroller2 = overScrollLayout.flingScroller;
                float currVelocity = overScroller2.getCurrVelocity();
                int i6 = this.f25034l;
                if (z6) {
                    if (currVelocity > i6) {
                        OverScrollLayout.i(overScrollLayout, currVelocity);
                    }
                } else if (currVelocity > i6) {
                    overScrollLayout.postDelayed(this, 10L);
                }
            }
        }
    }
}
