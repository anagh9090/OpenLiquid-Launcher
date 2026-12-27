package o1;

import X0.i;
import X0.m;
import Z0.k;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.h;
import g1.AbstractC1756e;
import g1.C1765n;
import g1.p;
import g1.s;
import k1.AbstractC1862g;
import k1.C1857b;
import k1.C1858c;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* renamed from: A, reason: collision with root package name */
    public boolean f23258A;

    /* renamed from: k, reason: collision with root package name */
    public int f23259k;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f23262n;

    /* renamed from: s, reason: collision with root package name */
    public boolean f23267s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f23271w;

    /* renamed from: x, reason: collision with root package name */
    public Resources.Theme f23272x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f23273y;

    /* renamed from: l, reason: collision with root package name */
    public k f23260l = k.f4261f;

    /* renamed from: m, reason: collision with root package name */
    public h f23261m = h.f6792m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f23263o = true;

    /* renamed from: p, reason: collision with root package name */
    public int f23264p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f23265q = -1;

    /* renamed from: r, reason: collision with root package name */
    public X0.f f23266r = r1.c.f23884b;

    /* renamed from: t, reason: collision with root package name */
    public i f23268t = new i();

    /* renamed from: u, reason: collision with root package name */
    public s1.c f23269u = new C2044j(0);

    /* renamed from: v, reason: collision with root package name */
    public Class f23270v = Object.class;

    /* renamed from: z, reason: collision with root package name */
    public boolean f23274z = true;

    public static boolean r(int i6, int i7) {
        if ((i6 & i7) != 0) {
            return true;
        }
        return false;
    }

    public final a A(X0.h hVar) {
        if (this.f23273y) {
            return clone().A(hVar);
        }
        this.f23268t.f4043b.remove(hVar);
        C();
        return this;
    }

    public final a B(C1765n c1765n, AbstractC1756e abstractC1756e, boolean z5) {
        a w5;
        if (z5) {
            w5 = J(c1765n, abstractC1756e);
        } else {
            w5 = w(c1765n, abstractC1756e);
        }
        w5.f23274z = true;
        return w5;
    }

    public final void C() {
        if (!this.f23271w) {
        } else {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public a D(X0.h hVar, Object obj) {
        if (this.f23273y) {
            return clone().D(hVar, obj);
        }
        s1.f.b(hVar);
        s1.f.b(obj);
        this.f23268t.f4043b.put(hVar, obj);
        C();
        return this;
    }

    public a E(X0.f fVar) {
        if (this.f23273y) {
            return clone().E(fVar);
        }
        this.f23266r = fVar;
        this.f23259k |= 1024;
        C();
        return this;
    }

    public a F(boolean z5) {
        if (this.f23273y) {
            return clone().F(true);
        }
        this.f23263o = !z5;
        this.f23259k |= 256;
        C();
        return this;
    }

    public a G(Resources.Theme theme) {
        if (this.f23273y) {
            return clone().G(theme);
        }
        this.f23272x = theme;
        if (theme != null) {
            this.f23259k |= 32768;
            return D(i1.d.f21838b, theme);
        }
        this.f23259k &= -32769;
        return A(i1.d.f21838b);
    }

    public final a H(m mVar, boolean z5) {
        if (this.f23273y) {
            return clone().H(mVar, z5);
        }
        s sVar = new s(mVar, z5);
        K(Bitmap.class, mVar, z5);
        K(Drawable.class, sVar, z5);
        K(BitmapDrawable.class, sVar, z5);
        K(C1857b.class, new C1858c(mVar), z5);
        C();
        return this;
    }

    public a I(AbstractC1756e abstractC1756e) {
        return H(abstractC1756e, true);
    }

    public final a J(C1765n c1765n, AbstractC1756e abstractC1756e) {
        if (this.f23273y) {
            return clone().J(c1765n, abstractC1756e);
        }
        m(c1765n);
        return I(abstractC1756e);
    }

    public final a K(Class cls, m mVar, boolean z5) {
        if (this.f23273y) {
            return clone().K(cls, mVar, z5);
        }
        s1.f.b(mVar);
        this.f23269u.put(cls, mVar);
        int i6 = this.f23259k;
        this.f23259k = 67584 | i6;
        this.f23274z = false;
        if (z5) {
            this.f23259k = i6 | 198656;
            this.f23267s = true;
        }
        C();
        return this;
    }

    public a L() {
        if (this.f23273y) {
            return clone().L();
        }
        this.f23258A = true;
        this.f23259k |= 1048576;
        C();
        return this;
    }

    public a a(a aVar) {
        if (this.f23273y) {
            return clone().a(aVar);
        }
        int i6 = aVar.f23259k;
        if (r(aVar.f23259k, 1048576)) {
            this.f23258A = aVar.f23258A;
        }
        if (r(aVar.f23259k, 4)) {
            this.f23260l = aVar.f23260l;
        }
        if (r(aVar.f23259k, 8)) {
            this.f23261m = aVar.f23261m;
        }
        if (r(aVar.f23259k, 16)) {
            this.f23259k &= -33;
        }
        if (r(aVar.f23259k, 32)) {
            this.f23259k &= -17;
        }
        if (r(aVar.f23259k, 64)) {
            this.f23262n = aVar.f23262n;
            this.f23259k &= -129;
        }
        if (r(aVar.f23259k, 128)) {
            this.f23262n = null;
            this.f23259k &= -65;
        }
        if (r(aVar.f23259k, 256)) {
            this.f23263o = aVar.f23263o;
        }
        if (r(aVar.f23259k, 512)) {
            this.f23265q = aVar.f23265q;
            this.f23264p = aVar.f23264p;
        }
        if (r(aVar.f23259k, 1024)) {
            this.f23266r = aVar.f23266r;
        }
        if (r(aVar.f23259k, 4096)) {
            this.f23270v = aVar.f23270v;
        }
        if (r(aVar.f23259k, 8192)) {
            this.f23259k &= -16385;
        }
        if (r(aVar.f23259k, 16384)) {
            this.f23259k &= -8193;
        }
        if (r(aVar.f23259k, 32768)) {
            this.f23272x = aVar.f23272x;
        }
        if (r(aVar.f23259k, 131072)) {
            this.f23267s = aVar.f23267s;
        }
        if (r(aVar.f23259k, 2048)) {
            this.f23269u.putAll(aVar.f23269u);
            this.f23274z = aVar.f23274z;
        }
        this.f23259k |= aVar.f23259k;
        this.f23268t.f4043b.g(aVar.f23268t.f4043b);
        C();
        return this;
    }

    public a b() {
        if (this.f23271w && !this.f23273y) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f23273y = true;
        return s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a d() {
        return J(C1765n.e, new Object());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a e() {
        return B(C1765n.f21457d, new Object(), true);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return q((a) obj);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [s1.c, r.e, r.j] */
    @Override // 
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            i iVar = new i();
            aVar.f23268t = iVar;
            iVar.f4043b.g(this.f23268t.f4043b);
            ?? c2044j = new C2044j(0);
            aVar.f23269u = c2044j;
            c2044j.putAll(this.f23269u);
            aVar.f23271w = false;
            aVar.f23273y = false;
            return aVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public a h(Class cls) {
        if (this.f23273y) {
            return clone().h(cls);
        }
        this.f23270v = cls;
        this.f23259k |= 4096;
        C();
        return this;
    }

    public int hashCode() {
        char[] cArr = s1.m.f23994a;
        return s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.g(0, s1.m.g(0, s1.m.g(1, s1.m.g(this.f23267s ? 1 : 0, s1.m.g(this.f23265q, s1.m.g(this.f23264p, s1.m.g(this.f23263o ? 1 : 0, s1.m.h(s1.m.g(0, s1.m.h(s1.m.g(0, s1.m.h(s1.m.g(0, s1.m.g(Float.floatToIntBits(1.0f), 17)), null)), this.f23262n)), null)))))))), this.f23260l), this.f23261m), this.f23268t), this.f23269u), this.f23270v), this.f23266r), this.f23272x);
    }

    public a i(k kVar) {
        if (this.f23273y) {
            return clone().i(kVar);
        }
        this.f23260l = kVar;
        this.f23259k |= 4;
        C();
        return this;
    }

    public a k() {
        return D(AbstractC1862g.f21992b, Boolean.TRUE);
    }

    public a m(C1765n c1765n) {
        return D(C1765n.f21459h, c1765n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a n() {
        return B(C1765n.f21456c, new Object(), true);
    }

    public a o(X0.a aVar) {
        return D(p.f21462f, aVar).D(AbstractC1862g.f21991a, aVar);
    }

    public final boolean q(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) == 0) {
            char[] cArr = s1.m.f23994a;
            if (s1.m.b(this.f23262n, aVar.f23262n) && this.f23263o == aVar.f23263o && this.f23264p == aVar.f23264p && this.f23265q == aVar.f23265q && this.f23267s == aVar.f23267s && this.f23260l.equals(aVar.f23260l) && this.f23261m == aVar.f23261m && this.f23268t.equals(aVar.f23268t) && this.f23269u.equals(aVar.f23269u) && this.f23270v.equals(aVar.f23270v) && this.f23266r.equals(aVar.f23266r) && s1.m.b(this.f23272x, aVar.f23272x)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public a s() {
        this.f23271w = true;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a t() {
        return w(C1765n.e, new Object());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a u() {
        return B(C1765n.f21457d, new Object(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, g1.e] */
    public a v() {
        return B(C1765n.f21456c, new Object(), false);
    }

    public final a w(C1765n c1765n, AbstractC1756e abstractC1756e) {
        if (this.f23273y) {
            return clone().w(c1765n, abstractC1756e);
        }
        m(c1765n);
        return H(abstractC1756e, false);
    }

    public a x(int i6, int i7) {
        if (this.f23273y) {
            return clone().x(i6, i7);
        }
        this.f23265q = i6;
        this.f23264p = i7;
        this.f23259k |= 512;
        C();
        return this;
    }

    public a y(Drawable drawable) {
        if (this.f23273y) {
            return clone().y(drawable);
        }
        this.f23262n = drawable;
        this.f23259k = (this.f23259k | 64) & (-129);
        C();
        return this;
    }

    public a z() {
        h hVar = h.f6793n;
        if (this.f23273y) {
            return clone().z();
        }
        this.f23261m = hVar;
        this.f23259k |= 8;
        C();
        return this;
    }
}
