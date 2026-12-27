package h5;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: h5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1810n {

    /* renamed from: a, reason: collision with root package name */
    public final Method f21787a;

    /* renamed from: b, reason: collision with root package name */
    public final List f21788b;

    public C1810n(Method method, ArrayList arrayList) {
        this.f21787a = method;
        this.f21788b = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        Method method = this.f21787a;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.f21788b);
    }
}
