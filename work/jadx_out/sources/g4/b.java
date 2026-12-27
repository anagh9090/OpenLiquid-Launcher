package g4;

import r4.AbstractC2097b;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final e f21520a;

    static {
        try {
            e eVar = a.f21519a;
            if (eVar != null) {
                f21520a = eVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw AbstractC2097b.a(th);
        }
    }

    public static e a() {
        e eVar = f21520a;
        if (eVar != null) {
            return eVar;
        }
        throw new NullPointerException("scheduler == null");
    }
}
