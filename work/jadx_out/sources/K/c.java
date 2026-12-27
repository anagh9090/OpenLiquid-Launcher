package K;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1800a;

    /* renamed from: b, reason: collision with root package name */
    public b f1801b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1802c;

    public final void a(b bVar) {
        synchronized (this) {
            while (this.f1802c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (this.f1801b != bVar) {
                this.f1801b = bVar;
                if (this.f1800a) {
                    bVar.f();
                }
            }
        }
    }
}
