package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.widget.view.AnalogClockView;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class AnalogClockWidget_2x2 extends D3.d {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f18466p1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public final AnalogClockView f18467b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f18468c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f18469d1;

    /* renamed from: e1, reason: collision with root package name */
    public final int f18470e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18471f1;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f18472g1;
    public boolean h1;

    /* renamed from: i1, reason: collision with root package name */
    public View.OnClickListener f18473i1;
    public final int[] j1;

    /* renamed from: k1, reason: collision with root package name */
    public boolean f18474k1;

    /* renamed from: l1, reason: collision with root package name */
    public int f18475l1;
    public int m1;

    /* renamed from: n1, reason: collision with root package name */
    public int f18476n1;

    /* renamed from: o1, reason: collision with root package name */
    public int f18477o1;

    public AnalogClockWidget_2x2(Context context) {
        this(context, null);
    }

    @Override // D3.d
    public final void C0() {
        AnalogClockView analogClockView;
        if (!q0() && !this.f18472g1) {
            if (Launcher.isUseLiquidGlass && w3.M.u() == 3 && (analogClockView = this.f18467b1) != null && (!this.f18468c1 || analogClockView.getCustomColor() != 0)) {
                int widgetId = getWidgetId();
                if (widgetId > 0) {
                    e5.b.x(getContext()).edit().putInt("digital_clock_color_theme_" + widgetId, 0).apply();
                }
                AnalogClockView analogClockView2 = this.f18467b1;
                analogClockView2.e(0, analogClockView2.getCityCode(), this.f18467b1.getTimeZoneId());
                setLiquidGlassEnabled(true);
                this.f18467b1.invalidate();
            } else if (this.f18468c1 != Launcher.isUseLiquidGlass) {
                setLiquidGlassEnabled(Launcher.isUseLiquidGlass);
                AnalogClockView analogClockView3 = this.f18467b1;
                if (analogClockView3 != null) {
                    analogClockView3.invalidate();
                }
            }
            L();
            if (B()) {
                G();
            }
        }
    }

    @Override // D3.d
    public final void E0(float f6) {
        if (B()) {
            b0();
        }
    }

    public final void I0() {
        Launcher l2;
        if (this.f18468c1 && getBackdropManager() == null && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(l2.getLiquidGlassBackdropManager());
        }
    }

    public final void J0(AnalogClockWidget_2x2 analogClockWidget_2x2) {
        if (analogClockWidget_2x2 != null && this.f18467b1 != null && analogClockWidget_2x2.getClockView() != null) {
            this.f18469d1 = analogClockWidget_2x2.getWidgetId();
            AnalogClockView analogClockView = this.f18467b1;
            AnalogClockView clockView = analogClockWidget_2x2.getClockView();
            analogClockView.getClass();
            I4.d.e(clockView, "other");
            analogClockView.setCityCode(clockView.f19481l);
            analogClockView.setTimeZoneId(clockView.f19483m);
            analogClockView.setThemeColor(clockView.f19485n);
            if (clockView.f19487o) {
                analogClockView.setCustomColor(clockView.f19489p);
            } else {
                analogClockView.f19487o = false;
                analogClockView.setCustomColor(0);
                analogClockView.f19475g0 = null;
                analogClockView.invalidate();
                analogClockView.invalidateOutline();
            }
            analogClockView.setCornerRadius(clockView.f19479k);
            analogClockView.invalidate();
            setLiquidGlassEnabled(analogClockWidget_2x2.f17900G0);
            ViewGroup.LayoutParams layoutParams = analogClockWidget_2x2.getClockView().getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                ViewGroup.LayoutParams layoutParams3 = this.f18467b1.getLayoutParams();
                if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    int i6 = layoutParams4.leftMargin;
                    int i7 = layoutParams2.leftMargin;
                    if (i6 != i7 || layoutParams4.topMargin != layoutParams2.topMargin || layoutParams4.rightMargin != layoutParams2.rightMargin || layoutParams4.bottomMargin != layoutParams2.bottomMargin) {
                        layoutParams4.leftMargin = i7;
                        layoutParams4.topMargin = layoutParams2.topMargin;
                        layoutParams4.rightMargin = layoutParams2.rightMargin;
                        layoutParams4.bottomMargin = layoutParams2.bottomMargin;
                        layoutParams4.setMarginStart(layoutParams2.getMarginStart());
                        layoutParams4.setMarginEnd(layoutParams2.getMarginEnd());
                        this.f18467b1.setLayoutParams(layoutParams4);
                    }
                }
            }
            this.h1 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.luutinhit.launcher6.a2] */
    public final void K0() {
        AnalogClockWidget_2x2 analogClockWidget_2x2;
        if (!this.f18472g1) {
            if (q0()) {
                View.OnClickListener onClickListener = this.f18473i1;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                    return;
                }
                return;
            }
            Launcher l2 = w3.j0.l(getContext());
            if (l2 != null && !l2.isShaking()) {
                int widgetId = getWidgetId();
                ViewParent parent = getParent();
                while (true) {
                    if (parent != null) {
                        if (parent instanceof C1553a2) {
                            ?? r22 = (C1553a2) parent;
                            widgetId = r22.getAppWidgetId();
                            analogClockWidget_2x2 = r22;
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        analogClockWidget_2x2 = this;
                        break;
                    }
                }
                l2.showWidgetConfigOverlay(analogClockWidget_2x2, widgetId);
            }
        }
    }

    public final void L0(int i6) {
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null) {
            try {
                Context context = getContext();
                if (context != null) {
                    String string = context.getString(R.string.digital_clock_default_city_code);
                    int l2 = android.support.v4.media.session.i.l(context, R.color.digital_clock_default_text_color);
                    if (i6 <= 0) {
                        i6 = getWidgetId();
                    }
                    if (i6 > 0) {
                        this.f18469d1 = i6;
                    }
                    boolean z5 = false;
                    if (i6 <= 0 && q0()) {
                        String id = TimeZone.getDefault().getID();
                        setLiquidGlassEnabled(false);
                        Typeface typeface = AnalogClockView.f19426Q0;
                        analogClockView.e(l2, com.bumptech.glide.d.q(id), id);
                        this.h1 = true;
                        return;
                    }
                    if (i6 > 0 || !this.f18472g1) {
                        SharedPreferences x2 = e5.b.x(context);
                        String string2 = x2.getString("digital_clock_city_code_" + i6, string);
                        String string3 = x2.getString("digital_clock_timezone_id_" + i6, TimeZone.getDefault().getID());
                        int i7 = x2.getInt("digital_clock_color_theme_" + i6, l2);
                        if (string.equalsIgnoreCase(string2)) {
                            string3 = TimeZone.getDefault().getID();
                            Typeface typeface2 = AnalogClockView.f19426Q0;
                            string2 = com.bumptech.glide.d.q(string3);
                        }
                        if (i7 == 0) {
                            z5 = true;
                        }
                        setLiquidGlassEnabled(z5);
                        analogClockView.e(i7, string2, string3);
                        this.h1 = true;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void M0() {
        if (!this.f18472g1 && this.f18467b1 != null && getWidth() > 0 && getHeight() > 0) {
            Launcher l2 = w3.j0.l(getContext());
            if (l2 == null || l2.getWorkspace() == null || Math.abs(l2.getWorkspace().getScaleX() - 1.0f) <= 0.01f) {
                Object parent = getParent();
                while (parent instanceof View) {
                    View view = (View) parent;
                    if ((!(view instanceof V2) || !((V2) view).f17413w) && Math.abs(view.getScaleX() - 1.0f) <= 0.01f && Math.abs(view.getScaleY() - 1.0f) <= 0.01f) {
                        parent = view.getParent();
                    } else {
                        return;
                    }
                }
                AnalogClockView analogClockView = this.f18467b1;
                int[] iArr = this.j1;
                analogClockView.getLocationOnScreen(iArr);
                this.f18474k1 = true;
                AnalogClockView analogClockView2 = this.f18467b1;
                int i6 = iArr[0];
                int i7 = iArr[1];
                int[] iArr2 = analogClockView2.f19495s;
                iArr2[0] = i6;
                iArr2[1] = i7;
                analogClockView2.f19497t = true;
            }
        }
    }

    public final void N0() {
        AnalogClockView analogClockView;
        if (this.f18472g1) {
            AnalogClockView analogClockView2 = this.f18467b1;
            if (analogClockView2 != null) {
                analogClockView2.setElevation(0.0f);
            }
            View deleteButton = getDeleteButton();
            if (deleteButton != null && deleteButton.getVisibility() != 8) {
                deleteButton.setVisibility(8);
                return;
            }
            return;
        }
        y0(this.f18467b1, this.f18471f1, false, this.f18470e1);
        if (this.f18468c1 && (analogClockView = this.f18467b1) != null) {
            analogClockView.setElevation(0.0f);
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void S(int i6, int i7) {
        super.S(i6 - Math.round(getGlassLeft()), i7 - Math.round(getGlassTop()));
    }

    public AnalogClockView getClockView() {
        return this.f18467b1;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null && analogClockView.getHeight() > 0) {
            return this.f18467b1.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (this.f18467b1 != null) {
            return r0.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (this.f18467b1 != null) {
            return r0.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null && analogClockView.getWidth() > 0) {
            return this.f18467b1.getWidth();
        }
        return super.getGlassWidth();
    }

    public int[] getSavedScreenLocation() {
        boolean z5 = this.f18474k1;
        int[] iArr = this.j1;
        if (z5 && (iArr[0] != 0 || iArr[1] != 0)) {
            return iArr;
        }
        M0();
        return iArr;
    }

    @Override // D3.d
    public int getWidgetId() {
        int appWidgetId;
        int i6 = this.f18469d1;
        if (i6 > 0) {
            return i6;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof C1553a2) && (appWidgetId = ((C1553a2) parent).getAppWidgetId()) > 0) {
                this.f18469d1 = appWidgetId;
                return appWidgetId;
            }
        }
        return this.f18469d1;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        D3.b bVar;
        o0();
        if (this.f901T0 != o0()) {
            boolean o02 = o0();
            this.f901T0 = o02;
            if (this.f18467b1 != null) {
                if (!this.f18468c1 && !B()) {
                    AnalogClockView analogClockView = this.f18467b1;
                    if (o02) {
                        bVar = D3.b.f892l;
                    } else {
                        bVar = D3.b.f891k;
                    }
                    analogClockView.setThemeColor(bVar);
                } else {
                    this.f18467b1.setThemeColor(D3.b.f892l);
                }
                this.f18467b1.invalidate();
            }
        }
        if (z5) {
            AnalogClockView analogClockView2 = this.f18467b1;
            if (analogClockView2 != null) {
                analogClockView2.invalidate();
            }
            if (this.f18468c1) {
                b0();
            }
        }
    }

    @Override // D3.d
    public final void n0(int i6) {
        this.f18469d1 = i6;
        L0(i6);
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        N0();
        if (!this.f18472g1) {
            int widgetId = getWidgetId();
            if (!this.h1 || widgetId > 0) {
                L0(widgetId);
            }
        }
        I0();
        if (!this.f18472g1) {
            q();
            F0();
            post(new B3.l(10, this));
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        setBackdropManager(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        N0();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean z6;
        super.onLayout(z5, i6, i7, i8, i9);
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null) {
            int left = analogClockView.getLeft();
            int top = this.f18467b1.getTop();
            int width = this.f18467b1.getWidth();
            int height = this.f18467b1.getHeight();
            if (left != this.f18475l1 || top != this.m1 || width != this.f18476n1 || height != this.f18477o1) {
                this.f18475l1 = left;
                this.m1 = top;
                this.f18476n1 = width;
                this.f18477o1 = height;
                z6 = true;
                if (!this.f18472g1 && (z5 || z6 || !this.f18474k1)) {
                    M0();
                }
                if (!B()) {
                    if (z6) {
                        G();
                        return;
                    } else {
                        b0();
                        return;
                    }
                }
                return;
            }
        }
        z6 = false;
        if (!this.f18472g1) {
            M0();
        }
        if (!B()) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        t0(i6, i7);
    }

    @Override // D3.d
    public final boolean r0() {
        return this.f18472g1;
    }

    public void setLiquidGlassEnabled(boolean z5) {
        this.f18468c1 = z5;
        setGlassEnabled(z5);
        if (z5) {
            I0();
        }
        N0();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18473i1 = onClickListener;
        ViewOnClickListenerC1599b viewOnClickListenerC1599b = new ViewOnClickListenerC1599b(this, 0);
        super.setOnClickListener(viewOnClickListenerC1599b);
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null) {
            analogClockView.setOnClickListener(viewOnClickListenerC1599b);
        }
    }

    public void setOnHomeWidgetPage(boolean z5) {
        if (this.f18471f1 != z5) {
            this.f18471f1 = z5;
            N0();
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        AnalogClockView analogClockView = this.f18467b1;
        if (analogClockView != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 0);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            analogClockView.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }

    @Override // D3.d
    public void setOverlayCloneMode(boolean z5) {
        if (this.f18472g1 != z5) {
            this.f18472g1 = z5;
            super.setOverlayCloneMode(z5);
            N0();
        }
    }

    public AnalogClockWidget_2x2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AnalogClockWidget_2x2(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f18468c1 = false;
        this.f18469d1 = -1;
        this.f18470e1 = 0;
        this.f18471f1 = false;
        this.f18472g1 = false;
        this.h1 = false;
        this.j1 = new int[2];
        this.f18474k1 = false;
        this.f18475l1 = -1;
        this.m1 = -1;
        this.f18476n1 = -1;
        this.f18477o1 = -1;
        try {
            LayoutInflater.from(context).inflate(R.layout.analog_clock_widget_2x2, (ViewGroup) this, true);
            this.f18470e1 = getDefaultWidgetPadding();
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20304a);
                this.f18471f1 = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
            }
            AnalogClockView analogClockView = (AnalogClockView) findViewById(R.id.analog_clock_view);
            this.f18467b1 = analogClockView;
            if (analogClockView != null) {
                if (!this.f18468c1 && !B()) {
                    this.f18467b1.setThemeColor(o0() ? D3.b.f892l : D3.b.f891k);
                }
                this.f18467b1.setThemeColor(D3.b.f892l);
            }
            N0();
            ViewOnClickListenerC1599b viewOnClickListenerC1599b = new ViewOnClickListenerC1599b(this, 1);
            super.setOnClickListener(viewOnClickListenerC1599b);
            AnalogClockView analogClockView2 = this.f18467b1;
            if (analogClockView2 != null) {
                analogClockView2.setOnClickListener(viewOnClickListenerC1599b);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
