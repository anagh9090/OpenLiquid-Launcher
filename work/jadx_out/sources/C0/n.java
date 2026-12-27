package C0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: p, reason: collision with root package name */
    public static final Matrix f700p = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final Path f701a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f702b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f703c;

    /* renamed from: d, reason: collision with root package name */
    public Paint f704d;
    public Paint e;

    /* renamed from: f, reason: collision with root package name */
    public PathMeasure f705f;
    public final k g;

    /* renamed from: h, reason: collision with root package name */
    public float f706h;

    /* renamed from: i, reason: collision with root package name */
    public float f707i;

    /* renamed from: j, reason: collision with root package name */
    public float f708j;

    /* renamed from: k, reason: collision with root package name */
    public float f709k;

    /* renamed from: l, reason: collision with root package name */
    public int f710l;

    /* renamed from: m, reason: collision with root package name */
    public String f711m;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f712n;

    /* renamed from: o, reason: collision with root package name */
    public final C2039e f713o;

    /* JADX WARN: Type inference failed for: r0v4, types: [r.e, r.j] */
    public n() {
        this.f703c = new Matrix();
        this.f706h = 0.0f;
        this.f707i = 0.0f;
        this.f708j = 0.0f;
        this.f709k = 0.0f;
        this.f710l = 255;
        this.f711m = null;
        this.f712n = null;
        this.f713o = new C2044j(0);
        this.g = new k();
        this.f701a = new Path();
        this.f702b = new Path();
    }

    public final void a(k kVar, Matrix matrix, Canvas canvas, int i6, int i7) {
        float f6;
        float f7;
        boolean z5;
        int i8;
        float f8;
        Path.FillType fillType;
        Path.FillType fillType2;
        k kVar2 = kVar;
        char c6 = 1;
        kVar2.f688a.set(matrix);
        Matrix matrix2 = kVar2.f695j;
        Matrix matrix3 = kVar2.f688a;
        matrix3.preConcat(matrix2);
        canvas.save();
        char c7 = 0;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = kVar2.f689b;
            if (i9 < arrayList.size()) {
                l lVar = (l) arrayList.get(i9);
                if (lVar instanceof k) {
                    a((k) lVar, matrix3, canvas, i6, i7);
                } else if (lVar instanceof m) {
                    m mVar = (m) lVar;
                    float f9 = i6 / this.f708j;
                    float f10 = i7 / this.f709k;
                    float min = Math.min(f9, f10);
                    Matrix matrix4 = this.f703c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f9, f10);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float hypot = (float) Math.hypot(fArr[c7], fArr[c6]);
                    float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f11 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float max = Math.max(hypot, hypot2);
                    if (max > 0.0f) {
                        f6 = Math.abs(f11) / max;
                    } else {
                        f6 = 0.0f;
                    }
                    if (f6 != 0.0f) {
                        mVar.getClass();
                        Path path = this.f701a;
                        path.reset();
                        H.d[] dVarArr = mVar.f697a;
                        if (dVarArr != null) {
                            com.bumptech.glide.d.K(dVarArr, path);
                        }
                        Path path2 = this.f702b;
                        path2.reset();
                        if (mVar instanceof i) {
                            if (mVar.f699c == 0) {
                                fillType2 = Path.FillType.WINDING;
                            } else {
                                fillType2 = Path.FillType.EVEN_ODD;
                            }
                            path2.setFillType(fillType2);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            j jVar = (j) mVar;
                            float f12 = jVar.f682i;
                            if (f12 != 0.0f || jVar.f683j != 1.0f) {
                                float f13 = jVar.f684k;
                                float f14 = (f12 + f13) % 1.0f;
                                float f15 = (jVar.f683j + f13) % 1.0f;
                                if (this.f705f == null) {
                                    this.f705f = new PathMeasure();
                                }
                                this.f705f.setPath(path, false);
                                float length = this.f705f.getLength();
                                float f16 = f14 * length;
                                float f17 = f15 * length;
                                path.reset();
                                if (f16 > f17) {
                                    this.f705f.getSegment(f16, length, path, true);
                                    f7 = 0.0f;
                                    this.f705f.getSegment(0.0f, f17, path, true);
                                } else {
                                    f7 = 0.0f;
                                    this.f705f.getSegment(f16, f17, path, true);
                                }
                                path.rLineTo(f7, f7);
                            }
                            path2.addPath(path, matrix4);
                            G.d dVar = jVar.f680f;
                            if (((Shader) dVar.f1219c) != null || dVar.f1218b != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                if (this.e == null) {
                                    i8 = 16777215;
                                    Paint paint = new Paint(1);
                                    this.e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i8 = 16777215;
                                }
                                Paint paint2 = this.e;
                                Shader shader = (Shader) dVar.f1219c;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(jVar.f681h * 255.0f));
                                    f8 = 255.0f;
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i10 = dVar.f1218b;
                                    float f18 = jVar.f681h;
                                    PorterDuff.Mode mode = q.f725t;
                                    f8 = 255.0f;
                                    paint2.setColor((i10 & i8) | (((int) (Color.alpha(i10) * f18)) << 24));
                                }
                                paint2.setColorFilter(null);
                                if (jVar.f699c == 0) {
                                    fillType = Path.FillType.WINDING;
                                } else {
                                    fillType = Path.FillType.EVEN_ODD;
                                }
                                path2.setFillType(fillType);
                                canvas.drawPath(path2, paint2);
                            } else {
                                i8 = 16777215;
                                f8 = 255.0f;
                            }
                            G.d dVar2 = jVar.f679d;
                            if (((Shader) dVar2.f1219c) != null || dVar2.f1218b != 0) {
                                if (this.f704d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f704d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f704d;
                                Paint.Join join = jVar.f686m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = jVar.f685l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(jVar.f687n);
                                Shader shader2 = (Shader) dVar2.f1219c;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(jVar.g * f8));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i11 = dVar2.f1218b;
                                    float f19 = jVar.g;
                                    PorterDuff.Mode mode2 = q.f725t;
                                    paint4.setColor((i11 & i8) | (((int) (Color.alpha(i11) * f19)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(jVar.e * min * f6);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                    i9++;
                    kVar2 = kVar;
                    c6 = 1;
                    c7 = 0;
                }
                i9++;
                kVar2 = kVar;
                c6 = 1;
                c7 = 0;
            } else {
                canvas.restore();
                return;
            }
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f710l;
    }

    public void setAlpha(float f6) {
        setRootAlpha((int) (f6 * 255.0f));
    }

    public void setRootAlpha(int i6) {
        this.f710l = i6;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [r.e, r.j] */
    public n(n nVar) {
        this.f703c = new Matrix();
        this.f706h = 0.0f;
        this.f707i = 0.0f;
        this.f708j = 0.0f;
        this.f709k = 0.0f;
        this.f710l = 255;
        this.f711m = null;
        this.f712n = null;
        ?? c2044j = new C2044j(0);
        this.f713o = c2044j;
        this.g = new k(nVar.g, c2044j);
        this.f701a = new Path(nVar.f701a);
        this.f702b = new Path(nVar.f702b);
        this.f706h = nVar.f706h;
        this.f707i = nVar.f707i;
        this.f708j = nVar.f708j;
        this.f709k = nVar.f709k;
        this.f710l = nVar.f710l;
        this.f711m = nVar.f711m;
        String str = nVar.f711m;
        if (str != null) {
            c2044j.put(str, this);
        }
        this.f712n = nVar.f712n;
    }
}
