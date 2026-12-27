package com.google.android.gms.internal.ads;

import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1067p0 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13487a;

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f13488b;

    /* renamed from: c, reason: collision with root package name */
    public final X f13489c;

    public C1067p0(int i6) {
        this.f13487a = i6;
        switch (i6) {
            case 1:
                this.f13488b = new C0660fo(4);
                this.f13489c = new X("image/heif", -1, -1);
                return;
            case 2:
                this.f13488b = new C0660fo(4);
                this.f13489c = new X("image/webp", -1, -1);
                return;
            default:
                this.f13488b = new C0660fo(4);
                this.f13489c = new X("image/avif", -1, -1);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
        int i6 = this.f13487a;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        switch (this.f13487a) {
            case 0:
                this.f13489c.e(j6, j7);
                return;
            case 1:
                this.f13489c.e(j6, j7);
                return;
            default:
                this.f13489c.e(j6, j7);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        int i6 = this.f13487a;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final int h(G g, J j6) {
        switch (this.f13487a) {
            case 0:
                return this.f13489c.h(g, j6);
            case 1:
                return this.f13489c.h(g, j6);
            default:
                return this.f13489c.h(g, j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        switch (this.f13487a) {
            case 0:
                this.f13489c.i(h6);
                return;
            case 1:
                this.f13489c.i(h6);
                return;
            default:
                this.f13489c.i(h6);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        switch (this.f13487a) {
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
        switch (this.f13487a) {
            case 0:
                ((B) g).g(4, false);
                B b2 = (B) g;
                C0660fo c0660fo = this.f13488b;
                c0660fo.f(4);
                b2.D(c0660fo.f12171a, 0, 4, false);
                if (c0660fo.C() != 1718909296) {
                    return false;
                }
                c0660fo.f(4);
                b2.D(c0660fo.f12171a, 0, 4, false);
                if (c0660fo.C() != 1635150182) {
                    return false;
                }
                return true;
            case 1:
                ((B) g).g(4, false);
                B b6 = (B) g;
                C0660fo c0660fo2 = this.f13488b;
                c0660fo2.f(4);
                b6.D(c0660fo2.f12171a, 0, 4, false);
                if (c0660fo2.C() != 1718909296) {
                    return false;
                }
                c0660fo2.f(4);
                b6.D(c0660fo2.f12171a, 0, 4, false);
                if (c0660fo2.C() != 1751476579) {
                    return false;
                }
                return true;
            default:
                C0660fo c0660fo3 = this.f13488b;
                c0660fo3.f(4);
                B b7 = (B) g;
                b7.D(c0660fo3.f12171a, 0, 4, false);
                if (c0660fo3.C() != 1380533830) {
                    return false;
                }
                b7.g(4, false);
                c0660fo3.f(4);
                b7.D(c0660fo3.f12171a, 0, 4, false);
                if (c0660fo3.C() != 1464156752) {
                    return false;
                }
                return true;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void d() {
    }
}
