package h5;

import java.lang.reflect.Method;
import java.util.Map;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class B extends U {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21696b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f21697c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21698d;

    public /* synthetic */ B(Method method, int i6, int i7) {
        this.f21696b = i7;
        this.f21697c = method;
        this.f21698d = i6;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        switch (this.f21696b) {
            case 0:
                Map map = (Map) obj;
                Method method = this.f21697c;
                int i6 = this.f21698d;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            Object value = entry.getValue();
                            if (value != null) {
                                j6.b(str, value.toString());
                            } else {
                                throw U.k(method, i6, AbstractC1854a.o("Header map contained null value for key '", str, "'."), new Object[0]);
                            }
                        } else {
                            throw U.k(method, i6, "Header map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw U.k(method, i6, "Header map was null.", new Object[0]);
            case 1:
                T4.p pVar = (T4.p) obj;
                if (pVar != null) {
                    T4.o oVar = j6.f21719f;
                    oVar.getClass();
                    int g = pVar.g();
                    for (int i7 = 0; i7 < g; i7++) {
                        oVar.a(pVar.d(i7), pVar.h(i7));
                    }
                    return;
                }
                throw U.k(this.f21697c, this.f21698d, "Headers parameter must not be null.", new Object[0]);
            default:
                if (obj != null) {
                    j6.f21717c = obj.toString();
                    return;
                }
                throw U.k(this.f21697c, this.f21698d, "@Url parameter is null.", new Object[0]);
        }
    }
}
