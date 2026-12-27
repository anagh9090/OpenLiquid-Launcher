package d5;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static r f21251a;

    /* renamed from: b, reason: collision with root package name */
    public static long f21252b;

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f21253c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    public static void a(r rVar) {
        if (rVar.f21250f == null && rVar.g == null) {
            if (rVar.f21249d) {
                return;
            }
            synchronized (s.class) {
                try {
                    long j6 = f21252b + 8192;
                    if (j6 > 65536) {
                        return;
                    }
                    f21252b = j6;
                    rVar.f21250f = f21251a;
                    rVar.f21248c = 0;
                    rVar.f21247b = 0;
                    f21251a = rVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public static r b() {
        synchronized (s.class) {
            try {
                r rVar = f21251a;
                if (rVar != null) {
                    f21251a = rVar.f21250f;
                    rVar.f21250f = null;
                    f21252b -= 8192;
                    return rVar;
                }
                return new r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
