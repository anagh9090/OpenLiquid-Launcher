package h5;

import B1.C0053y0;
import B1.X0;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.W2;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import m4.C1964a;
import p.BinderC1995c;
import r2.InterfaceC2092a;
import u1.AbstractC2152h;
import u1.C2147c;
import u1.C2148d;

/* renamed from: h5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1812p implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21791k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21792l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f21793m;

    public /* synthetic */ RunnableC1812p(int i6, Object obj, Object obj2) {
        this.f21791k = i6;
        this.f21792l = obj;
        this.f21793m = obj2;
    }

    private final void a() {
        synchronized (((r2.i) this.f21793m).f23890l) {
            try {
                r2.c cVar = (r2.c) ((r2.i) this.f21793m).f23891m;
                if (cVar != null) {
                    Exception c6 = ((r2.l) this.f21792l).c();
                    W1.w.e(c6);
                    cVar.H(c6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        synchronized (((r2.i) this.f21793m).f23890l) {
            try {
                r2.d dVar = (r2.d) ((r2.i) this.f21793m).f23891m;
                if (dVar != null) {
                    dVar.a(((r2.l) this.f21792l).d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21791k) {
            case 0:
                com.bumptech.glide.d.D((C1813q) this.f21792l).d(com.bumptech.glide.e.s((Exception) this.f21793m));
                return;
            case 1:
                ((e5.b) this.f21793m).R((C1964a) this.f21792l);
                return;
            case 2:
                ((BinderC1995c) this.f21793m).f23382l.c((Bundle) this.f21792l);
                return;
            case 3:
                if (((r2.l) this.f21792l).f23898d) {
                    ((r2.l) ((r2.i) this.f21793m).f23891m).i();
                    return;
                }
                try {
                    ((r2.l) ((r2.i) this.f21793m).f23891m).h(((InterfaceC2092a) ((r2.i) this.f21793m).f23890l).p((r2.l) this.f21792l));
                    return;
                } catch (r2.f e) {
                    if (e.getCause() instanceof Exception) {
                        ((r2.l) ((r2.i) this.f21793m).f23891m).g((Exception) e.getCause());
                        return;
                    } else {
                        ((r2.l) ((r2.i) this.f21793m).f23891m).g(e);
                        return;
                    }
                } catch (Exception e4) {
                    ((r2.l) ((r2.i) this.f21793m).f23891m).g(e4);
                    return;
                }
            case 4:
                r2.i iVar = (r2.i) this.f21793m;
                try {
                    r2.l lVar = (r2.l) ((InterfaceC2092a) iVar.f23890l).p((r2.l) this.f21792l);
                    if (lVar == null) {
                        iVar.H(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    r2.j jVar = r2.h.f23888b;
                    r2.i iVar2 = new r2.i((Executor) jVar, (r2.d) iVar);
                    com.bumptech.glide.manager.w wVar = lVar.f23896b;
                    wVar.h(iVar2);
                    lVar.l();
                    wVar.h(new r2.i((Executor) jVar, (r2.c) iVar));
                    lVar.l();
                    wVar.h(new r2.i(jVar, iVar));
                    lVar.l();
                    return;
                } catch (r2.f e6) {
                    if (e6.getCause() instanceof Exception) {
                        ((r2.l) iVar.f23891m).g((Exception) e6.getCause());
                        return;
                    } else {
                        ((r2.l) iVar.f23891m).g(e6);
                        return;
                    }
                } catch (Exception e7) {
                    ((r2.l) iVar.f23891m).g(e7);
                    return;
                }
            case 5:
                synchronized (((r2.i) this.f21793m).f23890l) {
                    try {
                        r2.b bVar = (r2.b) ((r2.i) this.f21793m).f23891m;
                        if (bVar != null) {
                            bVar.d((r2.l) this.f21792l);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 6:
                a();
                return;
            case 7:
                b();
                return;
            case 8:
                r2.l lVar2 = (r2.l) this.f21792l;
                try {
                    lVar2.h(((Callable) this.f21793m).call());
                    return;
                } catch (Exception e8) {
                    lVar2.g(e8);
                    return;
                } catch (Throwable th2) {
                    lVar2.g(new RuntimeException(th2));
                    return;
                }
            case 9:
                C0053y0 c0053y0 = (C0053y0) this.f21793m;
                C2147c c2147c = (C2147c) this.f21792l;
                c2147c.getClass();
                try {
                    c2147c.f24263b.u3(X0.a(c2147c.f24262a, c0053y0));
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            case 10:
                AbstractC2152h abstractC2152h = (AbstractC2152h) this.f21792l;
                try {
                    abstractC2152h.f24275k.e(((C2148d) this.f21793m).f24264a);
                    return;
                } catch (IllegalStateException e9) {
                    C0363Sb.b(abstractC2152h.getContext()).c("BaseAdView.loadAd", e9);
                    return;
                }
            case 11:
                V.e eVar = ((SwipeDismissBehavior) this.f21793m).f16051a;
                if (eVar != null && eVar.g()) {
                    WeakHashMap weakHashMap = O.S.f2213a;
                    ((View) this.f21792l).postOnAnimation(this);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f21792l;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((P0) this.f21793m).f((W2) obj);
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1812p(Object obj, Object obj2, int i6, boolean z5) {
        this.f21791k = i6;
        this.f21793m = obj;
        this.f21792l = obj2;
    }

    public RunnableC1812p(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z5) {
        this.f21791k = 11;
        this.f21793m = swipeDismissBehavior;
        this.f21792l = view;
    }
}
