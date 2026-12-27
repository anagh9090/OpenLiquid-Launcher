package s1;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final r2.j f23984a = new r2.j(1);

    /* renamed from: b, reason: collision with root package name */
    public static final r2.j f23985b = new r2.j(2);

    public static void a(String str, boolean z5) {
        if (z5) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(Object obj) {
        c(obj, "Argument must not be null");
    }

    public static void c(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }
}
