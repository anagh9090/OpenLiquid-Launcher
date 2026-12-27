package t4;

import java.util.concurrent.Callable;

/* renamed from: t4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC2138b implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24190k;

    public /* synthetic */ CallableC2138b(int i6) {
        this.f24190k = i6;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f24190k) {
            case 0:
                return AbstractC2137a.f24189a;
            case 1:
                return AbstractC2139c.f24191a;
            case 2:
                return AbstractC2140d.f24192a;
            default:
                return AbstractC2141e.f24193a;
        }
    }
}
