package androidx.lifecycle;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: k, reason: collision with root package name */
    public final R0.f f6299k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6300l;

    /* renamed from: m, reason: collision with root package name */
    public int f6301m = -1;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f6302n;

    public w(x xVar, R0.f fVar) {
        this.f6302n = xVar;
        this.f6299k = fVar;
    }

    public final void b(boolean z5) {
        int i6;
        if (z5 != this.f6300l) {
            this.f6300l = z5;
            if (z5) {
                i6 = 1;
            } else {
                i6 = -1;
            }
            x xVar = this.f6302n;
            int i7 = xVar.f6306c;
            xVar.f6306c = i6 + i7;
            if (!xVar.f6307d) {
                xVar.f6307d = true;
                while (true) {
                    try {
                        int i8 = xVar.f6306c;
                        if (i7 == i8) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    } finally {
                        xVar.f6307d = false;
                    }
                }
            }
            if (this.f6300l) {
                xVar.c(this);
            }
        }
    }

    public void c() {
    }

    public abstract boolean d();
}
