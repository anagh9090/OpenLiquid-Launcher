package h5;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* renamed from: h5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1808l extends AbstractC1800d {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f21782a;

    public C1808l(Executor executor) {
        this.f21782a = executor;
    }

    @Override // h5.AbstractC1800d
    public final InterfaceC1801e a(Type type, Annotation[] annotationArr) {
        Executor executor = null;
        if (U.f(type) != InterfaceC1799c.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = U.e(0, (ParameterizedType) type);
            if (!U.i(annotationArr, O.class)) {
                executor = this.f21782a;
            }
            return new m2.h(e, executor, 23, false);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
