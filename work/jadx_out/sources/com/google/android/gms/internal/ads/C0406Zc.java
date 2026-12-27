package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.Zc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0406Zc implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11202a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f11203b;

    /* renamed from: c, reason: collision with root package name */
    public final C1518zC f11204c;

    public /* synthetic */ C0406Zc(C1430xC c1430xC, C1518zC c1518zC, int i6) {
        this.f11202a = i6;
        this.f11203b = c1430xC;
        this.f11204c = c1518zC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f11202a) {
            case 0:
                return new C1049oj(8, (C0162a) this.f11204c.f15760a, (C0394Xc) this.f11203b.e());
            case 1:
                return new C0483bl((C1073p6) this.f11203b.e(), (C0924lq) this.f11204c.f15760a);
            case 2:
                Context context = (Context) this.f11203b.e();
                C1440xf c1440xf = (C1440xf) this.f11204c.f15760a;
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C1228sn(context, c1440xf, c0250Ad, 0);
            case 3:
                return new C1316un((Context) this.f11203b.e(), (C1440xf) this.f11204c.f15760a, 0);
            case 4:
                return new C1536zn((Context) this.f11203b.e(), (C1528zf) this.f11204c.f15760a);
            case 5:
                return new C1316un((Context) this.f11203b.e(), (C0273Df) this.f11204c.f15760a, 1);
            default:
                return new C1316un((Context) this.f11203b.e(), (C0294Gf) this.f11204c.f15760a, 2);
        }
    }

    public C0406Zc(C1518zC c1518zC, C1430xC c1430xC) {
        this.f11202a = 0;
        this.f11204c = c1518zC;
        this.f11203b = c1430xC;
    }
}
