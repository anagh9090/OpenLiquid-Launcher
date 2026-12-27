package P4;

/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f2620a = new ThreadLocal();

    public static E a() {
        ThreadLocal threadLocal = f2620a;
        E e = (E) threadLocal.get();
        if (e == null) {
            C0095c c0095c = new C0095c(Thread.currentThread());
            threadLocal.set(c0095c);
            return c0095c;
        }
        return e;
    }
}
