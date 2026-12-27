package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class MonthCalendarView extends View {

    /* renamed from: S, reason: collision with root package name */
    public static final String[] f18670S = new String[32];

    /* renamed from: A, reason: collision with root package name */
    public int f18671A;

    /* renamed from: B, reason: collision with root package name */
    public int f18672B;

    /* renamed from: C, reason: collision with root package name */
    public int f18673C;

    /* renamed from: D, reason: collision with root package name */
    public int f18674D;

    /* renamed from: E, reason: collision with root package name */
    public int f18675E;

    /* renamed from: F, reason: collision with root package name */
    public int f18676F;

    /* renamed from: G, reason: collision with root package name */
    public int f18677G;

    /* renamed from: H, reason: collision with root package name */
    public final float f18678H;

    /* renamed from: I, reason: collision with root package name */
    public float f18679I;

    /* renamed from: J, reason: collision with root package name */
    public float f18680J;

    /* renamed from: K, reason: collision with root package name */
    public float f18681K;

    /* renamed from: L, reason: collision with root package name */
    public float f18682L;

    /* renamed from: M, reason: collision with root package name */
    public float f18683M;

    /* renamed from: N, reason: collision with root package name */
    public float f18684N;

    /* renamed from: O, reason: collision with root package name */
    public float f18685O;

    /* renamed from: P, reason: collision with root package name */
    public float f18686P;

    /* renamed from: Q, reason: collision with root package name */
    public float f18687Q;

    /* renamed from: R, reason: collision with root package name */
    public float f18688R;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f18689k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f18690l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f18691m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f18692n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f18693o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f18694p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint.FontMetrics f18695q;

    /* renamed from: r, reason: collision with root package name */
    public final Calendar f18696r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f18697s;

    /* renamed from: t, reason: collision with root package name */
    public final String[] f18698t;

    /* renamed from: u, reason: collision with root package name */
    public String f18699u;

    /* renamed from: v, reason: collision with root package name */
    public Locale f18700v;

    /* renamed from: w, reason: collision with root package name */
    public int f18701w;

    /* renamed from: x, reason: collision with root package name */
    public int f18702x;

    /* renamed from: y, reason: collision with root package name */
    public int f18703y;

    /* renamed from: z, reason: collision with root package name */
    public int f18704z;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f18670S[i6] = Integer.toString(i6);
        }
    }

    public MonthCalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f18689k = paint;
        Paint paint2 = new Paint(1);
        this.f18690l = paint2;
        Paint paint3 = new Paint(1);
        this.f18691m = paint3;
        Paint paint4 = new Paint(1);
        this.f18692n = paint4;
        Paint paint5 = new Paint(1);
        this.f18693o = paint5;
        Paint paint6 = new Paint(1);
        this.f18694p = paint6;
        this.f18695q = new Paint.FontMetrics();
        this.f18696r = Calendar.getInstance();
        this.f18697s = new boolean[32];
        this.f18698t = new String[7];
        this.f18699u = "";
        this.f18701w = -1;
        this.f18702x = -1;
        this.f18703y = -1;
        this.f18704z = -1;
        this.f18671A = 30;
        this.f18672B = 0;
        this.f18673C = 6;
        this.f18674D = -16777216;
        this.f18675E = -7434605;
        this.f18677G = -7434605;
        this.f18678H = context.getResources().getDisplayMetrics().density;
        this.f18676F = android.support.v4.media.session.i.l(context, R.color.widget_calendar_accent_red);
        Typeface a6 = w3.m0.a(context, "fonts/TextSemiBold.ttf");
        Typeface a7 = w3.m0.a(context, "fonts/TextMedium.otf");
        paint.setTypeface(a6);
        paint.setColor(this.f18676F);
        paint.setTextAlign(Paint.Align.LEFT);
        paint2.setTypeface(a6);
        paint2.setColor(this.f18675E);
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        paint3.setTypeface(a7);
        paint3.setColor(this.f18674D);
        paint3.setTextAlign(align);
        paint4.setTypeface(a6);
        paint4.setColor(-1);
        paint4.setTextAlign(align);
        Paint.Style style = Paint.Style.FILL;
        paint5.setStyle(style);
        paint5.setColor(this.f18676F);
        paint6.setStyle(style);
        paint6.setColor(this.f18677G);
        Calendar calendar = Calendar.getInstance();
        b(calendar.get(1), calendar.get(2), calendar.get(5), null, Locale.getDefault());
    }

    public final void a(int i6, int i7) {
        if (i6 > 0 && i7 > 0) {
            this.f18679I = i6 / 7.0f;
            float f6 = i7;
            float f7 = this.f18678H;
            float max = Math.max(8.5f * f7, Math.min(f7 * 12.0f, 0.088f * f6));
            Paint paint = this.f18689k;
            paint.setTextSize(max);
            Paint.FontMetrics fontMetrics = this.f18695q;
            paint.getFontMetrics(fontMetrics);
            float f8 = fontMetrics.descent;
            float f9 = fontMetrics.ascent;
            float f10 = (this.f18678H * 2.0f) + (f8 - f9);
            this.f18681K = -f9;
            float f11 = this.f18679I;
            this.f18682L = 0.16f * f11;
            float min = Math.min(0.068f * f6, f11 * 0.44f);
            float f12 = this.f18678H;
            float max2 = Math.max(7.0f * f12, Math.min(f12 * 9.5f, min));
            Paint paint2 = this.f18690l;
            paint2.setTextSize(max2);
            paint2.getFontMetrics(fontMetrics);
            float f13 = fontMetrics.descent;
            float f14 = fontMetrics.ascent;
            float f15 = (this.f18678H * 2.0f) + (f13 - f14);
            this.f18683M = (-f14) + f10;
            float f16 = f10 + f15;
            this.f18684N = f16;
            float max3 = Math.max(1.0f, f6 - f16) / Math.max(5, this.f18673C);
            this.f18680J = max3;
            float min2 = Math.min(this.f18679I * 0.48f, max3 * 0.52f);
            float f17 = this.f18678H;
            float max4 = Math.max(7.5f * f17, Math.min(f17 * 11.0f, min2));
            Paint paint3 = this.f18691m;
            paint3.setTextSize(max4);
            paint3.getFontMetrics(fontMetrics);
            this.f18685O = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
            Paint paint4 = this.f18692n;
            paint4.setTextSize(max4);
            paint4.getFontMetrics(fontMetrics);
            this.f18686P = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
            this.f18687Q = Math.min(this.f18679I * 0.36f, this.f18680J * 0.33f);
            float f18 = this.f18680J * 0.085f;
            float f19 = this.f18678H;
            this.f18688R = Math.max(1.15f * f19, Math.min(f19 * 1.9f, f18));
            return;
        }
        this.f18679I = 0.0f;
        this.f18680J = 0.0f;
    }

    public final void b(int i6, int i7, int i8, boolean[] zArr, Locale locale) {
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        String str2;
        this.f18696r.set(i6, i7, 1, 0, 0, 0);
        Calendar calendar = this.f18696r;
        calendar.set(14, 0);
        int firstDayOfWeek = calendar.getFirstDayOfWeek();
        int actualMaximum = calendar.getActualMaximum(5);
        int i9 = ((calendar.get(7) - firstDayOfWeek) + 7) % 7;
        int max = Math.max(5, ((i9 + actualMaximum) + 6) / 7);
        if (this.f18702x == i6 && this.f18703y == i7 && locale.equals(this.f18700v) && this.f18701w == firstDayOfWeek && this.f18673C == max) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            this.f18702x = i6;
            this.f18703y = i7;
            this.f18671A = Math.min(31, actualMaximum);
            this.f18672B = i9;
            this.f18673C = max;
            if (!locale.equals(this.f18700v) || this.f18701w != firstDayOfWeek) {
                this.f18700v = locale;
                this.f18701w = firstDayOfWeek;
                String[] shortWeekdays = DateFormatSymbols.getInstance(locale).getShortWeekdays();
                int i10 = 0;
                for (int i11 = 7; i10 < i11; i11 = 7) {
                    int i12 = (((firstDayOfWeek - 1) + i10) % i11) + 1;
                    if (i12 >= shortWeekdays.length) {
                        str = "";
                    } else {
                        str = shortWeekdays[i12];
                    }
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str.trim();
                    }
                    boolean isEmpty = str2.isEmpty();
                    String[] strArr = this.f18698t;
                    if (!isEmpty) {
                        strArr[i10] = new String(Character.toChars(Character.toUpperCase(str2.codePointAt(0))));
                    } else {
                        strArr[i10] = "";
                    }
                    i10++;
                }
            }
            String format = new SimpleDateFormat("LLLL", locale).format(calendar.getTime());
            if (format.isEmpty()) {
                format = new SimpleDateFormat("MMMM", locale).format(calendar.getTime());
            }
            this.f18699u = format.toUpperCase(locale);
            a(getWidth(), getHeight());
        }
        if (!z5 && this.f18704z == i8) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.f18704z = i8;
        for (int i13 = 1; i13 <= 31; i13++) {
            if (zArr != null && i13 < zArr.length && zArr[i13]) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean[] zArr2 = this.f18697s;
            if (zArr2[i13] != z7) {
                zArr2[i13] = z7;
                z6 = true;
            }
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f18679I > 0.0f && this.f18680J > 0.0f) {
            String str = this.f18699u;
            if (str != null && !str.isEmpty()) {
                canvas.drawText(this.f18699u, this.f18682L, this.f18681K, this.f18689k);
            }
            for (int i6 = 0; i6 < 7; i6++) {
                String str2 = this.f18698t[i6];
                if (str2 != null && !str2.isEmpty()) {
                    float f6 = this.f18679I;
                    canvas.drawText(str2, (f6 * 0.5f) + (i6 * f6), this.f18683M, this.f18690l);
                }
            }
            float f7 = this.f18680J;
            float f8 = 0.41f * f7;
            float f9 = f7 * 0.85f;
            int i7 = this.f18671A;
            int i8 = this.f18672B;
            for (int i9 = 1; i9 <= i7; i9++) {
                int i10 = (i9 - 1) + i8;
                float f10 = this.f18679I;
                float f11 = (f10 * 0.5f) + ((i10 % 7) * f10);
                float f12 = ((i10 / 7) * this.f18680J) + this.f18684N;
                float f13 = f12 + f8;
                int i11 = this.f18704z;
                String[] strArr = f18670S;
                if (i9 == i11) {
                    canvas.drawCircle(f11, f13, this.f18687Q, this.f18693o);
                    canvas.drawText(strArr[i9], f11, f13 + this.f18686P, this.f18692n);
                } else {
                    canvas.drawText(strArr[i9], f11, f13 + this.f18685O, this.f18691m);
                }
                if (this.f18697s[i9]) {
                    canvas.drawCircle(f11, f12 + f9, this.f18688R, this.f18694p);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        a(i6, i7);
    }
}
