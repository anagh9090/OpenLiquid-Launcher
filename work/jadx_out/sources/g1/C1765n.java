package g1;

/* renamed from: g1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1765n {

    /* renamed from: b, reason: collision with root package name */
    public static final C1765n f21455b = new C1765n(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1765n f21456c = new C1765n(3);

    /* renamed from: d, reason: collision with root package name */
    public static final C1765n f21457d = new C1765n(1);
    public static final C1765n e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1765n f21458f;
    public static final C1765n g;

    /* renamed from: h, reason: collision with root package name */
    public static final X0.h f21459h;

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f21460i;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21461a;

    static {
        C1765n c1765n = new C1765n(2);
        e = c1765n;
        f21458f = new C1765n(4);
        g = c1765n;
        f21459h = X0.h.a(c1765n, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f21460i = true;
    }

    public /* synthetic */ C1765n(int i6) {
        this.f21461a = i6;
    }

    public final int a(int i6, int i7, int i8, int i9) {
        switch (this.f21461a) {
            case 0:
                return 1;
            case 1:
                if (b(i6, i7, i8, i9) == 1.0f) {
                    return 2;
                }
                return f21456c.a(i6, i7, i8, i9);
            case 2:
                return 2;
            case 3:
                if (f21460i) {
                    return 2;
                }
                return 1;
            default:
                return 2;
        }
    }

    public final float b(int i6, int i7, int i8, int i9) {
        switch (this.f21461a) {
            case 0:
                int ceil = (int) Math.ceil(Math.max(i7 / i9, i6 / i8));
                int i10 = 1;
                if (Math.max(1, Integer.highestOneBit(ceil)) >= ceil) {
                    i10 = 0;
                }
                return 1.0f / (r3 << i10);
            case 1:
                return Math.min(1.0f, f21456c.b(i6, i7, i8, i9));
            case 2:
                return Math.max(i8 / i6, i9 / i7);
            case 3:
                if (f21460i) {
                    return Math.min(i8 / i6, i9 / i7);
                }
                if (Math.max(i7 / i9, i6 / i8) == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(r2);
            default:
                return 1.0f;
        }
    }
}
