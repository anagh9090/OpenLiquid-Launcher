package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class k extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4430m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d5.f f4431n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4432o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f4433p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Object[] objArr, int i6, d5.f fVar, int i7, boolean z5) {
        super("OkHttp %s Push Data[%s]", objArr);
        this.f4433p = pVar;
        this.f4430m = i6;
        this.f4431n = fVar;
        this.f4432o = i7;
    }

    @Override // R0.c
    public final void b() {
        try {
            z zVar = this.f4433p.f4458t;
            d5.f fVar = this.f4431n;
            int i6 = this.f4432o;
            zVar.getClass();
            fVar.L(i6);
            this.f4433p.f4446D.y(this.f4430m, 6);
            synchronized (this.f4433p) {
                this.f4433p.f4448F.remove(Integer.valueOf(this.f4430m));
            }
        } catch (IOException unused) {
        }
    }
}
