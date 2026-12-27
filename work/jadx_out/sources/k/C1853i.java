package k;

import m.N0;

/* renamed from: k.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1853i extends e5.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21946k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21947l;

    /* renamed from: m, reason: collision with root package name */
    public int f21948m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f21949n;

    public C1853i(j jVar) {
        this.f21946k = 0;
        this.f21949n = jVar;
        this.f21947l = false;
        this.f21948m = 0;
    }

    @Override // O.Y
    public final void a() {
        switch (this.f21946k) {
            case 0:
                int i6 = this.f21948m + 1;
                this.f21948m = i6;
                j jVar = (j) this.f21949n;
                if (i6 == jVar.f21950a.size()) {
                    e5.b bVar = jVar.f21953d;
                    if (bVar != null) {
                        bVar.a();
                    }
                    this.f21948m = 0;
                    this.f21947l = false;
                    jVar.e = false;
                    return;
                }
                return;
            default:
                if (!this.f21947l) {
                    ((N0) this.f21949n).f22416a.setVisibility(this.f21948m);
                    return;
                }
                return;
        }
    }

    @Override // e5.b, O.Y
    public void b() {
        switch (this.f21946k) {
            case 1:
                this.f21947l = true;
                return;
            default:
                return;
        }
    }

    @Override // e5.b, O.Y
    public final void c() {
        switch (this.f21946k) {
            case 0:
                if (!this.f21947l) {
                    this.f21947l = true;
                    e5.b bVar = ((j) this.f21949n).f21953d;
                    if (bVar != null) {
                        bVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((N0) this.f21949n).f22416a.setVisibility(0);
                return;
        }
    }

    public C1853i(N0 n02, int i6) {
        this.f21946k = 1;
        this.f21949n = n02;
        this.f21948m = i6;
        this.f21947l = false;
    }
}
