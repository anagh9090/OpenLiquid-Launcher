package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.FloatArrayEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;

/* loaded from: classes.dex */
public abstract class ButtonDropTarget extends ConstraintLayout implements InterfaceC1640q0, InterfaceC1559c0, View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public Launcher f16601k;

    /* renamed from: l, reason: collision with root package name */
    public final int f16602l;

    /* renamed from: m, reason: collision with root package name */
    public SearchDropTargetBar f16603m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f16604n;

    /* renamed from: o, reason: collision with root package name */
    public final TextViewCustomFont f16605o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16606p;

    /* renamed from: q, reason: collision with root package name */
    public int f16607q;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f16608r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f16609s;

    /* renamed from: t, reason: collision with root package name */
    public AnimatorSet f16610t;

    /* renamed from: u, reason: collision with root package name */
    public ColorMatrix f16611u;

    /* renamed from: v, reason: collision with root package name */
    public ColorMatrix f16612v;

    /* renamed from: w, reason: collision with root package name */
    public ColorMatrix f16613w;

    public ButtonDropTarget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16607q = 0;
        this.f16602l = getResources().getDimensionPixelSize(R.dimen.drop_target_drag_padding);
        LayoutInflater.from(context).inflate(R.layout.icon_view_layout, (ViewGroup) this, true);
        this.f16604n = (ImageView) findViewById(R.id.icon_app);
        this.f16605o = (TextViewCustomFont) findViewById(R.id.icon_name);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void B(C1636p0 c1636p0) {
        if (!c1636p0.e) {
            c1636p0.f19058f.setColor(0);
            if (f3.f18258k) {
                w(this.f16608r.getDefaultColor());
                return;
            } else {
                this.f16609s.setColorFilter(null);
                setTextColor(this.f16608r);
                return;
            }
        }
        c1636p0.f19058f.setColor(this.f16607q);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        this.f16606p = false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        int i6;
        this.f16606p = y(interfaceC1624m0, obj);
        this.f16609s.setColorFilter(null);
        AnimatorSet animatorSet = this.f16610t;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f16610t = null;
        }
        setTextColor(this.f16608r);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (this.f16606p) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        viewGroup.setVisibility(i6);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void b(C1636p0 c1636p0) {
        c1636p0.f19058f.setColor(this.f16607q);
        if (f3.f18258k) {
            w(this.f16607q);
        } else {
            if (this.f16613w == null) {
                this.f16613w = new ColorMatrix();
            }
            C1632o0.c(this.f16607q, this.f16613w);
            this.f16609s.setColorFilter(new ColorMatrixColorFilter(this.f16613w));
            setTextColor(this.f16607q);
        }
        I2.D d6 = c1636p0.f19064m;
        if (d6 != null) {
            d6.f1552l.removeCallbacks(d6);
        }
        sendAccessibilityEvent(4);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final boolean e() {
        return this.f16606p;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void f(Rect rect) {
        super.getHitRect(rect);
        rect.bottom += this.f16602l;
        int[] iArr = new int[2];
        this.f16601k.getDragLayer().getDescendantCoordRelativeToSelf(this, iArr);
        rect.offsetTo(iArr[0], iArr[1]);
    }

    public int getTextColor() {
        return getTextColors().getDefaultColor();
    }

    public ColorStateList getTextColors() {
        TextViewCustomFont textViewCustomFont = this.f16605o;
        if (textViewCustomFont != null) {
            return textViewCustomFont.getTextColors();
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void h() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        T1.b().f17369f.c(this, null, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f16608r = getTextColors();
        ((Launcher) getContext()).getDeviceProfile().getClass();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public void s(C1636p0 c1636p0) {
        int paddingLeft;
        int i6;
        DragLayer dragLayer = this.f16601k.getDragLayer();
        Rect rect = new Rect();
        dragLayer.getViewRectRelativeToSelf(c1636p0.f19058f, rect);
        int intrinsicWidth = this.f16609s.getIntrinsicWidth();
        int intrinsicHeight = this.f16609s.getIntrinsicHeight();
        int measuredWidth = c1636p0.f19058f.getMeasuredWidth();
        int measuredHeight = c1636p0.f19058f.getMeasuredHeight();
        DragLayer dragLayer2 = this.f16601k.getDragLayer();
        Rect rect2 = new Rect();
        dragLayer2.getViewRectRelativeToSelf(this, rect2);
        if (f3.z(getResources())) {
            i6 = rect2.right - getPaddingRight();
            paddingLeft = i6 - intrinsicWidth;
        } else {
            paddingLeft = getPaddingLeft() + rect2.left;
            i6 = paddingLeft + intrinsicWidth;
        }
        int measuredHeight2 = ((getMeasuredHeight() - intrinsicHeight) / 2) + rect2.top;
        rect2.set(paddingLeft, measuredHeight2, i6, measuredHeight2 + intrinsicHeight);
        rect2.offset((-(measuredWidth - intrinsicWidth)) / 2, (-(measuredHeight - intrinsicHeight)) / 2);
        this.f16603m.f17348o = true;
        dragLayer.animateView(c1636p0.f19058f, rect, rect2, rect2.width() / rect.width(), 1.0f, 1.0f, 0.1f, 0.1f, 285, new DecelerateInterpolator(2.0f), new LinearInterpolator(), new RunnableC1672y1(1, this, c1636p0), 0, null);
    }

    @TargetApi(17)
    public void setDrawable(int i6) {
        Drawable drawable = getContext().getDrawable(i6);
        this.f16609s = drawable;
        this.f16604n.setImageDrawable(drawable);
    }

    public void setLauncher(Launcher launcher) {
        this.f16601k = launcher;
    }

    public void setSearchDropTargetBar(SearchDropTargetBar searchDropTargetBar) {
        this.f16603m = searchDropTargetBar;
    }

    public void setText(CharSequence charSequence) {
        this.f16605o.setText(charSequence);
    }

    @Keep
    public void setTextColor(int i6) {
        this.f16605o.setTextColor(i6);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final boolean u(C1636p0 c1636p0) {
        return y(c1636p0.f19059h, c1636p0.g);
    }

    public final void w(int i6) {
        AnimatorSet animatorSet = this.f16610t;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f16610t = animatorSet2;
        animatorSet2.setDuration(120);
        if (this.f16611u == null) {
            this.f16611u = new ColorMatrix();
            this.f16612v = new ColorMatrix();
            this.f16613w = new ColorMatrix();
        }
        C1632o0.c(getTextColor(), this.f16611u);
        C1632o0.c(i6, this.f16612v);
        ValueAnimator ofObject = ValueAnimator.ofObject(new FloatArrayEvaluator(this.f16613w.getArray()), this.f16611u.getArray(), this.f16612v.getArray());
        ofObject.addUpdateListener(new C1566e(2, this));
        this.f16610t.play(ofObject);
        this.f16610t.play(ObjectAnimator.ofArgb(this, "textColor", i6));
        this.f16610t.start();
    }

    public abstract void x(C1636p0 c1636p0);

    public abstract boolean y(InterfaceC1624m0 interfaceC1624m0, Object obj);

    @Override // com.luutinhit.launcher6.InterfaceC1640q0
    public final void z(C1636p0 c1636p0) {
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f16605o.setTextColor(colorStateList);
    }
}
