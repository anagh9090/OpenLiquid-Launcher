package com.google.android.material.appbar;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import u2.AbstractC2156a;

/* loaded from: classes.dex */
public class AppBarLayout$BaseBehavior<T> extends AbstractC2156a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f16038b;

    /* renamed from: d, reason: collision with root package name */
    public int f16040d;

    /* renamed from: f, reason: collision with root package name */
    public VelocityTracker f16041f;

    /* renamed from: c, reason: collision with root package name */
    public int f16039c = -1;
    public int e = -1;

    public AppBarLayout$BaseBehavior() {
    }

    @Override // B.c
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.e < 0) {
            this.e = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f16038b) {
            int i6 = this.f16039c;
            if (i6 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i6)) != -1) {
                int y5 = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y5 - this.f16040d) > this.e) {
                    this.f16040d = y5;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker = this.f16041f;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return false;
        }
        this.f16039c = -1;
        motionEvent.getX();
        motionEvent.getY();
        throw new ClassCastException();
    }

    @Override // u2.AbstractC2156a, B.c
    public /* synthetic */ boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        throw new ClassCastException();
    }

    @Override // B.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        throw new ClassCastException();
    }

    @Override // B.c
    public /* synthetic */ void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
        throw new ClassCastException();
    }

    @Override // B.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        throw new ClassCastException();
    }

    @Override // B.c
    public final void n(View view, Parcelable parcelable) {
        throw new ClassCastException();
    }

    @Override // B.c
    public final Parcelable o(View view) {
        throw new ClassCastException();
    }

    @Override // B.c
    public /* synthetic */ boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        throw new ClassCastException();
    }

    @Override // B.c
    public /* synthetic */ void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[RETURN] */
    @Override // B.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        if (motionEvent.getActionIndex() == 0) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        this.f16039c = motionEvent.getPointerId(i6);
                        this.f16040d = (int) (motionEvent.getY(i6) + 0.5f);
                    }
                    velocityTracker = this.f16041f;
                    if (velocityTracker != null) {
                        velocityTracker.addMovement(motionEvent);
                    }
                    if (!this.f16038b) {
                        return true;
                    }
                    return false;
                }
            } else {
                int findPointerIndex = motionEvent.findPointerIndex(this.f16039c);
                if (findPointerIndex != -1) {
                    this.f16040d = (int) motionEvent.getY(findPointerIndex);
                    view.getClass();
                    throw new ClassCastException();
                }
                return false;
            }
        } else {
            VelocityTracker velocityTracker2 = this.f16041f;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
                this.f16041f.computeCurrentVelocity(1000);
                this.f16041f.getYVelocity(this.f16039c);
                view.getClass();
                throw new ClassCastException();
            }
        }
        this.f16038b = false;
        this.f16039c = -1;
        VelocityTracker velocityTracker3 = this.f16041f;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.f16041f = null;
        }
        velocityTracker = this.f16041f;
        if (velocityTracker != null) {
        }
        if (!this.f16038b) {
        }
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
    }
}
