package R0;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ K0.m f2860m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ UUID f2861n;

    public a(K0.m mVar, UUID uuid) {
        this.f2860m = mVar;
        this.f2861n = uuid;
    }

    @Override // R0.c
    public final void c() {
        K0.m mVar = this.f2860m;
        WorkDatabase workDatabase = mVar.f1846m;
        workDatabase.c();
        try {
            c.a(mVar, this.f2861n.toString());
            workDatabase.m();
            workDatabase.j();
            K0.d.a(mVar.f1845l, mVar.f1846m, mVar.f1848o);
        } catch (Throwable th) {
            workDatabase.j();
            throw th;
        }
    }
}
