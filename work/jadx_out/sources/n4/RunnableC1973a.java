package n4;

import android.support.v4.media.session.i;
import com.bumptech.glide.d;
import com.luutinhit.launcherios.activity.u;
import f4.f;
import g4.e;
import h4.C1796c;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k4.EnumC1870a;

/* renamed from: n4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1973a extends AtomicReference implements f4.a, InterfaceC1795b, Runnable, f {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23228k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f23229l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f23230m;

    /* renamed from: n, reason: collision with root package name */
    public Object f23231n;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1973a(f4.a aVar, e eVar) {
        this.f23228k = 0;
        this.f23229l = (AtomicReference) aVar;
        this.f23230m = eVar;
    }

    @Override // f4.f
    public void a(Object obj) {
        ((f) this.f23229l).a(obj);
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        switch (this.f23228k) {
            case 0:
                EnumC1870a.a(this);
                return;
            case 1:
                EnumC1870a.a(this);
                C1796c c1796c = (C1796c) this.f23230m;
                c1796c.getClass();
                EnumC1870a.a(c1796c);
                return;
            default:
                EnumC1870a.a(this);
                C1796c c1796c2 = (C1796c) this.f23230m;
                c1796c2.getClass();
                EnumC1870a.a(c1796c2);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.concurrent.atomic.AtomicReference, f4.a] */
    @Override // f4.a, f4.f
    public final void c(InterfaceC1795b interfaceC1795b) {
        switch (this.f23228k) {
            case 0:
                if (EnumC1870a.f(this, interfaceC1795b)) {
                    ((AtomicReference) this.f23229l).c(this);
                    return;
                }
                return;
            case 1:
                EnumC1870a.f(this, interfaceC1795b);
                return;
            default:
                EnumC1870a.f(this, interfaceC1795b);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.concurrent.atomic.AtomicReference, f4.a] */
    @Override // f4.a, f4.b
    public void d() {
        switch (this.f23228k) {
            case 0:
                e eVar = (e) this.f23230m;
                eVar.getClass();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar.c(this));
                return;
            default:
                ((AtomicReference) this.f23229l).d();
                return;
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        switch (this.f23228k) {
            case 0:
                return EnumC1870a.c((InterfaceC1795b) get());
            case 1:
                return EnumC1870a.c((InterfaceC1795b) get());
            default:
                return EnumC1870a.c((InterfaceC1795b) get());
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.atomic.AtomicReference, f4.a] */
    @Override // f4.a, f4.f
    public final void onError(Throwable th) {
        switch (this.f23228k) {
            case 0:
                this.f23231n = th;
                e eVar = (e) this.f23230m;
                eVar.getClass();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar.c(this));
                return;
            case 1:
                ((AtomicReference) this.f23229l).onError(th);
                return;
            default:
                ((f) this.f23229l).onError(th);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.atomic.AtomicReference, f4.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23228k) {
            case 0:
                Throwable th = (Throwable) this.f23231n;
                ?? r12 = (AtomicReference) this.f23229l;
                if (th != null) {
                    this.f23231n = null;
                    r12.onError(th);
                    return;
                } else {
                    r12.d();
                    return;
                }
            case 1:
                u uVar = (u) this.f23231n;
                uVar.getClass();
                try {
                    uVar.u(this);
                    return;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th2) {
                    d.h0(th2);
                    i.w(th2);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
            default:
                ((i) this.f23231n).N(this);
                return;
        }
    }

    public RunnableC1973a(f fVar, i iVar) {
        this.f23228k = 2;
        this.f23229l = fVar;
        this.f23231n = iVar;
        this.f23230m = new C1796c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1973a(f4.a aVar, u uVar) {
        this.f23228k = 1;
        this.f23229l = (AtomicReference) aVar;
        this.f23231n = uVar;
        this.f23230m = new C1796c();
    }
}
