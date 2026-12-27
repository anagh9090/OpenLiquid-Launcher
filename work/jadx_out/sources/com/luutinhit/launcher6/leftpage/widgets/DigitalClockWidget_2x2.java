package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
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
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class DigitalClockWidget_2x2 extends D3.d {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f18612p1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public final DigitalClockView f18613b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f18614c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f18615d1;

    /* renamed from: e1, reason: collision with root package name */
    public final int f18616e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18617f1;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f18618g1;
    public boolean h1;

    /* renamed from: i1, reason: collision with root package name */
    public View.OnClickListener f18619i1;
    public final int[] j1;

    /* renamed from: k1, reason: collision with root package name */
    public boolean f18620k1;

    /* renamed from: l1, reason: collision with root package name */
    public int f18621l1;
    public int m1;

    /* renamed from: n1, reason: collision with root package name */
    public int f18622n1;

    /* renamed from: o1, reason: collision with root package name */
    public int f18623o1;

    public DigitalClockWidget_2x2(Context context) {
        this(context, null);
    }

    @Override // D3.d
    public final void C0() {
        DigitalClockView digitalClockView;
        if (!q0() && !this.f18618g1) {
            if (Launcher.isUseLiquidGlass && w3.M.u() == 3 && (digitalClockView = this.f18613b1) != null && (!this.f18614c1 || digitalClockView.getCustomColor() != 0)) {
                int widgetId = getWidgetId();
                if (widgetId > 0) {
                    e5.b.x(getContext()).edit().putInt("digital_clock_color_theme_" + widgetId, 0).apply();
                }
                DigitalClockView digitalClockView2 = this.f18613b1;
                digitalClockView2.d(0, digitalClockView2.getCityCode(), this.f18613b1.getTimeZoneId());
                setLiquidGlassEnabled(true);
                this.f18613b1.invalidate();
            } else if (this.f18614c1 != Launcher.isUseLiquidGlass) {
                setLiquidGlassEnabled(Launcher.isUseLiquidGlass);
                DigitalClockView digitalClockView3 = this.f18613b1;
                if (digitalClockView3 != null) {
                    digitalClockView3.invalidate();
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
        if (this.f18614c1 && getBackdropManager() == null && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(l2.getLiquidGlassBackdropManager());
        }
    }

    public final void J0(DigitalClockWidget_2x2 digitalClockWidget_2x2) {
        if (digitalClockWidget_2x2 != null && this.f18613b1 != null && digitalClockWidget_2x2.getClockView() != null) {
            this.f18615d1 = digitalClockWidget_2x2.getWidgetId();
            DigitalClockView digitalClockView = this.f18613b1;
            DigitalClockView clockView = digitalClockWidget_2x2.getClockView();
            digitalClockView.getClass();
            I4.d.e(clockView, "other");
            digitalClockView.setCityCode(clockView.f19558l);
            digitalClockView.setTimeZoneId(clockView.f19560m);
            digitalClockView.setThemeColor(clockView.f19562n);
            if (clockView.f19564o) {
                digitalClockView.setCustomColor(clockView.f19566p);
            } else {
                digitalClockView.f19564o = false;
                digitalClockView.setCustomColor(0);
                digitalClockView.f19543T = null;
                digitalClockView.invalidate();
                digitalClockView.invalidateOutline();
            }
            digitalClockView.setCornerRadius(clockView.f19556k);
            digitalClockView.invalidate();
            setLiquidGlassEnabled(digitalClockWidget_2x2.f17900G0);
            ViewGroup.LayoutParams layoutParams = digitalClockWidget_2x2.getClockView().getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                ViewGroup.LayoutParams layoutParams3 = this.f18613b1.getLayoutParams();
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
                        this.f18613b1.setLayoutParams(layoutParams4);
                    }
                }
            }
            this.h1 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.luutinhit.launcher6.a2] */
    public final void K0() {
        DigitalClockWidget_2x2 digitalClockWidget_2x2;
        if (!this.f18618g1) {
            if (q0()) {
                View.OnClickListener onClickListener = this.f18619i1;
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
                            digitalClockWidget_2x2 = r22;
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        digitalClockWidget_2x2 = this;
                        break;
                    }
                }
                l2.showWidgetConfigOverlay(digitalClockWidget_2x2, widgetId);
            }
        }
    }

    public final void L0(int i6) {
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null) {
            try {
                Context context = getContext();
                if (context != null) {
                    String string = context.getString(R.string.digital_clock_default_city_code);
                    int l2 = android.support.v4.media.session.i.l(context, R.color.digital_clock_default_text_color);
                    if (i6 <= 0) {
                        i6 = getWidgetId();
                    }
                    if (i6 > 0) {
                        this.f18615d1 = i6;
                    }
                    boolean z5 = false;
                    if (i6 <= 0 && q0()) {
                        String id = TimeZone.getDefault().getID();
                        setLiquidGlassEnabled(false);
                        T1.j jVar = DigitalClockView.f19513p0;
                        digitalClockView.d(l2, T1.j.m(id), id);
                        this.h1 = true;
                        return;
                    }
                    if (i6 > 0 || !this.f18618g1) {
                        SharedPreferences x2 = e5.b.x(context);
                        String string2 = x2.getString("digital_clock_city_code_" + i6, string);
                        String string3 = x2.getString("digital_clock_timezone_id_" + i6, TimeZone.getDefault().getID());
                        int i7 = x2.getInt("digital_clock_color_theme_" + i6, l2);
                        if (string.equalsIgnoreCase(string2)) {
                            string3 = TimeZone.getDefault().getID();
                            T1.j jVar2 = DigitalClockView.f19513p0;
                            string2 = T1.j.m(string3);
                        }
                        if (i7 == 0) {
                            z5 = true;
                        }
                        setLiquidGlassEnabled(z5);
                        digitalClockView.d(i7, string2, string3);
                        this.h1 = true;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void M0() {
        if (!this.f18618g1 && this.f18613b1 != null && getWidth() > 0 && getHeight() > 0) {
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
                DigitalClockView digitalClockView = this.f18613b1;
                int[] iArr = this.j1;
                digitalClockView.getLocationOnScreen(iArr);
                this.f18620k1 = true;
                DigitalClockView digitalClockView2 = this.f18613b1;
                int i6 = iArr[0];
                int i7 = iArr[1];
                int[] iArr2 = digitalClockView2.f19569s;
                iArr2[0] = i6;
                iArr2[1] = i7;
                digitalClockView2.f19570t = true;
            }
        }
    }

    public final void N0() {
        DigitalClockView digitalClockView;
        if (this.f18618g1) {
            DigitalClockView digitalClockView2 = this.f18613b1;
            if (digitalClockView2 != null) {
                digitalClockView2.setElevation(0.0f);
            }
            View deleteButton = getDeleteButton();
            if (deleteButton != null && deleteButton.getVisibility() != 8) {
                deleteButton.setVisibility(8);
                return;
            }
            return;
        }
        y0(this.f18613b1, this.f18617f1, true, this.f18616e1);
        if (this.f18614c1 && (digitalClockView = this.f18613b1) != null) {
            digitalClockView.setElevation(0.0f);
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void S(int i6, int i7) {
        super.S(i6 - Math.round(getGlassLeft()), i7 - Math.round(getGlassTop()));
    }

    public DigitalClockView getClockView() {
        return this.f18613b1;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null && digitalClockView.getHeight() > 0) {
            return this.f18613b1.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (this.f18613b1 != null) {
            return r0.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (this.f18613b1 != null) {
            return r0.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null && digitalClockView.getWidth() > 0) {
            return this.f18613b1.getWidth();
        }
        return super.getGlassWidth();
    }

    public int[] getSavedScreenLocation() {
        boolean z5 = this.f18620k1;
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
        int i6 = this.f18615d1;
        if (i6 > 0) {
            return i6;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof C1553a2) && (appWidgetId = ((C1553a2) parent).getAppWidgetId()) > 0) {
                this.f18615d1 = appWidgetId;
                return appWidgetId;
            }
        }
        return this.f18615d1;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        D3.x xVar;
        o0();
        if (this.f901T0 != o0()) {
            boolean o02 = o0();
            this.f901T0 = o02;
            if (this.f18613b1 != null) {
                if (!this.f18614c1 && !B()) {
                    DigitalClockView digitalClockView = this.f18613b1;
                    if (o02) {
                        xVar = D3.x.f1026l;
                    } else {
                        xVar = D3.x.f1025k;
                    }
                    digitalClockView.setThemeColor(xVar);
                } else {
                    this.f18613b1.setThemeColor(D3.x.f1026l);
                }
                this.f18613b1.invalidate();
            }
        }
        if (z5) {
            DigitalClockView digitalClockView2 = this.f18613b1;
            if (digitalClockView2 != null) {
                digitalClockView2.invalidate();
            }
            if (this.f18614c1) {
                b0();
            }
        }
    }

    @Override // D3.d
    public final void n0(int i6) {
        this.f18615d1 = i6;
        L0(i6);
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        N0();
        if (!this.f18618g1) {
            int widgetId = getWidgetId();
            if (!this.h1 || widgetId > 0) {
                L0(widgetId);
            }
        }
        I0();
        if (!this.f18618g1) {
            q();
            F0();
            post(new B3.l(13, this));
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
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null) {
            int left = digitalClockView.getLeft();
            int top = this.f18613b1.getTop();
            int width = this.f18613b1.getWidth();
            int height = this.f18613b1.getHeight();
            if (left != this.f18621l1 || top != this.m1 || width != this.f18622n1 || height != this.f18623o1) {
                this.f18621l1 = left;
                this.m1 = top;
                this.f18622n1 = width;
                this.f18623o1 = height;
                z6 = true;
                if (!this.f18618g1 && (z5 || z6 || !this.f18620k1)) {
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
        if (!this.f18618g1) {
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
        return this.f18618g1;
    }

    public void setLiquidGlassEnabled(boolean z5) {
        this.f18614c1 = z5;
        setGlassEnabled(z5);
        if (z5) {
            I0();
        }
        N0();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18619i1 = onClickListener;
        E e = new E(this, 1);
        super.setOnClickListener(e);
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null) {
            digitalClockView.setOnClickListener(e);
        }
    }

    public void setOnHomeWidgetPage(boolean z5) {
        if (this.f18617f1 != z5) {
            this.f18617f1 = z5;
            N0();
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        DigitalClockView digitalClockView = this.f18613b1;
        if (digitalClockView != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 5);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            digitalClockView.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }

    @Override // D3.d
    public void setOverlayCloneMode(boolean z5) {
        if (this.f18618g1 != z5) {
            this.f18618g1 = z5;
            super.setOverlayCloneMode(z5);
            N0();
        }
    }

    public DigitalClockWidget_2x2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DigitalClockWidget_2x2(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f18614c1 = false;
        this.f18615d1 = -1;
        this.f18616e1 = 0;
        this.f18617f1 = false;
        this.f18618g1 = false;
        this.h1 = false;
        this.j1 = new int[2];
        this.f18620k1 = false;
        this.f18621l1 = -1;
        this.m1 = -1;
        this.f18622n1 = -1;
        this.f18623o1 = -1;
        try {
            LayoutInflater.from(context).inflate(R.layout.digital_clock_widget_2x2, (ViewGroup) this, true);
            this.f18616e1 = getDefaultWidgetPadding();
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20312k);
                this.f18617f1 = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
            }
            DigitalClockView digitalClockView = (DigitalClockView) findViewById(R.id.digital_clock_view);
            this.f18613b1 = digitalClockView;
            if (digitalClockView != null) {
                if (!this.f18614c1 && !B()) {
                    this.f18613b1.setThemeColor(o0() ? D3.x.f1026l : D3.x.f1025k);
                }
                this.f18613b1.setThemeColor(D3.x.f1026l);
            }
            N0();
            E e = new E(this, 0);
            super.setOnClickListener(e);
            DigitalClockView digitalClockView2 = this.f18613b1;
            if (digitalClockView2 != null) {
                digitalClockView2.setOnClickListener(e);
            }
        } catch (Exception e4) {
            e4.getMessage();
        }
    }
}
