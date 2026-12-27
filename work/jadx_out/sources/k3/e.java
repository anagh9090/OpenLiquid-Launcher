package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* loaded from: classes.dex */
public final class e extends AbstractC1743d {

    /* renamed from: f, reason: collision with root package name */
    public static volatile e[] f22082f;

    /* renamed from: b, reason: collision with root package name */
    public int f22083b = 1;

    /* renamed from: c, reason: collision with root package name */
    public String f22084c = "";

    /* renamed from: d, reason: collision with root package name */
    public long f22085d = 0;
    public long e = 0;

    public e() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int c6 = C1740a.c(1, this.f22083b);
        if (!this.f22084c.equals("")) {
            c6 += C1740a.h(2, this.f22084c);
        }
        long j6 = this.f22085d;
        if (j6 != 0) {
            c6 += C1740a.e(3, j6);
        }
        long j7 = this.e;
        if (j7 != 0) {
            return C1740a.e(4, j7) + c6;
        }
        return c6;
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 8) {
                if (i6 != 18) {
                    if (i6 != 24) {
                        if (i6 != 32) {
                            if (!c0629f0.j(i6)) {
                                break;
                            }
                        } else {
                            this.e = c0629f0.b();
                        }
                    } else {
                        this.f22085d = c0629f0.b();
                    }
                } else {
                    this.f22084c = c0629f0.h();
                }
            } else {
                int g = c0629f0.g();
                if (g == 1 || g == 2 || g == 3 || g == 4) {
                    this.f22083b = g;
                }
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.o(1, this.f22083b);
        if (!this.f22084c.equals("")) {
            c1740a.u(2, this.f22084c);
        }
        long j6 = this.f22085d;
        if (j6 != 0) {
            c1740a.p(3, j6);
        }
        long j7 = this.e;
        if (j7 != 0) {
            c1740a.p(4, j7);
        }
    }
}
