package Z0;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4271k;

    /* renamed from: l, reason: collision with root package name */
    public final o1.f f4272l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q f4273m;

    public /* synthetic */ n(q qVar, o1.f fVar, int i6) {
        this.f4271k = i6;
        this.f4273m = qVar;
        this.f4272l = fVar;
    }

    private final void a() {
        o1.f fVar = this.f4272l;
        fVar.f23281a.a();
        synchronized (fVar.f23282b) {
            synchronized (this.f4273m) {
                try {
                    p pVar = this.f4273m.f4284k;
                    o1.f fVar2 = this.f4272l;
                    pVar.getClass();
                    if (pVar.f4276k.contains(new o(fVar2, s1.f.f23985b))) {
                        q qVar = this.f4273m;
                        o1.f fVar3 = this.f4272l;
                        qVar.getClass();
                        try {
                            fVar3.h(qVar.f4278A, 5);
                        } catch (Throwable th) {
                            throw new C0146b(th);
                        }
                    }
                    this.f4273m.d();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4271k) {
            case 0:
                a();
                return;
            default:
                o1.f fVar = this.f4272l;
                fVar.f23281a.a();
                synchronized (fVar.f23282b) {
                    synchronized (this.f4273m) {
                        try {
                            p pVar = this.f4273m.f4284k;
                            o1.f fVar2 = this.f4272l;
                            pVar.getClass();
                            if (pVar.f4276k.contains(new o(fVar2, s1.f.f23985b))) {
                                this.f4273m.f4280C.a();
                                q qVar = this.f4273m;
                                o1.f fVar3 = this.f4272l;
                                qVar.getClass();
                                try {
                                    fVar3.i(qVar.f4280C, qVar.f4298y, qVar.f4283F);
                                    this.f4273m.j(this.f4272l);
                                } catch (Throwable th) {
                                    throw new C0146b(th);
                                }
                            }
                            this.f4273m.d();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return;
        }
    }
}
