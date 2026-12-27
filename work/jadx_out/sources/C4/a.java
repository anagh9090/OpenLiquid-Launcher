package C4;

import I4.d;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f758a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        d.b(methods);
        int length = methods.length;
        int i6 = 0;
        while (true) {
            method = null;
            Class<?> cls = null;
            if (i6 >= length) {
                break;
            }
            Method method2 = methods[i6];
            if (d.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                d.d(parameterTypes, "getParameterTypes(...)");
                if (parameterTypes.length == 1) {
                    cls = parameterTypes[0];
                }
                if (d.a(cls, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i6++;
        }
        f758a = method;
        int length2 = methods.length;
        for (int i7 = 0; i7 < length2 && !d.a(methods[i7].getName(), "getSuppressed"); i7++) {
        }
    }
}
