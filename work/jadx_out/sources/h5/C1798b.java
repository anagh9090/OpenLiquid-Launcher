package h5;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* renamed from: h5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1798b extends AbstractC1805i {

    /* renamed from: a, reason: collision with root package name */
    public boolean f21777a;

    @Override // h5.AbstractC1805i
    public final InterfaceC1806j a(Type type) {
        if (T4.E.class.isAssignableFrom(U.f(type))) {
            return C1797a.f21772n;
        }
        return null;
    }

    @Override // h5.AbstractC1805i
    public final InterfaceC1806j b(Type type, Annotation[] annotationArr, A1.p pVar) {
        if (type == T4.J.class) {
            if (U.i(annotationArr, j5.w.class)) {
                return C1797a.f21773o;
            }
            return C1797a.f21771m;
        }
        if (type == Void.class) {
            return C1797a.f21775q;
        }
        if (this.f21777a && type == v4.f.class) {
            try {
                return C1797a.f21774p;
            } catch (NoClassDefFoundError unused) {
                this.f21777a = false;
                return null;
            }
        }
        return null;
    }
}
