package T2;

import O.S;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class p extends q {
    public final k e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0118a f3242f;
    public final l g;

    /* renamed from: h, reason: collision with root package name */
    public final C0119b f3243h;

    /* renamed from: i, reason: collision with root package name */
    public final c f3244i;

    /* renamed from: j, reason: collision with root package name */
    public final m f3245j;

    /* renamed from: k, reason: collision with root package name */
    public final R0.f f3246k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3247l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3248m;

    /* renamed from: n, reason: collision with root package name */
    public long f3249n;

    /* renamed from: o, reason: collision with root package name */
    public StateListDrawable f3250o;

    /* renamed from: p, reason: collision with root package name */
    public P2.g f3251p;

    /* renamed from: q, reason: collision with root package name */
    public AccessibilityManager f3252q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f3253r;

    /* renamed from: s, reason: collision with root package name */
    public ValueAnimator f3254s;

    public p(TextInputLayout textInputLayout, int i6) {
        super(textInputLayout, i6);
        this.e = new k(this, 0);
        this.f3242f = new ViewOnFocusChangeListenerC0118a(1, this);
        this.g = new l(this, textInputLayout);
        this.f3243h = new C0119b(this, 1);
        this.f3244i = new c(this, 1);
        this.f3245j = new m(0, this);
        this.f3246k = new R0.f(17, this);
        this.f3247l = false;
        this.f3248m = false;
        this.f3249n = Long.MAX_VALUE;
    }

    public static void d(p pVar, AutoCompleteTextView autoCompleteTextView) {
        boolean z5;
        if (autoCompleteTextView == null) {
            pVar.getClass();
            return;
        }
        pVar.getClass();
        long currentTimeMillis = System.currentTimeMillis() - pVar.f3249n;
        if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            pVar.f3247l = false;
        }
        if (!pVar.f3247l) {
            pVar.i(!pVar.f3248m);
            if (pVar.f3248m) {
                autoCompleteTextView.requestFocus();
                autoCompleteTextView.showDropDown();
                return;
            } else {
                autoCompleteTextView.dismissDropDown();
                return;
            }
        }
        pVar.f3247l = false;
    }

    public static boolean h(EditText editText) {
        if (editText.getKeyListener() != null) {
            return true;
        }
        return false;
    }

    @Override // T2.q
    public final void a() {
        int i6 = 2;
        Context context = this.f3256b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        P2.g g = g(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        P2.g g5 = g(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f3251p = g;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f3250o = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, g);
        this.f3250o.addState(new int[0], g5);
        int i7 = this.f3258d;
        if (i7 == 0) {
            i7 = R.drawable.mtrl_dropdown_arrow;
        }
        TextInputLayout textInputLayout = this.f3255a;
        textInputLayout.setEndIconDrawable(i7);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new n(this));
        LinkedHashSet linkedHashSet = textInputLayout.f16398l0;
        C0119b c0119b = this.f3243h;
        linkedHashSet.add(c0119b);
        if (textInputLayout.f16403o != null) {
            c0119b.a(textInputLayout);
        }
        textInputLayout.f16406p0.add(this.f3244i);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = AbstractC2127a.f24107a;
        ofFloat.setInterpolator(linearInterpolator);
        ofFloat.setDuration(67);
        ofFloat.addUpdateListener(new I3.a(i6, this));
        this.f3254s = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(linearInterpolator);
        ofFloat2.setDuration(50);
        ofFloat2.addUpdateListener(new I3.a(i6, this));
        this.f3253r = ofFloat2;
        ofFloat2.addListener(new B0.l(5, this));
        this.f3252q = (AccessibilityManager) context.getSystemService("accessibility");
        textInputLayout.addOnAttachStateChangeListener(this.f3245j);
        f();
    }

    @Override // T2.q
    public final boolean b(int i6) {
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public final void e(AutoCompleteTextView autoCompleteTextView) {
        if (!h(autoCompleteTextView)) {
            TextInputLayout textInputLayout = this.f3255a;
            int boxBackgroundMode = textInputLayout.getBoxBackgroundMode();
            P2.g boxBackground = textInputLayout.getBoxBackground();
            int t5 = e5.b.t(R.attr.colorControlHighlight, autoCompleteTextView);
            int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
            if (boxBackgroundMode == 2) {
                int t6 = e5.b.t(R.attr.colorSurface, autoCompleteTextView);
                P2.g gVar = new P2.g(boxBackground.f2426k.f2404a);
                int C2 = e5.b.C(t5, 0.1f, t6);
                gVar.k(new ColorStateList(iArr, new int[]{C2, 0}));
                gVar.setTint(t6);
                ColorStateList colorStateList = new ColorStateList(iArr, new int[]{C2, t6});
                P2.g gVar2 = new P2.g(boxBackground.f2426k.f2404a);
                gVar2.setTint(-1);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                WeakHashMap weakHashMap = S.f2213a;
                autoCompleteTextView.setBackground(layerDrawable);
                return;
            }
            if (boxBackgroundMode == 1) {
                int boxBackgroundColor = textInputLayout.getBoxBackgroundColor();
                RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{e5.b.C(t5, 0.1f, boxBackgroundColor), boxBackgroundColor}), boxBackground, boxBackground);
                WeakHashMap weakHashMap2 = S.f2213a;
                autoCompleteTextView.setBackground(rippleDrawable);
            }
        }
    }

    public final void f() {
        TextInputLayout textInputLayout;
        if (this.f3252q != null && (textInputLayout = this.f3255a) != null) {
            WeakHashMap weakHashMap = S.f2213a;
            if (textInputLayout.isAttachedToWindow()) {
                this.f3252q.addTouchExplorationStateChangeListener(new P.b(this.f3246k));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, P2.k] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, e2.e] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, e2.e] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, e2.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, e2.e] */
    public final P2.g g(float f6, float f7, float f8, int i6) {
        int i7 = 0;
        ?? obj = new Object();
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        ?? obj4 = new Object();
        P2.e eVar = new P2.e(i7);
        P2.e eVar2 = new P2.e(i7);
        P2.e eVar3 = new P2.e(i7);
        P2.e eVar4 = new P2.e(i7);
        P2.a aVar = new P2.a(f6);
        P2.a aVar2 = new P2.a(f6);
        P2.a aVar3 = new P2.a(f7);
        P2.a aVar4 = new P2.a(f7);
        ?? obj5 = new Object();
        obj5.f2454a = obj;
        obj5.f2455b = obj2;
        obj5.f2456c = obj3;
        obj5.f2457d = obj4;
        obj5.e = aVar;
        obj5.f2458f = aVar2;
        obj5.g = aVar4;
        obj5.f2459h = aVar3;
        obj5.f2460i = eVar;
        obj5.f2461j = eVar2;
        obj5.f2462k = eVar3;
        obj5.f2463l = eVar4;
        Paint paint = P2.g.f2419G;
        String simpleName = P2.g.class.getSimpleName();
        Context context = this.f3256b;
        int L5 = e2.e.L(R.attr.colorSurface, context, simpleName);
        P2.g gVar = new P2.g();
        gVar.i(context);
        gVar.k(ColorStateList.valueOf(L5));
        gVar.j(f8);
        gVar.setShapeAppearanceModel(obj5);
        P2.f fVar = gVar.f2426k;
        if (fVar.g == null) {
            fVar.g = new Rect();
        }
        gVar.f2426k.g.set(0, i6, 0, i6);
        gVar.invalidateSelf();
        return gVar;
    }

    public final void i(boolean z5) {
        if (this.f3248m != z5) {
            this.f3248m = z5;
            this.f3254s.cancel();
            this.f3253r.start();
        }
    }
}
