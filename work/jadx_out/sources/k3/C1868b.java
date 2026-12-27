package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* renamed from: k3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1868b extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public float f22056b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f22057c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f22058d = 0.0f;
    public int e = 0;

    public C1868b() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        return C1740a.c(4, this.e) + C1740a.i(3) + 4 + C1740a.i(2) + 4 + C1740a.i(1) + 4;
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 13) {
                if (i6 != 21) {
                    if (i6 != 29) {
                        if (i6 != 32) {
                            if (!c0629f0.j(i6)) {
                                break;
                            }
                        } else {
                            this.e = c0629f0.g();
                        }
                    } else {
                        this.f22058d = Float.intBitsToFloat(c0629f0.f());
                    }
                } else {
                    this.f22057c = Float.intBitsToFloat(c0629f0.f());
                }
            } else {
                this.f22056b = Float.intBitsToFloat(c0629f0.f());
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.n(1, this.f22056b);
        c1740a.n(2, this.f22057c);
        c1740a.n(3, this.f22058d);
        c1740a.o(4, this.e);
    }
}
