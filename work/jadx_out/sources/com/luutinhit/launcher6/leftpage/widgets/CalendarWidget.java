package com.luutinhit.launcher6.leftpage.widgets;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.CalendarContract;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class CalendarWidget extends D3.d implements View.OnClickListener, w3.X {

    /* renamed from: J1 */
    public static final /* synthetic */ int f18558J1 = 0;

    /* renamed from: A1 */
    public int f18559A1;

    /* renamed from: B1 */
    public String f18560B1;

    /* renamed from: C1 */
    public String f18561C1;

    /* renamed from: D1 */
    public View.OnClickListener f18562D1;

    /* renamed from: E1 */
    public final Handler f18563E1;

    /* renamed from: F1 */
    public final B3.l f18564F1;

    /* renamed from: G1 */
    public AtomicReference f18565G1;

    /* renamed from: H1 */
    public final M3.a f18566H1;

    /* renamed from: I1 */
    public final int f18567I1;

    /* renamed from: b1 */
    public final Context f18568b1;

    /* renamed from: c1 */
    public final Locale f18569c1;

    /* renamed from: d1 */
    public final LinearLayoutRound f18570d1;

    /* renamed from: e1 */
    public final LinearLayoutRound f18571e1;

    /* renamed from: f1 */
    public final AppCompatImageView f18572f1;

    /* renamed from: g1 */
    public final TextView f18573g1;
    public final TextView h1;

    /* renamed from: i1 */
    public final RecyclerView f18574i1;
    public final C3.d j1;

    /* renamed from: k1 */
    public final C3.d f18575k1;

    /* renamed from: l1 */
    public final TextViewCustomFont f18576l1;
    public final TextViewCustomFont m1;

    /* renamed from: n1 */
    public final View f18577n1;

    /* renamed from: o1 */
    public final MonthCalendarView f18578o1;

    /* renamed from: p1 */
    public ArrayList f18579p1;

    /* renamed from: q1 */
    public ArrayList f18580q1;

    /* renamed from: r1 */
    public final boolean[] f18581r1;

    /* renamed from: s1 */
    public boolean f18582s1;

    /* renamed from: t1 */
    public boolean f18583t1;

    /* renamed from: u1 */
    public boolean f18584u1;

    /* renamed from: v1 */
    public boolean f18585v1;
    public boolean w1;

    /* renamed from: x1 */
    public final int f18586x1;

    /* renamed from: y1 */
    public int f18587y1;

    /* renamed from: z1 */
    public int f18588z1;

    public CalendarWidget(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void I0(CalendarWidget calendarWidget) {
        calendarWidget.getEvents();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r3v5, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public void getEvents() {
        if (!q0() && isAttachedToWindow()) {
            final boolean z5 = false;
            this.f18583t1 = false;
            final Context applicationContext = this.f18568b1.getApplicationContext();
            final Locale locale = this.f18569c1;
            if (locale == null) {
                locale = Locale.getDefault();
            }
            if (this.f18578o1 != null) {
                z5 = true;
            }
            ?? r32 = this.f18565G1;
            if (r32 != 0 && !r32.e()) {
                this.f18565G1.b();
            }
            try {
                new CallableC1990a(new Callable() { // from class: com.luutinhit.launcher6.leftpage.widgets.s
                    /*  JADX ERROR: Types fix failed
                        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
                        */
                    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
                    @Override // java.util.concurrent.Callable
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instructions count: 1032
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.luutinhit.launcher6.leftpage.widgets.CallableC1615s.call():java.lang.Object");
                    }
                }).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new m2.h(20, this, locale), g4.b.a(), 0));
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            m0(Launcher.isUseLiquidGlass);
            L();
            L0();
            if (B()) {
                G();
            }
        }
    }

    public final void J0() {
        boolean z5;
        ArrayList arrayList;
        boolean[] zArr;
        if (q0()) {
            LinearLayoutRound linearLayoutRound = this.f18571e1;
            if (linearLayoutRound != null) {
                linearLayoutRound.setVisibility(8);
            }
            LinearLayoutRound linearLayoutRound2 = this.f18570d1;
            if (linearLayoutRound2 != null) {
                linearLayoutRound2.setVisibility(0);
            }
            if (!this.f18583t1 && this.j1 != null) {
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new C3.a(0, -13318311, this.f18568b1.getString(R.string.no_more_events), ""));
                C3.d dVar = this.j1;
                dVar.f750q = arrayList2;
                dVar.f();
                AppCompatImageView appCompatImageView = this.f18572f1;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                if (this.f18578o1 != null && (zArr = this.f18581r1) != null) {
                    Calendar calendar = Calendar.getInstance();
                    int i6 = calendar.get(1);
                    int i7 = calendar.get(2);
                    int i8 = calendar.get(5);
                    int actualMaximum = calendar.getActualMaximum(5);
                    for (int i9 = 1; i9 <= 31; i9++) {
                        zArr[i9] = false;
                    }
                    zArr[i8] = true;
                    int i10 = i8 + 3;
                    if (i10 <= actualMaximum) {
                        zArr[i10] = true;
                    }
                    int i11 = i8 - 2;
                    if (i11 >= 1) {
                        zArr[i11] = true;
                    }
                    int i12 = i8 + 7;
                    if (i12 <= actualMaximum) {
                        zArr[i12] = true;
                    }
                    Locale locale = this.f18569c1;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    this.f18578o1.b(i6, i7, i8, this.f18581r1, locale);
                }
                this.f18583t1 = true;
                return;
            }
            return;
        }
        LinearLayoutRound linearLayoutRound3 = this.f18571e1;
        if (linearLayoutRound3 != null && linearLayoutRound3.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (w3.j0.w(this.f18568b1)) {
            LinearLayoutRound linearLayoutRound4 = this.f18571e1;
            if (linearLayoutRound4 != null) {
                linearLayoutRound4.setVisibility(8);
            }
            LinearLayoutRound linearLayoutRound5 = this.f18570d1;
            if (linearLayoutRound5 != null) {
                linearLayoutRound5.setVisibility(0);
            }
            if (z5) {
                L0();
                if (B()) {
                    G();
                }
            }
            if (!this.f18584u1) {
                try {
                    this.f18568b1.getContentResolver().registerContentObserver(CalendarContract.Events.CONTENT_URI, true, this.f18566H1);
                    this.f18584u1 = true;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (!this.f18583t1 || z5 || (arrayList = this.f18579p1) == null || arrayList.isEmpty()) {
                Handler handler = this.f18563E1;
                handler.removeCallbacksAndMessages(null);
                if (z5) {
                    getEvents();
                    return;
                } else {
                    handler.postDelayed(this.f18564F1, 300L);
                    return;
                }
            }
            return;
        }
        LinearLayoutRound linearLayoutRound6 = this.f18570d1;
        if (linearLayoutRound6 != null) {
            linearLayoutRound6.setVisibility(8);
        }
        LinearLayoutRound linearLayoutRound7 = this.f18571e1;
        if (linearLayoutRound7 != null) {
            linearLayoutRound7.setVisibility(0);
        }
        if (!z5 && B()) {
            G();
        }
    }

    public final boolean K0() {
        boolean[] zArr;
        TextViewCustomFont textViewCustomFont;
        TextViewCustomFont textViewCustomFont2;
        Calendar calendar = Calendar.getInstance();
        boolean z5 = true;
        int i6 = calendar.get(1);
        int i7 = calendar.get(2);
        int i8 = calendar.get(5);
        if (this.f18587y1 == i6 && this.f18588z1 == i7 && this.f18559A1 == i8) {
            z5 = false;
        }
        Date time = calendar.getTime();
        Locale locale = this.f18569c1;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Locale locale2 = locale;
        String format = new SimpleDateFormat("dd", locale2).format(time);
        String format2 = new SimpleDateFormat("EEEE", locale2).format(time);
        if (!Objects.equals(this.f18560B1, format) && (textViewCustomFont2 = this.f18576l1) != null) {
            this.f18560B1 = format;
            textViewCustomFont2.setText(format);
        }
        if (!Objects.equals(this.f18561C1, format2) && (textViewCustomFont = this.m1) != null) {
            this.f18561C1 = format2;
            textViewCustomFont.setText(format2);
        }
        if (z5) {
            this.f18587y1 = i6;
            this.f18588z1 = i7;
            this.f18559A1 = i8;
            MonthCalendarView monthCalendarView = this.f18578o1;
            if (monthCalendarView != null && (zArr = this.f18581r1) != null) {
                monthCalendarView.b(i6, i7, i8, zArr, locale2);
            }
        }
        return z5;
    }

    public final void L0() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        LinearLayoutRound linearLayoutRound = this.f18570d1;
        int i10 = this.f18586x1;
        int i11 = this.f18567I1;
        boolean z6 = true;
        float x02 = x0(i11, linearLayoutRound, true, i10);
        x0(i11, this.f18571e1, true, this.f18586x1);
        boolean B5 = B();
        this.w1 = B5;
        boolean o02 = o0();
        D3.d.l0(this.f18570d1, B5, o02, x02);
        D3.d.l0(this.f18571e1, B5, o02, x02);
        boolean z7 = false;
        if (!B5 && !o02) {
            z5 = false;
        } else {
            z5 = true;
        }
        int i12 = -1;
        if (z5) {
            i6 = -1;
        } else {
            i6 = -16777216;
        }
        Context context = this.f18568b1;
        if (z5) {
            i7 = R.color.widget_calendar_weekday_dark;
        } else {
            i7 = R.color.widget_calendar_weekday_light;
        }
        int l2 = android.support.v4.media.session.i.l(context, i7);
        Context context2 = this.f18568b1;
        if (z5) {
            i8 = R.color.widget_calendar_event_dot_dark;
        } else {
            i8 = R.color.widget_calendar_event_dot_light;
        }
        int l5 = android.support.v4.media.session.i.l(context2, i8);
        int l6 = android.support.v4.media.session.i.l(this.f18568b1, R.color.widget_calendar_accent_red);
        Context context3 = this.f18568b1;
        if (z5) {
            i9 = R.color.widget_calendar_divider_dark;
        } else {
            i9 = R.color.widget_calendar_divider_light;
        }
        int l7 = android.support.v4.media.session.i.l(context3, i9);
        TextViewCustomFont textViewCustomFont = this.f18576l1;
        if (textViewCustomFont != null) {
            textViewCustomFont.setTextColor(i6);
        }
        AppCompatImageView appCompatImageView = this.f18572f1;
        if (appCompatImageView != null) {
            android.support.v4.media.session.i.H(appCompatImageView, ColorStateList.valueOf(i6));
        }
        TextView textView = this.f18573g1;
        if (textView != null) {
            if (!z5) {
                i12 = android.support.v4.media.session.i.l(this.f18568b1, R.color.contact_typeface);
            }
            textView.setTextColor(i12);
        }
        View view = this.f18577n1;
        if (view != null) {
            view.setBackgroundColor(l7);
        }
        MonthCalendarView monthCalendarView = this.f18578o1;
        if (monthCalendarView != null) {
            if (monthCalendarView.f18674D != i6) {
                monthCalendarView.f18674D = i6;
                monthCalendarView.f18691m.setColor(i6);
                z7 = true;
            }
            if (monthCalendarView.f18675E != l2) {
                monthCalendarView.f18675E = l2;
                monthCalendarView.f18690l.setColor(l2);
                z7 = true;
            }
            if (monthCalendarView.f18676F != l6) {
                monthCalendarView.f18676F = l6;
                monthCalendarView.f18689k.setColor(l6);
                monthCalendarView.f18693o.setColor(l6);
                z7 = true;
            }
            if (monthCalendarView.f18677G != l5) {
                monthCalendarView.f18677G = l5;
                monthCalendarView.f18694p.setColor(l5);
            } else {
                z6 = z7;
            }
            if (z6) {
                monthCalendarView.invalidate();
            }
        }
        C3.d dVar = this.j1;
        if (dVar != null) {
            dVar.f753t = z5;
            dVar.f();
        }
        C3.d dVar2 = this.f18575k1;
        if (dVar2 != null) {
            dVar2.f753t = z5;
            dVar2.f();
        }
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18585v1 = z5;
        L0();
    }

    @Override // D3.d
    public View getGlassCardView() {
        LinearLayoutRound linearLayoutRound = this.f18571e1;
        if (linearLayoutRound != null && linearLayoutRound.getVisibility() == 0) {
            return this.f18571e1;
        }
        return this.f18570d1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v3, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // D3.y
    public final void i0() {
        this.f18563E1.removeCallbacksAndMessages(null);
        ?? r02 = this.f18565G1;
        if (r02 != 0 && !r02.e()) {
            this.f18565G1.b();
        }
        this.f18565G1 = null;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean z6;
        boolean K02 = K0();
        boolean o02 = o0();
        m0(Launcher.isUseLiquidGlass);
        boolean B5 = B();
        if (this.f18585v1 != o02 || this.w1 != B5) {
            this.f18585v1 = o02;
            L0();
        }
        LinearLayoutRound linearLayoutRound = this.f18571e1;
        if (linearLayoutRound != null && linearLayoutRound.getVisibility() == 0 && w3.j0.w(this.f18568b1)) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 || K02 || z6) {
            if (K02) {
                this.f18583t1 = false;
            }
            J0();
        }
        if (B5) {
            b0();
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m0(Launcher.isUseLiquidGlass);
        F0();
        w0(this);
        L0();
        K0();
        J0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AppCompatImageView appCompatImageView;
        boolean shouldShowRequestPermissionRationale;
        int id = view.getId();
        if (id == R.id.button_request_calendar_permission) {
            Launcher l2 = w3.j0.l(getContext());
            if (l2 != null && f3.f18255h) {
                shouldShowRequestPermissionRationale = l2.shouldShowRequestPermissionRationale("android.permission.READ_CALENDAR");
                if (shouldShowRequestPermissionRationale) {
                    android.support.v4.media.session.i.E(l2, new String[]{"android.permission.READ_CALENDAR"}, 68);
                    return;
                } else {
                    w3.j0.E(l2, "android.permission.READ_CALENDAR");
                    return;
                }
            }
            return;
        }
        if (q0()) {
            View.OnClickListener onClickListener = this.f18562D1;
            if (onClickListener != null && onClickListener != this) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        if (id == R.id.more_icon && (appCompatImageView = this.f18572f1) != null && this.f18574i1 != null) {
            boolean z5 = this.f18582s1;
            this.f18582s1 = !z5;
            if (!z5) {
                appCompatImageView.animate().withLayer().rotation(90.0f).setDuration(268L).start();
                H0(this.f18574i1, true);
                return;
            } else {
                appCompatImageView.animate().withLayer().rotation(0.0f).setDuration(268L).start();
                H0(this.f18574i1, false);
                return;
            }
        }
        Launcher l5 = w3.j0.l(getContext());
        if (l5 != null && !l5.isShaking()) {
            try {
                Uri.Builder buildUpon = CalendarContract.CONTENT_URI.buildUpon();
                buildUpon.appendPath("time");
                ContentUris.appendId(buildUpon, System.currentTimeMillis());
                Intent data = new Intent("android.intent.action.VIEW").setData(buildUpon.build());
                data.addFlags(268435456);
                this.f18568b1.startActivity(data);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v9, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18563E1.removeCallbacksAndMessages(null);
        ?? r02 = this.f18565G1;
        if (r02 != 0 && !r02.e()) {
            this.f18565G1.b();
        }
        this.f18565G1 = null;
        if (this.f18584u1) {
            try {
                this.f18568b1.getContentResolver().unregisterContentObserver(this.f18566H1);
            } catch (Throwable unused) {
            }
            this.f18584u1 = false;
        }
        D0(this);
        if (q0()) {
            C3.d dVar = this.j1;
            if (dVar != null) {
                dVar.f750q = Collections.EMPTY_LIST;
                dVar.f();
            }
            C3.d dVar2 = this.f18575k1;
            if (dVar2 != null) {
                dVar2.f750q = Collections.EMPTY_LIST;
                dVar2.f();
            }
            this.f18583t1 = false;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B0(Launcher.isUseLiquidGlass, this.w1)) {
            L0();
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18567I1, i6, i7);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        boolean z5;
        super.onWindowVisibilityChanged(i6);
        if (i6 == 0 && isAttachedToWindow() && !q0()) {
            boolean K02 = K0();
            LinearLayoutRound linearLayoutRound = this.f18571e1;
            if (linearLayoutRound != null && linearLayoutRound.getVisibility() == 0 && w3.j0.w(this.f18568b1)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (K02 || z5) {
                if (K02) {
                    this.f18583t1 = false;
                }
                J0();
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != this) {
            this.f18562D1 = onClickListener;
        }
        super.setOnClickListener(this);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        LinearLayoutRound linearLayoutRound = this.f18570d1;
        if (linearLayoutRound != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 3);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            linearLayoutRound.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }

    public CalendarWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CalendarWidget(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 2);
    }

    public CalendarWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        this.f18579p1 = new ArrayList();
        this.f18580q1 = new ArrayList();
        this.f18583t1 = false;
        this.f18584u1 = false;
        this.f18585v1 = false;
        this.w1 = false;
        this.f18587y1 = -1;
        this.f18588z1 = -1;
        this.f18559A1 = -1;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f18563E1 = handler;
        this.f18564F1 = new B3.l(11, this);
        this.f18566H1 = new M3.a(this, handler, 2);
        this.f18567I1 = i7;
        this.f18581r1 = i7 == 2 ? new boolean[32] : null;
        this.f18568b1 = context;
        this.f18585v1 = o0();
        this.f18586x1 = getDefaultWidgetPadding();
        this.f18583t1 = false;
        Locale locale = c2.a.s(getResources().getConfiguration()).f1805a.get();
        this.f18569c1 = locale;
        if (locale == null) {
            this.f18569c1 = Locale.getDefault();
        }
        View inflate = LayoutInflater.from(this.f18568b1).inflate(i7 == 2 ? R.layout.calendar_widget : R.layout.calendar_widget_2x2, (ViewGroup) this, true);
        this.f18570d1 = (LinearLayoutRound) inflate.findViewById(R.id.calendar_widget_content);
        this.f18571e1 = (LinearLayoutRound) inflate.findViewById(R.id.calendar_widget_permission);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.event_one);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.event_all);
        this.f18572f1 = (AppCompatImageView) inflate.findViewById(R.id.more_icon);
        this.f18576l1 = (TextViewCustomFont) inflate.findViewById(R.id.calendar_day);
        this.m1 = (TextViewCustomFont) inflate.findViewById(R.id.calendar_day_in_week);
        this.f18573g1 = (TextView) inflate.findViewById(R.id.calendar_error);
        this.h1 = (TextView) inflate.findViewById(R.id.button_request_calendar_permission);
        this.f18577n1 = inflate.findViewById(R.id.calendar_split_divider);
        this.f18578o1 = (MonthCalendarView) inflate.findViewById(R.id.calendar_month_grid);
        AppCompatImageView appCompatImageView = this.f18572f1;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
        TextView textView = this.h1;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        LinearLayoutRound linearLayoutRound = this.f18570d1;
        if (linearLayoutRound != null) {
            linearLayoutRound.setOnClickListener(this);
        }
        super.setOnClickListener(this);
        this.j1 = new C3.d(this.f18568b1, o0());
        if (i7 == 2 && recyclerView != null) {
            recyclerView.setFocusableInTouchMode(false);
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAdapter(this.j1);
            this.f18574i1 = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.setFocusableInTouchMode(false);
                this.f18574i1.setItemAnimator(null);
                this.f18575k1 = new C3.d(this.f18568b1, o0());
                this.f18574i1.setLayoutManager(new LinearLayoutManager(1));
                this.f18574i1.setAdapter(this.f18575k1);
            }
        } else if (recyclerView2 != null) {
            recyclerView2.setFocusableInTouchMode(false);
            recyclerView2.setItemAnimator(null);
            recyclerView2.setLayoutManager(new LinearLayoutManager(1));
            recyclerView2.setAdapter(this.j1);
            this.f18574i1 = null;
            this.f18575k1 = null;
        }
        K0();
        L0();
    }
}
