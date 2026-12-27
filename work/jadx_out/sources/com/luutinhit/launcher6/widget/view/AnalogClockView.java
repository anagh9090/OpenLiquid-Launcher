package com.luutinhit.launcher6.widget.view;

import B.a;
import B2.c;
import D3.C0056a;
import D3.b;
import D3.v;
import I4.d;
import O4.g;
import P4.C0104l;
import T1.j;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.util.LruCache;
import android.view.View;
import com.bumptech.glide.e;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.C1555b0;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class AnalogClockView extends View {

    /* renamed from: Q0, reason: collision with root package name */
    public static final Typeface f19426Q0;

    /* renamed from: R0, reason: collision with root package name */
    public static final Typeface f19427R0;

    /* renamed from: S0, reason: collision with root package name */
    public static final String[] f19428S0;

    /* renamed from: T0, reason: collision with root package name */
    public static final float[] f19429T0;
    public static final float[] U0;

    /* renamed from: V0, reason: collision with root package name */
    public static final LruCache f19430V0;

    /* renamed from: A, reason: collision with root package name */
    public final Paint f19431A;

    /* renamed from: A0, reason: collision with root package name */
    public boolean f19432A0;

    /* renamed from: B, reason: collision with root package name */
    public final Paint f19433B;

    /* renamed from: B0, reason: collision with root package name */
    public String f19434B0;

    /* renamed from: C, reason: collision with root package name */
    public final Paint f19435C;

    /* renamed from: C0, reason: collision with root package name */
    public String f19436C0;

    /* renamed from: D, reason: collision with root package name */
    public final Paint f19437D;

    /* renamed from: D0, reason: collision with root package name */
    public float f19438D0;

    /* renamed from: E, reason: collision with root package name */
    public final Paint f19439E;

    /* renamed from: E0, reason: collision with root package name */
    public final RenderNode f19440E0;

    /* renamed from: F, reason: collision with root package name */
    public final Paint f19441F;

    /* renamed from: F0, reason: collision with root package name */
    public int f19442F0;

    /* renamed from: G, reason: collision with root package name */
    public final Paint f19443G;

    /* renamed from: G0, reason: collision with root package name */
    public int f19444G0;

    /* renamed from: H, reason: collision with root package name */
    public final Paint f19445H;

    /* renamed from: H0, reason: collision with root package name */
    public long f19446H0;

    /* renamed from: I, reason: collision with root package name */
    public final Paint f19447I;

    /* renamed from: I0, reason: collision with root package name */
    public int f19448I0;

    /* renamed from: J, reason: collision with root package name */
    public final Paint.FontMetrics f19449J;

    /* renamed from: J0, reason: collision with root package name */
    public int f19450J0;

    /* renamed from: K, reason: collision with root package name */
    public final Calendar f19451K;

    /* renamed from: K0, reason: collision with root package name */
    public int f19452K0;

    /* renamed from: L, reason: collision with root package name */
    public String f19453L;

    /* renamed from: L0, reason: collision with root package name */
    public int f19454L0;

    /* renamed from: M, reason: collision with root package name */
    public TimeZone f19455M;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f19456M0;

    /* renamed from: N, reason: collision with root package name */
    public String f19457N;

    /* renamed from: N0, reason: collision with root package name */
    public String f19458N0;

    /* renamed from: O, reason: collision with root package name */
    public long f19459O;

    /* renamed from: O0, reason: collision with root package name */
    public String f19460O0;

    /* renamed from: P, reason: collision with root package name */
    public int f19461P;

    /* renamed from: P0, reason: collision with root package name */
    public float f19462P0;

    /* renamed from: Q, reason: collision with root package name */
    public float f19463Q;

    /* renamed from: R, reason: collision with root package name */
    public float f19464R;

    /* renamed from: S, reason: collision with root package name */
    public float f19465S;

    /* renamed from: T, reason: collision with root package name */
    public float f19466T;

    /* renamed from: U, reason: collision with root package name */
    public long f19467U;

    /* renamed from: V, reason: collision with root package name */
    public String f19468V;

    /* renamed from: W, reason: collision with root package name */
    public String f19469W;

    /* renamed from: a0, reason: collision with root package name */
    public String f19470a0;

    /* renamed from: b0, reason: collision with root package name */
    public Path f19471b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f19472c0;

    /* renamed from: d0, reason: collision with root package name */
    public float f19473d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f19474e0;
    public boolean f0;

    /* renamed from: g0, reason: collision with root package name */
    public b f19475g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f19476h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f19477i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f19478j0;

    /* renamed from: k, reason: collision with root package name */
    public float f19479k;

    /* renamed from: k0, reason: collision with root package name */
    public int f19480k0;

    /* renamed from: l, reason: collision with root package name */
    public String f19481l;

    /* renamed from: l0, reason: collision with root package name */
    public int f19482l0;

    /* renamed from: m, reason: collision with root package name */
    public String f19483m;

    /* renamed from: m0, reason: collision with root package name */
    public float f19484m0;

    /* renamed from: n, reason: collision with root package name */
    public b f19485n;

    /* renamed from: n0, reason: collision with root package name */
    public Boolean f19486n0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19487o;

    /* renamed from: o0, reason: collision with root package name */
    public float f19488o0;

    /* renamed from: p, reason: collision with root package name */
    public int f19489p;

    /* renamed from: p0, reason: collision with root package name */
    public float f19490p0;

    /* renamed from: q, reason: collision with root package name */
    public String f19491q;

    /* renamed from: q0, reason: collision with root package name */
    public float f19492q0;

    /* renamed from: r, reason: collision with root package name */
    public String f19493r;

    /* renamed from: r0, reason: collision with root package name */
    public float f19494r0;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f19495s;

    /* renamed from: s0, reason: collision with root package name */
    public final RenderNode f19496s0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f19497t;

    /* renamed from: t0, reason: collision with root package name */
    public int f19498t0;

    /* renamed from: u, reason: collision with root package name */
    public final Paint f19499u;

    /* renamed from: u0, reason: collision with root package name */
    public int f19500u0;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f19501v;

    /* renamed from: v0, reason: collision with root package name */
    public long f19502v0;

    /* renamed from: w, reason: collision with root package name */
    public float f19503w;

    /* renamed from: w0, reason: collision with root package name */
    public int f19504w0;

    /* renamed from: x, reason: collision with root package name */
    public float f19505x;

    /* renamed from: x0, reason: collision with root package name */
    public int f19506x0;

    /* renamed from: y, reason: collision with root package name */
    public float f19507y;

    /* renamed from: y0, reason: collision with root package name */
    public int f19508y0;

    /* renamed from: z, reason: collision with root package name */
    public int f19509z;

    /* renamed from: z0, reason: collision with root package name */
    public int f19510z0;

    static {
        Typeface create = Typeface.create("sans-serif", 1);
        d.d(create, "create(...)");
        f19426Q0 = create;
        Typeface create2 = Typeface.create("sans-serif", 0);
        d.d(create2, "create(...)");
        f19427R0 = create2;
        f19428S0 = new String[]{"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
        float[] fArr = new float[60];
        for (int i6 = 0; i6 < 60; i6++) {
            fArr[i6] = (float) Math.sin(i6 * 6.0f * 0.017453292f);
        }
        f19429T0 = fArr;
        float[] fArr2 = new float[60];
        for (int i7 = 0; i7 < 60; i7++) {
            fArr2[i7] = (float) Math.cos(i7 * 6.0f * 0.017453292f);
        }
        U0 = fArr2;
        f19430V0 = new LruCache(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalogClockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        RenderNode renderNode;
        d.e(context, "context");
        this.f19479k = -1.0f;
        setOutlineProvider(new c(1, this));
        setClipToOutline(false);
        setCornerRadius(-1.0f);
        this.f19481l = "LOCAL";
        this.f19483m = "LOCAL";
        this.f19485n = b.f892l;
        String id = TimeZone.getDefault().getID();
        d.d(id, "getID(...)");
        j jVar = DigitalClockView.f19513p0;
        this.f19491q = j.q("LOCAL", id);
        this.f19495s = new int[2];
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f19499u = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.f19501v = paint2;
        this.f19503w = -1.0f;
        this.f19505x = -1.0f;
        this.f19507y = -1.0f;
        Paint paint3 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        Typeface typeface = f19427R0;
        paint3.setTypeface(typeface);
        this.f19431A = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(align);
        paint4.setTypeface(f19426Q0);
        this.f19433B = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTextAlign(align);
        paint5.setTypeface(typeface);
        this.f19435C = paint5;
        Paint paint6 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint6.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint6.setStrokeCap(cap);
        this.f19437D = paint6;
        Paint paint7 = new Paint(1);
        paint7.setStyle(style2);
        paint7.setStrokeCap(cap);
        this.f19439E = paint7;
        Paint paint8 = new Paint(1);
        paint8.setStyle(style2);
        paint8.setStrokeCap(cap);
        paint8.setColor(-65536);
        this.f19441F = paint8;
        Paint paint9 = new Paint(1);
        paint9.setStyle(style);
        paint9.setColor(-65536);
        this.f19443G = paint9;
        Paint paint10 = new Paint(1);
        paint10.setStyle(style2);
        this.f19445H = paint10;
        Paint paint11 = new Paint(1);
        paint11.setStyle(style);
        this.f19447I = paint11;
        this.f19449J = new Paint.FontMetrics();
        this.f19451K = Calendar.getInstance();
        this.f19459O = -1L;
        this.f19464R = 1.0f;
        this.f19466T = 1.0f;
        this.f19467U = -1L;
        this.f19470a0 = "0";
        this.f19471b0 = new Path();
        this.f19472c0 = -1.0f;
        this.f19473d0 = -1.0f;
        this.f19474e0 = -1.0f;
        this.f19476h0 = -1;
        this.f19477i0 = -1;
        this.f19478j0 = Color.rgb(50, 50, 52);
        this.f19480k0 = -16777216;
        this.f19482l0 = -7829368;
        this.f19484m0 = -1.0f;
        this.f19488o0 = -1.0f;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            renderNode = a.c();
        } else {
            renderNode = null;
        }
        this.f19496s0 = renderNode;
        this.f19498t0 = -1;
        this.f19500u0 = -1;
        this.f19502v0 = -1L;
        this.f19434B0 = "";
        this.f19436C0 = "";
        this.f19438D0 = -1.0f;
        this.f19440E0 = i6 >= 29 ? a.w() : null;
        this.f19442F0 = -1;
        this.f19444G0 = -1;
        this.f19446H0 = -1L;
        this.f19458N0 = "";
        this.f19460O0 = "";
        this.f19462P0 = -1.0f;
    }

    public final void a(float f6, float f7) {
        float f8;
        float f9;
        if (f6 > 0.0f && f7 > 0.0f) {
            float f10 = this.f19479k;
            if (f10 <= 0.0f) {
                f10 = C1555b0.h(getContext());
            }
            if (this.f0 && this.f19472c0 == f6 && this.f19473d0 == f7 && this.f19474e0 == f10) {
                return;
            }
            C0056a c0056a = new C0056a((int) (f6 * 10.0f), (int) (f7 * 10.0f), (int) (10.0f * f10));
            LruCache lruCache = f19430V0;
            Path path = (Path) lruCache.get(c0056a);
            if (path != null) {
                this.f19471b0 = path;
                this.f19472c0 = f6;
                this.f19473d0 = f7;
                this.f19474e0 = f10;
                this.f0 = true;
                return;
            }
            Path path2 = new Path();
            path2.reset();
            float f11 = f6 - 0.0f;
            float f12 = f7 - 0.0f;
            if (f11 > 0.0f && f12 > 0.0f) {
                if (f10 < 0.0f) {
                    f8 = 0.0f;
                } else {
                    f8 = f10;
                }
                float f13 = f11 * 0.5f;
                float f14 = f12 * 0.5f;
                float min = Math.min(f13, f14);
                if (min > 0.0f) {
                    float f15 = f8 / min;
                    float f16 = 1.0f;
                    if (f15 > 0.5f) {
                        f9 = 1.0f - (Math.min(1.0f, (f15 - 0.5f) / 0.4f) * 0.13877845f);
                    } else {
                        f9 = 1.0f;
                    }
                    if (f15 > 0.6f) {
                        f16 = 1.0f + (Math.min(1.0f, (f15 - 0.6f) / 0.3f) * 0.042454004f);
                    }
                    float f17 = 0.0f + f11;
                    float f18 = 0.0f + f12;
                    float f19 = f8 / 100.0f;
                    float f20 = f9 * 128.19f * f19;
                    float f21 = 83.62f * f19 * f16;
                    float f22 = 67.45f * f19;
                    float f23 = 51.16f * f19;
                    float f24 = 34.86f * f19;
                    float f25 = 22.07f * f19;
                    float f26 = 13.36f * f19;
                    float f27 = 4.64f * f19;
                    float max = Math.max(f13, f11 - f20);
                    float max2 = Math.max(f14, f12 - f20);
                    float min2 = Math.min(f13, f20);
                    float min3 = Math.min(f14, f20);
                    path2.moveTo(0.0f + f13, 0.0f);
                    float f28 = 0.0f + max;
                    path2.lineTo(f28, 0.0f);
                    float f29 = f17 - f21;
                    float f30 = f17 - f22;
                    float f31 = 0.0f + f27;
                    float f32 = f17 - f23;
                    float f33 = 0.0f + f26;
                    path2.cubicTo(f29, 0.0f, f30, f31, f32, f33);
                    float f34 = f17 - f24;
                    float f35 = 0.0f + f25;
                    float f36 = f17 - f25;
                    float f37 = 0.0f + f24;
                    float f38 = f17 - f26;
                    float f39 = 0.0f + f23;
                    path2.cubicTo(f34, f35, f36, f37, f38, f39);
                    float f40 = f17 - f27;
                    float f41 = 0.0f + f22;
                    float f42 = 0.0f + f21;
                    float f43 = 0.0f + min3;
                    path2.cubicTo(f40, f41, f17, f42, f17, f43);
                    float f44 = 0.0f + max2;
                    path2.lineTo(f17, f44);
                    float f45 = f18 - f21;
                    float f46 = f18 - f22;
                    float f47 = f18 - f23;
                    path2.cubicTo(f17, f45, f40, f46, f38, f47);
                    float f48 = f18 - f24;
                    float f49 = f18 - f25;
                    float f50 = f18 - f26;
                    path2.cubicTo(f36, f48, f34, f49, f32, f50);
                    float f51 = f18 - f27;
                    path2.cubicTo(f30, f51, f29, f18, f28, f18);
                    float f52 = 0.0f + min2;
                    path2.lineTo(f52, f18);
                    path2.cubicTo(f42, f18, f41, f51, f39, f50);
                    path2.cubicTo(f37, f49, f35, f48, f33, f47);
                    path2.cubicTo(f31, f46, 0.0f, f45, 0.0f, f44);
                    path2.lineTo(0.0f, f43);
                    path2.cubicTo(0.0f, f42, f31, f41, f33, f39);
                    path2.cubicTo(f35, f37, f37, f35, f39, f33);
                    path2.cubicTo(f41, f31, f42, 0.0f, f52, 0.0f);
                    path2.close();
                }
            }
            lruCache.put(c0056a, path2);
            this.f19471b0 = path2;
            this.f19472c0 = f6;
            this.f19473d0 = f7;
            this.f19474e0 = f10;
            this.f0 = true;
            return;
        }
        this.f0 = false;
    }

    public final void b(Canvas canvas, float f6, float f7, float f8, boolean z5) {
        int i6;
        Paint paint = this.f19437D;
        paint.setColor(this.f19480k0);
        Paint paint2 = this.f19439E;
        paint2.setColor(this.f19480k0);
        Paint paint3 = this.f19445H;
        paint3.setColor(this.f19480k0);
        float f9 = f6 * 0.027f;
        float f10 = f6 * 0.074f;
        float f11 = f6 * 0.242f;
        float f12 = f6 * 0.355f;
        float f13 = this.f19463Q;
        float f14 = -this.f19464R;
        float f15 = (f13 * f10) + f7;
        float f16 = (f14 * f10) + f8;
        canvas.drawLine((f13 * f9) + f7, (f14 * f9) + f8, f15, f16, paint);
        canvas.drawLine(f15, f16, (f13 * f11) + f7, (f14 * f11) + f8, paint2);
        float f17 = this.f19465S;
        float f18 = -this.f19466T;
        float f19 = (f17 * f10) + f7;
        float f20 = (f10 * f18) + f8;
        canvas.drawLine((f17 * f9) + f7, (f9 * f18) + f8, f19, f20, paint);
        canvas.drawLine(f19, f20, (f17 * f12) + f7, (f18 * f12) + f8, paint2);
        float f21 = 0.022f * f6;
        if (!z5) {
            canvas.drawCircle(f7, f8, Math.max(1.0f, f21 - (paint3.getStrokeWidth() * 0.45f)), this.f19501v);
        }
        canvas.drawCircle(f7, f8, f21, paint3);
        int h6 = e.h(this.f19461P, 0, 59);
        float f22 = f19429T0[h6];
        float f23 = -U0[h6];
        float f24 = 0.072f * f6;
        float f25 = 0.415f * f6;
        canvas.drawLine(f7 - (f22 * f24), f8 - (f24 * f23), (f22 * f25) + f7, (f23 * f25) + f8, this.f19441F);
        canvas.drawCircle(f7, f8, 0.015f * f6, this.f19443G);
        Paint paint4 = this.f19447I;
        if (z5) {
            i6 = -16777216;
        } else {
            i6 = this.f19478j0;
        }
        paint4.setColor(i6);
        canvas.drawCircle(f7, f8, 0.0055f * f6, paint4);
    }

    public final void c(Canvas canvas, float f6, float f7, float f8, boolean z5) {
        float f9;
        float f10;
        if (!z5 && Color.alpha(this.f19477i0) > 0) {
            Paint paint = this.f19499u;
            paint.setColor(this.f19477i0);
            canvas.drawPath(this.f19471b0, paint);
        }
        float f11 = f6 * 0.456f;
        float f12 = this.f19503w;
        Paint paint2 = this.f19501v;
        if (f12 == f7 && this.f19505x == f8 && this.f19507y == f11 && this.f19509z == this.f19478j0) {
            f9 = f7;
            f10 = f8;
        } else {
            this.f19503w = f7;
            this.f19505x = f8;
            this.f19507y = f11;
            int i6 = this.f19478j0;
            this.f19509z = i6;
            int c6 = H.a.c(i6, 0.1f, -16777216);
            int i7 = this.f19478j0;
            f9 = f7;
            f10 = f8;
            paint2.setShader(new RadialGradient(f9, f10, f11, new int[]{i7, i7, c6}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        }
        canvas.drawCircle(f9, f10, f11, paint2);
        float f13 = 0.38f * f6;
        Paint paint3 = this.f19431A;
        paint3.setColor(this.f19480k0);
        for (int i8 = 0; i8 < 12; i8++) {
            int i9 = i8 * 5;
            canvas.drawText(f19428S0[i8], (f19429T0[i9] * f13) + f9, (f10 - (U0[i9] * f13)) - this.f19490p0, paint3);
        }
        Paint paint4 = this.f19433B;
        paint4.setColor(this.f19482l0);
        canvas.drawText(this.f19491q, f9, (f10 - (0.165f * f6)) - this.f19492q0, paint4);
        Paint paint5 = this.f19435C;
        paint5.setColor(this.f19482l0);
        canvas.drawText(this.f19470a0, f9, ((f6 * 0.175f) + f10) - this.f19494r0, paint5);
    }

    public final boolean d() {
        if (this.f19487o) {
            int i6 = this.f19489p;
            if (i6 == 0 || Color.alpha(i6) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(int i6, String str, String str2) {
        boolean z5;
        d.e(str, "newCityCode");
        d.e(str2, "newTimeZoneId");
        boolean z6 = true;
        if (!d.a(this.f19481l, str)) {
            setCityCode(str);
            this.f19493r = null;
            String id = TimeZone.getDefault().getID();
            d.d(id, "getID(...)");
            j jVar = DigitalClockView.f19513p0;
            this.f19491q = j.q(str, id);
            z5 = true;
        } else {
            z5 = false;
        }
        if (!d.a(this.f19483m, str2)) {
            setTimeZoneId(str2);
            this.f19459O = -1L;
            this.f19467U = -1L;
            z5 = true;
        }
        if (this.f19487o && this.f19489p == i6) {
            z6 = z5;
        } else {
            setCustomColor(i6);
            this.f19475g0 = null;
        }
        if (z6) {
            invalidate();
        }
    }

    public final void f() {
        if (isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            v.a(this);
        } else {
            v.b(this);
        }
    }

    public final String getCityCode() {
        return this.f19481l;
    }

    public final float getCornerRadius() {
        return this.f19479k;
    }

    public final int getCustomColor() {
        return this.f19489p;
    }

    public final boolean getHasSavedHomescreenLocation() {
        return this.f19497t;
    }

    public final int[] getSavedHomescreenLocation() {
        boolean z5 = this.f19497t;
        int[] iArr = this.f19495s;
        if (!z5 && getWidth() > 0 && getHeight() > 0) {
            getLocationOnScreen(iArr);
            this.f19497t = true;
        }
        return iArr;
    }

    public final b getThemeColor() {
        return this.f19485n;
    }

    public final String getTimeZoneId() {
        return this.f19483m;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        v.b(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z5;
        float f6;
        int i6;
        int rgb;
        int i7;
        int i8;
        int i9;
        boolean z6;
        int c6;
        int i10;
        int i11;
        float f7;
        float f8;
        float f9;
        float f10;
        float max;
        float max2;
        int i12;
        int i13;
        float f11;
        boolean z7;
        boolean hasDisplayList;
        boolean z8;
        Canvas beginRecording;
        float f12;
        float f13;
        float f14;
        float f15;
        boolean hasDisplayList2;
        RecordingCanvas beginRecording2;
        TimeZone timeZone;
        String str;
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f16 = width;
            float f17 = height;
            float min = Math.min(f16, f17);
            float f18 = f16 * 0.5f;
            float f19 = f17 * 0.5f;
            int i14 = getResources().getConfiguration().uiMode & 48;
            b bVar = this.f19475g0;
            b bVar2 = this.f19485n;
            if (bVar == bVar2 && this.f19476h0 == i14 && !this.f19487o) {
                f6 = 0.5f;
            } else {
                if (i14 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                f6 = 0.5f;
                int i15 = -1;
                if (this.f19487o) {
                    if (d()) {
                        this.f19477i0 = 0;
                        this.f19478j0 = 587202559;
                        this.f19480k0 = -1;
                        this.f19482l0 = Color.rgb(220, 220, 225);
                    } else {
                        int i16 = this.f19489p;
                        this.f19477i0 = i16;
                        if (H.a.e(i16) < 0.45d) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            c6 = H.a.c(this.f19489p, 0.095f, -1);
                        } else {
                            c6 = H.a.c(this.f19489p, 0.06f, -16777216);
                        }
                        this.f19478j0 = c6;
                        if (!z6) {
                            i15 = Color.rgb(28, 28, 30);
                        }
                        this.f19480k0 = i15;
                        if (z6) {
                            i10 = 214;
                            i11 = 209;
                        } else {
                            i10 = 67;
                            i11 = 60;
                        }
                        this.f19482l0 = Color.rgb(i11, i11, i10);
                    }
                    this.f19475g0 = null;
                    this.f19476h0 = i14;
                } else {
                    int ordinal = bVar2.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    if (ordinal == 4) {
                                        if (z5) {
                                            i6 = Color.rgb(28, 28, 30);
                                        } else {
                                            i6 = -1;
                                        }
                                        this.f19477i0 = i6;
                                        if (z5) {
                                            rgb = Color.rgb(50, 50, 52);
                                        } else {
                                            rgb = Color.rgb(240, 240, 242);
                                        }
                                        this.f19478j0 = rgb;
                                        if (z5) {
                                            i7 = -1;
                                        } else {
                                            i7 = -16777216;
                                        }
                                        this.f19480k0 = i7;
                                        if (z5) {
                                            i8 = 214;
                                            i9 = 209;
                                        } else {
                                            i8 = 147;
                                            i9 = 142;
                                        }
                                        this.f19482l0 = Color.rgb(i9, i9, i8);
                                    } else {
                                        throw new C0104l(12);
                                    }
                                } else {
                                    int rgb2 = Color.rgb(15, 23, 42);
                                    this.f19477i0 = rgb2;
                                    this.f19478j0 = H.a.c(rgb2, 0.095f, -1);
                                    this.f19480k0 = -1;
                                    this.f19482l0 = Color.rgb(148, 163, 184);
                                }
                            } else {
                                int rgb3 = Color.rgb(255, 245, 192);
                                this.f19477i0 = rgb3;
                                this.f19478j0 = H.a.c(rgb3, 0.06f, -16777216);
                                this.f19480k0 = Color.rgb(62, 39, 35);
                                this.f19482l0 = Color.rgb(141, 110, 99);
                            }
                        } else {
                            this.f19477i0 = Color.rgb(28, 28, 30);
                            this.f19478j0 = Color.rgb(50, 50, 52);
                            this.f19480k0 = -1;
                            this.f19482l0 = Color.rgb(209, 209, 214);
                        }
                    } else {
                        this.f19477i0 = -1;
                        this.f19478j0 = Color.rgb(240, 240, 242);
                        this.f19480k0 = -16777216;
                        this.f19482l0 = Color.rgb(142, 142, 147);
                    }
                    this.f19475g0 = this.f19485n;
                    this.f19476h0 = i14;
                }
            }
            float f20 = this.f19479k;
            if (f20 <= 0.0f) {
                f20 = C1555b0.h(getContext());
            }
            if (!this.f0 || this.f19472c0 != f16 || this.f19473d0 != f17 || this.f19474e0 != f20) {
                a(f16, f17);
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j6 = currentTimeMillis / 1000;
            if (j6 != this.f19459O) {
                this.f19459O = j6;
                TimeZone timeZone2 = TimeZone.getDefault();
                d.b(timeZone2);
                if (this.f19483m.length() == 0 || g.r0(this.f19483m, "LOCAL")) {
                    timeZone = timeZone2;
                } else {
                    if (!d.a(this.f19453L, this.f19483m) || this.f19455M == null) {
                        String str2 = this.f19483m;
                        this.f19453L = str2;
                        this.f19455M = TimeZone.getTimeZone(str2);
                    }
                    timeZone = this.f19455M;
                    d.b(timeZone);
                }
                if ((this.f19481l.length() == 0 || g.r0(this.f19481l, "LOCAL")) && !d.a(this.f19493r, timeZone2.getID())) {
                    this.f19493r = timeZone2.getID();
                    String id = timeZone2.getID();
                    d.d(id, "getID(...)");
                    this.f19491q = com.bumptech.glide.d.q(id);
                }
                boolean a6 = d.a(this.f19457N, timeZone.getID());
                Calendar calendar = this.f19451K;
                if (!a6) {
                    calendar.setTimeZone(timeZone);
                    this.f19457N = timeZone.getID();
                }
                calendar.setTimeInMillis(currentTimeMillis);
                int i17 = calendar.get(10);
                f7 = f19;
                int i18 = calendar.get(12);
                f8 = f18;
                int h6 = e.h(calendar.get(13), 0, 59);
                this.f19461P = h6;
                float f21 = i18;
                float f22 = h6;
                double d6 = ((f22 / 3600.0f) + (f21 / 60.0f) + i17) * 30.0f * 0.017453292f;
                this.f19463Q = (float) Math.sin(d6);
                this.f19464R = (float) Math.cos(d6);
                double d7 = ((f22 / 60.0f) + f21) * 6.0f * 0.017453292f;
                this.f19465S = (float) Math.sin(d7);
                this.f19466T = (float) Math.cos(d7);
                long j7 = j6 / 60;
                if (j7 != this.f19467U || !d.a(this.f19468V, timeZone.getID()) || !d.a(this.f19469W, timeZone2.getID())) {
                    if (d.a(timeZone.getID(), timeZone2.getID())) {
                        str = "0";
                    } else {
                        int offset = timeZone.getOffset(currentTimeMillis) - timeZone2.getOffset(currentTimeMillis);
                        int i19 = offset / 3600000;
                        int abs = Math.abs((offset / 60000) % 60);
                        String str3 = "+";
                        if (abs == 0) {
                            if (i19 > 0) {
                                str = Up.j(i19, "+");
                            } else {
                                str = String.valueOf(i19);
                            }
                        } else {
                            if (offset < 0) {
                                str3 = "-";
                            }
                            str = str3 + Math.abs(i19) + "." + (abs / 6);
                        }
                    }
                    this.f19470a0 = str;
                    this.f19467U = j7;
                    this.f19468V = timeZone.getID();
                    this.f19469W = timeZone2.getID();
                }
            } else {
                f7 = f19;
                f8 = f18;
            }
            boolean d8 = d();
            float f23 = this.f19488o0;
            Paint paint = this.f19445H;
            Paint paint2 = this.f19441F;
            Paint paint3 = this.f19439E;
            Paint paint4 = this.f19437D;
            Paint paint5 = this.f19435C;
            Paint paint6 = this.f19433B;
            Paint paint7 = this.f19431A;
            if (f23 == min) {
                f9 = 0.015f;
            } else {
                this.f19488o0 = min;
                paint7.setTextSize(0.1f * min);
                Paint.FontMetrics fontMetrics = this.f19449J;
                paint7.getFontMetrics(fontMetrics);
                f9 = 0.015f;
                this.f19490p0 = (fontMetrics.ascent + fontMetrics.descent) * f6;
                paint6.setTextSize(0.072f * min);
                paint6.getFontMetrics(fontMetrics);
                this.f19492q0 = (fontMetrics.ascent + fontMetrics.descent) * f6;
                paint5.setTextSize(0.082f * min);
                paint5.getFontMetrics(fontMetrics);
                this.f19494r0 = (fontMetrics.ascent + fontMetrics.descent) * f6;
                paint4.setStrokeWidth(Math.max(1.5f, min * 0.015f));
                paint3.setStrokeWidth(Math.max(3.0f, 0.036f * min));
                paint2.setStrokeWidth(Math.max(1.2f, 0.0095f * min));
                paint.setStrokeWidth(Math.max(1.5f, 0.016f * min));
            }
            if (d.a(this.f19486n0, Boolean.valueOf(d8)) && this.f19484m0 == min) {
                f10 = min;
                z7 = d8;
                f11 = f20;
            } else {
                this.f19486n0 = Boolean.valueOf(d8);
                this.f19484m0 = min;
                if (d8) {
                    max = Math.max(1.0f, min * f9);
                    f10 = min;
                    max2 = Math.max(1.0f, f10 * 0.008f);
                    i12 = 1711276032;
                    i13 = 1426063360;
                } else {
                    f10 = min;
                    max = Math.max(1.0f, 0.012f * f10);
                    max2 = Math.max(1.0f, 0.006f * f10);
                    i12 = 1073741824;
                    i13 = 855638016;
                }
                f11 = f20;
                float f24 = max * 0.3f;
                z7 = d8;
                paint7.setShadowLayer(f24, 0.0f, max2, i12);
                paint6.setShadowLayer(f24, 0.0f, max2, i12);
                paint5.setShadowLayer(f24, 0.0f, max2, i12);
                paint4.setShadowLayer(max, 0.0f, max2, i12);
                paint3.setShadowLayer(max, 0.0f, max2, i12);
                paint2.setShadowLayer(max, 0.0f, max2, i13);
                paint.setShadowLayer(max, 0.0f, max2, i12);
            }
            RenderNode renderNode = this.f19440E0;
            RenderNode renderNode2 = this.f19496s0;
            if (Build.VERSION.SDK_INT >= 29 && renderNode != null && renderNode2 != null && canvas.isHardwareAccelerated()) {
                hasDisplayList = renderNode2.hasDisplayList();
                try {
                    try {
                        if (hasDisplayList && this.f19498t0 == width && this.f19500u0 == height && this.f19502v0 == this.f19467U && this.f19504w0 == this.f19480k0 && this.f19506x0 == this.f19482l0 && this.f19508y0 == this.f19477i0 && this.f19510z0 == this.f19478j0) {
                            z8 = z7;
                            if (this.f19432A0 == z8 && d.a(this.f19434B0, this.f19491q) && d.a(this.f19436C0, this.f19470a0) && this.f19438D0 == f11) {
                                f12 = f10;
                                f13 = f7;
                                f14 = f8;
                                f15 = f11;
                                hasDisplayList2 = renderNode.hasDisplayList();
                                if (hasDisplayList2 || this.f19442F0 != width || this.f19444G0 != height || this.f19446H0 != this.f19459O || this.f19448I0 != this.f19480k0 || this.f19450J0 != this.f19482l0 || this.f19452K0 != this.f19477i0 || this.f19454L0 != this.f19478j0 || this.f19456M0 != z8 || !d.a(this.f19458N0, this.f19491q) || !d.a(this.f19460O0, this.f19470a0) || this.f19462P0 != f15) {
                                    renderNode.setPosition(0, 0, width, height);
                                    beginRecording2 = renderNode.beginRecording(width, height);
                                    d.d(beginRecording2, "beginRecording(...)");
                                    beginRecording2.drawRenderNode(renderNode2);
                                    b(beginRecording2, f12, f14, f13, z8);
                                    renderNode.endRecording();
                                    this.f19442F0 = width;
                                    this.f19444G0 = height;
                                    this.f19446H0 = this.f19459O;
                                    this.f19448I0 = this.f19480k0;
                                    this.f19450J0 = this.f19482l0;
                                    this.f19452K0 = this.f19477i0;
                                    this.f19454L0 = this.f19478j0;
                                    this.f19456M0 = z8;
                                    this.f19458N0 = this.f19491q;
                                    this.f19460O0 = this.f19470a0;
                                    this.f19462P0 = f15;
                                }
                                canvas.drawRenderNode(renderNode);
                                return;
                            }
                        } else {
                            z8 = z7;
                        }
                        beginRecording2.drawRenderNode(renderNode2);
                        b(beginRecording2, f12, f14, f13, z8);
                        renderNode.endRecording();
                        this.f19442F0 = width;
                        this.f19444G0 = height;
                        this.f19446H0 = this.f19459O;
                        this.f19448I0 = this.f19480k0;
                        this.f19450J0 = this.f19482l0;
                        this.f19452K0 = this.f19477i0;
                        this.f19454L0 = this.f19478j0;
                        this.f19456M0 = z8;
                        this.f19458N0 = this.f19491q;
                        this.f19460O0 = this.f19470a0;
                        this.f19462P0 = f15;
                        canvas.drawRenderNode(renderNode);
                        return;
                    } catch (Throwable th) {
                        renderNode.endRecording();
                        throw th;
                    }
                    c(beginRecording, f12, f14, f13, z8);
                    renderNode2.endRecording();
                    this.f19498t0 = width;
                    this.f19500u0 = height;
                    this.f19502v0 = this.f19467U;
                    this.f19504w0 = this.f19480k0;
                    this.f19506x0 = this.f19482l0;
                    this.f19508y0 = this.f19477i0;
                    this.f19510z0 = this.f19478j0;
                    this.f19432A0 = z8;
                    this.f19434B0 = this.f19491q;
                    this.f19436C0 = this.f19470a0;
                    f15 = f11;
                    this.f19438D0 = f15;
                    hasDisplayList2 = renderNode.hasDisplayList();
                    if (hasDisplayList2) {
                    }
                    renderNode.setPosition(0, 0, width, height);
                    beginRecording2 = renderNode.beginRecording(width, height);
                    d.d(beginRecording2, "beginRecording(...)");
                } catch (Throwable th2) {
                    renderNode2.endRecording();
                    throw th2;
                }
                renderNode2.setPosition(0, 0, width, height);
                beginRecording = renderNode2.beginRecording(width, height);
                d.d(beginRecording, "beginRecording(...)");
                f12 = f10;
                f13 = f7;
                f14 = f8;
            } else {
                boolean z9 = z7;
                float f25 = f10;
                float f26 = f7;
                float f27 = f8;
                c(canvas, f25, f27, f26, z9);
                b(canvas, f25, f27, f26, z9);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode == 1073741824 && mode2 == 1073741824 && size > 0 && size2 > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size > 0 && size2 > 0) {
            size = Math.min(size, size2);
        } else if (size <= 0) {
            size = size2;
        }
        if (size > 0) {
            setMeasuredDimension(size, size);
        } else {
            super.onMeasure(i6, i7);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        a(i6, i7);
        invalidateOutline();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i6) {
        d.e(view, "changedView");
        super.onVisibilityChanged(view, i6);
        f();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        f();
    }

    public final void setCityCode(String str) {
        d.e(str, "value");
        if (d.a(this.f19481l, str)) {
            return;
        }
        this.f19481l = str;
        this.f19493r = null;
        String id = TimeZone.getDefault().getID();
        d.d(id, "getID(...)");
        j jVar = DigitalClockView.f19513p0;
        this.f19491q = j.q(str, id);
        invalidate();
    }

    public final void setCornerRadius(float f6) {
        if (this.f19479k == f6) {
            return;
        }
        this.f19479k = f6;
        this.f0 = false;
        invalidateOutline();
        invalidate();
    }

    public final void setCustomColor(int i6) {
        if (this.f19489p == i6 && this.f19487o) {
            return;
        }
        this.f19489p = i6;
        this.f19487o = true;
        this.f19475g0 = null;
        invalidate();
        invalidateOutline();
    }

    public final void setThemeColor(b bVar) {
        d.e(bVar, "value");
        if (this.f19485n == bVar) {
            return;
        }
        this.f19485n = bVar;
        invalidate();
    }

    public final void setTimeZoneId(String str) {
        d.e(str, "value");
        if (d.a(this.f19483m, str)) {
            return;
        }
        this.f19483m = str;
        this.f19459O = -1L;
        this.f19467U = -1L;
        invalidate();
    }
}
