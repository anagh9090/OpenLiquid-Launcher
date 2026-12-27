package h5;

/* loaded from: classes.dex */
public final class E extends U {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21707b;

    public E(boolean z5) {
        this.f21707b = z5;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        if (obj == null) {
            return;
        }
        j6.d(obj.toString(), null, this.f21707b);
    }
}
