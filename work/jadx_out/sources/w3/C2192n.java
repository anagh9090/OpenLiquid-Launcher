package w3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import com.luutinhit.launcher6.Launcher;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: w3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2192n extends Drawable implements X {

    /* renamed from: R, reason: collision with root package name */
    public static final PorterDuffXfermode f24803R = new PorterDuffXfermode(PorterDuff.Mode.OVERLAY);

    /* renamed from: S, reason: collision with root package name */
    public static final int[] f24804S = {1291845632, 0, -1, 0, 1291845632, 0, -1, 0, 1291845632};

    /* renamed from: T, reason: collision with root package name */
    public static final int[] f24805T = {419430399, 654311423, 1560281087, 654311423, 419430399, 654311423, 1560281087, 654311423, 419430399};

    /* renamed from: U, reason: collision with root package name */
    public static final float[] f24806U = {0.0f, 0.08f, 0.25f, 0.42f, 0.5f, 0.58f, 0.75f, 0.92f, 1.0f};

    /* renamed from: A, reason: collision with root package name */
    public Locale f24807A;

    /* renamed from: B, reason: collision with root package name */
    public int f24808B;

    /* renamed from: C, reason: collision with root package name */
    public int f24809C;

    /* renamed from: D, reason: collision with root package name */
    public String f24810D;

    /* renamed from: E, reason: collision with root package name */
    public String f24811E;

    /* renamed from: F, reason: collision with root package name */
    public final Context f24812F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f24813G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f24814H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f24815I;

    /* renamed from: J, reason: collision with root package name */
    public final Paint f24816J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f24817K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f24818L;

    /* renamed from: M, reason: collision with root package name */
    public int f24819M;

    /* renamed from: N, reason: collision with root package name */
    public int f24820N;

    /* renamed from: O, reason: collision with root package name */
    public int f24821O;

    /* renamed from: P, reason: collision with root package name */
    public int f24822P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f24823Q;

    /* renamed from: k, reason: collision with root package name */
    public final float f24824k;

    /* renamed from: l, reason: collision with root package name */
    public final float f24825l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f24826m = new Rect();

    /* renamed from: n, reason: collision with root package name */
    public boolean f24827n;

    /* renamed from: o, reason: collision with root package name */
    public Path f24828o;

    /* renamed from: p, reason: collision with root package name */
    public final Path f24829p;

    /* renamed from: q, reason: collision with root package name */
    public int f24830q;

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f24831r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f24832s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f24833t;

    /* renamed from: u, reason: collision with root package name */
    public final Paint f24834u;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f24835v;

    /* renamed from: w, reason: collision with root package name */
    public final Paint f24836w;

    /* renamed from: x, reason: collision with root package name */
    public final Calendar f24837x;

    /* renamed from: y, reason: collision with root package name */
    public final Date f24838y;

    /* renamed from: z, reason: collision with root package name */
    public SimpleDateFormat f24839z;

    public C2192n(Context context, float f6, float f7) {
        Matrix matrix = new Matrix();
        this.f24831r = matrix;
        boolean z5 = true;
        this.f24832s = new Paint(1);
        this.f24833t = new Paint(1);
        this.f24837x = Calendar.getInstance();
        this.f24838y = new Date();
        this.f24839z = null;
        this.f24807A = null;
        this.f24808B = -1;
        this.f24809C = -1;
        this.f24810D = "";
        this.f24811E = "";
        this.f24813G = false;
        this.f24814H = false;
        this.f24815I = false;
        this.f24816J = new Paint(1);
        this.f24817K = false;
        this.f24818L = false;
        this.f24812F = context;
        this.f24824k = f6;
        this.f24825l = f7;
        this.f24828o = com.luutinhit.launcher6.ioslauncher.j.e(f6, f7);
        Path path = new Path();
        this.f24829p = path;
        matrix.setScale(Math.max(0.01f, (f6 - 3.0f) / f6), Math.max(0.01f, (f7 - 3.0f) / f7), f6 * 0.5f, 0.5f * f7);
        this.f24828o.transform(matrix, path);
        this.f24830q = com.luutinhit.launcher6.ioslauncher.j.e;
        Paint paint = new Paint(1);
        this.f24834u = paint;
        paint.setColor(-2500135);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.f24835v = paint2;
        paint2.setColor(-65536);
        paint2.setStyle(style);
        paint2.setTypeface(m0.a(context, "fonts/TextMedium.otf"));
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        Paint paint3 = new Paint(1);
        this.f24836w = paint3;
        paint3.setColor(-16777216);
        paint3.setStyle(style);
        paint3.setTypeface(m0.a(context, "fonts/TextLight.otf"));
        paint3.setTextAlign(align);
        paint3.setTextSize(f7 / 1.5f);
        M.l(context);
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            this.f24813G = launcher.isDarkMode;
            if (!Launcher.isUseLiquidGlass && !M.K()) {
                z5 = false;
            }
            this.f24827n = z5;
            if (z5) {
                c();
            }
            launcher.setOnTinyDBChangeListener(this);
        }
        a();
    }

    public final boolean a() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z6;
        boolean z7;
        Launcher activeInstance = Launcher.getActiveInstance();
        if (activeInstance != null) {
            this.f24813G = activeInstance.isDarkMode;
        }
        int u4 = M.u();
        if (!Launcher.isUseLiquidGlass && !M.K()) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f24827n = z5;
        if (z5) {
            c();
        }
        if (u4 == 2) {
            i8 = M.f24667u;
            if (this.f24815I && AbstractC2180b.q()) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                i7 = M.G(M.f24667u);
            } else {
                i7 = M.s(M.f24667u);
            }
            i6 = Color.argb(225, Color.red(i8), Color.green(i8), Color.blue(i8));
            if (z7) {
                i10 = i7;
            }
            i10 = 0;
        } else {
            i6 = -47814;
            if (u4 == 3 && AbstractC2180b.q()) {
                if (this.f24815I) {
                    i7 = 0;
                } else {
                    if (this.f24813G) {
                        i9 = M.f24631a0;
                    } else {
                        i9 = M.f24633b0;
                    }
                    i7 = i9;
                }
                i10 = i7;
                i8 = -1;
            } else {
                if (u4 == 0) {
                    i7 = M.f24622S;
                    i8 = -855305;
                } else {
                    boolean z8 = this.f24813G;
                    if (z8) {
                        i7 = -15198184;
                    } else {
                        i7 = -2500135;
                    }
                    if (z8) {
                        i8 = -1;
                    } else {
                        i8 = -16777216;
                    }
                    i6 = -50384;
                }
                i10 = 0;
            }
        }
        if (u4 != 0 && u4 != 2 && (u4 != 1 || !this.f24813G)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (this.f24818L && this.f24819M == i7 && this.f24820N == i8 && this.f24821O == i6 && this.f24822P == i10 && this.f24823Q == z5 && this.f24814H == z6) {
            return false;
        }
        this.f24818L = true;
        this.f24819M = i7;
        this.f24820N = i8;
        this.f24821O = i6;
        this.f24822P = i10;
        this.f24823Q = z5;
        this.f24814H = z6;
        this.f24834u.setColor(i7);
        this.f24836w.setColor(i8);
        this.f24835v.setColor(i6);
        this.f24816J.setColor(i10);
        return true;
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f24813G = z5;
        if (a()) {
            invalidateSelf();
        }
    }

    public final void c() {
        if (this.f24817K) {
            return;
        }
        float f6 = this.f24824k;
        float f7 = this.f24825l;
        float max = Math.max(2.0f, Math.min(f6, f7) * 0.0026f);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f24832s;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setStrokeWidth(max);
        float f8 = f6 * 0.5f;
        float f9 = f7 * 0.5f;
        int[] iArr = f24804S;
        float[] fArr = f24806U;
        paint.setShader(new SweepGradient(f8, f9, iArr, fArr));
        paint.setXfermode(f24803R);
        Paint paint2 = this.f24833t;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setStrokeWidth(max);
        paint2.setShader(new SweepGradient(f8, f9, f24805T, fArr));
        this.f24817K = true;
    }

    public final void d() {
        Locale locale;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = this.f24837x;
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(6);
        int i7 = calendar.get(1);
        try {
            locale = c2.a.s(this.f24812F.getResources().getConfiguration()).f1805a.get();
        } catch (Throwable unused) {
            locale = null;
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        if (this.f24839z == null || !locale.equals(this.f24807A)) {
            this.f24807A = locale;
            try {
                this.f24839z = new SimpleDateFormat("EEE", locale);
            } catch (Throwable th) {
                th.getMessage();
                this.f24839z = new SimpleDateFormat("EEE", Locale.ENGLISH);
            }
            this.f24808B = -1;
        }
        if (i6 != this.f24808B || i7 != this.f24809C) {
            this.f24808B = i6;
            this.f24809C = i7;
            Date date = this.f24838y;
            date.setTime(currentTimeMillis);
            this.f24810D = this.f24839z.format(date).toUpperCase(locale);
            this.f24811E = String.valueOf(calendar.get(5));
            Rect rect = this.f24826m;
            rect.setEmpty();
            float f6 = this.f24825l / 6.0f;
            Paint paint = this.f24835v;
            paint.setTextSize(f6);
            String str = this.f24810D;
            paint.getTextBounds(str, 0, str.length(), rect);
            if (rect.width() > 0) {
                paint.setTextSize(Math.min(((this.f24824k * 0.9f) * f6) / rect.width(), f6));
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Path path;
        try {
            int i6 = com.luutinhit.launcher6.ioslauncher.j.e;
            if (this.f24830q != i6) {
                this.f24830q = i6;
                this.f24828o = com.luutinhit.launcher6.ioslauncher.j.e(this.f24824k, this.f24825l);
                Matrix matrix = this.f24831r;
                float f6 = this.f24824k;
                float max = Math.max(0.01f, (f6 - 3.0f) / f6);
                float f7 = this.f24825l;
                matrix.setScale(max, Math.max(0.01f, (f7 - 3.0f) / f7), this.f24824k * 0.5f, this.f24825l * 0.5f);
                this.f24829p.reset();
                this.f24828o.transform(this.f24831r, this.f24829p);
            }
            int save = canvas.save();
            float f8 = this.f24824k / 2.0f;
            if (this.f24815I) {
                if (this.f24816J.getAlpha() > 0) {
                    K z5 = M.z(Math.round(this.f24824k), Math.round(this.f24825l));
                    if (z5 != null) {
                        path = z5.f24597a;
                    } else {
                        path = null;
                    }
                    if (path == null) {
                        path = this.f24828o;
                    }
                    canvas.drawPath(path, this.f24816J);
                }
            } else {
                canvas.drawPath(this.f24828o, this.f24834u);
                if (this.f24827n) {
                    Path path2 = this.f24829p;
                    if (this.f24814H) {
                        paint = this.f24833t;
                    } else {
                        paint = this.f24832s;
                    }
                    canvas.drawPath(path2, paint);
                }
            }
            d();
            String str = this.f24811E;
            float f9 = this.f24825l;
            canvas.drawText(str, f8, f9 - (0.15f * f9), this.f24836w);
            canvas.drawText(this.f24810D, f8, this.f24825l * 0.26f, this.f24835v);
            canvas.restoreToCount(save);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f24834u.setAlpha(i6);
        this.f24836w.setAlpha(i6);
        this.f24835v.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24834u.setColorFilter(colorFilter);
        this.f24836w.setColorFilter(colorFilter);
        this.f24835v.setColorFilter(colorFilter);
    }
}
