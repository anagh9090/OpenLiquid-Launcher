package com.luutinhit.launcher6.leftpage.widgets;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class CountdownWidget extends D3.d implements w3.X {

    /* renamed from: r1, reason: collision with root package name */
    public static final /* synthetic */ int f18596r1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public final int f18597b1;

    /* renamed from: c1, reason: collision with root package name */
    public final int f18598c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f18599d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f18600e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18601f1;

    /* renamed from: g1, reason: collision with root package name */
    public final LinearLayoutRound f18602g1;
    public final AppCompatImageView h1;

    /* renamed from: i1, reason: collision with root package name */
    public final TextViewCustomFont f18603i1;
    public final TextViewCustomFont j1;

    /* renamed from: k1, reason: collision with root package name */
    public final TextViewCustomFont f18604k1;

    /* renamed from: l1, reason: collision with root package name */
    public final TextViewCustomFont f18605l1;
    public final TextViewCustomFont m1;

    /* renamed from: n1, reason: collision with root package name */
    public C f18606n1;

    /* renamed from: o1, reason: collision with root package name */
    public View.OnClickListener f18607o1;

    /* renamed from: p1, reason: collision with root package name */
    public final BroadcastReceiver f18608p1;

    /* renamed from: q1, reason: collision with root package name */
    public final C3.b f18609q1;

    public CountdownWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        this.f18601f1 = false;
        this.f18608p1 = new BroadcastReceiver() { // from class: com.luutinhit.launcher6.leftpage.widgets.CountdownWidget.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                C c6;
                CountdownWidget countdownWidget = CountdownWidget.this;
                if (countdownWidget.isAttachedToWindow() && (c6 = countdownWidget.f18606n1) != null) {
                    countdownWidget.I0(c6);
                }
            }
        };
        C3.b bVar = new C3.b(9, this);
        this.f18609q1 = bVar;
        this.f18597b1 = i7;
        this.f18598c1 = getDefaultWidgetPadding();
        this.f18599d1 = o0();
        if (i7 == 2) {
            i8 = R.layout.countdown_widget_4x2;
        } else {
            i8 = R.layout.countdown_widget_2x2;
        }
        LayoutInflater.from(context).inflate(i8, (ViewGroup) this, true);
        this.f18602g1 = (LinearLayoutRound) findViewById(R.id.countdown_widget_content);
        this.h1 = (AppCompatImageView) findViewById(R.id.countdown_icon);
        this.f18603i1 = (TextViewCustomFont) findViewById(R.id.countdown_status);
        this.j1 = (TextViewCustomFont) findViewById(R.id.countdown_days_number);
        this.f18604k1 = (TextViewCustomFont) findViewById(R.id.countdown_days_unit);
        this.f18605l1 = (TextViewCustomFont) findViewById(R.id.countdown_title);
        this.m1 = (TextViewCustomFont) findViewById(R.id.countdown_target_date);
        super.setOnClickListener(bVar);
        LinearLayoutRound linearLayoutRound = this.f18602g1;
        if (linearLayoutRound != null) {
            linearLayoutRound.setOnClickListener(bVar);
        }
        J0();
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            if (this.f18606n1 != null && Launcher.isUseLiquidGlass && w3.M.u() == 3 && !"glass".equals(this.f18606n1.g)) {
                C c6 = this.f18606n1;
                this.f18606n1 = new C(c6.f18553a, c6.f18554b, c6.f18555c, c6.f18556d, c6.e, c6.f18557f, "glass");
                Context context = getContext();
                int widgetId = getWidgetId();
                C c7 = this.f18606n1;
                if (widgetId <= 0) {
                    ConcurrentHashMap concurrentHashMap = D.f18611a;
                } else {
                    D.f18611a.put(Integer.valueOf(widgetId), c7);
                    f3.f18262o.execute(new B(c7, context.getApplicationContext(), widgetId, 0));
                }
            }
            C c8 = this.f18606n1;
            if (c8 != null) {
                I0(c8);
            }
            L();
            if (B()) {
                G();
            }
        }
    }

    public final void I0(C c6) {
        int HSVToColor;
        boolean z5;
        int i6;
        int l2;
        int i7;
        boolean z6;
        int i8;
        int i9;
        float f6;
        float f7;
        LinearLayoutRound linearLayoutRound = this.f18602g1;
        if (linearLayoutRound != null) {
            float x02 = x0(this.f18597b1, linearLayoutRound, true, this.f18598c1);
            m0(K0());
            boolean o02 = o0();
            boolean B5 = B();
            this.f18600e1 = B5;
            int i10 = -1;
            if ("glass".equals(c6.g)) {
                D3.d.l0(this.f18602g1, B5, o02, x02);
                if (!B5 && !o02) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                i6 = android.support.v4.media.session.i.l(getContext(), R.color.widget_countdown_blue);
            } else {
                Context context = getContext();
                String str = c6.g;
                if ("dark".equals(str)) {
                    HSVToColor = android.support.v4.media.session.i.l(context, R.color.widget_countdown_dark);
                } else {
                    Color.colorToHSV(r.g(context, str), r4);
                    float[] fArr = {0.0f, 0.0f, Math.min(fArr[2], 0.85f)};
                    HSVToColor = Color.HSVToColor(fArr);
                }
                this.f18602g1.setBackgroundColor(HSVToColor);
                if (this.f18602g1.getElevation() != x02) {
                    this.f18602g1.setElevation(x02);
                }
                if (!this.f18602g1.getClipToOutline()) {
                    this.f18602g1.setClipToOutline(true);
                }
                this.f18602g1.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
                this.f18602g1.f18125B = false;
                z5 = true;
                i6 = -1;
            }
            if (!z5) {
                i10 = -16777216;
            }
            if (z5) {
                l2 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_subtitle_dark);
            } else {
                l2 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_subtitle_light);
            }
            AppCompatImageView appCompatImageView = this.h1;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(D.f(c6.f18557f));
                android.support.v4.media.session.i.H(this.h1, ColorStateList.valueOf(i6));
            }
            ConcurrentHashMap concurrentHashMap = D.f18611a;
            Calendar calendar = Calendar.getInstance();
            D.c(calendar);
            if (c6.e) {
                i7 = calendar.get(1);
            } else {
                i7 = c6.f18554b;
            }
            int i11 = c6.f18555c;
            int i12 = c6.f18556d;
            Calendar b2 = D.b(i7, i11, i12);
            if (c6.e && b2.getTimeInMillis() < calendar.getTimeInMillis()) {
                b2 = D.b(calendar.get(1) + 1, i11, i12);
            }
            long round = Math.round((b2.getTimeInMillis() - calendar.getTimeInMillis()) / 8.64E7d);
            long abs = Math.abs(round);
            if (this.f18597b1 == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            TextViewCustomFont textViewCustomFont = this.j1;
            if (textViewCustomFont != null) {
                if (round == 0) {
                    textViewCustomFont.setText(R.string.widget_countdown_today);
                    TextViewCustomFont textViewCustomFont2 = this.j1;
                    if (z6) {
                        f7 = 24.0f;
                    } else {
                        f7 = 26.0f;
                    }
                    textViewCustomFont2.setTextSize(f7);
                } else {
                    textViewCustomFont.setText(String.valueOf(abs));
                    TextViewCustomFont textViewCustomFont3 = this.j1;
                    if (z6) {
                        f6 = 40.0f;
                    } else {
                        f6 = 36.0f;
                    }
                    textViewCustomFont3.setTextSize(f6);
                }
                this.j1.setTextColor(i10);
            }
            TextViewCustomFont textViewCustomFont4 = this.f18604k1;
            if (textViewCustomFont4 != null) {
                if (round == 0) {
                    textViewCustomFont4.setVisibility(8);
                } else {
                    textViewCustomFont4.setVisibility(0);
                    TextViewCustomFont textViewCustomFont5 = this.f18604k1;
                    if (abs == 1) {
                        i9 = R.string.widget_countdown_day_unit_one;
                    } else {
                        i9 = R.string.widget_countdown_day_unit_other;
                    }
                    textViewCustomFont5.setText(i9);
                    this.f18604k1.setTextColor(l2);
                }
            }
            TextViewCustomFont textViewCustomFont6 = this.f18603i1;
            if (textViewCustomFont6 != null) {
                if (round == 0) {
                    textViewCustomFont6.setText(R.string.widget_countdown_today);
                } else if (round > 0) {
                    textViewCustomFont6.setText(R.string.widget_countdown_days_left);
                } else {
                    textViewCustomFont6.setText(R.string.widget_countdown_days_since);
                }
                this.f18603i1.setTextColor(l2);
            }
            TextViewCustomFont textViewCustomFont7 = this.f18605l1;
            if (textViewCustomFont7 != null) {
                textViewCustomFont7.setText(c6.f18553a);
                this.f18605l1.setTextColor(i10);
            }
            if (this.m1 != null) {
                Calendar calendar2 = Calendar.getInstance();
                D.c(calendar2);
                if (c6.e) {
                    i8 = calendar2.get(1);
                } else {
                    i8 = c6.f18554b;
                }
                int i13 = c6.f18555c;
                int i14 = c6.f18556d;
                Calendar b6 = D.b(i8, i13, i14);
                if (c6.e && b6.getTimeInMillis() < calendar2.getTimeInMillis()) {
                    b6 = D.b(calendar2.get(1) + 1, i13, i14);
                }
                this.m1.setText(DateFormat.getMediumDateFormat(getContext()).format(b6.getTime()));
                this.m1.setTextColor(l2);
            }
        }
    }

    public final void J0() {
        int widgetId;
        if (q0()) {
            widgetId = -1;
        } else {
            widgetId = getWidgetId();
        }
        this.f18606n1 = D.e(getContext(), widgetId);
        m0(K0());
        I0(this.f18606n1);
    }

    public final boolean K0() {
        C c6;
        if (Launcher.isUseLiquidGlass && (c6 = this.f18606n1) != null && "glass".equals(c6.g)) {
            return true;
        }
        return false;
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18599d1 = z5;
        C c6 = this.f18606n1;
        if (c6 != null) {
            I0(c6);
        }
    }

    @Override // D3.d
    public View getGlassCardView() {
        return this.f18602g1;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean o02 = o0();
        m0(K0());
        boolean B5 = B();
        if (this.f18599d1 != o02 || this.f18600e1 != B5 || z5) {
            this.f18599d1 = o02;
            C c6 = this.f18606n1;
            if (c6 != null) {
                I0(c6);
            }
        }
        if (B5) {
            b0();
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!q0()) {
            w0(this);
            if (!this.f18601f1) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DATE_CHANGED");
                    intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                    Context applicationContext = getContext().getApplicationContext();
                    boolean z5 = f3.f18256i;
                    BroadcastReceiver broadcastReceiver = this.f18608p1;
                    if (z5) {
                        applicationContext.registerReceiver(broadcastReceiver, intentFilter, 2);
                    } else {
                        applicationContext.registerReceiver(broadcastReceiver, intentFilter);
                    }
                    this.f18601f1 = true;
                } catch (Throwable unused) {
                }
            }
        }
        F0();
        J0();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.f18601f1) {
            try {
                getContext().getApplicationContext().unregisterReceiver(this.f18608p1);
            } catch (Throwable unused) {
            }
            this.f18601f1 = false;
        }
        D0(this);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        C c6;
        super.onLayout(z5, i6, i7, i8, i9);
        if (B0(K0(), this.f18600e1) && (c6 = this.f18606n1) != null) {
            I0(c6);
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18597b1, i6, i7);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18607o1 = onClickListener;
        super.setOnClickListener(this.f18609q1);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        LinearLayoutRound linearLayoutRound = this.f18602g1;
        if (linearLayoutRound != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 4);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            linearLayoutRound.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }

    @Override // D3.d
    public final void v0(boolean z5) {
        if (!z5 && this.f18606n1 != null) {
            return;
        }
        J0();
    }
}
