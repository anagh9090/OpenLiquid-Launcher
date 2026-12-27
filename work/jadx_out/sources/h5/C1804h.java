package h5;

import d1.C1708b;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: h5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1804h extends AbstractC1800d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1804h f21779a = new Object();

    @Override // h5.AbstractC1800d
    public final InterfaceC1801e a(Type type, Annotation[] annotationArr) {
        if (U.f(type) != com.luutinhit.launcher6.compat.u.g()) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = U.e(0, (ParameterizedType) type);
            if (U.f(e) != M.class) {
                return new Z2.e(e);
            }
            if (e instanceof ParameterizedType) {
                return new C1708b(6, U.e(0, (ParameterizedType) e));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
