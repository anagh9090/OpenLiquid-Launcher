package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class i extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4425m = 1;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f4426n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, Object[] objArr) {
        super("OkHttp %s ping", objArr);
        this.f4426n = pVar;
    }

    @Override // R0.c
    public final void b() {
        switch (this.f4425m) {
            case 0:
                p pVar = (p) this.f4426n;
                pVar.getClass();
                try {
                    pVar.f4446D.p(2, 0, false);
                    return;
                } catch (IOException e) {
                    pVar.a(2, 2, e);
                    return;
                }
            default:
                p pVar2 = (p) ((o) this.f4426n).f4440n;
                pVar2.f4450l.a(pVar2);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Object[] objArr) {
        super("OkHttp %s settings", objArr);
        this.f4426n = oVar;
    }
}
