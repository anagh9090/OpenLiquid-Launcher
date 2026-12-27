package androidx.emoji2.text;

import java.util.ArrayList;
import m3.C1956d;

/* loaded from: classes.dex */
public final class d extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V1.i f5954i;

    public d(V1.i iVar) {
        this.f5954i = iVar;
    }

    @Override // e2.e
    public final void F(Throwable th) {
        ((h) this.f5954i.f3706a).d(th);
    }

    @Override // e2.e
    public final void G(C1956d c1956d) {
        V1.i iVar = this.f5954i;
        iVar.f3708c = c1956d;
        iVar.f3707b = new m2.h((C1956d) iVar.f3708c, new P2.e(25), ((h) iVar.f3706a).f5965h);
        h hVar = (h) iVar.f3706a;
        hVar.getClass();
        ArrayList arrayList = new ArrayList();
        hVar.f5960a.writeLock().lock();
        try {
            hVar.f5962c = 1;
            arrayList.addAll(hVar.f5961b);
            hVar.f5961b.clear();
            hVar.f5960a.writeLock().unlock();
            hVar.f5963d.post(new G0.n(arrayList, hVar.f5962c, (Throwable) null));
        } catch (Throwable th) {
            hVar.f5960a.writeLock().unlock();
            throw th;
        }
    }
}
