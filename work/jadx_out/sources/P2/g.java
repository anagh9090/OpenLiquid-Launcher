package P2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* loaded from: classes.dex */
public class g extends Drawable implements I.b, v {

    /* renamed from: G, reason: collision with root package name */
    public static final Paint f2419G;

    /* renamed from: A, reason: collision with root package name */
    public final I0.j f2420A;

    /* renamed from: B, reason: collision with root package name */
    public final m f2421B;

    /* renamed from: C, reason: collision with root package name */
    public PorterDuffColorFilter f2422C;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuffColorFilter f2423D;

    /* renamed from: E, reason: collision with root package name */
    public final RectF f2424E;

    /* renamed from: F, reason: collision with root package name */
    public final boolean f2425F;

    /* renamed from: k, reason: collision with root package name */
    public f f2426k;

    /* renamed from: l, reason: collision with root package name */
    public final t[] f2427l;

    /* renamed from: m, reason: collision with root package name */
    public final t[] f2428m;

    /* renamed from: n, reason: collision with root package name */
    public final BitSet f2429n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2430o;

    /* renamed from: p, reason: collision with root package name */
    public final Matrix f2431p;

    /* renamed from: q, reason: collision with root package name */
    public final Path f2432q;

    /* renamed from: r, reason: collision with root package name */
    public final Path f2433r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f2434s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f2435t;

    /* renamed from: u, reason: collision with root package name */
    public final Region f2436u;

    /* renamed from: v, reason: collision with root package name */
    public final Region f2437v;

    /* renamed from: w, reason: collision with root package name */
    public k f2438w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f2439x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f2440y;

    /* renamed from: z, reason: collision with root package name */
    public final O2.a f2441z;

    static {
        Paint paint = new Paint(1);
        f2419G = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(RectF rectF, Path path) {
        f fVar = this.f2426k;
        this.f2421B.a(fVar.f2404a, fVar.f2410i, rectF, this.f2420A, path);
        if (this.f2426k.f2409h != 1.0f) {
            Matrix matrix = this.f2431p;
            matrix.reset();
            float f6 = this.f2426k.f2409h;
            matrix.setScale(f6, f6, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f2424E, true);
    }

    public final int c(int i6) {
        float f6;
        int i7;
        f fVar = this.f2426k;
        float f7 = fVar.f2414m + 0.0f + fVar.f2413l;
        F2.a aVar = fVar.f2405b;
        if (aVar != null && aVar.f1200a && H.a.i(i6, 255) == aVar.f1203d) {
            if (aVar.e > 0.0f && f7 > 0.0f) {
                f6 = Math.min(((((float) Math.log1p(f7 / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
            } else {
                f6 = 0.0f;
            }
            int alpha = Color.alpha(i6);
            int C2 = e5.b.C(H.a.i(i6, 255), f6, aVar.f1201b);
            if (f6 > 0.0f && (i7 = aVar.f1202c) != 0) {
                C2 = H.a.g(H.a.i(i7, F2.a.f1199f), C2);
            }
            return H.a.i(C2, alpha);
        }
        return i6;
    }

    public final void d(Canvas canvas) {
        this.f2429n.cardinality();
        int i6 = this.f2426k.f2416o;
        Path path = this.f2432q;
        O2.a aVar = this.f2441z;
        if (i6 != 0) {
            canvas.drawPath(path, aVar.f2304a);
        }
        for (int i7 = 0; i7 < 4; i7++) {
            t tVar = this.f2427l[i7];
            int i8 = this.f2426k.f2415n;
            Matrix matrix = t.f2489a;
            tVar.a(matrix, aVar, i8, canvas);
            this.f2428m[i7].a(matrix, aVar, this.f2426k.f2415n, canvas);
        }
        if (this.f2425F) {
            f fVar = this.f2426k;
            int sin = (int) (Math.sin(Math.toRadians(fVar.f2417p)) * fVar.f2416o);
            f fVar2 = this.f2426k;
            int cos = (int) (Math.cos(Math.toRadians(fVar2.f2417p)) * fVar2.f2416o);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, f2419G);
            canvas.translate(sin, cos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f6;
        Paint paint = this.f2439x;
        paint.setColorFilter(this.f2422C);
        int alpha = paint.getAlpha();
        int i6 = this.f2426k.f2412k;
        paint.setAlpha(((i6 + (i6 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f2440y;
        paint2.setColorFilter(this.f2423D);
        paint2.setStrokeWidth(this.f2426k.f2411j);
        int alpha2 = paint2.getAlpha();
        int i7 = this.f2426k.f2412k;
        paint2.setAlpha(((i7 + (i7 >>> 7)) * alpha2) >>> 8);
        boolean z5 = this.f2430o;
        Path path = this.f2432q;
        if (z5) {
            float f7 = 0.0f;
            if (h()) {
                f6 = paint2.getStrokeWidth() / 2.0f;
            } else {
                f6 = 0.0f;
            }
            float f8 = -f6;
            k kVar = this.f2426k.f2404a;
            j e = kVar.e();
            c cVar = kVar.e;
            if (!(cVar instanceof h)) {
                cVar = new b(f8, cVar);
            }
            e.e = cVar;
            c cVar2 = kVar.f2458f;
            if (!(cVar2 instanceof h)) {
                cVar2 = new b(f8, cVar2);
            }
            e.f2447f = cVar2;
            c cVar3 = kVar.f2459h;
            if (!(cVar3 instanceof h)) {
                cVar3 = new b(f8, cVar3);
            }
            e.f2448h = cVar3;
            c cVar4 = kVar.g;
            if (!(cVar4 instanceof h)) {
                cVar4 = new b(f8, cVar4);
            }
            e.g = cVar4;
            k a6 = e.a();
            this.f2438w = a6;
            float f9 = this.f2426k.f2410i;
            RectF rectF = this.f2435t;
            rectF.set(g());
            if (h()) {
                f7 = paint2.getStrokeWidth() / 2.0f;
            }
            rectF.inset(f7, f7);
            this.f2421B.a(a6, f9, rectF, null, this.f2433r);
            b(g(), path);
            this.f2430o = false;
        }
        f fVar = this.f2426k;
        fVar.getClass();
        if (fVar.f2415n > 0) {
            int i8 = Build.VERSION.SDK_INT;
            if (!this.f2426k.f2404a.d(g()) && !path.isConvex() && i8 < 29) {
                canvas.save();
                f fVar2 = this.f2426k;
                int sin = (int) (Math.sin(Math.toRadians(fVar2.f2417p)) * fVar2.f2416o);
                f fVar3 = this.f2426k;
                canvas.translate(sin, (int) (Math.cos(Math.toRadians(fVar3.f2417p)) * fVar3.f2416o));
                if (!this.f2425F) {
                    d(canvas);
                    canvas.restore();
                } else {
                    RectF rectF2 = this.f2424E;
                    int width = (int) (rectF2.width() - getBounds().width());
                    int height = (int) (rectF2.height() - getBounds().height());
                    if (width >= 0 && height >= 0) {
                        Bitmap createBitmap = Bitmap.createBitmap((this.f2426k.f2415n * 2) + ((int) rectF2.width()) + width, (this.f2426k.f2415n * 2) + ((int) rectF2.height()) + height, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(createBitmap);
                        float f10 = (getBounds().left - this.f2426k.f2415n) - width;
                        float f11 = (getBounds().top - this.f2426k.f2415n) - height;
                        canvas2.translate(-f10, -f11);
                        d(canvas2);
                        canvas.drawBitmap(createBitmap, f10, f11, (Paint) null);
                        createBitmap.recycle();
                        canvas.restore();
                    } else {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                }
            }
        }
        f fVar4 = this.f2426k;
        Paint.Style style = fVar4.f2418q;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, fVar4.f2404a, g());
        }
        if (h()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (kVar.d(rectF)) {
            float a6 = kVar.f2458f.a(rectF) * this.f2426k.f2410i;
            canvas.drawRoundRect(rectF, a6, a6, paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    public void f(Canvas canvas) {
        float f6;
        Paint paint = this.f2440y;
        Path path = this.f2433r;
        k kVar = this.f2438w;
        RectF rectF = this.f2435t;
        rectF.set(g());
        if (h()) {
            f6 = paint.getStrokeWidth() / 2.0f;
        } else {
            f6 = 0.0f;
        }
        rectF.inset(f6, f6);
        e(canvas, paint, path, kVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f2434s;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2426k.f2412k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f2426k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f2426k.getClass();
        if (this.f2426k.f2404a.d(g())) {
            outline.setRoundRect(getBounds(), this.f2426k.f2404a.e.a(g()) * this.f2426k.f2410i);
            return;
        }
        RectF g = g();
        Path path = this.f2432q;
        b(g, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f2426k.g;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f2436u;
        region.set(bounds);
        RectF g = g();
        Path path = this.f2432q;
        b(g, path);
        Region region2 = this.f2437v;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f2426k.f2418q;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f2440y.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    public final void i(Context context) {
        this.f2426k.f2405b = new F2.a(context);
        n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f2430o = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!super.isStateful()) {
            ColorStateList colorStateList = this.f2426k.e;
            if (colorStateList == null || !colorStateList.isStateful()) {
                this.f2426k.getClass();
                ColorStateList colorStateList2 = this.f2426k.f2407d;
                if (colorStateList2 == null || !colorStateList2.isStateful()) {
                    ColorStateList colorStateList3 = this.f2426k.f2406c;
                    if (colorStateList3 == null || !colorStateList3.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void j(float f6) {
        f fVar = this.f2426k;
        if (fVar.f2414m != f6) {
            fVar.f2414m = f6;
            n();
        }
    }

    public final void k(ColorStateList colorStateList) {
        f fVar = this.f2426k;
        if (fVar.f2406c != colorStateList) {
            fVar.f2406c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean l(int[] iArr) {
        boolean z5;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f2426k.f2406c != null && color2 != (colorForState2 = this.f2426k.f2406c.getColorForState(iArr, (color2 = (paint2 = this.f2439x).getColor())))) {
            paint2.setColor(colorForState2);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f2426k.f2407d != null && color != (colorForState = this.f2426k.f2407d.getColorForState(iArr, (color = (paint = this.f2440y).getColor())))) {
            paint.setColor(colorForState);
            return true;
        }
        return z5;
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f2422C;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f2423D;
        f fVar = this.f2426k;
        ColorStateList colorStateList = fVar.e;
        PorterDuff.Mode mode = fVar.f2408f;
        Paint paint = this.f2439x;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        } else {
            int color = paint.getColor();
            int c6 = c(color);
            if (c6 != color) {
                porterDuffColorFilter = new PorterDuffColorFilter(c6, PorterDuff.Mode.SRC_IN);
            } else {
                porterDuffColorFilter = null;
            }
        }
        this.f2422C = porterDuffColorFilter;
        this.f2426k.getClass();
        this.f2423D = null;
        this.f2426k.getClass();
        if (!Objects.equals(porterDuffColorFilter2, this.f2422C) || !Objects.equals(porterDuffColorFilter3, this.f2423D)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.graphics.drawable.Drawable$ConstantState, P2.f] */
    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        f fVar = this.f2426k;
        ?? constantState = new Drawable.ConstantState();
        constantState.f2406c = null;
        constantState.f2407d = null;
        constantState.e = null;
        constantState.f2408f = PorterDuff.Mode.SRC_IN;
        constantState.g = null;
        constantState.f2409h = 1.0f;
        constantState.f2410i = 1.0f;
        constantState.f2412k = 255;
        constantState.f2413l = 0.0f;
        constantState.f2414m = 0.0f;
        constantState.f2415n = 0;
        constantState.f2416o = 0;
        constantState.f2417p = 0;
        constantState.f2418q = Paint.Style.FILL_AND_STROKE;
        constantState.f2404a = fVar.f2404a;
        constantState.f2405b = fVar.f2405b;
        constantState.f2411j = fVar.f2411j;
        constantState.f2406c = fVar.f2406c;
        constantState.f2407d = fVar.f2407d;
        constantState.f2408f = fVar.f2408f;
        constantState.e = fVar.e;
        constantState.f2412k = fVar.f2412k;
        constantState.f2409h = fVar.f2409h;
        constantState.f2416o = fVar.f2416o;
        constantState.f2410i = fVar.f2410i;
        constantState.f2413l = fVar.f2413l;
        constantState.f2414m = fVar.f2414m;
        constantState.f2415n = fVar.f2415n;
        constantState.f2417p = fVar.f2417p;
        constantState.f2418q = fVar.f2418q;
        if (fVar.g != null) {
            constantState.g = new Rect(fVar.g);
        }
        this.f2426k = constantState;
        return this;
    }

    public final void n() {
        f fVar = this.f2426k;
        float f6 = fVar.f2414m + 0.0f;
        fVar.f2415n = (int) Math.ceil(0.75f * f6);
        this.f2426k.f2416o = (int) Math.ceil(f6 * 0.25f);
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f2430o = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, I2.z
    public boolean onStateChange(int[] iArr) {
        boolean z5;
        boolean l2 = l(iArr);
        boolean m5 = m();
        if (!l2 && !m5) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        f fVar = this.f2426k;
        if (fVar.f2412k != i6) {
            fVar.f2412k = i6;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2426k.getClass();
        super.invalidateSelf();
    }

    @Override // P2.v
    public final void setShapeAppearanceModel(k kVar) {
        this.f2426k.f2404a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2426k.e = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f2426k;
        if (fVar.f2408f != mode) {
            fVar.f2408f = mode;
            m();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(k.b(context, attributeSet, i6, i7).a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.graphics.drawable.Drawable$ConstantState, P2.f] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(k kVar) {
        this((f) r0);
        ?? constantState = new Drawable.ConstantState();
        constantState.f2406c = null;
        constantState.f2407d = null;
        constantState.e = null;
        constantState.f2408f = PorterDuff.Mode.SRC_IN;
        constantState.g = null;
        constantState.f2409h = 1.0f;
        constantState.f2410i = 1.0f;
        constantState.f2412k = 255;
        constantState.f2413l = 0.0f;
        constantState.f2414m = 0.0f;
        constantState.f2415n = 0;
        constantState.f2416o = 0;
        constantState.f2417p = 0;
        constantState.f2418q = Paint.Style.FILL_AND_STROKE;
        constantState.f2404a = kVar;
        constantState.f2405b = null;
    }

    public g(f fVar) {
        m mVar;
        this.f2427l = new t[4];
        this.f2428m = new t[4];
        this.f2429n = new BitSet(8);
        this.f2431p = new Matrix();
        this.f2432q = new Path();
        this.f2433r = new Path();
        this.f2434s = new RectF();
        this.f2435t = new RectF();
        this.f2436u = new Region();
        this.f2437v = new Region();
        Paint paint = new Paint(1);
        this.f2439x = paint;
        Paint paint2 = new Paint(1);
        this.f2440y = paint2;
        this.f2441z = new O2.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f2464a;
        } else {
            mVar = new m();
        }
        this.f2421B = mVar;
        this.f2424E = new RectF();
        this.f2425F = true;
        this.f2426k = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        l(getState());
        this.f2420A = new I0.j(13, this);
    }
}
