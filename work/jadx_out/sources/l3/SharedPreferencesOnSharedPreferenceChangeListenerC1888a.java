package l3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.ioslauncher.j;
import java.util.Objects;
import w3.P;
import w3.k0;

/* renamed from: l3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC1888a extends Drawable implements InterfaceC1892e, SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: J, reason: collision with root package name */
    public static final int[] f22273J = {0, 1677721599, 0, 1677721599, 0};

    /* renamed from: K, reason: collision with root package name */
    public static final float[] f22274K = {0.0f, 0.125f, 0.5f, 0.625f, 1.0f};

    /* renamed from: A, reason: collision with root package name */
    public boolean f22275A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22276B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f22277C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f22278D;

    /* renamed from: E, reason: collision with root package name */
    public Bitmap f22279E;

    /* renamed from: F, reason: collision with root package name */
    public Bitmap f22280F;

    /* renamed from: G, reason: collision with root package name */
    public BitmapShader f22281G;

    /* renamed from: H, reason: collision with root package name */
    public final Paint f22282H;

    /* renamed from: I, reason: collision with root package name */
    public final Paint f22283I;

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f22284k;

    /* renamed from: p, reason: collision with root package name */
    public final C1893f f22289p;

    /* renamed from: q, reason: collision with root package name */
    public float f22290q;

    /* renamed from: r, reason: collision with root package name */
    public float f22291r;

    /* renamed from: t, reason: collision with root package name */
    public float f22293t;

    /* renamed from: x, reason: collision with root package name */
    public final k0 f22297x;

    /* renamed from: y, reason: collision with root package name */
    public final int f22298y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22299z;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f22285l = new Paint(1);

    /* renamed from: m, reason: collision with root package name */
    public boolean f22286m = false;

    /* renamed from: n, reason: collision with root package name */
    public final RectF f22287n = new RectF();

    /* renamed from: o, reason: collision with root package name */
    public final RectF f22288o = new RectF();

    /* renamed from: s, reason: collision with root package name */
    public boolean f22292s = true;

    /* renamed from: u, reason: collision with root package name */
    public final int f22294u = 1090519039;

    /* renamed from: v, reason: collision with root package name */
    public final Matrix f22295v = new Matrix();

    /* renamed from: w, reason: collision with root package name */
    public final int f22296w = 255;

    public SharedPreferencesOnSharedPreferenceChangeListenerC1888a(C1893f c1893f, float f6, int i6) {
        Launcher launcher;
        int i7;
        this.f22275A = false;
        this.f22276B = false;
        this.f22277C = false;
        this.f22278D = false;
        Paint paint = new Paint(3);
        this.f22282H = paint;
        Paint paint2 = new Paint(1);
        this.f22283I = paint2;
        this.f22289p = c1893f;
        this.f22298y = i6;
        Context context = c1893f.f22311a;
        if (context instanceof Launcher) {
            launcher = (Launcher) context;
        } else {
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                launcher = t12.d();
            } else {
                launcher = null;
            }
        }
        if (launcher != null) {
            this.f22284k = launcher;
            k0 tinyDB = launcher.getTinyDB();
            this.f22297x = tinyDB;
            this.f22299z = tinyDB.b("dark_mode");
            tinyDB.k(this);
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            this.f22277C = b("preference_blur_search", true);
                        }
                    } else {
                        this.f22276B = b("preference_blur_widget", true);
                    }
                } else {
                    this.f22278D = b("preference_blur_folder", true);
                }
            } else {
                this.f22275A = b("preference_blur_dock", true);
            }
        }
        this.f22290q = f6;
        boolean z5 = this.f22299z;
        if (z5) {
            i7 = 8421504;
        } else {
            i7 = 16777215;
        }
        paint.setColorFilter(new LightingColorFilter(i7, z5 ? 0 : 2500134));
        Bitmap bitmap = c1893f.g;
        if (bitmap == null && ((bitmap = c1893f.f22317i) == null || bitmap.isRecycled())) {
            bitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(1174405119);
            c1893f.f22317i = bitmap;
        }
        this.f22279E = bitmap;
        g(bitmap);
        Objects.toString(this.f22279E);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2.0f);
    }

    @Override // l3.InterfaceC1892e
    public final void a() {
        Bitmap bitmap = this.f22289p.g;
        if (bitmap == null) {
            C1893f c1893f = this.f22289p;
            Bitmap bitmap2 = c1893f.f22317i;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                bitmap2 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                bitmap2.eraseColor(1174405119);
                c1893f.f22317i = bitmap2;
            }
            bitmap = bitmap2;
        }
        this.f22279E = bitmap;
        g(bitmap);
        invalidateSelf();
    }

    public final boolean b(String str, boolean z5) {
        try {
            return this.f22297x.f24797a.getBoolean(str, z5);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final void c(RectF rectF) {
        RectF rectF2 = this.f22287n;
        if (rectF != null && !rectF.isEmpty()) {
            this.f22286m = true;
            rectF2.set(rectF);
        } else {
            this.f22286m = false;
            rectF2.setEmpty();
        }
    }

    public final void d(float f6, float f7) {
        boolean z5;
        boolean z6 = true;
        if (Math.abs(this.f22293t - f6) > 0.1f) {
            this.f22293t = f6;
            z5 = true;
        } else {
            z5 = false;
        }
        if (Math.abs(this.f22291r - f7) > 0.1f) {
            this.f22291r = f7;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5;
        int i6;
        int i7;
        Bitmap bitmap;
        int i8;
        int i9;
        Paint paint;
        if (this.f22292s) {
            Bitmap bitmap2 = this.f22289p.g;
            if (bitmap2 == null) {
                C1893f c1893f = this.f22289p;
                Bitmap bitmap3 = c1893f.f22317i;
                if (bitmap3 == null || bitmap3.isRecycled()) {
                    bitmap3 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                    bitmap3.eraseColor(1174405119);
                    c1893f.f22317i = bitmap3;
                }
                bitmap2 = bitmap3;
            }
            this.f22279E = bitmap2;
            if (P.f24692b.f24683j == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                C1893f c1893f2 = this.f22289p;
                if ((!c1893f2.f22327s || c1893f2.f22328t) && (bitmap = this.f22279E) != null && !bitmap.isRecycled() && (((i8 = this.f22298y) == 1 && this.f22275A) || ((i8 == 2 && this.f22278D) || ((i8 == 3 && this.f22276B) || (i8 == 4 && this.f22277C))))) {
                    float f6 = ((-0.0f) - this.f22293t) + this.f22289p.f22320l;
                    float f7 = (-this.f22291r) + this.f22289p.f22321m;
                    if (this.f22287n.isEmpty() || !this.f22286m) {
                        this.f22287n.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
                    }
                    g(this.f22279E);
                    if (this.f22281G != null) {
                        int width = this.f22279E.getWidth();
                        int height = this.f22279E.getHeight();
                        int m5 = this.f22289p.m();
                        int l2 = this.f22289p.l();
                        this.f22295v.reset();
                        if (width > 0 && height > 0 && m5 > 0 && l2 > 0 && (width != m5 || height != l2)) {
                            this.f22295v.setScale(m5 / width, l2 / height);
                        }
                        this.f22295v.postTranslate(f6, f7);
                        this.f22281G.setLocalMatrix(this.f22295v);
                    }
                    int i10 = this.f22298y;
                    if (i10 == 2) {
                        j.b(canvas, this.f22287n.width(), this.f22287n.height(), this.f22282H);
                        return;
                    }
                    if (i10 == 1) {
                        i9 = 4;
                        float f8 = this.f22290q;
                        if (f8 > 0.0f) {
                            RectF rectF = this.f22287n;
                            j.c(canvas, rectF, f8, rectF.width(), this.f22287n.height(), this.f22282H);
                            return;
                        }
                    } else {
                        i9 = 4;
                    }
                    RectF rectF2 = this.f22287n;
                    float f9 = this.f22290q;
                    canvas.drawRoundRect(rectF2, f9, f9, this.f22282H);
                    if (this.f22298y == i9) {
                        this.f22288o.set(this.f22287n);
                        this.f22288o.inset(2.0f, 2.0f);
                        RectF rectF3 = this.f22288o;
                        float f10 = this.f22290q - 2.0f;
                        if (this.f22284k != null && Launcher.isUseLiquidGlass) {
                            paint = this.f22283I;
                        } else {
                            paint = this.f22282H;
                        }
                        canvas.drawRoundRect(rectF3, f10, f10, paint);
                        return;
                    }
                    return;
                }
            }
            if (this.f22287n.isEmpty() || !this.f22286m) {
                this.f22287n.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
            }
            if (z5) {
                Paint paint2 = this.f22285l;
                if (this.f22299z) {
                    i7 = 1377310750;
                } else {
                    i7 = 956301311;
                }
                paint2.setColor(i7);
            } else {
                Paint paint3 = this.f22285l;
                if (this.f22299z) {
                    i6 = 1964776476;
                } else {
                    i6 = this.f22294u;
                }
                paint3.setColor(i6);
            }
            float f11 = this.f22290q;
            if (f11 > 0.0f) {
                int i11 = this.f22298y;
                if (i11 == 2) {
                    j.b(canvas, this.f22287n.width(), this.f22287n.height(), this.f22285l);
                    return;
                } else if (i11 == 1) {
                    RectF rectF4 = this.f22287n;
                    j.c(canvas, rectF4, f11, rectF4.width(), this.f22287n.height(), this.f22285l);
                    return;
                } else {
                    canvas.drawRoundRect(this.f22287n, f11, f11, this.f22285l);
                    return;
                }
            }
            canvas.drawRect(this.f22287n, this.f22285l);
        }
    }

    public final void e(float f6) {
        if (Math.abs(this.f22293t - f6) > 0.1f) {
            this.f22293t = f6;
            invalidateSelf();
        }
    }

    public final void f(float f6) {
        if (Math.abs(this.f22291r - f6) > 0.1f) {
            this.f22291r = f6;
            invalidateSelf();
        }
    }

    public final void g(Bitmap bitmap) {
        Paint paint = this.f22282H;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.f22281G != null && this.f22280F == bitmap) {
                return;
            }
            this.f22280F = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f22281G = bitmapShader;
            paint.setShader(bitmapShader);
            return;
        }
        this.f22280F = null;
        this.f22281G = null;
        paint.setShader(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f22296w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // l3.InterfaceC1892e
    public final void j() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f22283I.setShader(new SweepGradient(rect.centerX(), rect.centerY(), f22273J, f22274K));
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        int i6;
        int i7 = 0;
        if (str != null) {
            char c6 = 65535;
            switch (str.hashCode()) {
                case -1852293940:
                    if (str.equals("dark_mode")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1767398942:
                    if (str.equals("preference_blur_folder")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -1404769508:
                    if (str.equals("preference_blur_search")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -1286479944:
                    if (str.equals("preference_blur_widget")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 579105959:
                    if (str.equals("preference_blur_dock")) {
                        c6 = 4;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    this.f22299z = b(str, false);
                    boolean z5 = this.f22299z;
                    if (z5) {
                        i6 = 8421504;
                    } else {
                        i6 = 16777215;
                    }
                    if (!z5) {
                        i7 = 2500134;
                    }
                    this.f22282H.setColorFilter(new LightingColorFilter(i6, i7));
                    break;
                case 1:
                    this.f22278D = b(str, true);
                    break;
                case 2:
                    this.f22277C = b(str, true);
                    break;
                case 3:
                    this.f22276B = b(str, true);
                    break;
                case 4:
                    this.f22275A = b(str, true);
                    break;
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        boolean z5;
        if (i6 == 255) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f22292s = z5;
    }

    @Override // l3.InterfaceC1892e
    public final void q() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
