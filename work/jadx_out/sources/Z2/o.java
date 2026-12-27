package Z2;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class o extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f4377b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4378c;

    public o(Object obj, Method method) {
        this.f4377b = method;
        this.f4378c = obj;
    }

    @Override // Z2.s
    public final Object a(Class cls) {
        String h6 = P2.e.h(cls);
        if (h6 == null) {
            return this.f4377b.invoke(this.f4378c, cls);
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(h6));
    }
}
