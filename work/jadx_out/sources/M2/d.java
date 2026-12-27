package M2;

import G.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.support.v4.media.session.i;
import android.text.TextPaint;
import android.util.TypedValue;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f2110a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2111b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2112c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2113d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2114f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f2115h;

    /* renamed from: i, reason: collision with root package name */
    public final float f2116i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f2117j;

    /* renamed from: k, reason: collision with root package name */
    public float f2118k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2119l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2120m = false;

    /* renamed from: n, reason: collision with root package name */
    public Typeface f2121n;

    public d(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, AbstractC2111a.f24002F);
        this.f2118k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f2117j = e5.b.v(context, obtainStyledAttributes, 3);
        e5.b.v(context, obtainStyledAttributes, 4);
        e5.b.v(context, obtainStyledAttributes, 5);
        this.f2112c = obtainStyledAttributes.getInt(2, 0);
        this.f2113d = obtainStyledAttributes.getInt(1, 1);
        int i7 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f2119l = obtainStyledAttributes.getResourceId(i7, 0);
        this.f2111b = obtainStyledAttributes.getString(i7);
        obtainStyledAttributes.getBoolean(14, false);
        this.f2110a = e5.b.v(context, obtainStyledAttributes, 6);
        this.e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f2114f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i6, AbstractC2111a.f24024u);
        this.f2115h = obtainStyledAttributes2.hasValue(0);
        this.f2116i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f2121n;
        int i6 = this.f2112c;
        if (typeface == null && (str = this.f2111b) != null) {
            this.f2121n = Typeface.create(str, i6);
        }
        if (this.f2121n == null) {
            int i7 = this.f2113d;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        this.f2121n = Typeface.DEFAULT;
                    } else {
                        this.f2121n = Typeface.MONOSPACE;
                    }
                } else {
                    this.f2121n = Typeface.SERIF;
                }
            } else {
                this.f2121n = Typeface.SANS_SERIF;
            }
            this.f2121n = Typeface.create(this.f2121n, i6);
        }
    }

    public final Typeface b(Context context) {
        if (this.f2120m) {
            return this.f2121n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface b2 = n.b(context, this.f2119l);
                this.f2121n = b2;
                if (b2 != null) {
                    this.f2121n = Typeface.create(b2, this.f2112c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        a();
        this.f2120m = true;
        return this.f2121n;
    }

    public final void c(Context context, i iVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i6 = this.f2119l;
        if (i6 == 0) {
            this.f2120m = true;
        }
        if (this.f2120m) {
            iVar.y(this.f2121n, true);
            return;
        }
        try {
            b bVar = new b(this, iVar);
            ThreadLocal threadLocal = n.f1239a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                n.c(context, i6, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f2120m = true;
            iVar.x(1);
        } catch (Exception unused2) {
            this.f2120m = true;
            iVar.x(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typeface = null;
        int i6 = this.f2119l;
        if (i6 != 0) {
            ThreadLocal threadLocal = n.f1239a;
            if (!context.isRestricted()) {
                typeface = n.c(context, i6, new TypedValue(), 0, null, false, true);
            }
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public final void e(Context context, TextPaint textPaint, i iVar) {
        int i6;
        int i7;
        f(context, textPaint, iVar);
        ColorStateList colorStateList = this.f2117j;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i6 = -16777216;
        }
        textPaint.setColor(i6);
        ColorStateList colorStateList2 = this.f2110a;
        if (colorStateList2 != null) {
            i7 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i7 = 0;
        }
        textPaint.setShadowLayer(this.g, this.e, this.f2114f, i7);
    }

    public final void f(Context context, TextPaint textPaint, i iVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f2121n);
        c(context, new c(this, context, textPaint, iVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        boolean z5;
        float f6;
        Typeface P5 = c2.a.P(context.getResources().getConfiguration(), typeface);
        if (P5 != null) {
            typeface = P5;
        }
        textPaint.setTypeface(typeface);
        int i6 = (~typeface.getStyle()) & this.f2112c;
        if ((i6 & 1) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        textPaint.setFakeBoldText(z5);
        if ((i6 & 2) != 0) {
            f6 = -0.25f;
        } else {
            f6 = 0.0f;
        }
        textPaint.setTextSkewX(f6);
        textPaint.setTextSize(this.f2118k);
        if (this.f2115h) {
            textPaint.setLetterSpacing(this.f2116i);
        }
    }
}
