package k0;

import H4.l;
import I4.e;
import P4.C0102j;
import P4.C0114w;
import P4.H;
import P4.I;
import java.util.concurrent.CancellationException;
import t.g;
import t.h;
import t.i;
import t.j;
import v4.f;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1855b extends e implements l {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h f21955l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0114w f21956m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1855b(h hVar, C0114w c0114w) {
        super(1);
        this.f21955l = hVar;
        this.f21956m = c0114w;
    }

    @Override // H4.l
    public final Object c(Object obj) {
        I i6;
        H h6;
        Throwable th = (Throwable) obj;
        h hVar = this.f21955l;
        if (th != null) {
            if (th instanceof CancellationException) {
                hVar.f24096d = true;
                j jVar = hVar.f24094b;
                if (jVar != null && jVar.f24099l.cancel(true)) {
                    hVar.f24093a = null;
                    hVar.f24094b = null;
                    hVar.f24095c = null;
                }
            } else {
                hVar.f24096d = true;
                j jVar2 = hVar.f24094b;
                if (jVar2 != null && jVar2.f24099l.i(th)) {
                    hVar.f24093a = null;
                    hVar.f24094b = null;
                    hVar.f24095c = null;
                }
            }
        } else {
            Object s4 = this.f21956m.s();
            if (!(s4 instanceof H)) {
                if (!(s4 instanceof C0102j)) {
                    if (s4 instanceof I) {
                        i6 = (I) s4;
                    } else {
                        i6 = null;
                    }
                    if (i6 != null && (h6 = i6.f2596a) != null) {
                        s4 = h6;
                    }
                    hVar.f24096d = true;
                    j jVar3 = hVar.f24094b;
                    if (jVar3 != null) {
                        i iVar = jVar3.f24099l;
                        iVar.getClass();
                        if (s4 == null) {
                            s4 = g.f24089q;
                        }
                        if (g.f24088p.f(iVar, null, s4)) {
                            g.c(iVar);
                            hVar.f24093a = null;
                            hVar.f24094b = null;
                            hVar.f24095c = null;
                        }
                    }
                } else {
                    throw ((C0102j) s4).f2637a;
                }
            } else {
                throw new IllegalStateException("This job has not completed yet");
            }
        }
        return f.f24398b;
    }
}
