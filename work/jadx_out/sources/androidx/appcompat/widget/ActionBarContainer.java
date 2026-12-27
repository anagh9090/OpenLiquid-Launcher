package androidx.appcompat.widget;

import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import java.util.WeakHashMap;
import m.AbstractC1940t0;
import m.C1902a;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public boolean f5046k;

    /* renamed from: l, reason: collision with root package name */
    public View f5047l;

    /* renamed from: m, reason: collision with root package name */
    public View f5048m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f5049n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f5050o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f5051p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f5052q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5053r;

    /* renamed from: s, reason: collision with root package name */
    public final int f5054s;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1902a c1902a = new C1902a(this);
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(c1902a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21328a);
        boolean z5 = false;
        this.f5049n = obtainStyledAttributes.getDrawable(0);
        this.f5050o = obtainStyledAttributes.getDrawable(2);
        this.f5054s = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f5052q = true;
            this.f5051p = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f5052q ? !(this.f5049n != null || this.f5050o != null) : this.f5051p == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5049n;
        if (drawable != null && drawable.isStateful()) {
            this.f5049n.setState(getDrawableState());
        }
        Drawable drawable2 = this.f5050o;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f5050o.setState(getDrawableState());
        }
        Drawable drawable3 = this.f5051p;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f5051p.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5049n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5050o;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f5051p;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f5047l = findViewById(R.id.action_bar);
        this.f5048m = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f5046k && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        boolean z6 = true;
        if (this.f5052q) {
            Drawable drawable = this.f5051p;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f5049n != null) {
                if (this.f5047l.getVisibility() == 0) {
                    this.f5049n.setBounds(this.f5047l.getLeft(), this.f5047l.getTop(), this.f5047l.getRight(), this.f5047l.getBottom());
                } else {
                    View view = this.f5048m;
                    if (view != null && view.getVisibility() == 0) {
                        this.f5049n.setBounds(this.f5048m.getLeft(), this.f5048m.getTop(), this.f5048m.getRight(), this.f5048m.getBottom());
                    } else {
                        this.f5049n.setBounds(0, 0, 0, 0);
                    }
                }
            } else {
                z6 = false;
            }
            this.f5053r = false;
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f5047l == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f5054s) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f5047l == null) {
            return;
        }
        View.MeasureSpec.getMode(i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f5049n;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5049n);
        }
        this.f5049n = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f5047l;
            if (view != null) {
                this.f5049n.setBounds(view.getLeft(), this.f5047l.getTop(), this.f5047l.getRight(), this.f5047l.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f5052q ? !(this.f5049n != null || this.f5050o != null) : this.f5051p == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5051p;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5051p);
        }
        this.f5051p = drawable;
        boolean z5 = this.f5052q;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z5 && (drawable2 = this.f5051p) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z5 ? !(this.f5049n != null || this.f5050o != null) : this.f5051p == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f5050o;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5050o);
        }
        this.f5050o = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f5053r && this.f5050o != null) {
                throw null;
            }
        }
        boolean z5 = false;
        if (!this.f5052q ? !(this.f5049n != null || this.f5050o != null) : this.f5051p == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z5) {
        int i6;
        this.f5046k = z5;
        if (z5) {
            i6 = 393216;
        } else {
            i6 = 262144;
        }
        setDescendantFocusability(i6);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        boolean z5;
        super.setVisibility(i6);
        if (i6 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable = this.f5049n;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f5050o;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f5051p;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5049n;
        boolean z5 = this.f5052q;
        if (drawable != drawable2 || z5) {
            if (drawable != this.f5050o || !this.f5053r) {
                if ((drawable == this.f5051p && z5) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }

    public void setTabContainer(AbstractC1940t0 abstractC1940t0) {
    }
}
