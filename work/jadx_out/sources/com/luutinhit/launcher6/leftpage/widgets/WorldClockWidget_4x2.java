package com.luutinhit.launcher6.leftpage.widgets;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class WorldClockWidget_4x2 extends D3.d implements w3.X {

    /* renamed from: t1, reason: collision with root package name */
    public static final /* synthetic */ int f18801t1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public int f18802b1;

    /* renamed from: c1, reason: collision with root package name */
    public final int f18803c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f18804d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f18805e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18806f1;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f18807g1;
    public final LinearLayoutRound h1;

    /* renamed from: i1, reason: collision with root package name */
    public final View[] f18808i1;
    public final AppCompatImageView[] j1;

    /* renamed from: k1, reason: collision with root package name */
    public final TextViewCustomFont[] f18809k1;

    /* renamed from: l1, reason: collision with root package name */
    public final TextViewCustomFont[] f18810l1;
    public final TextViewCustomFont[] m1;

    /* renamed from: n1, reason: collision with root package name */
    public final View[] f18811n1;

    /* renamed from: o1, reason: collision with root package name */
    public final SimpleDateFormat f18812o1;

    /* renamed from: p1, reason: collision with root package name */
    public final SimpleDateFormat f18813p1;

    /* renamed from: q1, reason: collision with root package name */
    public String[] f18814q1;

    /* renamed from: r1, reason: collision with root package name */
    public View.OnClickListener f18815r1;

    /* renamed from: s1, reason: collision with root package name */
    public final BroadcastReceiver f18816s1;

    public WorldClockWidget_4x2(Context context) {
        this(context, null);
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            I0();
            L();
            J0();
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
        if (Launcher.isUseLiquidGlass && !q0()) {
            setGlassEnabled(true);
            if (getBackdropManager() == null && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(l2.getLiquidGlassBackdropManager());
                return;
            }
            return;
        }
        setGlassEnabled(false);
    }

    public final void J0() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        SimpleDateFormat simpleDateFormat;
        TimeZone timeZone;
        boolean z6;
        String string;
        String str;
        TextViewCustomFont[] textViewCustomFontArr;
        String str2;
        String str3;
        float f6;
        AppCompatImageView[] appCompatImageViewArr;
        int i9;
        int i10;
        WorldClockWidget_4x2 worldClockWidget_4x2 = this;
        LinearLayoutRound linearLayoutRound = worldClockWidget_4x2.h1;
        if (linearLayoutRound != null) {
            float z02 = worldClockWidget_4x2.z0(worldClockWidget_4x2.f18803c1, linearLayoutRound, worldClockWidget_4x2.f904X0);
            boolean B5 = worldClockWidget_4x2.B();
            worldClockWidget_4x2.f18805e1 = B5;
            boolean o02 = worldClockWidget_4x2.o0();
            D3.d.l0(worldClockWidget_4x2.h1, B5, o02, z02);
            if (!B5 && !o02) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                i6 = -1;
            } else {
                i6 = -16777216;
            }
            Context context = worldClockWidget_4x2.getContext();
            if (z5) {
                i7 = R.color.widget_music_subtitle_dark;
            } else {
                i7 = R.color.widget_music_subtitle_light;
            }
            int l2 = android.support.v4.media.session.i.l(context, i7);
            Context context2 = worldClockWidget_4x2.getContext();
            if (z5) {
                i8 = R.color.widget_world_clock_divider_dark;
            } else {
                i8 = R.color.widget_world_clock_divider_light;
            }
            int l5 = android.support.v4.media.session.i.l(context2, i8);
            int l6 = android.support.v4.media.session.i.l(worldClockWidget_4x2.getContext(), R.color.widget_world_clock_day_tint);
            int l7 = android.support.v4.media.session.i.l(worldClockWidget_4x2.getContext(), R.color.widget_world_clock_night_tint);
            for (View view : worldClockWidget_4x2.f18811n1) {
                if (view != null) {
                    view.setBackgroundColor(l5);
                }
            }
            boolean is24HourFormat = DateFormat.is24HourFormat(worldClockWidget_4x2.getContext());
            if (is24HourFormat) {
                simpleDateFormat = worldClockWidget_4x2.f18812o1;
            } else {
                simpleDateFormat = worldClockWidget_4x2.f18813p1;
            }
            long currentTimeMillis = System.currentTimeMillis();
            TimeZone timeZone2 = TimeZone.getDefault();
            Calendar calendar = Calendar.getInstance(timeZone2);
            calendar.setTimeInMillis(currentTimeMillis);
            int i11 = calendar.get(6) + (calendar.get(1) * 400);
            int offset = timeZone2.getOffset(currentTimeMillis);
            int i12 = 0;
            while (i12 < 4) {
                String str4 = worldClockWidget_4x2.f18814q1[i12];
                if ("LOCAL".equalsIgnoreCase(str4)) {
                    timeZone = timeZone2;
                } else {
                    timeZone = TimeZone.getTimeZone(str4);
                }
                Calendar calendar2 = Calendar.getInstance(timeZone);
                calendar2.setTimeInMillis(currentTimeMillis);
                boolean z7 = is24HourFormat;
                int i13 = calendar2.get(11);
                int i14 = l6;
                if (i13 >= 6 && i13 < 18) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                AppCompatImageView[] appCompatImageViewArr2 = worldClockWidget_4x2.j1;
                boolean z8 = z6;
                AppCompatImageView appCompatImageView = appCompatImageViewArr2[i12];
                if (appCompatImageView != null) {
                    if (z8) {
                        appCompatImageViewArr = appCompatImageViewArr2;
                        i9 = R.drawable.ic_widget_sun;
                    } else {
                        appCompatImageViewArr = appCompatImageViewArr2;
                        i9 = R.drawable.ic_widget_moon;
                    }
                    appCompatImageView.setImageResource(i9);
                    AppCompatImageView appCompatImageView2 = appCompatImageViewArr[i12];
                    if (z8) {
                        i10 = i14;
                    } else {
                        i10 = l7;
                    }
                    android.support.v4.media.session.i.H(appCompatImageView2, ColorStateList.valueOf(i10));
                }
                TextViewCustomFont[] textViewCustomFontArr2 = worldClockWidget_4x2.f18809k1;
                TextViewCustomFont textViewCustomFont = textViewCustomFontArr2[i12];
                if (textViewCustomFont != null) {
                    textViewCustomFont.setText(m0.b(worldClockWidget_4x2.getContext(), str4));
                    textViewCustomFontArr2[i12].setTextColor(l2);
                }
                TextViewCustomFont[] textViewCustomFontArr3 = worldClockWidget_4x2.f18810l1;
                if (textViewCustomFontArr3[i12] != null) {
                    simpleDateFormat.setTimeZone(timeZone);
                    textViewCustomFontArr3[i12].setText(simpleDateFormat.format(calendar2.getTime()));
                    textViewCustomFontArr3[i12].setTextColor(i6);
                    TextViewCustomFont textViewCustomFont2 = textViewCustomFontArr3[i12];
                    if (z7) {
                        f6 = 18.0f;
                    } else {
                        f6 = 14.0f;
                    }
                    textViewCustomFont2.setTextSize(f6);
                }
                TextViewCustomFont[] textViewCustomFontArr4 = worldClockWidget_4x2.m1;
                if (textViewCustomFontArr4[i12] != null) {
                    int i15 = calendar2.get(6) + (calendar2.get(1) * 400);
                    if (i15 > i11) {
                        string = worldClockWidget_4x2.getContext().getString(R.string.widget_world_clock_tomorrow);
                    } else if (i15 < i11) {
                        string = worldClockWidget_4x2.getContext().getString(R.string.widget_world_clock_yesterday);
                    } else {
                        string = worldClockWidget_4x2.getContext().getString(R.string.widget_world_clock_today);
                    }
                    int offset2 = (timeZone.getOffset(currentTimeMillis) - offset) / 60000;
                    if (offset2 == 0) {
                        str3 = worldClockWidget_4x2.getContext().getString(R.string.widget_world_clock_offset_same);
                        textViewCustomFontArr = textViewCustomFontArr4;
                    } else {
                        if (offset2 > 0) {
                            str = "+";
                        } else {
                            str = "-";
                        }
                        int abs = Math.abs(offset2);
                        int i16 = abs / 60;
                        int i17 = abs % 60;
                        if (i17 == 0) {
                            str2 = str + i16 + "h";
                            textViewCustomFontArr = textViewCustomFontArr4;
                        } else {
                            textViewCustomFontArr = textViewCustomFontArr4;
                            str2 = str + i16 + "h" + i17;
                        }
                        str3 = str2;
                    }
                    textViewCustomFontArr[i12].setText(string + " " + str3);
                    textViewCustomFontArr[i12].setTextColor(l2);
                }
                i12++;
                is24HourFormat = z7;
                l6 = i14;
                worldClockWidget_4x2 = this;
            }
        }
    }

    public final void K0() {
        int widgetId;
        if (q0()) {
            widgetId = -1;
        } else {
            widgetId = getWidgetId();
        }
        this.f18814q1 = m0.c(getContext(), widgetId);
        J0();
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18804d1 = z5;
        J0();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        LinearLayoutRound linearLayoutRound = this.h1;
        if (linearLayoutRound != null && linearLayoutRound.getHeight() > 0) {
            return this.h1.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (this.h1 != null) {
            return r0.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (this.h1 != null) {
            return r0.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        LinearLayoutRound linearLayoutRound = this.h1;
        if (linearLayoutRound != null && linearLayoutRound.getWidth() > 0) {
            return this.h1.getWidth();
        }
        return super.getGlassWidth();
    }

    @Override // D3.d
    public int getWidgetId() {
        int appWidgetId;
        int i6 = this.f18802b1;
        if (i6 > 0) {
            return i6;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof C1553a2) && (appWidgetId = ((C1553a2) parent).getAppWidgetId()) > 0) {
                this.f18802b1 = appWidgetId;
                return appWidgetId;
            }
        }
        return -1;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean o02 = o0();
        I0();
        boolean B5 = B();
        if (this.f18804d1 != o02 || this.f18805e1 != B5) {
            this.f18804d1 = o02;
        }
        J0();
        if (B5) {
            b0();
        }
    }

    @Override // D3.d
    public final void n0(int i6) {
        boolean z5;
        if (this.f18802b1 != i6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f18802b1 = i6;
        if (z5) {
            K0();
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Launcher launcher;
        super.onAttachedToWindow();
        I0();
        F0();
        if (!q0()) {
            if (!this.f18807g1 && (launcher = this.f897P0) != null) {
                launcher.setOnTinyDBChangeListener(this);
                this.f18807g1 = true;
            }
            if (!this.f18806f1) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.TIME_TICK");
                    intentFilter.addAction("android.intent.action.TIME_SET");
                    intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                    Context applicationContext = getContext().getApplicationContext();
                    boolean z5 = f3.f18256i;
                    BroadcastReceiver broadcastReceiver = this.f18816s1;
                    if (z5) {
                        applicationContext.registerReceiver(broadcastReceiver, intentFilter, 2);
                    } else {
                        applicationContext.registerReceiver(broadcastReceiver, intentFilter);
                    }
                    this.f18806f1 = true;
                } catch (Throwable unused) {
                }
            }
        }
        K0();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Launcher launcher;
        if (this.f18806f1) {
            try {
                getContext().getApplicationContext().unregisterReceiver(this.f18816s1);
            } catch (Throwable unused) {
            }
            this.f18806f1 = false;
        }
        if (this.f18807g1 && (launcher = this.f897P0) != null) {
            launcher.removeOnTinyDBChangeListener(this);
            this.f18807g1 = false;
        }
        setBackdropManager(null);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B()) {
            b0();
            return;
        }
        if (Launcher.isUseLiquidGlass && !q0()) {
            I0();
            if (B()) {
                if (!this.f18805e1) {
                    J0();
                    G();
                }
                b0();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        u0(i6, i7);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        if (i6 == 0) {
            J0();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18815r1 = onClickListener;
        super.setOnClickListener(new o0(this, 0));
    }

    @Override // android.view.View
    public void setOnLongClickListener(final View.OnLongClickListener onLongClickListener) {
        View.OnLongClickListener onLongClickListener2;
        View.OnLongClickListener onLongClickListener3;
        super.setOnLongClickListener(onLongClickListener);
        LinearLayoutRound linearLayoutRound = this.h1;
        if (linearLayoutRound != null) {
            if (onLongClickListener != null) {
                final int i6 = 0;
                onLongClickListener3 = new View.OnLongClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.n0

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ WorldClockWidget_4x2 f18921l;

                    {
                        this.f18921l = this;
                    }

                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        View.OnLongClickListener onLongClickListener4 = onLongClickListener;
                        WorldClockWidget_4x2 worldClockWidget_4x2 = this.f18921l;
                        switch (i6) {
                            case 0:
                                int i7 = WorldClockWidget_4x2.f18801t1;
                                worldClockWidget_4x2.getClass();
                                return onLongClickListener4.onLongClick(worldClockWidget_4x2);
                            default:
                                int i8 = WorldClockWidget_4x2.f18801t1;
                                worldClockWidget_4x2.getClass();
                                return onLongClickListener4.onLongClick(worldClockWidget_4x2);
                        }
                    }
                };
            } else {
                onLongClickListener3 = null;
            }
            linearLayoutRound.setOnLongClickListener(onLongClickListener3);
        }
        for (View view : this.f18808i1) {
            if (view != null) {
                if (onLongClickListener != null) {
                    final int i7 = 1;
                    onLongClickListener2 = new View.OnLongClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.n0

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ WorldClockWidget_4x2 f18921l;

                        {
                            this.f18921l = this;
                        }

                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            View.OnLongClickListener onLongClickListener4 = onLongClickListener;
                            WorldClockWidget_4x2 worldClockWidget_4x2 = this.f18921l;
                            switch (i7) {
                                case 0:
                                    int i72 = WorldClockWidget_4x2.f18801t1;
                                    worldClockWidget_4x2.getClass();
                                    return onLongClickListener4.onLongClick(worldClockWidget_4x2);
                                default:
                                    int i8 = WorldClockWidget_4x2.f18801t1;
                                    worldClockWidget_4x2.getClass();
                                    return onLongClickListener4.onLongClick(worldClockWidget_4x2);
                            }
                        }
                    };
                } else {
                    onLongClickListener2 = null;
                }
                view.setOnLongClickListener(onLongClickListener2);
            }
        }
    }

    public WorldClockWidget_4x2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WorldClockWidget_4x2(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f18802b1 = -1;
        int i7 = 0;
        this.f18806f1 = false;
        this.f18807g1 = false;
        this.f18808i1 = new View[4];
        this.j1 = new AppCompatImageView[4];
        this.f18809k1 = new TextViewCustomFont[4];
        this.f18810l1 = new TextViewCustomFont[4];
        this.m1 = new TextViewCustomFont[4];
        this.f18811n1 = new View[3];
        this.f18812o1 = new SimpleDateFormat("HH:mm", Locale.getDefault());
        this.f18813p1 = new SimpleDateFormat("h:mm a", Locale.getDefault());
        this.f18814q1 = (String[]) m0.f18916a.clone();
        this.f18816s1 = new BroadcastReceiver() { // from class: com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                WorldClockWidget_4x2 worldClockWidget_4x2 = WorldClockWidget_4x2.this;
                if (worldClockWidget_4x2.isAttachedToWindow() && worldClockWidget_4x2.getWindowVisibility() == 0 && worldClockWidget_4x2.isShown()) {
                    int i8 = WorldClockWidget_4x2.f18801t1;
                    worldClockWidget_4x2.J0();
                }
            }
        };
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20303J);
            this.f904X0 = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        }
        this.f18803c1 = getDefaultWidgetPadding();
        this.f18804d1 = o0();
        LayoutInflater.from(context).inflate(R.layout.world_clock_widget_4x2, (ViewGroup) this, true);
        this.h1 = (LinearLayoutRound) findViewById(R.id.world_clock_widget_content);
        int[] iArr = {R.id.wc_slot_0, R.id.wc_slot_1, R.id.wc_slot_2, R.id.wc_slot_3};
        int[] iArr2 = {R.id.wc_icon_0, R.id.wc_icon_1, R.id.wc_icon_2, R.id.wc_icon_3};
        int[] iArr3 = {R.id.wc_city_0, R.id.wc_city_1, R.id.wc_city_2, R.id.wc_city_3};
        int[] iArr4 = {R.id.wc_time_0, R.id.wc_time_1, R.id.wc_time_2, R.id.wc_time_3};
        int[] iArr5 = {R.id.wc_offset_0, R.id.wc_offset_1, R.id.wc_offset_2, R.id.wc_offset_3};
        int[] iArr6 = {R.id.wc_divider_0, R.id.wc_divider_1, R.id.wc_divider_2};
        for (int i8 = 0; i8 < 4; i8++) {
            View findViewById = findViewById(iArr[i8]);
            View[] viewArr = this.f18808i1;
            viewArr[i8] = findViewById;
            this.j1[i8] = (AppCompatImageView) findViewById(iArr2[i8]);
            this.f18809k1[i8] = (TextViewCustomFont) findViewById(iArr3[i8]);
            this.f18810l1[i8] = (TextViewCustomFont) findViewById(iArr4[i8]);
            this.m1[i8] = (TextViewCustomFont) findViewById(iArr5[i8]);
            View view = viewArr[i8];
            if (view != null) {
                view.setOnClickListener(new D3.g(i8, 4, this));
            }
        }
        while (true) {
            View[] viewArr2 = this.f18811n1;
            if (i7 < viewArr2.length) {
                viewArr2[i7] = findViewById(iArr6[i7]);
                i7++;
            } else {
                super.setOnClickListener(new o0(this, 1));
                K0();
                return;
            }
        }
    }
}
