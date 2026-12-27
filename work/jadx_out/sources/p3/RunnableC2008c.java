package p3;

/* renamed from: p3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2008c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23442k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2012g f23443l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f23444m;

    public /* synthetic */ RunnableC2008c(C2012g c2012g, int i6, int i7) {
        this.f23442k = i7;
        this.f23443l = c2012g;
        this.f23444m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23442k) {
            case 0:
                this.f23443l.v(this.f23444m);
                return;
            default:
                this.f23443l.u(this.f23444m);
                return;
        }
    }
}
