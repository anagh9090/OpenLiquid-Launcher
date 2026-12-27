package com.luutinhit.launcher6.widget.view;

import B.a;
import B2.c;
import D3.t;
import D3.v;
import D3.w;
import D3.x;
import I4.d;
import O4.g;
import P4.C0104l;
import T1.j;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.LruCache;
import android.view.View;
import com.bumptech.glide.e;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.C1555b0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import w3.m0;

/* loaded from: classes.dex */
public final class DigitalClockView extends View {

    /* renamed from: A0, reason: collision with root package name */
    public static final SimpleDateFormat f19511A0;

    /* renamed from: B0, reason: collision with root package name */
    public static final Date f19512B0;

    /* renamed from: p0, reason: collision with root package name */
    public static final j f19513p0 = new j(4);

    /* renamed from: q0, reason: collision with root package name */
    public static final Typeface f19514q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final Typeface f19515r0;

    /* renamed from: s0, reason: collision with root package name */
    public static final int[] f19516s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final LruCache f19517t0;

    /* renamed from: u0, reason: collision with root package name */
    public static final PathMeasure f19518u0;

    /* renamed from: v0, reason: collision with root package name */
    public static final float[] f19519v0;

    /* renamed from: w0, reason: collision with root package name */
    public static final float[] f19520w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final float[] f19521x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final float[] f19522y0;

    /* renamed from: z0, reason: collision with root package name */
    public static final SimpleDateFormat f19523z0;

    /* renamed from: A, reason: collision with root package name */
    public final Calendar f19524A;

    /* renamed from: B, reason: collision with root package name */
    public String f19525B;

    /* renamed from: C, reason: collision with root package name */
    public TimeZone f19526C;

    /* renamed from: D, reason: collision with root package name */
    public String f19527D;

    /* renamed from: E, reason: collision with root package name */
    public long f19528E;

    /* renamed from: F, reason: collision with root package name */
    public int f19529F;

    /* renamed from: G, reason: collision with root package name */
    public long f19530G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f19531H;

    /* renamed from: I, reason: collision with root package name */
    public String f19532I;

    /* renamed from: J, reason: collision with root package name */
    public String f19533J;

    /* renamed from: K, reason: collision with root package name */
    public String f19534K;

    /* renamed from: L, reason: collision with root package name */
    public String f19535L;

    /* renamed from: M, reason: collision with root package name */
    public Path f19536M;

    /* renamed from: N, reason: collision with root package name */
    public float[] f19537N;

    /* renamed from: O, reason: collision with root package name */
    public float f19538O;

    /* renamed from: P, reason: collision with root package name */
    public float f19539P;

    /* renamed from: Q, reason: collision with root package name */
    public float f19540Q;

    /* renamed from: R, reason: collision with root package name */
    public float f19541R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f19542S;

    /* renamed from: T, reason: collision with root package name */
    public x f19543T;

    /* renamed from: U, reason: collision with root package name */
    public int f19544U;

    /* renamed from: V, reason: collision with root package name */
    public int f19545V;

    /* renamed from: W, reason: collision with root package name */
    public int f19546W;

    /* renamed from: a0, reason: collision with root package name */
    public int f19547a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f19548b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f19549c0;

    /* renamed from: d0, reason: collision with root package name */
    public float f19550d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f19551e0;
    public final RenderNode f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f19552g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f19553h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f19554i0;

    /* renamed from: j0, reason: collision with root package name */
    public long f19555j0;

    /* renamed from: k, reason: collision with root package name */
    public float f19556k;

    /* renamed from: k0, reason: collision with root package name */
    public int f19557k0;

    /* renamed from: l, reason: collision with root package name */
    public String f19558l;

    /* renamed from: l0, reason: collision with root package name */
    public int f19559l0;

    /* renamed from: m, reason: collision with root package name */
    public String f19560m;

    /* renamed from: m0, reason: collision with root package name */
    public int f19561m0;

    /* renamed from: n, reason: collision with root package name */
    public x f19562n;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f19563n0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19564o;

    /* renamed from: o0, reason: collision with root package name */
    public String f19565o0;

    /* renamed from: p, reason: collision with root package name */
    public int f19566p;

    /* renamed from: q, reason: collision with root package name */
    public String f19567q;

    /* renamed from: r, reason: collision with root package name */
    public String f19568r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f19569s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f19570t;

    /* renamed from: u, reason: collision with root package name */
    public final Paint f19571u;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f19572v;

    /* renamed from: w, reason: collision with root package name */
    public final Paint f19573w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f19574x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f19575y;

    /* renamed from: z, reason: collision with root package name */
    public final Paint.FontMetrics f19576z;

    static {
        Typeface create = Typeface.create("sans-serif", 1);
        d.d(create, "create(...)");
        f19514q0 = create;
        Typeface create2 = Typeface.create("sans-serif", 0);
        d.d(create2, "create(...)");
        f19515r0 = create2;
        int[] iArr = new int[60];
        for (int i6 = 0; i6 < 60; i6++) {
            iArr[i6] = e.h((int) (((((1.0f - (i6 / 59.0f)) * 0.92f) + 0.08f) * 255.0f) + 0.5f), 0, 255);
        }
        f19516s0 = iArr;
        f19517t0 = new LruCache(8);
        f19518u0 = new PathMeasure();
        f19519v0 = new float[2];
        f19520w0 = new float[2];
        f19521x0 = new float[3];
        f19522y0 = new float[3];
        Locale locale = Locale.US;
        f19523z0 = new SimpleDateFormat("h:mm", locale);
        f19511A0 = new SimpleDateFormat("HH:mm", locale);
        f19512B0 = new Date();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalClockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AssetManager assets;
        RenderNode renderNode;
        d.e(context, "context");
        this.f19556k = -1.0f;
        setOutlineProvider(new c(2, this));
        setClipToOutline(false);
        setCornerRadius(-1.0f);
        this.f19558l = "LOCAL";
        this.f19560m = "LOCAL";
        this.f19562n = x.f1026l;
        String id = TimeZone.getDefault().getID();
        d.d(id, "getID(...)");
        this.f19567q = j.q("LOCAL", id);
        this.f19569s = new int[2];
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f19571u = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.f19572v = paint2;
        Paint paint3 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        Typeface typeface = f19514q0;
        paint3.setTypeface(typeface);
        this.f19573w = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(align);
        ConcurrentHashMap concurrentHashMap = m0.f24802a;
        if (context.getApplicationContext() != null) {
            assets = context.getApplicationContext().getAssets();
        } else {
            assets = context.getAssets();
        }
        Typeface b2 = m0.b(assets, "fonts/Number.otf", typeface);
        d.d(b2, "get(...)");
        paint4.setTypeface(b2);
        paint4.setTextScaleX(0.9f);
        this.f19574x = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTextAlign(align);
        paint5.setTypeface(f19515r0);
        this.f19575y = paint5;
        this.f19576z = new Paint.FontMetrics();
        this.f19524A = Calendar.getInstance();
        this.f19528E = -1L;
        this.f19530G = -1L;
        this.f19534K = "";
        this.f19535L = "0";
        this.f19536M = new Path();
        this.f19537N = new float[240];
        this.f19538O = 1.5f;
        this.f19539P = -1.0f;
        this.f19540Q = -1.0f;
        this.f19541R = -1.0f;
        this.f19544U = -1;
        this.f19545V = -1;
        this.f19546W = -16777216;
        this.f19547a0 = -7829368;
        this.f19548b0 = -1.0f;
        this.f19550d0 = -1.0f;
        if (Build.VERSION.SDK_INT >= 29) {
            renderNode = a.B();
        } else {
            renderNode = null;
        }
        this.f0 = renderNode;
        this.f19552g0 = -1;
        this.f19553h0 = -1;
        this.f19554i0 = -1;
        this.f19555j0 = -1L;
        this.f19565o0 = "";
    }

    public final void a(float f6, float f7) {
        float[] fArr;
        Path path;
        int i6;
        int i7;
        int i8;
        w wVar;
        int i9;
        float f8;
        if (f6 > 0.0f && f7 > 0.0f) {
            float f9 = this.f19556k;
            if (f9 <= 0.0f) {
                f9 = C1555b0.h(getContext());
            }
            if (this.f19542S && this.f19539P == f6 && this.f19540Q == f7 && this.f19541R == f9) {
                return;
            }
            t tVar = new t((int) (f6 * 10.0f), (int) (f7 * 10.0f), (int) (10.0f * f9));
            w wVar2 = (w) f19517t0.get(tVar);
            if (wVar2 != null) {
                this.f19536M = wVar2.f1022a;
                this.f19537N = wVar2.f1023b;
                this.f19538O = wVar2.f1024c;
                this.f19539P = f6;
                this.f19540Q = f7;
                this.f19541R = f9;
                this.f19542S = true;
                return;
            }
            synchronized (f19513p0) {
                try {
                    float min = Math.min(f6, f7);
                    float f10 = f6 * 0.5f;
                    float f11 = 0.5f * f7;
                    float f12 = min * 0.05f;
                    float f13 = (0.042f * min) + f12;
                    float max = Math.max(1.5f, min * 0.0095f);
                    Path path2 = new Path();
                    j.k(path2, f6, f7, f9);
                    PathMeasure pathMeasure = f19518u0;
                    pathMeasure.setPath(path2, true);
                    float length = pathMeasure.getLength();
                    if (length <= 0.0f) {
                        wVar = null;
                    } else {
                        int h6 = e.h((int) (length / 5.0f), 180, 360);
                        float[] fArr2 = f19519v0;
                        float[] fArr3 = f19520w0;
                        if (!pathMeasure.getPosTan(0.0f, fArr2, fArr3)) {
                            wVar = null;
                        } else {
                            float f14 = fArr3[0];
                            float f15 = fArr3[1];
                            float sqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14));
                            if (sqrt > 0.0f) {
                                float f16 = 1.0f / sqrt;
                                float f17 = (-f15) * f16;
                                float f18 = f14 * f16;
                                float f19 = fArr2[0];
                                float f20 = (f17 * f12) + f19;
                                float f21 = fArr2[1];
                                float f22 = (f18 * f12) + f21;
                                float f23 = (f17 * f13) + f19;
                                float f24 = (f18 * f13) + f21;
                                float[] fArr4 = new float[240];
                                fArr4[0] = f23;
                                fArr4[1] = f24;
                                fArr4[2] = f20;
                                fArr4[3] = f22;
                                float[] fArr5 = f19521x0;
                                fArr5[0] = f20;
                                fArr5[1] = f22;
                                fArr5[2] = j.p(f20, f22, f10, f11);
                                float[] fArr6 = f19522y0;
                                fArr6[0] = f23;
                                fArr6[1] = f24;
                                fArr6[2] = j.p(f23, f24, f10, f11);
                                int i10 = 1;
                                int i11 = 1;
                                int i12 = 1;
                                while (true) {
                                    if (i10 < h6) {
                                        float f25 = (i10 / h6) * length;
                                        PathMeasure pathMeasure2 = f19518u0;
                                        float[] fArr7 = f19519v0;
                                        int i13 = h6;
                                        float[] fArr8 = f19520w0;
                                        if (pathMeasure2.getPosTan(f25, fArr7, fArr8)) {
                                            float f26 = fArr8[0];
                                            float f27 = fArr8[1];
                                            float f28 = (f27 * f27) + (f26 * f26);
                                            if (f28 > 0.0f) {
                                                i9 = i10;
                                                int i14 = i11;
                                                float sqrt2 = 1.0f / ((float) Math.sqrt(f28));
                                                float f29 = (-f27) * sqrt2;
                                                float f30 = f26 * sqrt2;
                                                float f31 = fArr7[0];
                                                float f32 = (f29 * f12) + f31;
                                                float f33 = fArr7[1];
                                                float f34 = (f30 * f12) + f33;
                                                float f35 = (f29 * f13) + f31;
                                                float f36 = (f30 * f13) + f33;
                                                Path path3 = path2;
                                                fArr = fArr4;
                                                path = path3;
                                                f8 = f11;
                                                i6 = 60;
                                                i7 = j.j(fArr, f19521x0, f32, f34, f10, f8, 2, i12);
                                                i8 = j.j(fArr, f19522y0, f35, f36, f10, f8, 0, i14);
                                                if (i7 < 60 || i8 < 60) {
                                                    i11 = i8;
                                                    i12 = i7;
                                                    i10 = i9 + 1;
                                                    float[] fArr9 = fArr;
                                                    path2 = path;
                                                    fArr4 = fArr9;
                                                    f11 = f8;
                                                    h6 = i13;
                                                }
                                            }
                                        }
                                        Path path4 = path2;
                                        fArr = fArr4;
                                        path = path4;
                                        i9 = i10;
                                        f8 = f11;
                                        i11 = i11;
                                        i10 = i9 + 1;
                                        float[] fArr92 = fArr;
                                        path2 = path;
                                        fArr4 = fArr92;
                                        f11 = f8;
                                        h6 = i13;
                                    } else {
                                        Path path5 = path2;
                                        fArr = fArr4;
                                        path = path5;
                                        int i15 = i11;
                                        i6 = 60;
                                        i7 = i12;
                                        i8 = i15;
                                        break;
                                    }
                                }
                                if (i7 >= i6 && i8 >= i6) {
                                    wVar = new w(path, fArr, max);
                                }
                            }
                            wVar = null;
                        }
                    }
                } finally {
                }
            }
            if (wVar != null) {
                f19517t0.put(tVar, wVar);
                this.f19536M = wVar.f1022a;
                this.f19537N = wVar.f1023b;
                this.f19538O = wVar.f1024c;
                this.f19539P = f6;
                this.f19540Q = f7;
                this.f19541R = f9;
                this.f19542S = true;
                return;
            }
            this.f19542S = false;
            return;
        }
        this.f19542S = false;
    }

    public final void b(Canvas canvas, float f6, float f7, float f8, int i6, boolean z5) {
        if (!z5 && Color.alpha(this.f19545V) > 0) {
            Paint paint = this.f19571u;
            paint.setColor(this.f19545V);
            canvas.drawPath(this.f19536M, paint);
        }
        int i7 = this.f19546W;
        if (this.f19542S) {
            Paint paint2 = this.f19572v;
            paint2.setStrokeWidth(this.f19538O);
            paint2.setColor(i7);
            float[] fArr = this.f19537N;
            for (int i8 = 0; i8 < 60; i8++) {
                paint2.setAlpha(f19516s0[((i8 - i6) + 60) % 60]);
                int i9 = i8 << 2;
                canvas.drawLine(fArr[i9], fArr[i9 + 1], fArr[i9 + 2], fArr[i9 + 3], paint2);
            }
        }
        Paint paint3 = this.f19573w;
        paint3.setColor(this.f19547a0);
        canvas.drawText(this.f19567q, f7, 0.24f * f6, paint3);
        Paint paint4 = this.f19574x;
        paint4.setColor(this.f19546W);
        canvas.drawText(this.f19534K, f7, f8 - this.f19551e0, paint4);
        Paint paint5 = this.f19575y;
        paint5.setColor(this.f19547a0);
        canvas.drawText(this.f19535L, f7, f6 * 0.81f, paint5);
    }

    public final boolean c() {
        if (this.f19564o) {
            int i6 = this.f19566p;
            if (i6 == 0 || Color.alpha(i6) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d(int i6, String str, String str2) {
        boolean z5;
        d.e(str, "newCityCode");
        d.e(str2, "newTimeZoneId");
        boolean z6 = true;
        if (!d.a(this.f19558l, str)) {
            setCityCode(str);
            this.f19568r = null;
            this.f19528E = -1L;
            String id = TimeZone.getDefault().getID();
            d.d(id, "getID(...)");
            this.f19567q = j.q(str, id);
            z5 = true;
        } else {
            z5 = false;
        }
        if (!d.a(this.f19560m, str2)) {
            setTimeZoneId(str2);
            this.f19528E = -1L;
            this.f19530G = -1L;
            z5 = true;
        }
        if (this.f19564o && this.f19566p == i6) {
            z6 = z5;
        } else {
            setCustomColor(i6);
            this.f19543T = null;
        }
        if (z6) {
            invalidate();
        }
    }

    public final void e() {
        if (isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            v.a(this);
        } else {
            v.b(this);
        }
    }

    public final String getCityCode() {
        return this.f19558l;
    }

    public final float getCornerRadius() {
        return this.f19556k;
    }

    public final int getCustomColor() {
        return this.f19566p;
    }

    public final boolean getHasSavedHomescreenLocation() {
        return this.f19570t;
    }

    public final int[] getSavedHomescreenLocation() {
        boolean z5 = this.f19570t;
        int[] iArr = this.f19569s;
        if (!z5 && getWidth() > 0 && getHeight() > 0) {
            getLocationOnScreen(iArr);
            this.f19570t = true;
        }
        return iArr;
    }

    public final x getThemeColor() {
        return this.f19562n;
    }

    public final String getTimeZoneId() {
        return this.f19560m;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        v.b(this);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x037f A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        boolean z5;
        float f6;
        float f7;
        int i6;
        int rgb;
        float f8;
        long j6;
        float f9;
        float f10;
        int i7;
        boolean c6;
        float f11;
        boolean hasDisplayList;
        RecordingCanvas beginRecording;
        TimeZone timeZone;
        SimpleDateFormat simpleDateFormat;
        String format;
        String str;
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width > 0.0f && height > 0.0f) {
            float min = Math.min(width, height);
            float f12 = width * 0.5f;
            float f13 = height * 0.5f;
            int i8 = getResources().getConfiguration().uiMode & 48;
            x xVar = this.f19543T;
            x xVar2 = this.f19562n;
            if (xVar == xVar2 && this.f19544U == i8 && !this.f19564o) {
                f6 = 0.5f;
                f7 = 0.0f;
            } else {
                boolean z6 = false;
                if (i8 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                f6 = 0.5f;
                f7 = 0.0f;
                int i9 = -1;
                if (this.f19564o) {
                    if (c()) {
                        this.f19545V = 0;
                        this.f19546W = -1;
                        this.f19547a0 = Color.rgb(220, 220, 225);
                    } else {
                        int i10 = this.f19566p;
                        this.f19545V = i10;
                        if (H.a.e(i10) < 0.45d) {
                            z6 = true;
                        }
                        if (!z6) {
                            i9 = Color.rgb(28, 28, 30);
                        }
                        this.f19546W = i9;
                        if (z6) {
                            rgb = Color.rgb(209, 209, 214);
                        } else {
                            rgb = Color.rgb(60, 60, 67);
                        }
                        this.f19547a0 = rgb;
                    }
                    this.f19543T = null;
                    this.f19544U = i8;
                } else {
                    int ordinal = xVar2.ordinal();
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
                                        this.f19545V = i6;
                                        if (!z5) {
                                            i9 = -16777216;
                                        }
                                        this.f19546W = i9;
                                        this.f19547a0 = Color.rgb(142, 142, 147);
                                    } else {
                                        throw new C0104l(12);
                                    }
                                } else {
                                    this.f19545V = Color.rgb(15, 23, 42);
                                    this.f19546W = -1;
                                    this.f19547a0 = Color.rgb(148, 163, 184);
                                }
                            } else {
                                this.f19545V = Color.rgb(255, 245, 192);
                                this.f19546W = Color.rgb(62, 39, 35);
                                this.f19547a0 = Color.rgb(141, 110, 99);
                            }
                        } else {
                            this.f19545V = Color.rgb(28, 28, 30);
                            this.f19546W = -1;
                            this.f19547a0 = Color.rgb(142, 142, 147);
                        }
                    } else {
                        this.f19545V = -1;
                        this.f19546W = -16777216;
                        this.f19547a0 = Color.rgb(142, 142, 147);
                    }
                    this.f19543T = this.f19562n;
                    this.f19544U = i8;
                    f8 = this.f19556k;
                    if (f8 <= f7) {
                        f8 = C1555b0.h(getContext());
                    }
                    if (this.f19542S || this.f19539P != width || this.f19540Q != height || this.f19541R != f8) {
                        a(width, height);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j6 = currentTimeMillis / 1000;
                    if (j6 != this.f19528E) {
                        this.f19528E = j6;
                        TimeZone timeZone2 = TimeZone.getDefault();
                        d.b(timeZone2);
                        if (this.f19560m.length() == 0 || g.r0(this.f19560m, "LOCAL")) {
                            timeZone = timeZone2;
                        } else {
                            if (!d.a(this.f19525B, this.f19560m) || this.f19526C == null) {
                                String str2 = this.f19560m;
                                this.f19525B = str2;
                                this.f19526C = TimeZone.getTimeZone(str2);
                            }
                            timeZone = this.f19526C;
                            d.b(timeZone);
                        }
                        if ((this.f19558l.length() == 0 || g.r0(this.f19558l, "LOCAL")) && !d.a(this.f19568r, timeZone2.getID())) {
                            this.f19568r = timeZone2.getID();
                            String id = timeZone2.getID();
                            d.d(id, "getID(...)");
                            this.f19567q = j.m(id);
                        }
                        if (!d.a(this.f19527D, timeZone.getID())) {
                            this.f19524A.setTimeZone(timeZone);
                            this.f19527D = timeZone.getID();
                        }
                        this.f19524A.setTimeInMillis(currentTimeMillis);
                        this.f19529F = this.f19524A.get(13);
                        long j7 = currentTimeMillis / 60000;
                        Handler handler = v.f1017a;
                        Context context = getContext();
                        d.d(context, "getContext(...)");
                        if (j7 != v.e) {
                            v.e = j7;
                            v.f1021f = DateFormat.is24HourFormat(context);
                        }
                        boolean z7 = v.f1021f;
                        if (j7 != this.f19530G || this.f19531H != z7 || !d.a(this.f19532I, timeZone.getID()) || !d.a(this.f19533J, timeZone2.getID())) {
                            synchronized (f19513p0) {
                                try {
                                    Date date = f19512B0;
                                    date.setTime(currentTimeMillis);
                                    if (z7) {
                                        simpleDateFormat = f19511A0;
                                    } else {
                                        simpleDateFormat = f19523z0;
                                    }
                                    f9 = height;
                                    f10 = f12;
                                    if (!d.a(simpleDateFormat.getTimeZone().getID(), timeZone.getID())) {
                                        simpleDateFormat.setTimeZone(timeZone);
                                    }
                                    format = simpleDateFormat.format(date);
                                    d.d(format, "format(...)");
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            this.f19534K = format;
                            if (d.a(timeZone.getID(), timeZone2.getID())) {
                                str = "0";
                            } else {
                                int offset = timeZone.getOffset(currentTimeMillis) - timeZone2.getOffset(currentTimeMillis);
                                int i11 = offset / 3600000;
                                int abs = Math.abs((offset / 60000) % 60);
                                String str3 = "+";
                                if (abs == 0) {
                                    if (i11 > 0) {
                                        str = Up.j(i11, "+");
                                    } else {
                                        str = String.valueOf(i11);
                                    }
                                } else {
                                    if (offset < 0) {
                                        str3 = "-";
                                    }
                                    str = str3 + Math.abs(i11) + "." + (abs / 6);
                                }
                            }
                            this.f19535L = str;
                            this.f19530G = j7;
                            this.f19531H = z7;
                            this.f19532I = timeZone.getID();
                            this.f19533J = timeZone2.getID();
                            i7 = this.f19529F;
                            c6 = c();
                            f11 = this.f19550d0;
                            Paint paint = this.f19575y;
                            Paint paint2 = this.f19573w;
                            Paint paint3 = this.f19574x;
                            if (f11 != min) {
                                this.f19550d0 = min;
                                float f14 = 0.09f * min;
                                paint2.setTextSize(f14);
                                paint.setTextSize(f14);
                                paint3.setTextSize(0.69f * min);
                                Paint.FontMetrics fontMetrics = this.f19576z;
                                paint3.getFontMetrics(fontMetrics);
                                this.f19551e0 = (fontMetrics.ascent + fontMetrics.descent) * f6;
                            }
                            if (this.f19549c0 == c6 || (c6 && this.f19548b0 != min)) {
                                this.f19549c0 = c6;
                                this.f19548b0 = min;
                                if (c6) {
                                    float max = Math.max(1.0f, 0.015f * min);
                                    float max2 = Math.max(1.0f, min * 0.008f);
                                    paint2.setShadowLayer(max, 0.0f, max2, 1711276032);
                                    paint3.setShadowLayer(max, 0.0f, max2, 1711276032);
                                    paint.setShadowLayer(max, 0.0f, max2, 1711276032);
                                } else {
                                    paint2.clearShadowLayer();
                                    paint3.clearShadowLayer();
                                    paint.clearShadowLayer();
                                }
                            }
                            RenderNode renderNode = this.f0;
                            if (Build.VERSION.SDK_INT < 29 && renderNode != null && canvas.isHardwareAccelerated()) {
                                int width2 = getWidth();
                                int height2 = getHeight();
                                hasDisplayList = renderNode.hasDisplayList();
                                if (!hasDisplayList || this.f19552g0 != width2 || this.f19553h0 != height2 || this.f19554i0 != i7 || this.f19555j0 != this.f19530G || this.f19557k0 != this.f19546W || this.f19559l0 != this.f19547a0 || this.f19561m0 != this.f19545V || this.f19563n0 != c6 || !d.a(this.f19565o0, this.f19567q)) {
                                    renderNode.setPosition(0, 0, width2, height2);
                                    beginRecording = renderNode.beginRecording(width2, height2);
                                    d.d(beginRecording, "beginRecording(...)");
                                    try {
                                        b(beginRecording, f9, f10, f13, i7, c6);
                                        renderNode.endRecording();
                                        this.f19552g0 = width2;
                                        this.f19553h0 = height2;
                                        this.f19554i0 = i7;
                                        this.f19555j0 = this.f19530G;
                                        this.f19557k0 = this.f19546W;
                                        this.f19559l0 = this.f19547a0;
                                        this.f19561m0 = this.f19545V;
                                        this.f19563n0 = c6;
                                        this.f19565o0 = this.f19567q;
                                    } catch (Throwable th2) {
                                        renderNode.endRecording();
                                        throw th2;
                                    }
                                }
                                canvas.drawRenderNode(renderNode);
                                return;
                            }
                            b(canvas, f9, f10, f13, i7, c6);
                        }
                    }
                    f9 = height;
                    f10 = f12;
                    i7 = this.f19529F;
                    c6 = c();
                    f11 = this.f19550d0;
                    Paint paint4 = this.f19575y;
                    Paint paint22 = this.f19573w;
                    Paint paint32 = this.f19574x;
                    if (f11 != min) {
                    }
                    if (this.f19549c0 == c6) {
                    }
                    this.f19549c0 = c6;
                    this.f19548b0 = min;
                    if (c6) {
                    }
                    RenderNode renderNode2 = this.f0;
                    if (Build.VERSION.SDK_INT < 29) {
                    }
                    b(canvas, f9, f10, f13, i7, c6);
                }
            }
            f8 = this.f19556k;
            if (f8 <= f7) {
            }
            if (this.f19542S) {
            }
            a(width, height);
            long currentTimeMillis2 = System.currentTimeMillis();
            j6 = currentTimeMillis2 / 1000;
            if (j6 != this.f19528E) {
            }
            f9 = height;
            f10 = f12;
            i7 = this.f19529F;
            c6 = c();
            f11 = this.f19550d0;
            Paint paint42 = this.f19575y;
            Paint paint222 = this.f19573w;
            Paint paint322 = this.f19574x;
            if (f11 != min) {
            }
            if (this.f19549c0 == c6) {
            }
            this.f19549c0 = c6;
            this.f19548b0 = min;
            if (c6) {
            }
            RenderNode renderNode22 = this.f0;
            if (Build.VERSION.SDK_INT < 29) {
            }
            b(canvas, f9, f10, f13, i7, c6);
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
        e();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        e();
    }

    public final void setCityCode(String str) {
        d.e(str, "value");
        if (d.a(this.f19558l, str)) {
            return;
        }
        this.f19558l = str;
        this.f19568r = null;
        this.f19528E = -1L;
        String id = TimeZone.getDefault().getID();
        d.d(id, "getID(...)");
        this.f19567q = j.q(str, id);
        invalidate();
    }

    public final void setCornerRadius(float f6) {
        if (this.f19556k == f6) {
            return;
        }
        this.f19556k = f6;
        this.f19542S = false;
        invalidateOutline();
        invalidate();
    }

    public final void setCustomColor(int i6) {
        if (this.f19566p == i6 && this.f19564o) {
            return;
        }
        this.f19566p = i6;
        this.f19564o = true;
        this.f19543T = null;
        invalidate();
        invalidateOutline();
    }

    public final void setThemeColor(x xVar) {
        d.e(xVar, "value");
        if (this.f19562n == xVar) {
            return;
        }
        this.f19562n = xVar;
        invalidate();
    }

    public final void setTimeZoneId(String str) {
        d.e(str, "value");
        if (d.a(this.f19560m, str)) {
            return;
        }
        this.f19560m = str;
        this.f19528E = -1L;
        this.f19530G = -1L;
        invalidate();
    }
}
