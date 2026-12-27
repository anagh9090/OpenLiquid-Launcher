package w2;

import O.S;
import V.d;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import h5.RunnableC1812p;
import java.util.WeakHashMap;

/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2178a extends d {

    /* renamed from: a, reason: collision with root package name */
    public int f24532a;

    /* renamed from: b, reason: collision with root package name */
    public int f24533b = -1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f24534c;

    public C2178a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f24534c = swipeDismissBehavior;
    }

    @Override // V.d
    public final int a(int i6, View view) {
        boolean z5;
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = S.f2213a;
        if (view.getLayoutDirection() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i7 = this.f24534c.f16053c;
        if (i7 == 0) {
            if (z5) {
                width = this.f24532a - view.getWidth();
                width2 = this.f24532a;
            } else {
                width = this.f24532a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i7 == 1) {
            if (z5) {
                width = this.f24532a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f24532a - view.getWidth();
                width2 = this.f24532a;
            }
        } else {
            width = this.f24532a - view.getWidth();
            width2 = view.getWidth() + this.f24532a;
        }
        return Math.min(Math.max(width, i6), width2);
    }

    @Override // V.d
    public final int b(View view, int i6) {
        return view.getTop();
    }

    @Override // V.d
    public final int c(View view) {
        return view.getWidth();
    }

    @Override // V.d
    public final void g(int i6, View view) {
        this.f24533b = i6;
        this.f24532a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // V.d
    public final void i(View view, int i6, int i7) {
        float f6 = this.f24532a;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f24534c;
        float f7 = (width * swipeDismissBehavior.f16054d) + f6;
        float width2 = (view.getWidth() * swipeDismissBehavior.e) + this.f24532a;
        float f8 = i6;
        if (f8 <= f7) {
            view.setAlpha(1.0f);
        } else if (f8 >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f8 - f7) / (width2 - f7))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        if (java.lang.Math.abs(r9.getLeft() - r8.f24532a) >= java.lang.Math.round(r9.getWidth() * 0.5f)) goto L27;
     */
    @Override // V.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, float f6, float f7) {
        int i6;
        boolean z5;
        this.f24533b = -1;
        int width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f24534c;
        boolean z6 = true;
        if (f6 != 0.0f) {
            WeakHashMap weakHashMap = S.f2213a;
            if (view.getLayoutDirection() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i7 = swipeDismissBehavior.f16053c;
            if (i7 != 2) {
                if (i7 == 0) {
                    i6 = this.f24532a;
                    z6 = false;
                } else {
                    i6 = this.f24532a;
                    z6 = false;
                }
            }
            int left = view.getLeft();
            int i8 = this.f24532a;
            if (left < i8) {
                i6 = i8 - width;
            } else {
                i6 = i8 + width;
            }
        }
        if (swipeDismissBehavior.f16051a.q(i6, view.getTop())) {
            RunnableC1812p runnableC1812p = new RunnableC1812p(swipeDismissBehavior, view, z6);
            WeakHashMap weakHashMap2 = S.f2213a;
            view.postOnAnimation(runnableC1812p);
        }
    }

    @Override // V.d
    public final boolean k(int i6, View view) {
        int i7 = this.f24533b;
        if ((i7 == -1 || i7 == i6) && this.f24534c.s(view)) {
            return true;
        }
        return false;
    }

    @Override // V.d
    public final void h(int i6) {
    }
}
