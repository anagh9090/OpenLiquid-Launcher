package T4;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public B f3326a;

    /* renamed from: b, reason: collision with root package name */
    public y f3327b;

    /* renamed from: d, reason: collision with root package name */
    public String f3329d;
    public n e;
    public J g;

    /* renamed from: h, reason: collision with root package name */
    public G f3331h;

    /* renamed from: i, reason: collision with root package name */
    public G f3332i;

    /* renamed from: j, reason: collision with root package name */
    public G f3333j;

    /* renamed from: k, reason: collision with root package name */
    public long f3334k;

    /* renamed from: l, reason: collision with root package name */
    public long f3335l;

    /* renamed from: m, reason: collision with root package name */
    public androidx.work.impl.constraints.trackers.h f3336m;

    /* renamed from: c, reason: collision with root package name */
    public int f3328c = -1;

    /* renamed from: f, reason: collision with root package name */
    public o f3330f = new o(0);

    public static void b(String str, G g) {
        if (g.f3343q == null) {
            if (g.f3344r == null) {
                if (g.f3345s == null) {
                    if (g.f3346t == null) {
                        return;
                    } else {
                        throw new IllegalArgumentException(str.concat(".priorResponse != null"));
                    }
                }
                throw new IllegalArgumentException(str.concat(".cacheResponse != null"));
            }
            throw new IllegalArgumentException(str.concat(".networkResponse != null"));
        }
        throw new IllegalArgumentException(str.concat(".body != null"));
    }

    public final G a() {
        if (this.f3326a != null) {
            if (this.f3327b != null) {
                if (this.f3328c >= 0) {
                    if (this.f3329d != null) {
                        return new G(this);
                    }
                    throw new IllegalStateException("message == null");
                }
                throw new IllegalStateException("code < 0: " + this.f3328c);
            }
            throw new IllegalStateException("protocol == null");
        }
        throw new IllegalStateException("request == null");
    }
}
