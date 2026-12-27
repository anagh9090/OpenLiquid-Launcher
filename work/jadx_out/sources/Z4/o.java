package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class o extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4439m = 1;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f4440n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f4441o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, s sVar) {
        super("OkHttp %s", new Object[]{pVar.f4452n});
        this.f4440n = pVar;
        this.f4441o = sVar;
    }

    @Override // R0.c
    public final void b() {
        long j6;
        boolean z5;
        v[] vVarArr = null;
        switch (this.f4439m) {
            case 0:
                v vVar = (v) this.f4441o;
                o oVar = (o) this.f4440n;
                try {
                    ((p) oVar.f4440n).f4450l.b(vVar);
                    return;
                } catch (IOException e) {
                    a5.j.f4708a.m(4, "Http2Connection.Listener failure for " + ((p) oVar.f4440n).f4452n, e);
                    try {
                        vVar.c(2, e);
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            case 1:
                o oVar2 = (o) this.f4440n;
                E1.h hVar = (E1.h) this.f4441o;
                synchronized (((p) oVar2.f4440n).f4446D) {
                    synchronized (((p) oVar2.f4440n)) {
                        try {
                            int h6 = ((p) oVar2.f4440n).f4444B.h();
                            E1.h hVar2 = ((p) oVar2.f4440n).f4444B;
                            hVar2.getClass();
                            for (int i6 = 0; i6 < 10; i6++) {
                                if (((1 << i6) & hVar.f1070k) != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    hVar2.j(i6, ((int[]) hVar.f1071l)[i6]);
                                }
                            }
                            int h7 = ((p) oVar2.f4440n).f4444B.h();
                            if (h7 != -1 && h7 != h6) {
                                j6 = h7 - h6;
                                if (!((p) oVar2.f4440n).f4451m.isEmpty()) {
                                    vVarArr = (v[]) ((p) oVar2.f4440n).f4451m.values().toArray(new v[((p) oVar2.f4440n).f4451m.size()]);
                                }
                            } else {
                                j6 = 0;
                            }
                        } finally {
                        }
                    }
                    try {
                        p pVar = (p) oVar2.f4440n;
                        pVar.f4446D.a(pVar.f4444B);
                    } catch (IOException e4) {
                        ((p) oVar2.f4440n).a(2, 2, e4);
                    }
                }
                if (vVarArr != null) {
                    for (v vVar2 : vVarArr) {
                        synchronized (vVar2) {
                            vVar2.f4493b += j6;
                            if (j6 > 0) {
                                vVar2.notifyAll();
                            }
                        }
                    }
                }
                p.f4442G.execute(new i(oVar2, new Object[]{((p) oVar2.f4440n).f4452n}));
                return;
            default:
                p pVar2 = (p) this.f4440n;
                s sVar = (s) this.f4441o;
                try {
                    sVar.g(this);
                    do {
                    } while (sVar.c(false, this));
                    pVar2.a(1, 6, null);
                } catch (IOException e6) {
                    pVar2.a(2, 2, e6);
                } catch (Throwable th) {
                    pVar2.a(3, 3, null);
                    U4.b.c(sVar);
                    throw th;
                }
                U4.b.c(sVar);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(o oVar, Object[] objArr, v vVar) {
        super("OkHttp %s stream %d", objArr);
        this.f4440n = oVar;
        this.f4441o = vVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(o oVar, Object[] objArr, E1.h hVar) {
        super("OkHttp %s ACK Settings", objArr);
        this.f4440n = oVar;
        this.f4441o = hVar;
    }
}
