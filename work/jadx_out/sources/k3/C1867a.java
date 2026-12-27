package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;

/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1867a extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public byte[] f22054b = f3.e.f21365a;

    /* renamed from: c, reason: collision with root package name */
    public long f22055c = 0;

    public C1867a() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        byte[] bArr = this.f22054b;
        return C1740a.e(2, this.f22055c) + C1740a.g(bArr.length) + bArr.length + C1740a.i(1);
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 10) {
                if (i6 != 16) {
                    if (!c0629f0.j(i6)) {
                        break;
                    }
                } else {
                    this.f22055c = c0629f0.b();
                }
            } else {
                this.f22054b = c0629f0.a();
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.m(1, this.f22054b);
        c1740a.p(2, this.f22055c);
    }
}
