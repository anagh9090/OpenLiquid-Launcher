package m2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C0431ad;

/* loaded from: classes.dex */
public final class j extends j2.c {

    /* renamed from: l, reason: collision with root package name */
    public final r2.g f22690l;

    /* renamed from: m, reason: collision with root package name */
    public final C0431ad f22691m;

    public j(r2.g gVar, C0431ad c0431ad) {
        this.f22690l = gVar;
        this.f22691m = c0431ad;
    }

    @Override // j2.d
    public final void f() {
        this.f22691m.c();
    }

    @Override // j2.d
    public final void p3(j2.a aVar) {
        Status status = aVar.f21871k;
        int i6 = status.f7100k;
        r2.g gVar = this.f22690l;
        if (i6 <= 0) {
            gVar.b(null);
        } else {
            gVar.a(new U1.d(status));
        }
    }
}
