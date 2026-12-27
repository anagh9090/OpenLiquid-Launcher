package h5;

import java.util.Objects;

/* loaded from: classes.dex */
public final class A extends U {

    /* renamed from: b, reason: collision with root package name */
    public final String f21694b;

    /* renamed from: c, reason: collision with root package name */
    public final C1797a f21695c;

    public A(String str) {
        C1797a c1797a = C1797a.f21770l;
        Objects.requireNonNull(str, "name == null");
        this.f21694b = str;
        this.f21695c = c1797a;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        if (obj != null) {
            this.f21695c.getClass();
            String obj2 = obj.toString();
            if (obj2 == null) {
                return;
            }
            j6.b(this.f21694b, obj2);
        }
    }
}
