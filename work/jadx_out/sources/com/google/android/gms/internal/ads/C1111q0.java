package com.google.android.gms.internal.ads;

import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1111q0 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13739a;

    /* renamed from: b, reason: collision with root package name */
    public final F f13740b;

    public C1111q0(int i6) {
        this.f13739a = i6;
        switch (i6) {
            case 1:
                this.f13740b = new X("image/png", 35152, 2);
                return;
            case 2:
                this.f13740b = new C1462y0();
                return;
            default:
                this.f13740b = new X("image/bmp", 16973, 2);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
        int i6 = this.f13739a;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        switch (this.f13739a) {
            case 0:
                ((X) this.f13740b).e(j6, j7);
                return;
            case 1:
                ((X) this.f13740b).e(j6, j7);
                return;
            default:
                ((C1462y0) this.f13740b).e(j6, j7);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        int i6 = this.f13739a;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final int h(G g, J j6) {
        switch (this.f13739a) {
            case 0:
                return ((X) this.f13740b).h(g, j6);
            case 1:
                return ((X) this.f13740b).h(g, j6);
            default:
                return ((C1462y0) this.f13740b).h(g, j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        switch (this.f13739a) {
            case 0:
                ((X) this.f13740b).i(h6);
                return;
            case 1:
                ((X) this.f13740b).i(h6);
                return;
            default:
                ((C1462y0) this.f13740b).f15480b = h6;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        switch (this.f13739a) {
            case 0:
                C1104pu c1104pu = AbstractC1191ru.f14031l;
                return Iu.f8795o;
            case 1:
                C1104pu c1104pu2 = AbstractC1191ru.f14031l;
                return Iu.f8795o;
            default:
                C1104pu c1104pu3 = AbstractC1191ru.f14031l;
                return Iu.f8795o;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        switch (this.f13739a) {
            case 0:
                return ((X) this.f13740b).k(g);
            case 1:
                return ((X) this.f13740b).k(g);
            default:
                return ((C1462y0) this.f13740b).k(g);
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void d() {
    }
}
