package H2;

import B0.C0001b;
import P2.v;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import c0.C0225a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import t2.AbstractC2127a;
import t2.C2129c;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public P2.k f1478a;

    /* renamed from: b, reason: collision with root package name */
    public P2.g f1479b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f1480c;

    /* renamed from: d, reason: collision with root package name */
    public a f1481d;
    public LayerDrawable e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1482f;

    /* renamed from: h, reason: collision with root package name */
    public float f1483h;

    /* renamed from: i, reason: collision with root package name */
    public float f1484i;

    /* renamed from: j, reason: collision with root package name */
    public float f1485j;

    /* renamed from: k, reason: collision with root package name */
    public int f1486k;

    /* renamed from: l, reason: collision with root package name */
    public Animator f1487l;

    /* renamed from: m, reason: collision with root package name */
    public C2129c f1488m;

    /* renamed from: n, reason: collision with root package name */
    public C2129c f1489n;

    /* renamed from: o, reason: collision with root package name */
    public float f1490o;

    /* renamed from: q, reason: collision with root package name */
    public int f1492q;

    /* renamed from: s, reason: collision with root package name */
    public final FloatingActionButton f1494s;

    /* renamed from: t, reason: collision with root package name */
    public final f5.h f1495t;

    /* renamed from: y, reason: collision with root package name */
    public B.g f1500y;

    /* renamed from: z, reason: collision with root package name */
    public static final C0225a f1477z = AbstractC2127a.f24109c;

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f1471A = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f1472B = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f1473C = {R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f1474D = {R.attr.state_hovered, R.attr.state_enabled};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f1475E = {R.attr.state_enabled};

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f1476F = new int[0];
    public boolean g = true;

    /* renamed from: p, reason: collision with root package name */
    public float f1491p = 1.0f;

    /* renamed from: r, reason: collision with root package name */
    public int f1493r = 0;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f1496u = new Rect();

    /* renamed from: v, reason: collision with root package name */
    public final RectF f1497v = new RectF();

    /* renamed from: w, reason: collision with root package name */
    public final RectF f1498w = new RectF();

    /* renamed from: x, reason: collision with root package name */
    public final Matrix f1499x = new Matrix();

    public i(FloatingActionButton floatingActionButton, f5.h hVar) {
        this.f1494s = floatingActionButton;
        this.f1495t = hVar;
        g2.e eVar = new g2.e(1);
        k kVar = (k) this;
        eVar.k(f1471A, d(new g(kVar, 1)));
        eVar.k(f1472B, d(new g(kVar, 0)));
        eVar.k(f1473C, d(new g(kVar, 0)));
        eVar.k(f1474D, d(new g(kVar, 0)));
        eVar.k(f1475E, d(new g(kVar, 2)));
        eVar.k(f1476F, d(new h(kVar)));
        this.f1490o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f1477z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f6, Matrix matrix) {
        matrix.reset();
        if (this.f1494s.getDrawable() != null && this.f1492q != 0) {
            RectF rectF = this.f1497v;
            RectF rectF2 = this.f1498w;
            rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
            float f7 = this.f1492q;
            rectF2.set(0.0f, 0.0f, f7, f7);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f8 = this.f1492q / 2.0f;
            matrix.postScale(f6, f6, f8, f8);
        }
    }

    public final AnimatorSet b(C2129c c2129c, float f6, float f7, float f8) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        int i6 = 1;
        float[] fArr = {f6};
        FloatingActionButton floatingActionButton = this.f1494s;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        c2129c.d("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f7);
        c2129c.d("scale").a(ofFloat2);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 == 26) {
            C0.f fVar = new C0.f(i6);
            fVar.f676b = new FloatEvaluator();
            ofFloat2.setEvaluator(fVar);
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f7);
        c2129c.d("scale").a(ofFloat3);
        if (i7 == 26) {
            C0.f fVar2 = new C0.f(i6);
            fVar2.f676b = new FloatEvaluator();
            ofFloat3.setEvaluator(fVar2);
        }
        arrayList.add(ofFloat3);
        Matrix matrix = this.f1499x;
        a(f8, matrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new C0001b(), new d(this), new Matrix(matrix));
        c2129c.d("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        com.bumptech.glide.d.L(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f6, float f7, float f8) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f1494s;
        ofFloat.addUpdateListener(new e(this, floatingActionButton.getAlpha(), f6, floatingActionButton.getScaleX(), f7, floatingActionButton.getScaleY(), this.f1491p, f8, new Matrix(this.f1499x)));
        arrayList.add(ofFloat);
        com.bumptech.glide.d.L(animatorSet, arrayList);
        Context context = floatingActionButton.getContext();
        int integer = floatingActionButton.getContext().getResources().getInteger(com.google.android.renderscript.R.integer.material_motion_duration_long_1);
        TypedValue K5 = e2.e.K(context, com.google.android.renderscript.R.attr.motionDurationLong1);
        if (K5 != null && K5.type == 16) {
            integer = K5.data;
        }
        animatorSet.setDuration(integer);
        Context context2 = floatingActionButton.getContext();
        TimeInterpolator timeInterpolator = AbstractC2127a.f24108b;
        TypedValue typedValue = new TypedValue();
        if (context2.getTheme().resolveAttribute(com.google.android.renderscript.R.attr.motionEasingStandard, typedValue, true)) {
            if (typedValue.type == 3) {
                String valueOf = String.valueOf(typedValue.string);
                if (android.support.v4.media.session.i.q(valueOf, "cubic-bezier")) {
                    String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
                    if (split.length == 4) {
                        timeInterpolator = new PathInterpolator(android.support.v4.media.session.i.m(0, split), android.support.v4.media.session.i.m(1, split), android.support.v4.media.session.i.m(2, split), android.support.v4.media.session.i.m(3, split));
                    } else {
                        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
                    }
                } else if (android.support.v4.media.session.i.q(valueOf, "path")) {
                    timeInterpolator = new PathInterpolator(com.bumptech.glide.d.m(valueOf.substring(5, valueOf.length() - 1)));
                } else {
                    throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
                }
            } else {
                throw new IllegalArgumentException("Motion easing theme attribute must be a string");
            }
        }
        animatorSet.setInterpolator(timeInterpolator);
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        int i6;
        float f6;
        if (this.f1482f) {
            i6 = (this.f1486k - this.f1494s.getSizeDimension()) / 2;
        } else {
            i6 = 0;
        }
        if (this.g) {
            f6 = e() + this.f1485j;
        } else {
            f6 = 0.0f;
        }
        int max = Math.max(i6, (int) Math.ceil(f6));
        int max2 = Math.max(i6, (int) Math.ceil(f6 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f6, float f7, float f8);

    public void m(ColorStateList colorStateList) {
        Drawable drawable = this.f1480c;
        if (drawable != null) {
            drawable.setTintList(N2.c.a(colorStateList));
        }
    }

    public final void n(P2.k kVar) {
        this.f1478a = kVar;
        P2.g gVar = this.f1479b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f1480c;
        if (obj instanceof v) {
            ((v) obj).setShapeAppearanceModel(kVar);
        }
        a aVar = this.f1481d;
        if (aVar != null) {
            aVar.f1447o = kVar;
            aVar.invalidateSelf();
        }
    }

    public abstract boolean o();

    public abstract void p();

    public final void q() {
        Rect rect = this.f1496u;
        f(rect);
        com.bumptech.glide.d.j(this.e, "Didn't initialize content background");
        boolean o5 = o();
        f5.h hVar = this.f1495t;
        if (o5) {
            FloatingActionButton.b((FloatingActionButton) hVar.f21401l, new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.e;
            if (layerDrawable != null) {
                FloatingActionButton.b((FloatingActionButton) hVar.f21401l, layerDrawable);
            } else {
                hVar.getClass();
            }
        }
        int i6 = rect.left;
        int i7 = rect.top;
        int i8 = rect.right;
        int i9 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) hVar.f21401l;
        floatingActionButton.f16256v.set(i6, i7, i8, i9);
        int i10 = floatingActionButton.f16253s;
        floatingActionButton.setPadding(i6 + i10, i7 + i10, i8 + i10, i9 + i10);
    }

    public final void l() {
    }
}
