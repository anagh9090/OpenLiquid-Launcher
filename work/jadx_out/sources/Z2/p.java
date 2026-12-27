package Z2;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class p extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f4379b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4380c;

    public p(int i6, Method method) {
        this.f4379b = method;
        this.f4380c = i6;
    }

    @Override // Z2.s
    public final Object a(Class cls) {
        String h6 = P2.e.h(cls);
        if (h6 == null) {
            return this.f4379b.invoke(null, cls, Integer.valueOf(this.f4380c));
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(h6));
    }
}
