package h5;

import java.io.IOException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class x extends U {

    /* renamed from: b, reason: collision with root package name */
    public final Method f21813b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21814c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1806j f21815d;

    public x(Method method, int i6, InterfaceC1806j interfaceC1806j) {
        this.f21813b = method;
        this.f21814c = i6;
        this.f21815d = interfaceC1806j;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        Method method = this.f21813b;
        int i6 = this.f21814c;
        if (obj != null) {
            try {
                j6.f21723k = (T4.E) this.f21815d.j(obj);
                return;
            } catch (IOException e) {
                throw U.l(method, e, i6, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        }
        throw U.k(method, i6, "Body parameter value must not be null.", new Object[0]);
    }
}
