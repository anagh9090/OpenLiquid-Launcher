package Z2;

import P4.C0104l;
import d1.C1708b;
import h5.C1803g;
import h5.C1816u;
import h5.InterfaceC1801e;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* loaded from: classes.dex */
public final class e implements n, InterfaceC1801e {

    /* renamed from: k, reason: collision with root package name */
    public final Type f4341k;

    public /* synthetic */ e(Type type) {
        this.f4341k = type;
    }

    @Override // h5.InterfaceC1801e
    public Object C(C1816u c1816u) {
        C1803g c1803g = new C1803g(c1816u);
        c1816u.g(new C1708b(5, c1803g));
        return c1803g;
    }

    @Override // h5.InterfaceC1801e
    public Type s() {
        return this.f4341k;
    }

    @Override // Z2.n
    public Object v() {
        Type type = this.f4341k;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C0104l("Invalid EnumSet type: " + type.toString(), 2);
        }
        throw new C0104l("Invalid EnumSet type: " + type.toString(), 2);
    }
}
