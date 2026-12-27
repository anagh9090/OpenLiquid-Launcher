package I2;

import O.S;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import c0.C0225a;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import t2.AbstractC2127a;

/* renamed from: I2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0059c {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f1563A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f1564B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f1565C;

    /* renamed from: D, reason: collision with root package name */
    public Bitmap f1566D;

    /* renamed from: E, reason: collision with root package name */
    public float f1567E;

    /* renamed from: F, reason: collision with root package name */
    public float f1568F;

    /* renamed from: G, reason: collision with root package name */
    public float f1569G;

    /* renamed from: H, reason: collision with root package name */
    public float f1570H;

    /* renamed from: I, reason: collision with root package name */
    public float f1571I;

    /* renamed from: J, reason: collision with root package name */
    public int[] f1572J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f1573K;

    /* renamed from: L, reason: collision with root package name */
    public final TextPaint f1574L;

    /* renamed from: M, reason: collision with root package name */
    public final TextPaint f1575M;

    /* renamed from: N, reason: collision with root package name */
    public LinearInterpolator f1576N;

    /* renamed from: O, reason: collision with root package name */
    public LinearInterpolator f1577O;

    /* renamed from: P, reason: collision with root package name */
    public float f1578P;

    /* renamed from: Q, reason: collision with root package name */
    public float f1579Q;

    /* renamed from: R, reason: collision with root package name */
    public float f1580R;

    /* renamed from: S, reason: collision with root package name */
    public ColorStateList f1581S;

    /* renamed from: T, reason: collision with root package name */
    public float f1582T;

    /* renamed from: U, reason: collision with root package name */
    public float f1583U;

    /* renamed from: V, reason: collision with root package name */
    public float f1584V;

    /* renamed from: W, reason: collision with root package name */
    public StaticLayout f1585W;

    /* renamed from: X, reason: collision with root package name */
    public float f1586X;

    /* renamed from: Y, reason: collision with root package name */
    public CharSequence f1587Y;

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f1589a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1590b;

    /* renamed from: c, reason: collision with root package name */
    public float f1591c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f1592d;
    public final Rect e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f1593f;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f1597k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f1598l;

    /* renamed from: m, reason: collision with root package name */
    public float f1599m;

    /* renamed from: n, reason: collision with root package name */
    public float f1600n;

    /* renamed from: o, reason: collision with root package name */
    public float f1601o;

    /* renamed from: p, reason: collision with root package name */
    public float f1602p;

    /* renamed from: q, reason: collision with root package name */
    public float f1603q;

    /* renamed from: r, reason: collision with root package name */
    public float f1604r;

    /* renamed from: s, reason: collision with root package name */
    public Typeface f1605s;

    /* renamed from: t, reason: collision with root package name */
    public Typeface f1606t;

    /* renamed from: u, reason: collision with root package name */
    public Typeface f1607u;

    /* renamed from: v, reason: collision with root package name */
    public Typeface f1608v;

    /* renamed from: w, reason: collision with root package name */
    public Typeface f1609w;

    /* renamed from: x, reason: collision with root package name */
    public Typeface f1610x;

    /* renamed from: y, reason: collision with root package name */
    public Typeface f1611y;

    /* renamed from: z, reason: collision with root package name */
    public M2.a f1612z;
    public int g = 16;

    /* renamed from: h, reason: collision with root package name */
    public int f1594h = 16;

    /* renamed from: i, reason: collision with root package name */
    public float f1595i = 15.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f1596j = 15.0f;

    /* renamed from: Z, reason: collision with root package name */
    public final int f1588Z = y.f1667l;

    public C0059c(TextInputLayout textInputLayout) {
        this.f1589a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f1574L = textPaint;
        this.f1575M = new TextPaint(textPaint);
        this.e = new Rect();
        this.f1592d = new Rect();
        this.f1593f = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(int i6, float f6, int i7) {
        float f7 = 1.0f - f6;
        return Color.argb(Math.round((Color.alpha(i7) * f6) + (Color.alpha(i6) * f7)), Math.round((Color.red(i7) * f6) + (Color.red(i6) * f7)), Math.round((Color.green(i7) * f6) + (Color.green(i6) * f7)), Math.round((Color.blue(i7) * f6) + (Color.blue(i6) * f7)));
    }

    public static float f(float f6, float f7, float f8, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f8 = timeInterpolator.getInterpolation(f8);
        }
        return AbstractC2127a.a(f6, f7, f8);
    }

    public final boolean b(CharSequence charSequence) {
        M.f fVar;
        WeakHashMap weakHashMap = S.f2213a;
        boolean z5 = true;
        if (this.f1589a.getLayoutDirection() != 1) {
            z5 = false;
        }
        if (z5) {
            fVar = M.g.f2093d;
        } else {
            fVar = M.g.f2092c;
        }
        return fVar.b(charSequence, charSequence.length());
    }

    public final void c(float f6, boolean z5) {
        boolean z6;
        boolean z7;
        float f7;
        float f8;
        boolean z8;
        boolean z9;
        StaticLayout staticLayout;
        boolean z10;
        boolean z11;
        if (this.f1563A != null) {
            float width = this.e.width();
            float width2 = this.f1592d.width();
            if (Math.abs(f6 - 1.0f) < 1.0E-5f) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                f7 = this.f1596j;
                f8 = this.f1582T;
                this.f1567E = 1.0f;
                Typeface typeface = this.f1611y;
                Typeface typeface2 = this.f1605s;
                if (typeface != typeface2) {
                    this.f1611y = typeface2;
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                float f9 = this.f1595i;
                float f10 = this.f1583U;
                Typeface typeface3 = this.f1611y;
                Typeface typeface4 = this.f1608v;
                if (typeface3 != typeface4) {
                    this.f1611y = typeface4;
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (Math.abs(f6 - 0.0f) < 1.0E-5f) {
                    this.f1567E = 1.0f;
                } else {
                    this.f1567E = f(this.f1595i, this.f1596j, f6, this.f1577O) / this.f1595i;
                }
                float f11 = this.f1596j / this.f1595i;
                float f12 = width2 * f11;
                if (z5 || f12 <= width) {
                    width = width2;
                } else {
                    width = Math.min(width / f11, width2);
                }
                f7 = f9;
                f8 = f10;
                z8 = z7;
            }
            if (width > 0.0f) {
                if (this.f1568F != f7) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f1584V != f8) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z10 && !z11 && !this.f1573K && !z8) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                this.f1568F = f7;
                this.f1584V = f8;
                this.f1573K = false;
            }
            if (this.f1564B == null || z8) {
                float f13 = this.f1568F;
                TextPaint textPaint = this.f1574L;
                textPaint.setTextSize(f13);
                textPaint.setTypeface(this.f1611y);
                textPaint.setLetterSpacing(this.f1584V);
                if (this.f1567E != 1.0f) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                textPaint.setLinearText(z9);
                boolean b2 = b(this.f1563A);
                this.f1565C = b2;
                try {
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    y yVar = new y(this.f1563A, textPaint, (int) width);
                    yVar.f1679k = TextUtils.TruncateAt.END;
                    yVar.f1678j = b2;
                    yVar.e = alignment;
                    yVar.f1677i = false;
                    yVar.f1675f = 1;
                    yVar.g = 1.0f;
                    yVar.f1676h = this.f1588Z;
                    staticLayout = yVar.a();
                } catch (x e) {
                    e.getCause().getMessage();
                    staticLayout = null;
                }
                staticLayout.getClass();
                this.f1585W = staticLayout;
                this.f1564B = staticLayout.getText();
            }
        }
    }

    public final float d() {
        TextPaint textPaint = this.f1575M;
        textPaint.setTextSize(this.f1596j);
        textPaint.setTypeface(this.f1605s);
        textPaint.setLetterSpacing(this.f1582T);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f1572J;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f1607u;
            if (typeface != null) {
                this.f1606t = c2.a.P(configuration, typeface);
            }
            Typeface typeface2 = this.f1610x;
            if (typeface2 != null) {
                this.f1609w = c2.a.P(configuration, typeface2);
            }
            Typeface typeface3 = this.f1606t;
            if (typeface3 == null) {
                typeface3 = this.f1607u;
            }
            this.f1605s = typeface3;
            Typeface typeface4 = this.f1609w;
            if (typeface4 == null) {
                typeface4 = this.f1610x;
            }
            this.f1608v = typeface4;
            i(true);
        }
    }

    public final void h() {
        boolean z5;
        Rect rect = this.e;
        if (rect.width() > 0 && rect.height() > 0) {
            Rect rect2 = this.f1592d;
            if (rect2.width() > 0 && rect2.height() > 0) {
                z5 = true;
                this.f1590b = z5;
            }
        }
        z5 = false;
        this.f1590b = z5;
    }

    public final void i(boolean z5) {
        float f6;
        float f7;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f1589a;
        if ((textInputLayout.getHeight() > 0 && textInputLayout.getWidth() > 0) || z5) {
            c(1.0f, z5);
            CharSequence charSequence = this.f1564B;
            TextPaint textPaint = this.f1574L;
            if (charSequence != null && (staticLayout = this.f1585W) != null) {
                this.f1587Y = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), TextUtils.TruncateAt.END);
            }
            CharSequence charSequence2 = this.f1587Y;
            if (charSequence2 != null) {
                this.f1586X = textPaint.measureText(charSequence2, 0, charSequence2.length());
            } else {
                this.f1586X = 0.0f;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f1594h, this.f1565C ? 1 : 0);
            int i6 = absoluteGravity & 112;
            Rect rect = this.e;
            if (i6 != 48) {
                if (i6 != 80) {
                    this.f1600n = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
                } else {
                    this.f1600n = textPaint.ascent() + rect.bottom;
                }
            } else {
                this.f1600n = rect.top;
            }
            int i7 = absoluteGravity & 8388615;
            if (i7 != 1) {
                if (i7 != 5) {
                    this.f1602p = rect.left;
                } else {
                    this.f1602p = rect.right - this.f1586X;
                }
            } else {
                this.f1602p = rect.centerX() - (this.f1586X / 2.0f);
            }
            c(0.0f, z5);
            StaticLayout staticLayout2 = this.f1585W;
            if (staticLayout2 != null) {
                f6 = staticLayout2.getHeight();
            } else {
                f6 = 0.0f;
            }
            CharSequence charSequence3 = this.f1564B;
            if (charSequence3 != null) {
                f7 = textPaint.measureText(charSequence3, 0, charSequence3.length());
            } else {
                f7 = 0.0f;
            }
            StaticLayout staticLayout3 = this.f1585W;
            if (staticLayout3 != null) {
                staticLayout3.getLineCount();
            }
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.g, this.f1565C ? 1 : 0);
            int i8 = absoluteGravity2 & 112;
            Rect rect2 = this.f1592d;
            if (i8 != 48) {
                if (i8 != 80) {
                    this.f1599m = rect2.centerY() - (f6 / 2.0f);
                } else {
                    this.f1599m = textPaint.descent() + (rect2.bottom - f6);
                }
            } else {
                this.f1599m = rect2.top;
            }
            int i9 = absoluteGravity2 & 8388615;
            if (i9 != 1) {
                if (i9 != 5) {
                    this.f1601o = rect2.left;
                } else {
                    this.f1601o = rect2.right - f7;
                }
            } else {
                this.f1601o = rect2.centerX() - (f7 / 2.0f);
            }
            Bitmap bitmap = this.f1566D;
            if (bitmap != null) {
                bitmap.recycle();
                this.f1566D = null;
            }
            m(this.f1591c);
            float f8 = this.f1591c;
            float f9 = f(rect2.left, rect.left, f8, this.f1576N);
            RectF rectF = this.f1593f;
            rectF.left = f9;
            rectF.top = f(this.f1599m, this.f1600n, f8, this.f1576N);
            rectF.right = f(rect2.right, rect.right, f8, this.f1576N);
            rectF.bottom = f(rect2.bottom, rect.bottom, f8, this.f1576N);
            this.f1603q = f(this.f1601o, this.f1602p, f8, this.f1576N);
            this.f1604r = f(this.f1599m, this.f1600n, f8, this.f1576N);
            m(f8);
            C0225a c0225a = AbstractC2127a.f24108b;
            f(0.0f, 1.0f, 1.0f - f8, c0225a);
            WeakHashMap weakHashMap = S.f2213a;
            textInputLayout.postInvalidateOnAnimation();
            f(1.0f, 0.0f, f8, c0225a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f1598l;
            ColorStateList colorStateList2 = this.f1597k;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(e(colorStateList2), f8, e(this.f1598l)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f10 = this.f1582T;
            float f11 = this.f1583U;
            if (f10 != f11) {
                textPaint.setLetterSpacing(f(f11, f10, f8, c0225a));
            } else {
                textPaint.setLetterSpacing(f10);
            }
            this.f1569G = AbstractC2127a.a(0.0f, this.f1578P, f8);
            this.f1570H = AbstractC2127a.a(0.0f, this.f1579Q, f8);
            this.f1571I = AbstractC2127a.a(0.0f, this.f1580R, f8);
            textPaint.setShadowLayer(this.f1569G, this.f1570H, this.f1571I, a(0, f8, e(this.f1581S)));
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void j(ColorStateList colorStateList) {
        if (this.f1598l != colorStateList) {
            this.f1598l = colorStateList;
            i(false);
        }
    }

    public final boolean k(Typeface typeface) {
        M2.a aVar = this.f1612z;
        if (aVar != null) {
            aVar.f2103k = true;
        }
        if (this.f1607u != typeface) {
            this.f1607u = typeface;
            Typeface P5 = c2.a.P(this.f1589a.getContext().getResources().getConfiguration(), typeface);
            this.f1606t = P5;
            if (P5 == null) {
                P5 = this.f1607u;
            }
            this.f1605s = P5;
            return true;
        }
        return false;
    }

    public final void l(float f6) {
        if (f6 < 0.0f) {
            f6 = 0.0f;
        } else if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f6 != this.f1591c) {
            this.f1591c = f6;
            float f7 = this.f1592d.left;
            Rect rect = this.e;
            float f8 = f(f7, rect.left, f6, this.f1576N);
            RectF rectF = this.f1593f;
            rectF.left = f8;
            rectF.top = f(this.f1599m, this.f1600n, f6, this.f1576N);
            rectF.right = f(r2.right, rect.right, f6, this.f1576N);
            rectF.bottom = f(r2.bottom, rect.bottom, f6, this.f1576N);
            this.f1603q = f(this.f1601o, this.f1602p, f6, this.f1576N);
            this.f1604r = f(this.f1599m, this.f1600n, f6, this.f1576N);
            m(f6);
            C0225a c0225a = AbstractC2127a.f24108b;
            f(0.0f, 1.0f, 1.0f - f6, c0225a);
            WeakHashMap weakHashMap = S.f2213a;
            TextInputLayout textInputLayout = this.f1589a;
            textInputLayout.postInvalidateOnAnimation();
            f(1.0f, 0.0f, f6, c0225a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f1598l;
            ColorStateList colorStateList2 = this.f1597k;
            TextPaint textPaint = this.f1574L;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(e(colorStateList2), f6, e(this.f1598l)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f9 = this.f1582T;
            float f10 = this.f1583U;
            if (f9 != f10) {
                textPaint.setLetterSpacing(f(f10, f9, f6, c0225a));
            } else {
                textPaint.setLetterSpacing(f9);
            }
            this.f1569G = AbstractC2127a.a(0.0f, this.f1578P, f6);
            this.f1570H = AbstractC2127a.a(0.0f, this.f1579Q, f6);
            this.f1571I = AbstractC2127a.a(0.0f, this.f1580R, f6);
            textPaint.setShadowLayer(this.f1569G, this.f1570H, this.f1571I, a(0, f6, e(this.f1581S)));
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void m(float f6) {
        c(f6, false);
        WeakHashMap weakHashMap = S.f2213a;
        this.f1589a.postInvalidateOnAnimation();
    }

    public final void n(Typeface typeface) {
        boolean z5;
        boolean k5 = k(typeface);
        if (this.f1610x != typeface) {
            this.f1610x = typeface;
            Typeface P5 = c2.a.P(this.f1589a.getContext().getResources().getConfiguration(), typeface);
            this.f1609w = P5;
            if (P5 == null) {
                P5 = this.f1610x;
            }
            this.f1608v = P5;
            z5 = true;
        } else {
            z5 = false;
        }
        if (!k5 && !z5) {
            return;
        }
        i(false);
    }
}
