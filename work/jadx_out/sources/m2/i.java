package m2;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class i extends j2.c {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r2.g f22689l;

    public i(r2.g gVar) {
        this.f22689l = gVar;
    }

    @Override // j2.d
    public final void p3(j2.a aVar) {
        U1.d dVar;
        Status status = aVar.f21871k;
        r2.g gVar = this.f22689l;
        if (status == null) {
            gVar.c(new U1.d(new Status(8, "Got null status from location service", null, null)));
            return;
        }
        if (status.f7100k == 0) {
            gVar.b(Boolean.TRUE);
            return;
        }
        if (status.f7102m != null) {
            dVar = new U1.d(status);
        } else {
            dVar = new U1.d(status);
        }
        gVar.c(dVar);
    }

    @Override // j2.d
    public final void f() {
    }
}
