package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.allapps.AllAppsContainerView;

/* renamed from: com.luutinhit.launcher6.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1623m extends FrameLayout implements InterfaceC1564d1 {

    /* renamed from: k, reason: collision with root package name */
    public final Rect f18991k;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f18992l;

    /* renamed from: m, reason: collision with root package name */
    public final int f18993m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f18994n;

    /* renamed from: o, reason: collision with root package name */
    public View f18995o;

    /* renamed from: p, reason: collision with root package name */
    public View f18996p;

    /* renamed from: q, reason: collision with root package name */
    public final int f18997q;

    public AbstractC1623m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18991k = new Rect();
        this.f18992l = new Rect();
        this.f18993m = getResources().getDimensionPixelSize(R.dimen.container_bounds_inset);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20306c, 0, 0);
        this.f18994n = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.container_max_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.container_min_margin);
        int i6 = ((Launcher) context).getDeviceProfile().f17819n;
        if (dimensionPixelSize > 0) {
            this.f18997q = Math.max(dimensionPixelSize2, (i6 - dimensionPixelSize) / 2);
        } else {
            this.f18997q = Math.max(dimensionPixelSize2, (int) getResources().getFraction(R.fraction.container_margin, i6, 1));
        }
    }

    public final void a() {
        Rect rect = this.f18991k;
        int i6 = rect.top;
        int i7 = this.f18993m;
        int i8 = i6 + i7;
        int i9 = rect.bottom + i7;
        int i10 = this.f18997q;
        new Rect(i10, i8, i10, i9);
        Rect rect2 = new Rect(0, 0, 0, 0);
        Rect rect3 = this.f18992l;
        if (!rect2.equals(rect3)) {
            rect3.set(rect2);
            setPadding(0, rect2.top, 0, rect2.bottom);
            InsetDrawable insetDrawable = new InsetDrawable(this.f18994n, rect2.left, 0, rect2.right, 0);
            this.f18995o.setBackground(insetDrawable.getConstantState().newDrawable());
            this.f18996p.setBackground(insetDrawable);
            this.f18996p.setPadding(0, 0, 0, 0);
            Rect rect4 = new Rect();
            insetDrawable.getPadding(rect4);
            AllAppsContainerView allAppsContainerView = (AllAppsContainerView) this;
            allAppsContainerView.f17600x.f19011a1.set(rect4);
            allAppsContainerView.f17596t.f21653v.set(rect4);
            allAppsContainerView.f17587A.d(rect4);
            int maxScrollbarWidth = allAppsContainerView.f17600x.getMaxScrollbarWidth();
            int max = Math.max(allAppsContainerView.f17588B, maxScrollbarWidth);
            boolean z5 = f3.z(allAppsContainerView.getResources());
            int i11 = allAppsContainerView.f17591E;
            if (z5) {
                allAppsContainerView.f17600x.setPadding(rect2.left + maxScrollbarWidth, i11, rect2.right + max, i11);
            } else {
                allAppsContainerView.f17600x.setPadding(rect2.left + max, i11, rect2.right + maxScrollbarWidth, i11);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) allAppsContainerView.f17601y.getLayoutParams();
            marginLayoutParams.leftMargin = rect2.left;
            marginLayoutParams.rightMargin = rect2.right;
            allAppsContainerView.f17601y.setLayoutParams(marginLayoutParams);
        }
    }

    public final View getContentView() {
        return this.f18996p;
    }

    public final View getRevealView() {
        return this.f18995o;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18996p = findViewById(R.id.main_content);
        this.f18995o = findViewById(R.id.reveal_view);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public final void setInsets(Rect rect) {
        this.f18991k.set(rect);
        a();
    }

    public final void setSearchBarBounds(Rect rect) {
        post(new RunnableC1562d(1, this));
    }
}
