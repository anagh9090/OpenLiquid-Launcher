package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class g extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4419m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4420n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f4421o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar, Object[] objArr, int i6, int i7) {
        super("OkHttp %s stream %d", objArr);
        this.f4421o = pVar;
        this.f4419m = i6;
        this.f4420n = i7;
    }

    @Override // R0.c
    public final void b() {
        p pVar = this.f4421o;
        try {
            pVar.f4446D.y(this.f4419m, this.f4420n);
        } catch (IOException e) {
            pVar.a(2, 2, e);
        }
    }
}
