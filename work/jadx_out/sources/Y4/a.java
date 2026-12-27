package Y4;

import d5.k;
import d5.v;
import d5.x;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class a implements v {

    /* renamed from: k, reason: collision with root package name */
    public final k f4128k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4129l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f4130m;

    public a(g gVar) {
        this.f4130m = gVar;
        this.f4128k = new k(gVar.f4146c.f21244l.b());
    }

    public final void a() {
        g gVar = this.f4130m;
        int i6 = gVar.e;
        if (i6 == 6) {
            return;
        }
        if (i6 == 5) {
            k kVar = this.f4128k;
            x xVar = kVar.e;
            kVar.e = x.f21256d;
            xVar.a();
            xVar.b();
            gVar.e = 6;
            return;
        }
        throw new IllegalStateException("state: " + gVar.e);
    }

    @Override // d5.v
    public final x b() {
        return this.f4128k;
    }

    @Override // d5.v
    public long m(d5.f fVar, long j6) {
        g gVar = this.f4130m;
        try {
            return gVar.f4146c.m(fVar, j6);
        } catch (IOException e) {
            gVar.f4145b.i();
            a();
            throw e;
        }
    }
}
