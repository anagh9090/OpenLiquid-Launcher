package o4;

import f4.f;
import g4.e;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k4.EnumC1870a;

/* renamed from: o4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1991b extends AtomicReference implements f4.b, InterfaceC1795b, Runnable, f {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23344k;

    /* renamed from: l, reason: collision with root package name */
    public final e f23345l;

    /* renamed from: m, reason: collision with root package name */
    public Object f23346m;

    /* renamed from: n, reason: collision with root package name */
    public Throwable f23347n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f23348o;

    public /* synthetic */ RunnableC1991b(Object obj, e eVar, int i6) {
        this.f23344k = i6;
        this.f23348o = obj;
        this.f23345l = eVar;
    }

    @Override // f4.b
    public final void a(Object obj) {
        switch (this.f23344k) {
            case 0:
                this.f23346m = obj;
                e eVar = this.f23345l;
                eVar.getClass();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar.c(this));
                return;
            default:
                this.f23346m = obj;
                e eVar2 = this.f23345l;
                eVar2.getClass();
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar2.c(this));
                return;
        }
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        switch (this.f23344k) {
            case 0:
                EnumC1870a.a(this);
                return;
            default:
                EnumC1870a.a(this);
                return;
        }
    }

    @Override // f4.b
    public final void c(InterfaceC1795b interfaceC1795b) {
        switch (this.f23344k) {
            case 0:
                if (EnumC1870a.f(this, interfaceC1795b)) {
                    ((f4.b) this.f23348o).c(this);
                    return;
                }
                return;
            default:
                if (EnumC1870a.f(this, interfaceC1795b)) {
                    ((f) this.f23348o).c(this);
                    return;
                }
                return;
        }
    }

    @Override // f4.b
    public void d() {
        e eVar = this.f23345l;
        eVar.getClass();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        EnumC1870a.d(this, eVar.c(this));
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        switch (this.f23344k) {
            case 0:
                return EnumC1870a.c((InterfaceC1795b) get());
            default:
                return EnumC1870a.c((InterfaceC1795b) get());
        }
    }

    @Override // f4.b
    public final void onError(Throwable th) {
        switch (this.f23344k) {
            case 0:
                this.f23347n = th;
                e eVar = this.f23345l;
                eVar.getClass();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar.c(this));
                return;
            default:
                this.f23347n = th;
                e eVar2 = this.f23345l;
                eVar2.getClass();
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                EnumC1870a.d(this, eVar2.c(this));
                return;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23344k) {
            case 0:
                Throwable th = this.f23347n;
                f4.b bVar = (f4.b) this.f23348o;
                if (th != null) {
                    this.f23347n = null;
                    bVar.onError(th);
                    return;
                }
                Object obj = this.f23346m;
                if (obj != null) {
                    this.f23346m = null;
                    bVar.a(obj);
                    return;
                } else {
                    bVar.d();
                    return;
                }
            default:
                Throwable th2 = this.f23347n;
                f fVar = (f) this.f23348o;
                if (th2 != null) {
                    fVar.onError(th2);
                    return;
                } else {
                    fVar.a(this.f23346m);
                    return;
                }
        }
    }
}
