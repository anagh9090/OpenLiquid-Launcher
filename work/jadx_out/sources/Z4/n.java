package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class n extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4435m;

    /* renamed from: n, reason: collision with root package name */
    public final int f4436n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4437o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f4438p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, int i6, int i7) {
        super("OkHttp %s ping %08x%08x", new Object[]{pVar.f4452n, Integer.valueOf(i6), Integer.valueOf(i7)});
        this.f4438p = pVar;
        this.f4435m = true;
        this.f4436n = i6;
        this.f4437o = i7;
    }

    @Override // R0.c
    public final void b() {
        int i6 = this.f4436n;
        int i7 = this.f4437o;
        boolean z5 = this.f4435m;
        p pVar = this.f4438p;
        pVar.getClass();
        try {
            pVar.f4446D.p(i6, i7, z5);
        } catch (IOException e) {
            pVar.a(2, 2, e);
        }
    }
}
