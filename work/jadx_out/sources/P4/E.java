package P4;

import w4.C2209f;

/* loaded from: classes.dex */
public abstract class E extends AbstractC0108p {

    /* renamed from: m, reason: collision with root package name */
    public long f2592m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2593n;

    /* renamed from: o, reason: collision with root package name */
    public C2209f f2594o;

    public abstract Thread A();

    public final void B(boolean z5) {
        long j6;
        long j7 = this.f2592m;
        if (z5) {
            j6 = 4294967296L;
        } else {
            j6 = 1;
        }
        this.f2592m = j6 + j7;
        if (!z5) {
            this.f2593n = true;
        }
    }

    public final boolean C() {
        Object removeFirst;
        C2209f c2209f = this.f2594o;
        if (c2209f == null) {
            return false;
        }
        if (c2209f.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = c2209f.removeFirst();
        }
        AbstractC0116y abstractC0116y = (AbstractC0116y) removeFirst;
        if (abstractC0116y == null) {
            return false;
        }
        abstractC0116y.run();
        return true;
    }

    public abstract void shutdown();

    public final void z() {
        long j6 = this.f2592m - 4294967296L;
        this.f2592m = j6;
        if (j6 <= 0 && this.f2593n) {
            shutdown();
        }
    }
}
