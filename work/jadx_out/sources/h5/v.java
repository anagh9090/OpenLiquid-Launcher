package h5;

import d1.C1708b;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class v extends AbstractC1805i {

    /* renamed from: a, reason: collision with root package name */
    public static final v f21810a = new Object();

    @Override // h5.AbstractC1805i
    public final InterfaceC1806j b(Type type, Annotation[] annotationArr, A1.p pVar) {
        if (U.f(type) != com.luutinhit.launcher6.compat.u.v()) {
            return null;
        }
        return new C1708b(7, pVar.i(U.e(0, (ParameterizedType) type), annotationArr));
    }
}
