package Z2;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class q extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f4381b;

    public q(Method method) {
        this.f4381b = method;
    }

    @Override // Z2.s
    public final Object a(Class cls) {
        String h6 = P2.e.h(cls);
        if (h6 == null) {
            return this.f4381b.invoke(null, cls, Object.class);
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(h6));
    }
}
