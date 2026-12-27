package h5;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class C extends U {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21699b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Method f21700c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21701d;
    public final InterfaceC1806j e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f21702f;

    public C(Method method, int i6, T4.p pVar, InterfaceC1806j interfaceC1806j) {
        this.f21700c = method;
        this.f21701d = i6;
        this.f21702f = pVar;
        this.e = interfaceC1806j;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        InterfaceC1806j interfaceC1806j = this.e;
        Object obj2 = this.f21702f;
        int i6 = this.f21701d;
        Method method = this.f21700c;
        switch (this.f21699b) {
            case 0:
                if (obj != null) {
                    try {
                        j6.c((T4.p) obj2, (T4.E) interfaceC1806j.j(obj));
                        return;
                    } catch (IOException e) {
                        throw U.k(method, i6, "Unable to convert " + obj + " to RequestBody", e);
                    }
                }
                return;
            default:
                Map map = (Map) obj;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            Object value = entry.getValue();
                            if (value != null) {
                                j6.c(T4.p.f("Content-Disposition", AbstractC1854a.o("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2), (T4.E) interfaceC1806j.j(value));
                            } else {
                                throw U.k(method, i6, AbstractC1854a.o("Part map contained null value for key '", str, "'."), new Object[0]);
                            }
                        } else {
                            throw U.k(method, i6, "Part map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw U.k(method, i6, "Part map was null.", new Object[0]);
        }
    }

    public C(Method method, int i6, InterfaceC1806j interfaceC1806j, String str) {
        this.f21700c = method;
        this.f21701d = i6;
        this.e = interfaceC1806j;
        this.f21702f = str;
    }
}
