package n1;

import Z0.j;
import Z0.x;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import r.C2039e;
import r.C2044j;
import s1.k;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final x f23118c = new x(Object.class, Object.class, Object.class, Collections.singletonList(new j(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new l1.c(0), null)), null);

    /* renamed from: a, reason: collision with root package name */
    public final C2039e f23119a = new C2044j(0);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f23120b = new AtomicReference();

    public final void a(Class cls, Class cls2, Class cls3, x xVar) {
        synchronized (this.f23119a) {
            C2039e c2039e = this.f23119a;
            k kVar = new k(cls, cls2, cls3);
            if (xVar == null) {
                xVar = f23118c;
            }
            c2039e.put(kVar, xVar);
        }
    }
}
