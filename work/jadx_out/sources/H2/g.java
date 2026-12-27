package H2;

/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1465o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k f1466p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(k kVar, int i6) {
        super(kVar);
        this.f1465o = i6;
        this.f1466p = kVar;
    }

    @Override // H2.h
    public final float a() {
        switch (this.f1465o) {
            case 0:
                k kVar = this.f1466p;
                return kVar.f1483h + kVar.f1484i;
            case 1:
                k kVar2 = this.f1466p;
                return kVar2.f1483h + kVar2.f1485j;
            default:
                return this.f1466p.f1483h;
        }
    }
}
