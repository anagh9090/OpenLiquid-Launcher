package com.luutinhit.launcherios.cropper;

import G3.f;
import G3.k;
import G3.l;
import G3.s;
import G3.t;
import G3.u;
import G3.v;
import I0.j;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CropOverlayView extends View {

    /* renamed from: A, reason: collision with root package name */
    public float f20139A;

    /* renamed from: B, reason: collision with root package name */
    public float f20140B;

    /* renamed from: C, reason: collision with root package name */
    public float f20141C;

    /* renamed from: D, reason: collision with root package name */
    public v f20142D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f20143E;

    /* renamed from: F, reason: collision with root package name */
    public int f20144F;

    /* renamed from: G, reason: collision with root package name */
    public int f20145G;

    /* renamed from: H, reason: collision with root package name */
    public float f20146H;

    /* renamed from: I, reason: collision with root package name */
    public l f20147I;

    /* renamed from: J, reason: collision with root package name */
    public k f20148J;

    /* renamed from: K, reason: collision with root package name */
    public final Rect f20149K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f20150L;

    /* renamed from: M, reason: collision with root package name */
    public float f20151M;

    /* renamed from: k, reason: collision with root package name */
    public ScaleGestureDetector f20152k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f20153l;

    /* renamed from: m, reason: collision with root package name */
    public final u f20154m;

    /* renamed from: n, reason: collision with root package name */
    public s f20155n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f20156o;

    /* renamed from: p, reason: collision with root package name */
    public Paint f20157p;

    /* renamed from: q, reason: collision with root package name */
    public Paint f20158q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f20159r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f20160s;

    /* renamed from: t, reason: collision with root package name */
    public final Path f20161t;

    /* renamed from: u, reason: collision with root package name */
    public final float[] f20162u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f20163v;

    /* renamed from: w, reason: collision with root package name */
    public int f20164w;

    /* renamed from: x, reason: collision with root package name */
    public int f20165x;

    /* renamed from: y, reason: collision with root package name */
    public float f20166y;

    /* renamed from: z, reason: collision with root package name */
    public float f20167z;

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20154m = new u();
        this.f20156o = new RectF();
        this.f20161t = new Path();
        this.f20162u = new float[8];
        this.f20163v = new RectF();
        this.f20145G = 1;
        this.f20146H = this.f20144F / 1;
        this.f20149K = new Rect();
    }

    public static Paint e(int i6, float f6) {
        if (f6 > 0.0f) {
            Paint paint = new Paint();
            paint.setColor(i6);
            paint.setStrokeWidth(f6);
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            return paint;
        }
        return null;
    }

    public final boolean a(RectF rectF) {
        boolean z5;
        float f6;
        float f7;
        float f8;
        float f9;
        float[] fArr = this.f20162u;
        float o5 = f.o(fArr);
        float q5 = f.q(fArr);
        float p5 = f.p(fArr);
        float m5 = f.m(fArr);
        if (fArr[0] != fArr[6] && fArr[1] != fArr[7]) {
            z5 = true;
        } else {
            z5 = false;
        }
        RectF rectF2 = this.f20163v;
        if (!z5) {
            rectF2.set(o5, q5, p5, m5);
            return false;
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        if (f15 < f11) {
            f7 = fArr[3];
            if (f11 < f7) {
                float f16 = fArr[2];
                f6 = f14;
                f11 = f13;
                f14 = f16;
                f13 = f15;
                f10 = f12;
            } else {
                f7 = f11;
                f11 = f7;
                f14 = f10;
                f10 = fArr[2];
                f6 = f12;
            }
        } else {
            float f17 = fArr[3];
            if (f11 > f17) {
                f6 = fArr[2];
                f13 = f17;
                f7 = f15;
            } else {
                f6 = f10;
                f10 = f14;
                f14 = f12;
                f7 = f13;
                f13 = f11;
                f11 = f15;
            }
        }
        float f18 = (f11 - f13) / (f10 - f6);
        float f19 = (-1.0f) / f18;
        float f20 = f13 - (f18 * f6);
        float f21 = f13 - (f6 * f19);
        float f22 = f7 - (f18 * f14);
        float f23 = f7 - (f14 * f19);
        float centerY = rectF.centerY() - rectF.top;
        float centerX = rectF.centerX();
        float f24 = rectF.left;
        float f25 = centerY / (centerX - f24);
        float f26 = -f25;
        float f27 = rectF.top;
        float f28 = f27 - (f24 * f25);
        float f29 = rectF.right;
        float f30 = f27 - (f26 * f29);
        float f31 = f18 - f25;
        float f32 = (f28 - f20) / f31;
        if (f32 < f29) {
            f8 = f32;
        } else {
            f8 = o5;
        }
        float max = Math.max(o5, f8);
        float f33 = (f28 - f21) / (f19 - f25);
        if (f33 >= rectF.right) {
            f33 = max;
        }
        float max2 = Math.max(max, f33);
        float f34 = f19 - f26;
        float f35 = (f30 - f23) / f34;
        if (f35 >= rectF.right) {
            f35 = max2;
        }
        float max3 = Math.max(max2, f35);
        float f36 = (f30 - f21) / f34;
        if (f36 <= rectF.left) {
            f36 = p5;
        }
        float min = Math.min(p5, f36);
        float f37 = (f30 - f22) / (f18 - f26);
        if (f37 > rectF.left) {
            f9 = f37;
        } else {
            f9 = min;
        }
        float min2 = Math.min(min, f9);
        float f38 = (f28 - f22) / f31;
        if (f38 <= rectF.left) {
            f38 = min2;
        }
        float min3 = Math.min(min2, f38);
        float max4 = Math.max(q5, Math.max((f18 * max3) + f20, (f19 * min3) + f21));
        float min4 = Math.min(m5, Math.min((f19 * max3) + f23, (f18 * min3) + f22));
        rectF2.left = max3;
        rectF2.top = max4;
        rectF2.right = min3;
        rectF2.bottom = min4;
        return true;
    }

    public final void b(boolean z5) {
        try {
            s sVar = this.f20155n;
            if (sVar != null) {
                int i6 = CropImageView.f20103T;
                ((CropImageView) ((j) sVar).f1536l).c(z5, true);
            }
        } catch (Exception unused) {
        }
    }

    public final void c(Canvas canvas) {
        float f6;
        if (this.f20159r != null) {
            Paint paint = this.f20157p;
            if (paint != null) {
                f6 = paint.getStrokeWidth();
            } else {
                f6 = 0.0f;
            }
            RectF a6 = this.f20154m.a();
            a6.inset(f6, f6);
            float width = a6.width() / 3.0f;
            float height = a6.height() / 3.0f;
            if (this.f20148J == k.f1385l) {
                float width2 = (a6.width() / 2.0f) - f6;
                float height2 = (a6.height() / 2.0f) - f6;
                float f7 = a6.left + width;
                float f8 = a6.right - width;
                float sin = (float) (Math.sin(Math.acos((width2 - width) / width2)) * height2);
                canvas.drawLine(f7, (a6.top + height2) - sin, f7, (a6.bottom - height2) + sin, this.f20159r);
                canvas.drawLine(f8, (a6.top + height2) - sin, f8, (a6.bottom - height2) + sin, this.f20159r);
                float f9 = a6.top + height;
                float f10 = a6.bottom - height;
                float cos = (float) (Math.cos(Math.asin((height2 - height) / height2)) * width2);
                canvas.drawLine((a6.left + width2) - cos, f9, (a6.right - width2) + cos, f9, this.f20159r);
                canvas.drawLine((a6.left + width2) - cos, f10, (a6.right - width2) + cos, f10, this.f20159r);
                return;
            }
            float f11 = a6.left + width;
            float f12 = a6.right - width;
            canvas.drawLine(f11, a6.top, f11, a6.bottom, this.f20159r);
            canvas.drawLine(f12, a6.top, f12, a6.bottom, this.f20159r);
            float f13 = a6.top + height;
            float f14 = a6.bottom - height;
            canvas.drawLine(a6.left, f13, a6.right, f13, this.f20159r);
            canvas.drawLine(a6.left, f14, a6.right, f14, this.f20159r);
        }
    }

    public final void d(RectF rectF) {
        float width = rectF.width();
        u uVar = this.f20154m;
        if (width < Math.max(uVar.f1397c, uVar.g / uVar.f1403k)) {
            float max = (Math.max(uVar.f1397c, uVar.g / uVar.f1403k) - rectF.width()) / 2.0f;
            rectF.left -= max;
            rectF.right += max;
        }
        if (rectF.height() < Math.max(uVar.f1398d, uVar.f1400h / uVar.f1404l)) {
            float max2 = (Math.max(uVar.f1398d, uVar.f1400h / uVar.f1404l) - rectF.height()) / 2.0f;
            rectF.top -= max2;
            rectF.bottom += max2;
        }
        if (rectF.width() > Math.min(uVar.e, uVar.f1401i / uVar.f1403k)) {
            float width2 = (rectF.width() - Math.min(uVar.e, uVar.f1401i / uVar.f1403k)) / 2.0f;
            rectF.left += width2;
            rectF.right -= width2;
        }
        if (rectF.height() > Math.min(uVar.f1399f, uVar.f1402j / uVar.f1404l)) {
            float height = (rectF.height() - Math.min(uVar.f1399f, uVar.f1402j / uVar.f1404l)) / 2.0f;
            rectF.top += height;
            rectF.bottom -= height;
        }
        a(rectF);
        RectF rectF2 = this.f20163v;
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            float max3 = Math.max(rectF2.left, 0.0f);
            float max4 = Math.max(rectF2.top, 0.0f);
            float min = Math.min(rectF2.right, getWidth());
            float min2 = Math.min(rectF2.bottom, getHeight());
            if (rectF.left < max3) {
                rectF.left = max3;
            }
            if (rectF.top < max4) {
                rectF.top = max4;
            }
            if (rectF.right > min) {
                rectF.right = min;
            }
            if (rectF.bottom > min2) {
                rectF.bottom = min2;
            }
        }
        if (this.f20143E && Math.abs(rectF.width() - (rectF.height() * this.f20146H)) > 0.1d) {
            if (rectF.width() > rectF.height() * this.f20146H) {
                float abs = Math.abs((rectF.height() * this.f20146H) - rectF.width()) / 2.0f;
                rectF.left += abs;
                rectF.right -= abs;
            } else {
                float abs2 = Math.abs((rectF.width() / this.f20146H) - rectF.height()) / 2.0f;
                rectF.top += abs2;
                rectF.bottom -= abs2;
            }
        }
    }

    public final void f() {
        float[] fArr = this.f20162u;
        float max = Math.max(f.o(fArr), 0.0f);
        float max2 = Math.max(f.q(fArr), 0.0f);
        float min = Math.min(f.p(fArr), getWidth());
        float min2 = Math.min(f.m(fArr), getHeight());
        if (min > max && min2 > max2) {
            RectF rectF = new RectF();
            this.f20150L = true;
            float f6 = this.f20139A;
            float f7 = min - max;
            float f8 = f6 * f7;
            float f9 = min2 - max2;
            float f10 = f6 * f9;
            Rect rect = this.f20149K;
            int width = rect.width();
            u uVar = this.f20154m;
            if (width > 0 && rect.height() > 0) {
                float f11 = (rect.left / uVar.f1403k) + max;
                rectF.left = f11;
                rectF.top = (rect.top / uVar.f1404l) + max2;
                rectF.right = (rect.width() / uVar.f1403k) + f11;
                rectF.bottom = (rect.height() / uVar.f1404l) + rectF.top;
                rectF.left = Math.max(max, rectF.left);
                rectF.top = Math.max(max2, rectF.top);
                rectF.right = Math.min(min, rectF.right);
                rectF.bottom = Math.min(min2, rectF.bottom);
            } else if (this.f20143E && min > max && min2 > max2) {
                if (f7 / f9 > this.f20146H) {
                    rectF.top = max2 + f10;
                    rectF.bottom = min2 - f10;
                    float width2 = getWidth() / 2.0f;
                    this.f20146H = this.f20144F / this.f20145G;
                    float max3 = Math.max(Math.max(uVar.f1397c, uVar.g / uVar.f1403k), rectF.height() * this.f20146H) / 2.0f;
                    rectF.left = width2 - max3;
                    rectF.right = width2 + max3;
                } else {
                    rectF.left = max + f8;
                    rectF.right = min - f8;
                    float height = getHeight() / 2.0f;
                    float max4 = Math.max(Math.max(uVar.f1398d, uVar.f1400h / uVar.f1404l), rectF.width() / this.f20146H) / 2.0f;
                    rectF.top = height - max4;
                    rectF.bottom = height + max4;
                }
            } else {
                rectF.left = max + f8;
                rectF.top = max2 + f10;
                rectF.right = min - f8;
                rectF.bottom = min2 - f10;
            }
            d(rectF);
            uVar.f1395a.set(rectF);
        }
    }

    public final void g() {
        if (this.f20150L) {
            setCropWindowRect(f.f1313b);
            f();
            invalidate();
        }
    }

    public int getAspectRatioX() {
        return this.f20144F;
    }

    public int getAspectRatioY() {
        return this.f20145G;
    }

    public k getCropShape() {
        return this.f20148J;
    }

    public RectF getCropWindowRect() {
        return this.f20154m.a();
    }

    public l getGuidelines() {
        return this.f20147I;
    }

    public Rect getInitialCropWindowRect() {
        return this.f20149K;
    }

    public final void h(float[] fArr, int i6, int i7) {
        float[] fArr2 = this.f20162u;
        if (fArr == null || !Arrays.equals(fArr2, fArr)) {
            if (fArr == null) {
                Arrays.fill(fArr2, 0.0f);
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            }
            this.f20164w = i6;
            this.f20165x = i7;
            RectF a6 = this.f20154m.a();
            if (a6.width() != 0.0f && a6.height() != 0.0f) {
                return;
            }
            f();
        }
    }

    public final boolean i(boolean z5) {
        if (this.f20153l != z5) {
            this.f20153l = z5;
            if (z5 && this.f20152k == null) {
                this.f20152k = new ScaleGestureDetector(getContext(), new t(0, this));
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6;
        float f7;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        u uVar = this.f20154m;
        RectF a6 = uVar.a();
        float[] fArr = this.f20162u;
        float max = Math.max(f.o(fArr), 0.0f);
        float max2 = Math.max(f.q(fArr), 0.0f);
        float min = Math.min(f.p(fArr), getWidth());
        float min2 = Math.min(f.m(fArr), getHeight());
        k kVar = this.f20148J;
        k kVar2 = k.f1384k;
        Path path = this.f20161t;
        if (kVar == kVar2) {
            if (fArr[0] != fArr[6] && fArr[1] != fArr[7]) {
                int i6 = Build.VERSION.SDK_INT;
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.close();
                canvas2.save();
                if (i6 >= 26) {
                    canvas2.clipOutPath(path);
                } else {
                    canvas2.clipPath(path, Region.Op.INTERSECT);
                }
                canvas2.clipRect(a6, Region.Op.XOR);
                canvas2.drawRect(max, max2, min, min2, this.f20160s);
                canvas.restore();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawRect(max, max2, min, a6.top, this.f20160s);
                canvas2.drawRect(max, a6.bottom, min, min2, this.f20160s);
                canvas2.drawRect(max, a6.top, a6.left, a6.bottom, this.f20160s);
                canvas2.drawRect(a6.right, a6.top, min, a6.bottom, this.f20160s);
            }
        } else {
            path.reset();
            int i7 = Build.VERSION.SDK_INT;
            RectF rectF = this.f20156o;
            rectF.set(a6.left, a6.top, a6.right, a6.bottom);
            float abs = Math.abs(a6.right - a6.left) * this.f20151M;
            path.addRoundRect(rectF, abs, abs, Path.Direction.CW);
            canvas2.save();
            if (i7 >= 26) {
                canvas2.clipOutPath(path);
            } else {
                canvas2.clipPath(path, Region.Op.XOR);
            }
            canvas2.drawRect(max, max2, min, min2, this.f20160s);
            canvas2.restore();
        }
        RectF rectF2 = uVar.f1395a;
        if (rectF2.width() >= 100.0f && rectF2.height() >= 100.0f) {
            l lVar = this.f20147I;
            if (lVar == l.f1388l) {
                c(canvas);
            } else if (lVar == l.f1387k && this.f20142D != null) {
                c(canvas);
            }
        }
        Paint paint = this.f20157p;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF a7 = uVar.a();
            float f8 = strokeWidth / 2.0f;
            a7.inset(f8, f8);
            if (this.f20148J == kVar2) {
                canvas2.drawRect(a7, this.f20157p);
            } else {
                float abs2 = Math.abs(a7.right - a7.left) * this.f20151M;
                canvas2.drawRoundRect(a7, abs2, abs2, this.f20157p);
            }
        }
        if (this.f20158q != null) {
            Paint paint2 = this.f20157p;
            if (paint2 != null) {
                f6 = paint2.getStrokeWidth();
            } else {
                f6 = 0.0f;
            }
            float strokeWidth2 = this.f20158q.getStrokeWidth();
            float f9 = strokeWidth2 / 2.0f;
            if (this.f20148J == kVar2) {
                f7 = this.f20166y;
            } else {
                f7 = 0.0f;
            }
            float f10 = f7 + f9;
            RectF a8 = uVar.a();
            a8.inset(f10, f10);
            float f11 = (strokeWidth2 - f6) / 2.0f;
            float f12 = f9 + f11;
            float f13 = a8.left - f11;
            float f14 = a8.top;
            canvas2.drawLine(f13, f14 - f12, f13, this.f20167z + f14, this.f20158q);
            float f15 = a8.left;
            float f16 = a8.top - f11;
            canvas.drawLine(f15 - f12, f16, this.f20167z + f15, f16, this.f20158q);
            float f17 = a8.right + f11;
            float f18 = a8.top;
            canvas.drawLine(f17, f18 - f12, f17, f18 + this.f20167z, this.f20158q);
            float f19 = a8.right;
            float f20 = a8.top - f11;
            canvas.drawLine(f19 + f12, f20, f19 - this.f20167z, f20, this.f20158q);
            float f21 = a8.left - f11;
            float f22 = a8.bottom;
            canvas.drawLine(f21, f22 + f12, f21, f22 - this.f20167z, this.f20158q);
            float f23 = a8.left;
            float f24 = a8.bottom + f11;
            canvas.drawLine(f23 - f12, f24, this.f20167z + f23, f24, this.f20158q);
            float f25 = a8.right + f11;
            float f26 = a8.bottom;
            canvas.drawLine(f25, f26 + f12, f25, f26 - this.f20167z, this.f20158q);
            float f27 = a8.right;
            float f28 = a8.bottom + f11;
            canvas.drawLine(f27 + f12, f28, f27 - this.f20167z, f28, this.f20158q);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x03de, code lost:
    
        if (r4 == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03e0, code lost:
    
        r2 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0479, code lost:
    
        if (r2 != false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        if (r8 <= r13.right) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (r8 <= r13.bottom) goto L41;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        float f6;
        if (isEnabled()) {
            if (this.f20153l) {
                motionEvent2 = motionEvent;
                this.f20152k.onTouchEvent(motionEvent2);
            } else {
                motionEvent2 = motionEvent;
            }
            int action = motionEvent2.getAction();
            int i7 = 3;
            v vVar = null;
            u uVar = this.f20154m;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return false;
                        }
                    } else {
                        float x2 = motionEvent2.getX();
                        float y5 = motionEvent2.getY();
                        if (this.f20142D != null) {
                            float f7 = this.f20141C;
                            RectF a6 = uVar.a();
                            if (a(a6)) {
                                f6 = 0.0f;
                            } else {
                                f6 = f7;
                            }
                            v vVar2 = this.f20142D;
                            RectF rectF = this.f20163v;
                            float f8 = f6;
                            int i8 = this.f20164w;
                            int i9 = this.f20165x;
                            boolean z8 = this.f20143E;
                            float f9 = this.f20146H;
                            PointF pointF = vVar2.f1409f;
                            float f10 = x2 + pointF.x;
                            float f11 = y5 + pointF.y;
                            int i10 = vVar2.e;
                            if (i10 == 9) {
                                float centerX = f10 - a6.centerX();
                                float centerY = f11 - a6.centerY();
                                float f12 = a6.left + centerX;
                                if (f12 >= 0.0f) {
                                    float f13 = a6.right + centerX;
                                    if (f13 <= i8) {
                                        if (f12 >= rectF.left) {
                                        }
                                    }
                                }
                                centerX /= 1.05f;
                                pointF.x -= centerX / 2.0f;
                                float f14 = a6.top + centerY;
                                if (f14 >= 0.0f) {
                                    float f15 = a6.bottom + centerY;
                                    if (f15 <= i9) {
                                        if (f14 >= rectF.top) {
                                        }
                                    }
                                }
                                centerY /= 1.05f;
                                pointF.y -= centerY / 2.0f;
                                a6.offset(centerX, centerY);
                                float f16 = a6.left;
                                float f17 = rectF.left;
                                if (f16 < f17 + f8) {
                                    a6.offset(f17 - f16, 0.0f);
                                }
                                float f18 = a6.top;
                                float f19 = rectF.top;
                                if (f18 < f19 + f8) {
                                    a6.offset(0.0f, f19 - f18);
                                }
                                float f20 = a6.right;
                                float f21 = rectF.right;
                                if (f20 > f21 - f8) {
                                    a6.offset(f21 - f20, 0.0f);
                                }
                                float f22 = a6.bottom;
                                float f23 = rectF.bottom;
                                if (f22 > f23 - f8) {
                                    a6.offset(0.0f, f23 - f22);
                                }
                            } else if (z8) {
                                switch (u.f.a(i10)) {
                                    case 0:
                                        if ((a6.right - f10) / (a6.bottom - f11) < f9) {
                                            vVar2.e(a6, f11, rectF, f8, f9, true, false);
                                            a6.left = a6.right - (a6.height() * f9);
                                            break;
                                        } else {
                                            vVar2.b(a6, f10, rectF, f8, f9, true, false);
                                            a6.top = a6.bottom - (a6.width() / f9);
                                            break;
                                        }
                                    case 1:
                                        if ((f10 - a6.left) / (a6.bottom - f11) < f9) {
                                            vVar2.e(a6, f11, rectF, f8, f9, false, true);
                                            a6.right = (a6.height() * f9) + a6.left;
                                            break;
                                        } else {
                                            vVar2.d(a6, f10, rectF, i8, f8, f9, true, false);
                                            a6.top = a6.bottom - (a6.width() / f9);
                                            break;
                                        }
                                    case 2:
                                        if ((a6.right - f10) / (f11 - a6.top) < f9) {
                                            vVar2.a(a6, f11, rectF, i9, f8, f9, true, false);
                                            a6.left = a6.right - (a6.height() * f9);
                                            break;
                                        } else {
                                            vVar2.b(a6, f10, rectF, f8, f9, false, true);
                                            a6.bottom = (a6.width() / f9) + a6.top;
                                            break;
                                        }
                                    case 3:
                                        if ((f10 - a6.left) / (f11 - a6.top) < f9) {
                                            vVar2.a(a6, f11, rectF, i9, f8, f9, false, true);
                                            a6.right = (a6.height() * f9) + a6.left;
                                            break;
                                        } else {
                                            vVar2.d(a6, f10, rectF, i8, f8, f9, false, true);
                                            a6.bottom = (a6.width() / f9) + a6.top;
                                            break;
                                        }
                                    case 4:
                                        vVar2.b(a6, f10, rectF, f8, f9, true, true);
                                        v.f(a6, rectF, f9);
                                        break;
                                    case 5:
                                        vVar2.e(a6, f11, rectF, f8, f9, true, true);
                                        v.c(a6, rectF, f9);
                                        break;
                                    case 6:
                                        vVar2.d(a6, f10, rectF, i8, f8, f9, true, true);
                                        v.f(a6, rectF, f9);
                                        break;
                                    case 7:
                                        vVar2.a(a6, f11, rectF, i9, f8, f9, true, true);
                                        v.c(a6, rectF, f9);
                                        break;
                                }
                            } else {
                                switch (u.f.a(i10)) {
                                    case 0:
                                        vVar2.e(a6, f11, rectF, f8, 0.0f, false, false);
                                        vVar2.b(a6, f10, rectF, f8, 0.0f, false, false);
                                        break;
                                    case 1:
                                        vVar2.e(a6, f11, rectF, f8, 0.0f, false, false);
                                        vVar2.d(a6, f10, rectF, i8, f8, 0.0f, false, false);
                                        break;
                                    case 2:
                                        vVar2.a(a6, f11, rectF, i9, f8, 0.0f, false, false);
                                        vVar2.b(a6, f10, rectF, f8, 0.0f, false, false);
                                        break;
                                    case 3:
                                        vVar2.a(a6, f11, rectF, i9, f8, 0.0f, false, false);
                                        vVar2.d(a6, f10, rectF, i8, f8, 0.0f, false, false);
                                        break;
                                    case 4:
                                        vVar2.b(a6, f10, rectF, f8, 0.0f, false, false);
                                        break;
                                    case 5:
                                        vVar2.e(a6, f11, rectF, f8, 0.0f, false, false);
                                        break;
                                    case 6:
                                        vVar2.d(a6, f10, rectF, i8, f8, 0.0f, false, false);
                                        break;
                                    case 7:
                                        vVar2.a(a6, f11, rectF, i9, f8, 0.0f, false, false);
                                        break;
                                }
                            }
                            uVar.f1395a.set(a6);
                            z7 = true;
                            b(true);
                            invalidate();
                        } else {
                            z7 = true;
                        }
                        getParent().requestDisallowInterceptTouchEvent(z7);
                        return z7;
                    }
                }
                getParent().requestDisallowInterceptTouchEvent(false);
                if (this.f20142D != null) {
                    this.f20142D = null;
                    b(false);
                    invalidate();
                    return true;
                }
            } else {
                float x5 = motionEvent2.getX();
                float y6 = motionEvent2.getY();
                float f24 = this.f20140B;
                k kVar = this.f20148J;
                k kVar2 = k.f1385l;
                RectF rectF2 = uVar.f1395a;
                if (kVar == kVar2) {
                    float width = rectF2.width() / 6.0f;
                    float f25 = rectF2.left;
                    float f26 = f25 + width;
                    float f27 = (width * 5.0f) + f25;
                    float height = rectF2.height() / 6.0f;
                    float f28 = rectF2.top;
                    float f29 = f28 + height;
                    float f30 = (height * 5.0f) + f28;
                    if (x5 < f26) {
                        if (y6 < f29) {
                            i7 = 1;
                        } else if (y6 < f30) {
                            i7 = 5;
                        }
                    } else if (x5 < f27) {
                        if (y6 < f29) {
                            i7 = 6;
                        } else if (y6 < f30) {
                            i7 = 9;
                        } else {
                            i7 = 8;
                        }
                    } else if (y6 < f29) {
                        i7 = 2;
                    } else if (y6 < f30) {
                        i7 = 7;
                    } else {
                        i7 = 4;
                    }
                } else {
                    if (u.b(x5, y6, rectF2.left, rectF2.top, f24)) {
                        i6 = 1;
                    } else if (u.b(x5, y6, rectF2.right, rectF2.top, f24)) {
                        i6 = 2;
                    } else if (u.b(x5, y6, rectF2.left, rectF2.bottom, f24)) {
                        i6 = 3;
                    } else if (u.b(x5, y6, rectF2.right, rectF2.bottom, f24)) {
                        i6 = 4;
                    } else {
                        float f31 = rectF2.left;
                        float f32 = rectF2.top;
                        float f33 = rectF2.right;
                        float f34 = rectF2.bottom;
                        RectF rectF3 = uVar.f1395a;
                        if (x5 > f31 && x5 < f33 && y6 > f32 && y6 < f34) {
                            if (rectF3.width() >= 100.0f && rectF3.height() >= 100.0f) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                        float f35 = rectF2.left;
                        float f36 = rectF2.right;
                        float f37 = rectF2.top;
                        if (x5 > f35 && x5 < f36 && Math.abs(y6 - f37) <= f24) {
                            i6 = 6;
                        } else {
                            float f38 = rectF2.left;
                            float f39 = rectF2.right;
                            float f40 = rectF2.bottom;
                            if (x5 > f38 && x5 < f39 && Math.abs(y6 - f40) <= f24) {
                                i6 = 8;
                            } else {
                                float f41 = rectF2.left;
                                float f42 = rectF2.top;
                                float f43 = rectF2.bottom;
                                if (Math.abs(x5 - f41) <= f24 && y6 > f42 && y6 < f43) {
                                    i6 = 5;
                                } else {
                                    float f44 = rectF2.right;
                                    float f45 = rectF2.top;
                                    float f46 = rectF2.bottom;
                                    if (Math.abs(x5 - f44) <= f24 && y6 > f45 && y6 < f46) {
                                        i6 = 7;
                                    } else {
                                        float f47 = rectF2.left;
                                        float f48 = rectF2.top;
                                        float f49 = rectF2.right;
                                        float f50 = rectF2.bottom;
                                        if (x5 > f47 && x5 < f49 && y6 > f48 && y6 < f50) {
                                            if (rectF3.width() >= 100.0f && rectF3.height() >= 100.0f) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                        }
                                        i6 = 0;
                                    }
                                }
                            }
                        }
                    }
                    i7 = i6;
                }
                if (i7 != 0) {
                    vVar = new v(i7, uVar, x5, y6);
                }
                this.f20142D = vVar;
                if (vVar != null) {
                    invalidate();
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public void setAspectRatioX(int i6) {
        if (i6 > 0) {
            if (this.f20144F != i6) {
                this.f20144F = i6;
                this.f20146H = i6 / this.f20145G;
                if (this.f20150L) {
                    f();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setAspectRatioY(int i6) {
        if (i6 > 0) {
            if (this.f20145G != i6) {
                this.f20145G = i6;
                this.f20146H = this.f20144F / i6;
                if (this.f20150L) {
                    f();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setCornerPercent(float f6) {
        this.f20151M = f6;
    }

    public void setCropShape(k kVar) {
        if (this.f20148J != kVar) {
            this.f20148J = kVar;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(s sVar) {
        this.f20155n = sVar;
    }

    public void setCropWindowRect(RectF rectF) {
        this.f20154m.f1395a.set(rectF);
    }

    public void setFixedAspectRatio(boolean z5) {
        if (this.f20143E != z5) {
            this.f20143E = z5;
            if (this.f20150L) {
                f();
                invalidate();
            }
        }
    }

    public void setGuidelines(l lVar) {
        if (this.f20147I != lVar) {
            this.f20147I = lVar;
            if (this.f20150L) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(G3.j jVar) {
        u uVar = this.f20154m;
        uVar.getClass();
        uVar.f1397c = jVar.f1344I;
        uVar.f1398d = jVar.f1345J;
        uVar.g = jVar.f1346K;
        uVar.f1400h = jVar.f1347L;
        uVar.f1401i = jVar.f1348M;
        uVar.f1402j = jVar.f1349N;
        setCornerPercent(jVar.f1369l);
        setCropShape(jVar.f1368k);
        setSnapRadius(jVar.f1370m);
        setGuidelines(jVar.f1372o);
        setFixedAspectRatio(jVar.f1380w);
        setAspectRatioX(jVar.f1381x);
        setAspectRatioY(jVar.f1382y);
        i(jVar.f1377t);
        this.f20140B = jVar.f1371n;
        this.f20139A = jVar.f1379v;
        this.f20157p = e(jVar.f1336A, jVar.f1383z);
        this.f20166y = jVar.f1338C;
        this.f20167z = jVar.f1339D;
        this.f20158q = e(jVar.f1340E, jVar.f1337B);
        this.f20159r = e(jVar.f1342G, jVar.f1341F);
        int i6 = jVar.f1343H;
        Paint paint = new Paint();
        paint.setColor(i6);
        this.f20160s = paint;
    }

    public void setInitialCropWindowRect(Rect rect) {
        if (rect == null) {
            rect = f.f1312a;
        }
        this.f20149K.set(rect);
        if (this.f20150L) {
            f();
            invalidate();
            b(false);
        }
    }

    public void setSnapRadius(float f6) {
        this.f20141C = f6;
    }
}
