package m;

/* loaded from: classes.dex */
public final class O0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22440k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ P0 f22441l;

    public /* synthetic */ O0(P0 p02, int i6) {
        this.f22440k = i6;
        this.f22441l = p02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22440k) {
            case 0:
                this.f22441l.c(false);
                return;
            default:
                this.f22441l.a();
                return;
        }
    }
}
