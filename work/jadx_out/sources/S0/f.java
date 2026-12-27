package S0;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final k f3031k;

    /* renamed from: l, reason: collision with root package name */
    public final W2.a f3032l;

    public f(k kVar, W2.a aVar) {
        this.f3031k = kVar;
        this.f3032l = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3031k.f3040k == this) {
            if (i.f3038p.c(this.f3031k, this, i.f(this.f3032l))) {
                i.c(this.f3031k);
            }
        }
    }
}
