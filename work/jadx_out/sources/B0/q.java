package B0;

import java.util.ArrayList;
import r.C2039e;

/* loaded from: classes.dex */
public final class q extends p {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2039e f271k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f272l;

    public q(r rVar, C2039e c2039e) {
        this.f272l = rVar;
        this.f271k = c2039e;
    }

    @Override // B0.n
    public final void c(o oVar) {
        ((ArrayList) this.f271k.get(this.f272l.f274l)).remove(oVar);
        oVar.z(this);
    }
}
