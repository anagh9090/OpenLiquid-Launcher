package h5;

import java.lang.reflect.Method;
import java.util.Map;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class z extends U {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21819b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f21820c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21821d;
    public final boolean e;

    public /* synthetic */ z(Method method, int i6, boolean z5, int i7) {
        this.f21819b = i7;
        this.f21820c = method;
        this.f21821d = i6;
        this.e = z5;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        switch (this.f21819b) {
            case 0:
                Map map = (Map) obj;
                Method method = this.f21820c;
                int i6 = this.f21821d;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            Object value = entry.getValue();
                            if (value != null) {
                                String obj2 = value.toString();
                                if (obj2 != null) {
                                    j6.a(str, obj2, this.e);
                                } else {
                                    throw U.k(method, i6, "Field map value '" + value + "' converted to null by " + C1797a.class.getName() + " for key '" + str + "'.", new Object[0]);
                                }
                            } else {
                                throw U.k(method, i6, AbstractC1854a.o("Field map contained null value for key '", str, "'."), new Object[0]);
                            }
                        } else {
                            throw U.k(method, i6, "Field map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw U.k(method, i6, "Field map was null.", new Object[0]);
            default:
                Map map2 = (Map) obj;
                Method method2 = this.f21820c;
                int i7 = this.f21821d;
                if (map2 != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        if (str2 != null) {
                            Object value2 = entry2.getValue();
                            if (value2 != null) {
                                String obj3 = value2.toString();
                                if (obj3 != null) {
                                    j6.d(str2, obj3, this.e);
                                } else {
                                    throw U.k(method2, i7, "Query map value '" + value2 + "' converted to null by " + C1797a.class.getName() + " for key '" + str2 + "'.", new Object[0]);
                                }
                            } else {
                                throw U.k(method2, i7, AbstractC1854a.o("Query map contained null value for key '", str2, "'."), new Object[0]);
                            }
                        } else {
                            throw U.k(method2, i7, "Query map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw U.k(method2, i7, "Query map was null", new Object[0]);
        }
    }
}
