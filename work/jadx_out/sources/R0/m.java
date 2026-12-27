package R0;

import android.content.Context;
import androidx.work.ListenableWorker;
import java.io.Serializable;
import java.util.UUID;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2882k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S0.k f2883l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n f2884m;

    public /* synthetic */ m(n nVar, S0.k kVar, int i6) {
        this.f2882k = i6;
        this.f2884m = nVar;
        this.f2883l = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [W2.a, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        S0.k kVar = this.f2883l;
        n nVar = this.f2884m;
        switch (this.f2882k) {
            case 0:
                kVar.l(nVar.f2889n.getForegroundInfoAsync());
                return;
            default:
                S0.k kVar2 = nVar.f2886k;
                ListenableWorker listenableWorker = nVar.f2889n;
                try {
                    J0.h hVar = (J0.h) kVar.get();
                    Q0.i iVar = nVar.f2888m;
                    if (hVar != null) {
                        J0.n c6 = J0.n.c();
                        int i6 = n.f2885q;
                        String str = iVar.f2678c;
                        c6.a(new Throwable[0]);
                        listenableWorker.setRunInForeground(true);
                        p pVar = nVar.f2890o;
                        Context context = nVar.f2887l;
                        UUID id = listenableWorker.getId();
                        pVar.getClass();
                        ?? obj = new Object();
                        pVar.f2898a.o(new o((Object) pVar, (Object) obj, (Serializable) id, (Object) hVar, (Object) context, 0));
                        kVar2.l(obj);
                        return;
                    }
                    throw new IllegalStateException("Worker was marked important (" + iVar.f2678c + ") but did not provide ForegroundInfo");
                } catch (Throwable th) {
                    kVar2.k(th);
                    return;
                }
        }
    }
}
