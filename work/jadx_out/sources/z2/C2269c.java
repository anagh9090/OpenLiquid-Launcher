package z2;

import O.S;
import P2.f;
import P2.g;
import P2.k;
import P2.v;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.google.android.material.button.MaterialButton;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2269c {

    /* renamed from: t, reason: collision with root package name */
    public static final boolean f25152t;

    /* renamed from: u, reason: collision with root package name */
    public static final boolean f25153u;

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f25154a;

    /* renamed from: b, reason: collision with root package name */
    public k f25155b;

    /* renamed from: c, reason: collision with root package name */
    public int f25156c;

    /* renamed from: d, reason: collision with root package name */
    public int f25157d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f25158f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f25159h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f25160i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f25161j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f25162k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f25163l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f25164m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f25165n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f25166o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f25167p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f25168q;

    /* renamed from: r, reason: collision with root package name */
    public LayerDrawable f25169r;

    /* renamed from: s, reason: collision with root package name */
    public int f25170s;

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z5 = true;
        f25152t = true;
        if (i6 > 22) {
            z5 = false;
        }
        f25153u = z5;
    }

    public C2269c(MaterialButton materialButton, k kVar) {
        this.f25154a = materialButton;
        this.f25155b = kVar;
    }

    public final v a() {
        LayerDrawable layerDrawable = this.f25169r;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 1) {
            if (this.f25169r.getNumberOfLayers() > 2) {
                return (v) this.f25169r.getDrawable(2);
            }
            return (v) this.f25169r.getDrawable(1);
        }
        return null;
    }

    public final g b(boolean z5) {
        LayerDrawable layerDrawable = this.f25169r;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 0) {
            if (f25152t) {
                return (g) ((LayerDrawable) ((InsetDrawable) this.f25169r.getDrawable(0)).getDrawable()).getDrawable(!z5 ? 1 : 0);
            }
            return (g) this.f25169r.getDrawable(!z5 ? 1 : 0);
        }
        return null;
    }

    public final void c(k kVar) {
        this.f25155b = kVar;
        if (f25153u && !this.f25166o) {
            WeakHashMap weakHashMap = S.f2213a;
            MaterialButton materialButton = this.f25154a;
            int paddingStart = materialButton.getPaddingStart();
            int paddingTop = materialButton.getPaddingTop();
            int paddingEnd = materialButton.getPaddingEnd();
            int paddingBottom = materialButton.getPaddingBottom();
            e();
            materialButton.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
            return;
        }
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i6, int i7) {
        WeakHashMap weakHashMap = S.f2213a;
        MaterialButton materialButton = this.f25154a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i8 = this.e;
        int i9 = this.f25158f;
        this.f25158f = i7;
        this.e = i6;
        if (!this.f25166o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i6) - i8, paddingEnd, (paddingBottom + i7) - i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.graphics.drawable.Drawable$ConstantState, N2.a] */
    public final void e() {
        int i6;
        InsetDrawable insetDrawable;
        g gVar = new g(this.f25155b);
        MaterialButton materialButton = this.f25154a;
        gVar.i(materialButton.getContext());
        gVar.setTintList(this.f25161j);
        PorterDuff.Mode mode = this.f25160i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        float f6 = this.f25159h;
        ColorStateList colorStateList = this.f25162k;
        gVar.f2426k.f2411j = f6;
        gVar.invalidateSelf();
        f fVar = gVar.f2426k;
        if (fVar.f2407d != colorStateList) {
            fVar.f2407d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f25155b);
        gVar2.setTint(0);
        float f7 = this.f25159h;
        if (this.f25165n) {
            i6 = e5.b.t(R.attr.colorSurface, materialButton);
        } else {
            i6 = 0;
        }
        gVar2.f2426k.f2411j = f7;
        gVar2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(i6);
        f fVar2 = gVar2.f2426k;
        if (fVar2.f2407d != valueOf) {
            fVar2.f2407d = valueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        if (f25152t) {
            g gVar3 = new g(this.f25155b);
            this.f25164m = gVar3;
            gVar3.setTint(-1);
            ?? rippleDrawable = new RippleDrawable(N2.c.a(this.f25163l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f25156c, this.e, this.f25157d, this.f25158f), this.f25164m);
            this.f25169r = rippleDrawable;
            insetDrawable = rippleDrawable;
        } else {
            g gVar4 = new g(this.f25155b);
            ?? constantState = new Drawable.ConstantState();
            constantState.f2177a = gVar4;
            constantState.f2178b = false;
            N2.b bVar = new N2.b(constantState);
            this.f25164m = bVar;
            bVar.setTintList(N2.c.a(this.f25163l));
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f25164m});
            this.f25169r = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, this.f25156c, this.e, this.f25157d, this.f25158f);
        }
        materialButton.setInternalBackground(insetDrawable);
        g b2 = b(false);
        if (b2 != null) {
            b2.j(this.f25170s);
        }
    }

    public final void f() {
        int i6 = 0;
        g b2 = b(false);
        g b6 = b(true);
        if (b2 != null) {
            float f6 = this.f25159h;
            ColorStateList colorStateList = this.f25162k;
            b2.f2426k.f2411j = f6;
            b2.invalidateSelf();
            f fVar = b2.f2426k;
            if (fVar.f2407d != colorStateList) {
                fVar.f2407d = colorStateList;
                b2.onStateChange(b2.getState());
            }
            if (b6 != null) {
                float f7 = this.f25159h;
                if (this.f25165n) {
                    i6 = e5.b.t(R.attr.colorSurface, this.f25154a);
                }
                b6.f2426k.f2411j = f7;
                b6.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(i6);
                f fVar2 = b6.f2426k;
                if (fVar2.f2407d != valueOf) {
                    fVar2.f2407d = valueOf;
                    b6.onStateChange(b6.getState());
                }
            }
        }
    }
}
