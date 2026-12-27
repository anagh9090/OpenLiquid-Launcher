package h5;

/* renamed from: h5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1811o extends I4.e implements H4.l {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f21789l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1799c f21790m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1811o(InterfaceC1799c interfaceC1799c, int i6) {
        super(1);
        this.f21789l = i6;
        this.f21790m = interfaceC1799c;
    }

    @Override // H4.l
    public final Object c(Object obj) {
        switch (this.f21789l) {
            case 0:
                this.f21790m.cancel();
                return v4.f.f24398b;
            default:
                this.f21790m.cancel();
                return v4.f.f24398b;
        }
    }
}
