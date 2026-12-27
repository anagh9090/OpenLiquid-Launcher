package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class h extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4422m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f4423n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f4424o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p pVar, Object[] objArr, int i6, long j6) {
        super("OkHttp Window Update %s stream %d", objArr);
        this.f4424o = pVar;
        this.f4422m = i6;
        this.f4423n = j6;
    }

    @Override // R0.c
    public final void b() {
        p pVar = this.f4424o;
        try {
            pVar.f4446D.A(this.f4422m, this.f4423n);
        } catch (IOException e) {
            pVar.a(2, 2, e);
        }
    }
}
