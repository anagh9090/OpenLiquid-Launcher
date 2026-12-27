package T4;

/* loaded from: classes.dex */
public final class C extends E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3321a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final t f3322b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3323c;

    public C(t tVar, d5.i iVar) {
        this.f3322b = tVar;
        this.f3323c = iVar;
    }

    @Override // T4.E
    public final long a() {
        switch (this.f3321a) {
            case 0:
                return ((d5.i) this.f3323c).i();
            default:
                return ((E) this.f3323c).a();
        }
    }

    @Override // T4.E
    public final t b() {
        switch (this.f3321a) {
            case 0:
                return this.f3322b;
            default:
                return this.f3322b;
        }
    }

    @Override // T4.E
    public final void c(d5.g gVar) {
        switch (this.f3321a) {
            case 0:
                gVar.e((d5.i) this.f3323c);
                return;
            default:
                ((E) this.f3323c).c(gVar);
                return;
        }
    }

    public C(E e, t tVar) {
        this.f3323c = e;
        this.f3322b = tVar;
    }
}
