package G3;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final float f1405a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1406b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1407c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1408d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final PointF f1409f;

    static {
        new Matrix();
    }

    public v(int i6, u uVar, float f6, float f7) {
        float f8;
        float f9;
        float f10;
        PointF pointF = new PointF();
        this.f1409f = pointF;
        this.e = i6;
        this.f1405a = Math.max(uVar.f1397c, uVar.g / uVar.f1403k);
        this.f1406b = Math.max(uVar.f1398d, uVar.f1400h / uVar.f1404l);
        this.f1407c = Math.min(uVar.e, uVar.f1401i / uVar.f1403k);
        this.f1408d = Math.min(uVar.f1399f, uVar.f1402j / uVar.f1404l);
        RectF a6 = uVar.a();
        float f11 = 0.0f;
        switch (u.f.a(i6)) {
            case 0:
                f11 = a6.left - f6;
                f8 = a6.top;
                f10 = f8 - f7;
                break;
            case 1:
                f11 = a6.right - f6;
                f8 = a6.top;
                f10 = f8 - f7;
                break;
            case 2:
                f11 = a6.left - f6;
                f8 = a6.bottom;
                f10 = f8 - f7;
                break;
            case 3:
                f11 = a6.right - f6;
                f8 = a6.bottom;
                f10 = f8 - f7;
                break;
            case 4:
                f9 = a6.left;
                f11 = f9 - f6;
                f10 = 0.0f;
                break;
            case 5:
                f8 = a6.top;
                f10 = f8 - f7;
                break;
            case 6:
                f9 = a6.right;
                f11 = f9 - f6;
                f10 = 0.0f;
                break;
            case 7:
                f8 = a6.bottom;
                f10 = f8 - f7;
                break;
            case 8:
                f11 = a6.centerX() - f6;
                f8 = a6.centerY();
                f10 = f8 - f7;
                break;
            default:
                f10 = 0.0f;
                break;
        }
        pointF.x = f11;
        pointF.y = f10;
    }

    public static void c(RectF rectF, RectF rectF2, float f6) {
        rectF.inset((rectF.width() - (rectF.height() * f6)) / 2.0f, 0.0f);
        float f7 = rectF.left;
        float f8 = rectF2.left;
        if (f7 < f8) {
            rectF.offset(f8 - f7, 0.0f);
        }
        float f9 = rectF.right;
        float f10 = rectF2.right;
        if (f9 > f10) {
            rectF.offset(f10 - f9, 0.0f);
        }
    }

    public static void f(RectF rectF, RectF rectF2, float f6) {
        rectF.inset(0.0f, (rectF.height() - (rectF.width() / f6)) / 2.0f);
        float f7 = rectF.top;
        float f8 = rectF2.top;
        if (f7 < f8) {
            rectF.offset(0.0f, f8 - f7);
        }
        float f9 = rectF.bottom;
        float f10 = rectF2.bottom;
        if (f9 > f10) {
            rectF.offset(0.0f, f10 - f9);
        }
    }

    public final void a(RectF rectF, float f6, RectF rectF2, int i6, float f7, float f8, boolean z5, boolean z6) {
        float f9 = i6;
        PointF pointF = this.f1409f;
        if (f6 > f9) {
            f6 = ((f6 - f9) / 1.05f) + f9;
            pointF.y -= (f6 - f9) / 1.1f;
        }
        float f10 = rectF2.bottom;
        if (f6 > f10) {
            pointF.y -= (f6 - f10) / 2.0f;
        }
        if (f10 - f6 < f7) {
            f6 = f10;
        }
        float f11 = rectF.top;
        float f12 = f6 - f11;
        float f13 = this.f1406b;
        if (f12 < f13) {
            f6 = f11 + f13;
        }
        float f14 = f6 - f11;
        float f15 = this.f1408d;
        if (f14 > f15) {
            f6 = f11 + f15;
        }
        if (f10 - f6 < f7) {
            f6 = f10;
        }
        if (f8 > 0.0f) {
            float f16 = (f6 - f11) * f8;
            float f17 = this.f1405a;
            if (f16 < f17) {
                f6 = Math.min(f10, (f17 / f8) + f11);
                f16 = (f6 - rectF.top) * f8;
            }
            float f18 = this.f1407c;
            if (f16 > f18) {
                f6 = Math.min(rectF2.bottom, (f18 / f8) + rectF.top);
                f16 = (f6 - rectF.top) * f8;
            }
            if (z5 && z6) {
                f6 = Math.min(f6, Math.min(rectF2.bottom, (rectF2.width() / f8) + rectF.top));
            } else {
                if (z5) {
                    float f19 = rectF.right;
                    float f20 = f19 - f16;
                    float f21 = rectF2.left;
                    if (f20 < f21) {
                        f6 = Math.min(rectF2.bottom, ((f19 - f21) / f8) + rectF.top);
                        f16 = (f6 - rectF.top) * f8;
                    }
                }
                if (z6) {
                    float f22 = rectF.left;
                    float f23 = f16 + f22;
                    float f24 = rectF2.right;
                    if (f23 > f24) {
                        f6 = Math.min(f6, Math.min(rectF2.bottom, ((f24 - f22) / f8) + rectF.top));
                    }
                }
            }
        }
        rectF.bottom = f6;
    }

    public final void b(RectF rectF, float f6, RectF rectF2, float f7, float f8, boolean z5, boolean z6) {
        PointF pointF = this.f1409f;
        if (f6 < 0.0f) {
            f6 /= 1.05f;
            pointF.x -= f6 / 1.1f;
        }
        float f9 = rectF2.left;
        if (f6 < f9) {
            pointF.x -= (f6 - f9) / 2.0f;
        }
        if (f6 - f9 < f7) {
            f6 = f9;
        }
        float f10 = rectF.right;
        float f11 = f10 - f6;
        float f12 = this.f1405a;
        if (f11 < f12) {
            f6 = f10 - f12;
        }
        float f13 = f10 - f6;
        float f14 = this.f1407c;
        if (f13 > f14) {
            f6 = f10 - f14;
        }
        if (f6 - f9 < f7) {
            f6 = f9;
        }
        if (f8 > 0.0f) {
            float f15 = (f10 - f6) / f8;
            float f16 = this.f1406b;
            if (f15 < f16) {
                f6 = Math.max(f9, f10 - (f16 * f8));
                f15 = (rectF.right - f6) / f8;
            }
            float f17 = this.f1408d;
            if (f15 > f17) {
                f6 = Math.max(rectF2.left, rectF.right - (f17 * f8));
                f15 = (rectF.right - f6) / f8;
            }
            if (z5 && z6) {
                f6 = Math.max(f6, Math.max(rectF2.left, rectF.right - (rectF2.height() * f8)));
            } else {
                if (z5) {
                    float f18 = rectF.bottom;
                    float f19 = f18 - f15;
                    float f20 = rectF2.top;
                    if (f19 < f20) {
                        f6 = Math.max(rectF2.left, rectF.right - ((f18 - f20) * f8));
                        f15 = (rectF.right - f6) / f8;
                    }
                }
                if (z6) {
                    float f21 = rectF.top;
                    float f22 = f15 + f21;
                    float f23 = rectF2.bottom;
                    if (f22 > f23) {
                        f6 = Math.max(f6, Math.max(rectF2.left, rectF.right - ((f23 - f21) * f8)));
                    }
                }
            }
        }
        rectF.left = f6;
    }

    public final void d(RectF rectF, float f6, RectF rectF2, int i6, float f7, float f8, boolean z5, boolean z6) {
        float f9 = i6;
        PointF pointF = this.f1409f;
        if (f6 > f9) {
            f6 = ((f6 - f9) / 1.05f) + f9;
            pointF.x -= (f6 - f9) / 1.1f;
        }
        float f10 = rectF2.right;
        if (f6 > f10) {
            pointF.x -= (f6 - f10) / 2.0f;
        }
        if (f10 - f6 < f7) {
            f6 = f10;
        }
        float f11 = rectF.left;
        float f12 = f6 - f11;
        float f13 = this.f1405a;
        if (f12 < f13) {
            f6 = f11 + f13;
        }
        float f14 = f6 - f11;
        float f15 = this.f1407c;
        if (f14 > f15) {
            f6 = f11 + f15;
        }
        if (f10 - f6 < f7) {
            f6 = f10;
        }
        if (f8 > 0.0f) {
            float f16 = (f6 - f11) / f8;
            float f17 = this.f1406b;
            if (f16 < f17) {
                f6 = Math.min(f10, (f17 * f8) + f11);
                f16 = (f6 - rectF.left) / f8;
            }
            float f18 = this.f1408d;
            if (f16 > f18) {
                f6 = Math.min(rectF2.right, (f18 * f8) + rectF.left);
                f16 = (f6 - rectF.left) / f8;
            }
            if (z5 && z6) {
                f6 = Math.min(f6, Math.min(rectF2.right, (rectF2.height() * f8) + rectF.left));
            } else {
                if (z5) {
                    float f19 = rectF.bottom;
                    float f20 = f19 - f16;
                    float f21 = rectF2.top;
                    if (f20 < f21) {
                        f6 = Math.min(rectF2.right, ((f19 - f21) * f8) + rectF.left);
                        f16 = (f6 - rectF.left) / f8;
                    }
                }
                if (z6) {
                    float f22 = rectF.top;
                    float f23 = f16 + f22;
                    float f24 = rectF2.bottom;
                    if (f23 > f24) {
                        f6 = Math.min(f6, Math.min(rectF2.right, ((f24 - f22) * f8) + rectF.left));
                    }
                }
            }
        }
        rectF.right = f6;
    }

    public final void e(RectF rectF, float f6, RectF rectF2, float f7, float f8, boolean z5, boolean z6) {
        PointF pointF = this.f1409f;
        if (f6 < 0.0f) {
            f6 /= 1.05f;
            pointF.y -= f6 / 1.1f;
        }
        float f9 = rectF2.top;
        if (f6 < f9) {
            pointF.y -= (f6 - f9) / 2.0f;
        }
        if (f6 - f9 < f7) {
            f6 = f9;
        }
        float f10 = rectF.bottom;
        float f11 = f10 - f6;
        float f12 = this.f1406b;
        if (f11 < f12) {
            f6 = f10 - f12;
        }
        float f13 = f10 - f6;
        float f14 = this.f1408d;
        if (f13 > f14) {
            f6 = f10 - f14;
        }
        if (f6 - f9 < f7) {
            f6 = f9;
        }
        if (f8 > 0.0f) {
            float f15 = (f10 - f6) * f8;
            float f16 = this.f1405a;
            if (f15 < f16) {
                f6 = Math.max(f9, f10 - (f16 / f8));
                f15 = (rectF.bottom - f6) * f8;
            }
            float f17 = this.f1407c;
            if (f15 > f17) {
                f6 = Math.max(rectF2.top, rectF.bottom - (f17 / f8));
                f15 = (rectF.bottom - f6) * f8;
            }
            if (z5 && z6) {
                f6 = Math.max(f6, Math.max(rectF2.top, rectF.bottom - (rectF2.width() / f8)));
            } else {
                if (z5) {
                    float f18 = rectF.right;
                    float f19 = f18 - f15;
                    float f20 = rectF2.left;
                    if (f19 < f20) {
                        f6 = Math.max(rectF2.top, rectF.bottom - ((f18 - f20) / f8));
                        f15 = (rectF.bottom - f6) * f8;
                    }
                }
                if (z6) {
                    float f21 = rectF.left;
                    float f22 = f15 + f21;
                    float f23 = rectF2.right;
                    if (f22 > f23) {
                        f6 = Math.max(f6, Math.max(rectF2.top, rectF.bottom - ((f23 - f21) / f8)));
                    }
                }
            }
        }
        rectF.top = f6;
    }
}
