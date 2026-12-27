package D3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.ConstraintLayoutRound;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import w3.X;
import w3.j0;

/* loaded from: classes.dex */
public abstract class d extends y {

    /* renamed from: P0, reason: collision with root package name */
    public Launcher f897P0;

    /* renamed from: Q0, reason: collision with root package name */
    public int f898Q0;

    /* renamed from: R0, reason: collision with root package name */
    public ValueAnimator f899R0;

    /* renamed from: S0, reason: collision with root package name */
    public int f900S0;

    /* renamed from: T0, reason: collision with root package name */
    public boolean f901T0;
    public boolean U0;

    /* renamed from: V0, reason: collision with root package name */
    public View f902V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f903W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f904X0;

    /* renamed from: Y0, reason: collision with root package name */
    public boolean f905Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f906Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f907a1;

    public d(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f898Q0 = -1;
        this.U0 = false;
        this.f903W0 = false;
        this.f904X0 = false;
        this.f905Y0 = false;
        this.f906Z0 = false;
        this.f907a1 = false;
        this.f897P0 = j0.l(context);
        this.f901T0 = o0();
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.isOnHomeWidgetPage});
                this.f904X0 = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
            } catch (Exception unused) {
            }
        }
    }

    public static void l0(View view, boolean z5, boolean z6, float f6) {
        int i6;
        if (view != null) {
            boolean z7 = true;
            if (z5) {
                view.setBackgroundResource(0);
                if (view.getElevation() != 0.0f) {
                    view.setElevation(0.0f);
                }
                if (view.getClipToOutline()) {
                    view.setClipToOutline(false);
                }
            } else {
                if (z6) {
                    i6 = R.drawable.round_rect_qsb_dark;
                } else {
                    i6 = R.drawable.round_rect_widget_white;
                }
                view.setBackgroundResource(i6);
                if (view.getElevation() != f6) {
                    view.setElevation(f6);
                }
                if (!view.getClipToOutline()) {
                    view.setClipToOutline(true);
                }
            }
            if (view instanceof LinearLayoutRound) {
                LinearLayoutRound linearLayoutRound = (LinearLayoutRound) view;
                if (!Launcher.isUseLiquidGlass || z5) {
                    z7 = false;
                }
                linearLayoutRound.setGlassEdgeEnabled(z7);
                linearLayoutRound.f18125B = false;
                return;
            }
            if (view instanceof ConstraintLayoutRound) {
                ConstraintLayoutRound constraintLayoutRound = (ConstraintLayoutRound) view;
                if (!Launcher.isUseLiquidGlass || z5) {
                    z7 = false;
                }
                constraintLayoutRound.setGlassEdgeEnabled(z7);
                constraintLayoutRound.f18021A = false;
            }
        }
    }

    public final void A0(int i6, int i7, int i8) {
        try {
            View deleteButton = getDeleteButton();
            if (deleteButton != null) {
                ViewGroup.LayoutParams layoutParams = deleteButton.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    boolean z5 = f3.z(getResources());
                    if (z5) {
                        i6 = 0;
                    }
                    if (!z5) {
                        i8 = 0;
                    }
                    if (layoutParams2.leftMargin == i6 && layoutParams2.topMargin == i7 && layoutParams2.rightMargin == i8) {
                        return;
                    }
                    layoutParams2.leftMargin = i6;
                    layoutParams2.topMargin = i7;
                    layoutParams2.rightMargin = i8;
                    deleteButton.setLayoutParams(layoutParams2);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final boolean B0(boolean z5, boolean z6) {
        if (B()) {
            b0();
            return false;
        }
        if (z5 && !q0()) {
            m0(true);
            if (B()) {
                b0();
                return true ^ z6;
            }
        }
        return false;
    }

    public abstract void C0();

    public final void D0(X x2) {
        Launcher launcher;
        if (this.U0 && (launcher = this.f897P0) != null) {
            launcher.removeOnTinyDBChangeListener(x2);
            this.U0 = false;
        }
    }

    public void E0(float f6) {
        if (B()) {
            b0();
        }
    }

    public final void F0() {
        Launcher launcher;
        float f6;
        try {
            View deleteButton = getDeleteButton();
            if (deleteButton != null && (launcher = this.f897P0) != null && launcher.getDeviceProfile() != null) {
                int i6 = -this.f897P0.getDeviceProfile().f17772C;
                if (this.f897P0.isRTL) {
                    f6 = -i6;
                } else {
                    f6 = i6;
                }
                deleteButton.setTranslationX(f6);
                deleteButton.setTranslationY(i6);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void G0() {
        boolean z5;
        boolean z6 = false;
        if (this.f904X0) {
            this.f905Y0 = true;
        } else {
            ViewParent parent = getParent();
            while (true) {
                if (parent != null) {
                    if (parent instanceof WidgetsContainerView) {
                        z5 = true;
                        break;
                    }
                    parent = parent.getParent();
                } else {
                    z5 = false;
                    break;
                }
            }
            this.f905Y0 = z5;
        }
        ViewParent parent2 = getParent();
        while (true) {
            if (parent2 == null) {
                break;
            }
            if (parent2 instanceof C1553a2) {
                z6 = true;
                break;
            }
            parent2 = parent2.getParent();
        }
        this.f906Z0 = z6;
        this.f907a1 = true;
    }

    public final void H0(View view, boolean z5) {
        int i6;
        view.measure(-1, -2);
        int measuredHeight = view.getMeasuredHeight();
        int i7 = 0;
        if (z5) {
            view.setVisibility(0);
            this.f900S0 = 1;
            i6 = measuredHeight;
        } else {
            this.f900S0 = 0;
            i7 = measuredHeight;
            i6 = 0;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i7, i6);
        this.f899R0 = ofInt;
        ofInt.addUpdateListener(new c(measuredHeight, 0, view));
        this.f899R0.addListener(new B0.k(1, this, view));
        this.f899R0.setDuration((int) ((measuredHeight * 2.6f) / getResources().getDisplayMetrics().density));
        this.f899R0.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        this.f899R0.start();
    }

    public int getDefaultWidgetPadding() {
        try {
            Launcher launcher = this.f897P0;
            if (launcher != null && launcher.getDeviceProfile() != null) {
                return (int) (this.f897P0.getDeviceProfile().f17774E * 0.68f);
            }
            return 0;
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }

    public View getDeleteButton() {
        if (this.f902V0 == null) {
            this.f902V0 = findViewById(R.id.icon_delete_widget);
        }
        return this.f902V0;
    }

    public View getGlassCardView() {
        return null;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        View glassCardView = getGlassCardView();
        if (glassCardView != null && glassCardView.getHeight() > 0) {
            return glassCardView.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (getGlassCardView() != null) {
            return r0.getLeft();
        }
        return super.getGlassLeft();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (getGlassCardView() != null) {
            return r0.getTop();
        }
        return super.getGlassTop();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        View glassCardView = getGlassCardView();
        if (glassCardView != null && glassCardView.getWidth() > 0) {
            return glassCardView.getWidth();
        }
        return super.getGlassWidth();
    }

    public int getWidgetId() {
        int appWidgetId;
        int i6 = this.f898Q0;
        if (i6 > 0) {
            return i6;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof C1553a2) && (appWidgetId = ((C1553a2) parent).getAppWidgetId()) > 0) {
                this.f898Q0 = appWidgetId;
                return appWidgetId;
            }
        }
        return -1;
    }

    public final void m0(boolean z5) {
        if (z5 && !q0()) {
            setGlassEnabled(true);
            if (getBackdropManager() == null) {
                Launcher launcher = this.f897P0;
                if (launcher == null) {
                    launcher = j0.l(getContext());
                }
                if (launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
            B();
            return;
        }
        setGlassEnabled(false);
        if (getBackdropManager() != null) {
            setBackdropManager(null);
        }
    }

    public void n0(int i6) {
        boolean z5;
        if (this.f898Q0 != i6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f898Q0 = i6;
        v0(z5);
    }

    public final boolean o0() {
        try {
            return this.f897P0.isDarkMode;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        G0();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f907a1 = false;
        setBackdropManager(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!q0() && !this.f904X0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean p0() {
        if (!this.f907a1) {
            G0();
        }
        return this.f906Z0;
    }

    public final boolean q0() {
        if (this.f904X0) {
            return true;
        }
        if (!this.f907a1) {
            G0();
        }
        return this.f905Y0;
    }

    public boolean r0() {
        return this.f903W0;
    }

    public final void s0(int i6, int i7, int i8) {
        if (i6 == 2) {
            u0(i7, i8);
        } else {
            t0(i7, i8);
        }
    }

    public void setOverlayCloneMode(boolean z5) {
        this.f903W0 = z5;
        setSnowflakesEnabled(!z5);
    }

    public void setTextAndBackgroundColor(ViewGroup viewGroup) {
        if (B()) {
            viewGroup.setBackgroundResource(0);
            viewGroup.setElevation(0.0f);
            f3.H(viewGroup, -1);
            AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.more_icon);
            if (appCompatImageView != null) {
                android.support.v4.media.session.i.H(appCompatImageView, ColorStateList.valueOf(-1));
                return;
            }
            return;
        }
        if (o0()) {
            viewGroup.setBackgroundColor(getResources().getColor(R.color.folder_color_dark));
            f3.H(viewGroup, -1);
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) findViewById(R.id.more_icon);
            if (appCompatImageView2 != null) {
                android.support.v4.media.session.i.H(appCompatImageView2, ColorStateList.valueOf(-2130706433));
                return;
            }
            return;
        }
        f3.H(viewGroup, -16777216);
        viewGroup.setBackgroundColor(getResources().getColor(R.color.folder_color));
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) findViewById(R.id.more_icon);
        if (appCompatImageView3 != null) {
            android.support.v4.media.session.i.H(appCompatImageView3, ColorStateList.valueOf(Integer.MIN_VALUE));
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
    }

    public final void t0(int i6, int i7) {
        Launcher launcher;
        if (p0() || r0() || q0()) {
            int size = View.MeasureSpec.getSize(i6);
            int size2 = View.MeasureSpec.getSize(i7);
            if (size > 0 && size2 > 0) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                return;
            }
        }
        int size3 = View.MeasureSpec.getSize(i6);
        int size4 = View.MeasureSpec.getSize(i7);
        if (size3 <= 0 && size4 > 0) {
            size3 = size4;
        }
        if (size3 <= 0 && (launcher = this.f897P0) != null && launcher.getDeviceProfile() != null) {
            int i8 = this.f897P0.getDeviceProfile().f17774E;
            Launcher launcher2 = this.f897P0;
            size3 = (launcher2.screenWidth - (i8 * 2)) / 2;
            if (size3 <= 0) {
                size3 = launcher2.getDeviceProfile().f17780K * 2;
            }
        }
        if (size3 <= 0) {
            size3 = (getResources().getDisplayMetrics().widthPixels - (getDefaultWidgetPadding() * 2)) / 2;
        }
        if (size3 > 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            super.onMeasure(makeMeasureSpec, makeMeasureSpec);
        } else {
            super.onMeasure(i6, i7);
        }
    }

    public final void u0(int i6, int i7) {
        if (p0() || r0() || q0()) {
            int size = View.MeasureSpec.getSize(i6);
            int size2 = View.MeasureSpec.getSize(i7);
            if (size > 0 && size2 > 0) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                return;
            }
        }
        int size3 = View.MeasureSpec.getSize(i6);
        if (size3 <= 0) {
            Launcher launcher = this.f897P0;
            if (launcher != null && launcher.getDeviceProfile() != null) {
                size3 = this.f897P0.getDeviceProfile().f17819n;
            }
            if (size3 <= 0) {
                size3 = getResources().getDisplayMetrics().widthPixels;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(1, size3 / 2), 1073741824));
    }

    public final void w0(X x2) {
        Launcher launcher;
        if (!q0() && !this.U0 && (launcher = this.f897P0) != null) {
            launcher.setOnTinyDBChangeListener(x2);
            this.U0 = true;
        }
    }

    public final float x0(int i6, View view, boolean z5, int i7) {
        if (i6 == 2) {
            return z0(i7, view, this.f904X0);
        }
        y0(view, this.f904X0, z5, i7);
        if (this.f904X0 && !p0()) {
            return getResources().getDimensionPixelSize(R.dimen.widget_elevation_shadow);
        }
        return 0.0f;
    }

    public final void y0(View view, boolean z5, boolean z6, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        if (view != null) {
            try {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    float f6 = 0.0f;
                    if (p0()) {
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        i9 = 0;
                    } else if (z5) {
                        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.widget_margin_top_bottom);
                        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.widget_elevation_shadow);
                        i9 = getResources().getDimensionPixelSize(R.dimen.widget_margin_start_end);
                        f6 = dimensionPixelSize2;
                        boolean z7 = f3.z(getResources());
                        if (z6) {
                            if (z7) {
                                i10 = dimensionPixelSize;
                            } else {
                                i10 = i9;
                            }
                            if (z7) {
                                int i11 = i10;
                                i8 = dimensionPixelSize2;
                                i7 = dimensionPixelSize;
                                i6 = i11;
                            }
                            i9 = dimensionPixelSize;
                            int i112 = i10;
                            i8 = dimensionPixelSize2;
                            i7 = dimensionPixelSize;
                            i6 = i112;
                        } else {
                            if (z7) {
                                i10 = i9;
                            } else {
                                i10 = dimensionPixelSize;
                            }
                            if (z7) {
                                i9 = dimensionPixelSize;
                            }
                            int i1122 = i10;
                            i8 = dimensionPixelSize2;
                            i7 = dimensionPixelSize;
                            i6 = i1122;
                        }
                    } else {
                        i7 = i6;
                        i8 = i7;
                        i9 = i8;
                    }
                    if (view.getElevation() != f6) {
                        view.setElevation(f6);
                    }
                    if (layoutParams2.leftMargin != i6 || layoutParams2.topMargin != i7 || layoutParams2.rightMargin != i9 || layoutParams2.bottomMargin != i8) {
                        layoutParams2.setMargins(i6, i7, i9, i8);
                        view.setLayoutParams(layoutParams2);
                    }
                    A0(i6, i7, i9);
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final float z0(int i6, View view, boolean z5) {
        int i7;
        int i8;
        int i9;
        float f6;
        if (view == null) {
            return 0.0f;
        }
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                return 0.0f;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (p0()) {
                i6 = 0;
                i7 = 0;
                i8 = 0;
                i9 = 0;
            } else {
                if (z5) {
                    i6 = getResources().getDimensionPixelSize(R.dimen.widget_margin_start_end);
                    i7 = getResources().getDimensionPixelSize(R.dimen.widget_margin_top_bottom);
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.widget_elevation_shadow);
                    f6 = dimensionPixelSize;
                    i9 = dimensionPixelSize;
                    i8 = i6;
                    if (layoutParams2.leftMargin == i6 || layoutParams2.topMargin != i7 || layoutParams2.rightMargin != i8 || layoutParams2.bottomMargin != i9) {
                        layoutParams2.setMargins(i6, i7, i8, i9);
                        view.setLayoutParams(layoutParams2);
                    }
                    A0(i6, i7, i8);
                    return f6;
                }
                i7 = i6;
                i8 = i7;
                i9 = i8;
            }
            f6 = 0.0f;
            if (layoutParams2.leftMargin == i6) {
            }
            layoutParams2.setMargins(i6, i7, i8, i9);
            view.setLayoutParams(layoutParams2);
            A0(i6, i7, i8);
            return f6;
        } catch (Exception e) {
            e.getMessage();
            return 0.0f;
        }
    }

    public void v0(boolean z5) {
    }
}
