package R4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Collection f2971a;

    static {
        try {
            Iterator it = Arrays.asList(new Q4.b()).iterator();
            I4.d.e(it, "<this>");
            f2971a = N4.d.a0(new N4.a(new N4.f(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
