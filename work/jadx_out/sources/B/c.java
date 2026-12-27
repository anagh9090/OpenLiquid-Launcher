package B;

import android.graphics.Rect;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public abstract class c {
    public boolean a(View view, Rect rect) {
        return false;
    }

    public boolean b(View view, View view2) {
        return false;
    }

    public boolean d(View view, View view2) {
        return false;
    }

    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        return false;
    }

    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        return false;
    }

    public boolean i(View view, View view2, float f6) {
        return false;
    }

    public void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        iArr[0] = iArr[0] + i8;
        iArr[1] = iArr[1] + i9;
        k(i9, view2);
    }

    public Parcelable o(View view) {
        return View.BaseSavedState.EMPTY_STATE;
    }

    public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        return false;
    }

    public boolean r(View view, MotionEvent motionEvent) {
        return false;
    }

    public void e() {
    }

    public void c(f fVar) {
    }

    public void k(int i6, View view) {
    }

    public void m(CoordinatorLayout coordinatorLayout, View view) {
    }

    public void n(View view, Parcelable parcelable) {
    }

    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
    }

    public void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
    }
}
