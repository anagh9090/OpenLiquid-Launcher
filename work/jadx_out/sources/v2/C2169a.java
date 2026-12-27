package v2;

import I2.A;
import I2.C;
import I2.z;
import M2.d;
import O.S;
import P2.g;
import P2.j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* renamed from: v2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2169a extends Drawable implements z {

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f24349k;

    /* renamed from: l, reason: collision with root package name */
    public final g f24350l;

    /* renamed from: m, reason: collision with root package name */
    public final A f24351m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f24352n;

    /* renamed from: o, reason: collision with root package name */
    public final c f24353o;

    /* renamed from: p, reason: collision with root package name */
    public float f24354p;

    /* renamed from: q, reason: collision with root package name */
    public float f24355q;

    /* renamed from: r, reason: collision with root package name */
    public final int f24356r;

    /* renamed from: s, reason: collision with root package name */
    public float f24357s;

    /* renamed from: t, reason: collision with root package name */
    public float f24358t;

    /* renamed from: u, reason: collision with root package name */
    public float f24359u;

    /* renamed from: v, reason: collision with root package name */
    public WeakReference f24360v;

    /* renamed from: w, reason: collision with root package name */
    public WeakReference f24361w;

    public C2169a(Context context) {
        FrameLayout frameLayout;
        d dVar;
        Context context2;
        WeakReference weakReference = new WeakReference(context);
        this.f24349k = weakReference;
        C.c(context, C.f1549b, "Theme.MaterialComponents");
        this.f24352n = new Rect();
        g gVar = new g();
        this.f24350l = gVar;
        A a6 = new A(this);
        this.f24351m = a6;
        TextPaint textPaint = a6.f1543a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        Context context3 = (Context) weakReference.get();
        if (context3 != null && a6.f1547f != (dVar = new d(context3, R.style.TextAppearance_MaterialComponents_Badge)) && (context2 = (Context) weakReference.get()) != null) {
            a6.b(dVar, context2);
            f();
        }
        c cVar = new c(context);
        this.f24353o = cVar;
        C2170b c2170b = cVar.f24381b;
        this.f24356r = ((int) Math.pow(10.0d, c2170b.f24369p - 1.0d)) - 1;
        a6.f1546d = true;
        f();
        invalidateSelf();
        a6.f1546d = true;
        f();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(c2170b.f24365l.intValue());
        if (gVar.f2426k.f2406c != valueOf) {
            gVar.k(valueOf);
            invalidateSelf();
        }
        textPaint.setColor(c2170b.f24366m.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f24360v;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f24360v.get();
            WeakReference weakReference3 = this.f24361w;
            if (weakReference3 != null) {
                frameLayout = (FrameLayout) weakReference3.get();
            } else {
                frameLayout = null;
            }
            e(view, frameLayout);
        }
        f();
        setVisible(c2170b.f24375v.booleanValue(), false);
    }

    @Override // I2.z
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        int c6 = c();
        int i6 = this.f24356r;
        c cVar = this.f24353o;
        if (c6 <= i6) {
            return NumberFormat.getInstance(cVar.f24381b.f24370q).format(c());
        }
        Context context = (Context) this.f24349k.get();
        if (context == null) {
            return "";
        }
        return String.format(cVar.f24381b.f24370q, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i6), "+");
    }

    public final int c() {
        if (d()) {
            return this.f24353o.f24381b.f24368o;
        }
        return 0;
    }

    public final boolean d() {
        if (this.f24353o.f24381b.f24368o != -1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f24350l.draw(canvas);
            if (d()) {
                Rect rect = new Rect();
                String b2 = b();
                A a6 = this.f24351m;
                a6.f1543a.getTextBounds(b2, 0, b2.length(), rect);
                canvas.drawText(b2, this.f24354p, this.f24355q + (rect.height() / 2), a6.f1543a);
            }
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.f24360v = new WeakReference(view);
        this.f24361w = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        View view;
        int intValue;
        int i6;
        int intValue2;
        float f6;
        float f7;
        Context context = (Context) this.f24349k.get();
        WeakReference weakReference = this.f24360v;
        FrameLayout frameLayout = null;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (context != null && view != null) {
            Rect rect = new Rect();
            Rect rect2 = this.f24352n;
            rect.set(rect2);
            Rect rect3 = new Rect();
            view.getDrawingRect(rect3);
            WeakReference weakReference2 = this.f24361w;
            if (weakReference2 != null) {
                frameLayout = (FrameLayout) weakReference2.get();
            }
            if (frameLayout != null) {
                frameLayout.offsetDescendantRectToMyCoords(view, rect3);
            }
            boolean d6 = d();
            c cVar = this.f24353o;
            if (d6) {
                intValue = cVar.f24381b.f24379z.intValue();
            } else {
                intValue = cVar.f24381b.f24377x.intValue();
            }
            int intValue3 = cVar.f24381b.f24363B.intValue() + intValue;
            C2170b c2170b = cVar.f24381b;
            int intValue4 = c2170b.f24374u.intValue();
            if (intValue4 != 8388691 && intValue4 != 8388693) {
                this.f24355q = rect3.top + intValue3;
            } else {
                this.f24355q = rect3.bottom - intValue3;
            }
            int c6 = c();
            float f8 = cVar.f24383d;
            if (c6 <= 9) {
                if (!d()) {
                    f8 = cVar.f24382c;
                }
                this.f24357s = f8;
                this.f24359u = f8;
                this.f24358t = f8;
            } else {
                this.f24357s = f8;
                this.f24359u = f8;
                this.f24358t = (this.f24351m.a(b()) / 2.0f) + cVar.e;
            }
            Resources resources = context.getResources();
            if (d()) {
                i6 = R.dimen.mtrl_badge_text_horizontal_edge_offset;
            } else {
                i6 = R.dimen.mtrl_badge_horizontal_edge_offset;
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(i6);
            if (d()) {
                intValue2 = c2170b.f24378y.intValue();
            } else {
                intValue2 = c2170b.f24376w.intValue();
            }
            int intValue5 = c2170b.f24362A.intValue() + intValue2;
            int intValue6 = c2170b.f24374u.intValue();
            if (intValue6 != 8388659 && intValue6 != 8388691) {
                WeakHashMap weakHashMap = S.f2213a;
                if (view.getLayoutDirection() == 0) {
                    f7 = ((rect3.right + this.f24358t) - dimensionPixelSize) - intValue5;
                } else {
                    f7 = (rect3.left - this.f24358t) + dimensionPixelSize + intValue5;
                }
                this.f24354p = f7;
            } else {
                WeakHashMap weakHashMap2 = S.f2213a;
                if (view.getLayoutDirection() == 0) {
                    f6 = (rect3.left - this.f24358t) + dimensionPixelSize + intValue5;
                } else {
                    f6 = ((rect3.right + this.f24358t) - dimensionPixelSize) - intValue5;
                }
                this.f24354p = f6;
            }
            float f9 = this.f24354p;
            float f10 = this.f24355q;
            float f11 = this.f24358t;
            float f12 = this.f24359u;
            rect2.set((int) (f9 - f11), (int) (f10 - f12), (int) (f9 + f11), (int) (f10 + f12));
            float f13 = this.f24357s;
            g gVar = this.f24350l;
            j e = gVar.f2426k.f2404a.e();
            e.e = new P2.a(f13);
            e.f2447f = new P2.a(f13);
            e.g = new P2.a(f13);
            e.f2448h = new P2.a(f13);
            gVar.setShapeAppearanceModel(e.a());
            if (!rect.equals(rect2)) {
                gVar.setBounds(rect2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f24353o.f24381b.f24367n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f24352n.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f24352n.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, I2.z
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        c cVar = this.f24353o;
        cVar.f24380a.f24367n = i6;
        cVar.f24381b.f24367n = i6;
        this.f24351m.f1543a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
