package r0;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class h0 extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23722a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2046A f23723b;

    public h0(C2046A c2046a) {
        this.f23723b = c2046a;
    }

    @Override // r0.AbstractC2062Q
    public final void a(RecyclerView recyclerView, int i6) {
        if (i6 == 0 && this.f23722a) {
            this.f23722a = false;
            this.f23723b.h();
        }
    }

    @Override // r0.AbstractC2062Q
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        if (i6 == 0 && i7 == 0) {
            return;
        }
        this.f23722a = true;
    }
}
