package p4;

import android.support.v4.media.session.i;
import f4.e;
import f4.f;
import h4.C1796c;
import h4.InterfaceC1795b;
import k4.EnumC1870a;
import n4.RunnableC1973a;
import o4.RunnableC1991b;

/* renamed from: p4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2019b extends i {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f23467i;

    /* renamed from: j, reason: collision with root package name */
    public final i f23468j;

    /* renamed from: k, reason: collision with root package name */
    public final e f23469k;

    public /* synthetic */ C2019b(i iVar, e eVar, int i6) {
        this.f23467i = i6;
        this.f23468j = iVar;
        this.f23469k = eVar;
    }

    @Override // android.support.v4.media.session.i
    public final void O(f fVar) {
        switch (this.f23467i) {
            case 0:
                this.f23468j.N(new RunnableC1991b(fVar, (g4.e) this.f23469k, 1));
                return;
            default:
                RunnableC1973a runnableC1973a = new RunnableC1973a(fVar, this.f23468j);
                fVar.c(runnableC1973a);
                InterfaceC1795b b2 = this.f23469k.b(runnableC1973a);
                C1796c c1796c = (C1796c) runnableC1973a.f23230m;
                c1796c.getClass();
                EnumC1870a.d(c1796c, b2);
                return;
        }
    }
}
