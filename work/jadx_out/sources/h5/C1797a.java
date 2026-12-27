package h5;

/* renamed from: h5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1797a implements InterfaceC1806j {

    /* renamed from: l, reason: collision with root package name */
    public static final C1797a f21770l = new C1797a(0);

    /* renamed from: m, reason: collision with root package name */
    public static final C1797a f21771m = new C1797a(1);

    /* renamed from: n, reason: collision with root package name */
    public static final C1797a f21772n = new C1797a(2);

    /* renamed from: o, reason: collision with root package name */
    public static final C1797a f21773o = new C1797a(3);

    /* renamed from: p, reason: collision with root package name */
    public static final C1797a f21774p = new C1797a(4);

    /* renamed from: q, reason: collision with root package name */
    public static final C1797a f21775q = new C1797a(5);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21776k;

    public /* synthetic */ C1797a(int i6) {
        this.f21776k = i6;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [d5.h, d5.f, java.lang.Object] */
    @Override // h5.InterfaceC1806j
    public final Object j(Object obj) {
        switch (this.f21776k) {
            case 0:
                return obj.toString();
            case 1:
                T4.J j6 = (T4.J) obj;
                try {
                    ?? obj2 = new Object();
                    j6.g().n(obj2);
                    T4.H h6 = new T4.H(j6.c(), j6.a(), obj2, 0);
                    j6.close();
                    return h6;
                } catch (Throwable th) {
                    j6.close();
                    throw th;
                }
            case 2:
                return (T4.E) obj;
            case 3:
                return (T4.J) obj;
            case 4:
                ((T4.J) obj).close();
                return v4.f.f24398b;
            default:
                ((T4.J) obj).close();
                return null;
        }
    }
}
