package d1;

import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f21082b;

    /* renamed from: a, reason: collision with root package name */
    public Object f21083a;

    static {
        char[] cArr = s1.m.f23994a;
        f21082b = new ArrayDeque(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q a(Object obj) {
        q qVar;
        q qVar2;
        ArrayDeque arrayDeque = f21082b;
        synchronized (arrayDeque) {
            qVar = (q) arrayDeque.poll();
            qVar2 = qVar;
        }
        if (qVar == null) {
            qVar2 = new Object();
        }
        qVar2.f21083a = obj;
        return qVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            qVar.getClass();
            if (this.f21083a.equals(qVar.f21083a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21083a.hashCode();
    }
}
