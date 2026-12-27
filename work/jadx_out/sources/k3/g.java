package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* loaded from: classes.dex */
public final class g extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public long f22088b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f22089c = 0;

    public g() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int e = C1740a.e(1, this.f22088b);
        int i6 = this.f22089c;
        if (i6 != 0) {
            return C1740a.c(2, i6) + e;
        }
        return e;
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 8) {
                if (i6 != 16) {
                    if (!c0629f0.j(i6)) {
                        break;
                    }
                } else {
                    this.f22089c = c0629f0.g();
                }
            } else {
                this.f22088b = c0629f0.b();
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.p(1, this.f22088b);
        int i6 = this.f22089c;
        if (i6 != 0) {
            c1740a.o(2, i6);
        }
    }
}
