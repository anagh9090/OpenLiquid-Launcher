package H2;

import P2.l;
import P2.m;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class a extends Drawable {

    /* renamed from: b, reason: collision with root package name */
    public final Paint f1436b;

    /* renamed from: h, reason: collision with root package name */
    public float f1440h;

    /* renamed from: i, reason: collision with root package name */
    public int f1441i;

    /* renamed from: j, reason: collision with root package name */
    public int f1442j;

    /* renamed from: k, reason: collision with root package name */
    public int f1443k;

    /* renamed from: l, reason: collision with root package name */
    public int f1444l;

    /* renamed from: m, reason: collision with root package name */
    public int f1445m;

    /* renamed from: o, reason: collision with root package name */
    public P2.k f1447o;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f1448p;

    /* renamed from: a, reason: collision with root package name */
    public final m f1435a = l.f2464a;

    /* renamed from: c, reason: collision with root package name */
    public final Path f1437c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public final Rect f1438d = new Rect();
    public final RectF e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    public final RectF f1439f = new RectF();
    public final C0.d g = new C0.d(this);

    /* renamed from: n, reason: collision with root package name */
    public boolean f1446n = true;

    public a(P2.k kVar) {
        this.f1447o = kVar;
        Paint paint = new Paint(1);
        this.f1436b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5 = this.f1446n;
        Paint paint = this.f1436b;
        Rect rect = this.f1438d;
        if (z5) {
            copyBounds(rect);
            float height = this.f1440h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{H.a.g(this.f1441i, this.f1445m), H.a.g(this.f1442j, this.f1445m), H.a.g(H.a.i(this.f1442j, 0), this.f1445m), H.a.g(H.a.i(this.f1444l, 0), this.f1445m), H.a.g(this.f1444l, this.f1445m), H.a.g(this.f1443k, this.f1445m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.f1446n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.e;
        rectF.set(rect);
        P2.c cVar = this.f1447o.e;
        RectF rectF2 = this.f1439f;
        rectF2.set(getBounds());
        float min = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        P2.k kVar = this.f1447o;
        rectF2.set(getBounds());
        if (kVar.d(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, min, min, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f1440h > 0.0f) {
            return -3;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        P2.k kVar = this.f1447o;
        RectF rectF = this.f1439f;
        rectF.set(getBounds());
        if (kVar.d(rectF)) {
            P2.c cVar = this.f1447o.e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f1438d;
        copyBounds(rect);
        RectF rectF2 = this.e;
        rectF2.set(rect);
        P2.k kVar2 = this.f1447o;
        Path path = this.f1437c;
        this.f1435a.a(kVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        P2.k kVar = this.f1447o;
        RectF rectF = this.f1439f;
        rectF.set(getBounds());
        if (kVar.d(rectF)) {
            int round = Math.round(this.f1440h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f1448p;
        if ((colorStateList != null && colorStateList.isStateful()) || super.isStateful()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f1446n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f1448p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f1445m)) != this.f1445m) {
            this.f1446n = true;
            this.f1445m = colorForState;
        }
        if (this.f1446n) {
            invalidateSelf();
        }
        return this.f1446n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f1436b.setAlpha(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1436b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
