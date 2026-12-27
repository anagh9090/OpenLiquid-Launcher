package W1;

/* loaded from: classes.dex */
public final class l implements InterfaceC0139d, InterfaceC0137b, InterfaceC0138c {

    /* renamed from: l, reason: collision with root package name */
    public static l f3896l;

    /* renamed from: m, reason: collision with root package name */
    public static final m f3897m = new m(0, 0, 0, false, false);

    /* renamed from: k, reason: collision with root package name */
    public Object f3898k;

    public /* synthetic */ l(Object obj) {
        this.f3898k = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [W1.l, java.lang.Object] */
    public static synchronized l b() {
        l lVar;
        synchronized (l.class) {
            try {
                if (f3896l == null) {
                    f3896l = new Object();
                }
                lVar = f3896l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
        ((U1.g) this.f3898k).O(i6);
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        ((U1.g) this.f3898k).Q();
    }

    @Override // W1.InterfaceC0139d
    public void a(T1.b bVar) {
        boolean z5;
        if (bVar.f3177l == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        AbstractC0140e abstractC0140e = (AbstractC0140e) this.f3898k;
        if (z5) {
            abstractC0140e.d(null, abstractC0140e.t());
            return;
        }
        InterfaceC0138c interfaceC0138c = abstractC0140e.f3854p;
        if (interfaceC0138c != null) {
            interfaceC0138c.f0(bVar);
        }
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        ((U1.h) this.f3898k).f0(bVar);
    }
}
