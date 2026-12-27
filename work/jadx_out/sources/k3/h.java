package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* loaded from: classes.dex */
public final class h extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public String f22090b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f22091c = "";

    /* renamed from: d, reason: collision with root package name */
    public boolean f22092d = false;
    public f e = null;

    /* renamed from: f, reason: collision with root package name */
    public f f22093f = null;
    public int g = 2;

    /* renamed from: h, reason: collision with root package name */
    public int f22094h = 2;

    public h() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int h6 = C1740a.h(1, this.f22090b);
        if (!this.f22091c.equals("")) {
            h6 += C1740a.h(2, this.f22091c);
        }
        if (this.f22092d) {
            h6 += C1740a.i(3) + 1;
        }
        f fVar = this.e;
        if (fVar != null) {
            h6 += C1740a.f(4, fVar);
        }
        f fVar2 = this.f22093f;
        if (fVar2 != null) {
            h6 += C1740a.f(5, fVar2);
        }
        int i6 = this.g;
        if (i6 != 2) {
            h6 += C1740a.c(6, i6);
        }
        int i7 = this.f22094h;
        if (i7 != 2) {
            return C1740a.c(7, i7) + h6;
        }
        return h6;
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        boolean z5;
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 10) {
                if (i6 != 18) {
                    if (i6 != 24) {
                        if (i6 != 34) {
                            if (i6 != 42) {
                                if (i6 != 48) {
                                    if (i6 != 56) {
                                        if (!c0629f0.j(i6)) {
                                            break;
                                        }
                                    } else {
                                        this.f22094h = c0629f0.g();
                                    }
                                } else {
                                    this.g = c0629f0.g();
                                }
                            } else {
                                if (this.f22093f == null) {
                                    this.f22093f = new f();
                                }
                                c0629f0.c(this.f22093f);
                            }
                        } else {
                            if (this.e == null) {
                                this.e = new f();
                            }
                            c0629f0.c(this.e);
                        }
                    } else {
                        if (c0629f0.g() != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        this.f22092d = z5;
                    }
                } else {
                    this.f22091c = c0629f0.h();
                }
            } else {
                this.f22090b = c0629f0.h();
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.u(1, this.f22090b);
        if (!this.f22091c.equals("")) {
            c1740a.u(2, this.f22091c);
        }
        boolean z5 = this.f22092d;
        if (z5) {
            c1740a.v(3, 0);
            c1740a.r(z5 ? 1 : 0);
        }
        f fVar = this.e;
        if (fVar != null) {
            c1740a.q(4, fVar);
        }
        f fVar2 = this.f22093f;
        if (fVar2 != null) {
            c1740a.q(5, fVar2);
        }
        int i6 = this.g;
        if (i6 != 2) {
            c1740a.o(6, i6);
        }
        int i7 = this.f22094h;
        if (i7 != 2) {
            c1740a.o(7, i7);
        }
    }
}
