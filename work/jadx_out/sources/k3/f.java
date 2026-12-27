package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* loaded from: classes.dex */
public final class f extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public int f22086b = 0;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f22087c = f3.e.f21365a;

    public f() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int c6 = C1740a.c(1, this.f22086b);
        byte[] bArr = this.f22087c;
        return C1740a.g(bArr.length) + bArr.length + C1740a.i(2) + c6;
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
                    if (!c0629f0.j(i6)) {
                        break;
                    }
                } else {
                    this.f22087c = c0629f0.a();
                }
            } else {
                this.f22086b = c0629f0.g();
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.o(1, this.f22086b);
        c1740a.m(2, this.f22087c);
    }
}
