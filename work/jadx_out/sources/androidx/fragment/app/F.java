package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.EnumC0210m;
import androidx.viewpager.widget.ViewPager;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class F extends E0.a {

    /* renamed from: b, reason: collision with root package name */
    public final B f6044b;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6047f;

    /* renamed from: d, reason: collision with root package name */
    public C0184a f6046d = null;
    public o e = null;

    /* renamed from: c, reason: collision with root package name */
    public final int f6045c = 1;

    public F(B b2) {
        this.f6044b = b2;
    }

    @Override // E0.a
    public final void a(ViewPager viewPager, Object obj) {
        o oVar = (o) obj;
        if (this.f6046d == null) {
            B b2 = this.f6044b;
            b2.getClass();
            this.f6046d = new C0184a(b2);
        }
        C0184a c0184a = this.f6046d;
        c0184a.getClass();
        B b6 = oVar.f6172C;
        if (b6 != null && b6 != c0184a.f6107p) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + oVar.toString() + " is already attached to a FragmentManager.");
        }
        c0184a.b(new I(6, oVar));
        if (oVar.equals(this.e)) {
            this.e = null;
        }
    }

    @Override // E0.a
    public final void b() {
        C0184a c0184a = this.f6046d;
        if (c0184a != null) {
            if (!this.f6047f) {
                try {
                    this.f6047f = true;
                    if (!c0184a.g) {
                        B b2 = c0184a.f6107p;
                        if (b2.f6019n != null && !b2.f6001A) {
                            b2.s(true);
                            c0184a.a(b2.f6003C, b2.f6004D);
                            b2.f6009b = true;
                            try {
                                b2.J(b2.f6003C, b2.f6004D);
                                b2.d();
                                b2.S();
                                if (b2.f6002B) {
                                    b2.f6002B = false;
                                    b2.R();
                                }
                                ((HashMap) b2.f6010c.f21498m).values().removeAll(Collections.singleton(null));
                            } catch (Throwable th) {
                                b2.d();
                                throw th;
                            }
                        }
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } finally {
                    this.f6047f = false;
                }
            }
            this.f6046d = null;
        }
    }

    @Override // E0.a
    public final Object e(ViewPager viewPager, int i6) {
        C0184a c0184a = this.f6046d;
        B b2 = this.f6044b;
        if (c0184a == null) {
            b2.getClass();
            this.f6046d = new C0184a(b2);
        }
        long k5 = k(i6);
        o w5 = b2.w("android:switcher:" + viewPager.getId() + ":" + k5);
        if (w5 != null) {
            C0184a c0184a2 = this.f6046d;
            c0184a2.getClass();
            c0184a2.b(new I(7, w5));
        } else {
            w5 = j(i6);
            this.f6046d.e(viewPager.getId(), w5, "android:switcher:" + viewPager.getId() + ":" + k5, 1);
        }
        if (w5 != this.e) {
            if (w5.f6182M) {
                w5.f6182M = false;
            }
            if (this.f6045c == 1) {
                this.f6046d.h(w5, EnumC0210m.f6285n);
                return w5;
            }
            w5.S(false);
        }
        return w5;
    }

    @Override // E0.a
    public final boolean f(View view, Object obj) {
        if (((o) obj).f6185P == view) {
            return true;
        }
        return false;
    }

    @Override // E0.a
    public final void g(Object obj) {
        o oVar = (o) obj;
        o oVar2 = this.e;
        if (oVar != oVar2) {
            B b2 = this.f6044b;
            int i6 = this.f6045c;
            if (oVar2 != null) {
                if (oVar2.f6182M) {
                    oVar2.f6182M = false;
                }
                if (i6 == 1) {
                    if (this.f6046d == null) {
                        b2.getClass();
                        this.f6046d = new C0184a(b2);
                    }
                    this.f6046d.h(this.e, EnumC0210m.f6285n);
                } else {
                    oVar2.S(false);
                }
            }
            if (!oVar.f6182M) {
                oVar.f6182M = true;
            }
            if (i6 == 1) {
                if (this.f6046d == null) {
                    b2.getClass();
                    this.f6046d = new C0184a(b2);
                }
                this.f6046d.h(oVar, EnumC0210m.f6286o);
            } else {
                oVar.S(true);
            }
            this.e = oVar;
        }
    }

    @Override // E0.a
    public final void i(ViewPager viewPager) {
        if (viewPager.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract o j(int i6);

    public long k(int i6) {
        return i6;
    }
}
