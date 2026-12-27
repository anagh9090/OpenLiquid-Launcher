package h;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.i;
import android.util.SparseArray;
import android.util.StateSet;
import r.AbstractC2043i;
import r.C2042h;
import r.C2045k;
import s.AbstractC2098a;

/* renamed from: h.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1775b extends Drawable.ConstantState {

    /* renamed from: A, reason: collision with root package name */
    public boolean f21529A;

    /* renamed from: B, reason: collision with root package name */
    public ColorFilter f21530B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f21531C;

    /* renamed from: D, reason: collision with root package name */
    public ColorStateList f21532D;

    /* renamed from: E, reason: collision with root package name */
    public PorterDuff.Mode f21533E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f21534F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f21535G;

    /* renamed from: H, reason: collision with root package name */
    public int[][] f21536H;

    /* renamed from: I, reason: collision with root package name */
    public C2042h f21537I;

    /* renamed from: J, reason: collision with root package name */
    public C2045k f21538J;

    /* renamed from: a, reason: collision with root package name */
    public final C1778e f21539a;

    /* renamed from: b, reason: collision with root package name */
    public Resources f21540b;

    /* renamed from: c, reason: collision with root package name */
    public int f21541c;

    /* renamed from: d, reason: collision with root package name */
    public int f21542d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public SparseArray f21543f;
    public Drawable[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f21544h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21545i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f21546j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f21547k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21548l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f21549m;

    /* renamed from: n, reason: collision with root package name */
    public int f21550n;

    /* renamed from: o, reason: collision with root package name */
    public int f21551o;

    /* renamed from: p, reason: collision with root package name */
    public int f21552p;

    /* renamed from: q, reason: collision with root package name */
    public int f21553q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21554r;

    /* renamed from: s, reason: collision with root package name */
    public int f21555s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f21556t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f21557u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f21558v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f21559w;

    /* renamed from: x, reason: collision with root package name */
    public int f21560x;

    /* renamed from: y, reason: collision with root package name */
    public int f21561y;

    /* renamed from: z, reason: collision with root package name */
    public int f21562z;

    public C1775b(C1775b c1775b, C1778e c1778e, Resources resources) {
        Resources resources2;
        int i6;
        this.f21545i = false;
        this.f21548l = false;
        this.f21559w = true;
        this.f21561y = 0;
        this.f21562z = 0;
        this.f21539a = c1778e;
        if (resources != null) {
            resources2 = resources;
        } else if (c1775b != null) {
            resources2 = c1775b.f21540b;
        } else {
            resources2 = null;
        }
        this.f21540b = resources2;
        if (c1775b != null) {
            i6 = c1775b.f21541c;
        } else {
            i6 = 0;
        }
        int i7 = AbstractC1779f.f21575w;
        i6 = resources != null ? resources.getDisplayMetrics().densityDpi : i6;
        i6 = i6 == 0 ? 160 : i6;
        this.f21541c = i6;
        if (c1775b != null) {
            this.f21542d = c1775b.f21542d;
            this.e = c1775b.e;
            this.f21557u = true;
            this.f21558v = true;
            this.f21545i = c1775b.f21545i;
            this.f21548l = c1775b.f21548l;
            this.f21559w = c1775b.f21559w;
            this.f21560x = c1775b.f21560x;
            this.f21561y = c1775b.f21561y;
            this.f21562z = c1775b.f21562z;
            this.f21529A = c1775b.f21529A;
            this.f21530B = c1775b.f21530B;
            this.f21531C = c1775b.f21531C;
            this.f21532D = c1775b.f21532D;
            this.f21533E = c1775b.f21533E;
            this.f21534F = c1775b.f21534F;
            this.f21535G = c1775b.f21535G;
            if (c1775b.f21541c == i6) {
                if (c1775b.f21546j) {
                    this.f21547k = c1775b.f21547k != null ? new Rect(c1775b.f21547k) : null;
                    this.f21546j = true;
                }
                if (c1775b.f21549m) {
                    this.f21550n = c1775b.f21550n;
                    this.f21551o = c1775b.f21551o;
                    this.f21552p = c1775b.f21552p;
                    this.f21553q = c1775b.f21553q;
                    this.f21549m = true;
                }
            }
            if (c1775b.f21554r) {
                this.f21555s = c1775b.f21555s;
                this.f21554r = true;
            }
            if (c1775b.f21556t) {
                this.f21556t = true;
            }
            Drawable[] drawableArr = c1775b.g;
            this.g = new Drawable[drawableArr.length];
            this.f21544h = c1775b.f21544h;
            SparseArray sparseArray = c1775b.f21543f;
            if (sparseArray != null) {
                this.f21543f = sparseArray.clone();
            } else {
                this.f21543f = new SparseArray(this.f21544h);
            }
            int i8 = this.f21544h;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f21543f.put(i9, constantState);
                    } else {
                        this.g[i9] = drawableArr[i9];
                    }
                }
            }
        } else {
            this.g = new Drawable[10];
            this.f21544h = 0;
        }
        if (c1775b != null) {
            this.f21536H = c1775b.f21536H;
        } else {
            this.f21536H = new int[this.g.length];
        }
        if (c1775b != null) {
            this.f21537I = c1775b.f21537I;
            this.f21538J = c1775b.f21538J;
        } else {
            this.f21537I = new C2042h();
            this.f21538J = new C2045k();
        }
    }

    public final int a(Drawable drawable) {
        int i6 = this.f21544h;
        if (i6 >= this.g.length) {
            int i7 = i6 + 10;
            Drawable[] drawableArr = new Drawable[i7];
            Drawable[] drawableArr2 = this.g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i6);
            }
            this.g = drawableArr;
            int[][] iArr = new int[i7];
            System.arraycopy(this.f21536H, 0, iArr, 0, i6);
            this.f21536H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f21539a);
        this.g[i6] = drawable;
        this.f21544h++;
        this.e = drawable.getChangingConfigurations() | this.e;
        this.f21554r = false;
        this.f21556t = false;
        this.f21547k = null;
        this.f21546j = false;
        this.f21549m = false;
        this.f21557u = false;
        return i6;
    }

    public final void b() {
        this.f21549m = true;
        c();
        int i6 = this.f21544h;
        Drawable[] drawableArr = this.g;
        this.f21551o = -1;
        this.f21550n = -1;
        this.f21553q = 0;
        this.f21552p = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            Drawable drawable = drawableArr[i7];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f21550n) {
                this.f21550n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f21551o) {
                this.f21551o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f21552p) {
                this.f21552p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f21553q) {
                this.f21553q = minimumHeight;
            }
        }
    }

    public final void c() {
        SparseArray sparseArray = this.f21543f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                int keyAt = this.f21543f.keyAt(i6);
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f21543f.valueAt(i6);
                Drawable[] drawableArr = this.g;
                Drawable newDrawable = constantState.newDrawable(this.f21540b);
                if (Build.VERSION.SDK_INT >= 23) {
                    i.J(newDrawable, this.f21560x);
                }
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f21539a);
                drawableArr[keyAt] = mutate;
            }
            this.f21543f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i6 = this.f21544h;
        Drawable[] drawableArr = this.g;
        for (int i7 = 0; i7 < i6; i7++) {
            Drawable drawable = drawableArr[i7];
            if (drawable != null) {
                if (drawable.canApplyTheme()) {
                    return true;
                }
            } else {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f21543f.get(i7);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Drawable d(int i6) {
        int indexOfKey;
        Drawable drawable = this.g[i6];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f21543f;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i6)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f21543f.valueAt(indexOfKey)).newDrawable(this.f21540b);
        if (Build.VERSION.SDK_INT >= 23) {
            i.J(newDrawable, this.f21560x);
        }
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f21539a);
        this.g[i6] = mutate;
        this.f21543f.removeAt(indexOfKey);
        if (this.f21543f.size() == 0) {
            this.f21543f = null;
        }
        return mutate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public final int e(int i6) {
        ?? r5;
        if (i6 < 0) {
            return 0;
        }
        C2045k c2045k = this.f21538J;
        int i7 = 0;
        int a6 = AbstractC2098a.a(c2045k.f23578m, i6, c2045k.f23576k);
        if (a6 >= 0 && (r5 = c2045k.f23577l[a6]) != AbstractC2043i.f23572b) {
            i7 = r5;
        }
        return i7.intValue();
    }

    public final int f(int[] iArr) {
        int[][] iArr2 = this.f21536H;
        int i6 = this.f21544h;
        for (int i7 = 0; i7 < i6; i7++) {
            if (StateSet.stateSetMatches(iArr2[i7], iArr)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f21542d | this.e;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C1778e(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C1778e(this, resources);
    }
}
