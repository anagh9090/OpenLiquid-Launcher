package P4;

import java.util.concurrent.CancellationException;
import y4.InterfaceC2257c;

/* renamed from: P4.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0116y extends S4.h {

    /* renamed from: m, reason: collision with root package name */
    public int f2656m;

    public AbstractC0116y(int i6) {
        super(0L, S4.j.g);
        this.f2656m = i6;
    }

    public abstract void a(Object obj, CancellationException cancellationException);

    public abstract InterfaceC2257c b();

    public Throwable e(Object obj) {
        C0102j c0102j;
        if (obj instanceof C0102j) {
            c0102j = (C0102j) obj;
        } else {
            c0102j = null;
        }
        if (c0102j == null) {
            return null;
        }
        return c0102j.f2637a;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            com.bumptech.glide.d.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        I4.d.b(th);
        AbstractC0111t.d(b().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        r5 = (P4.M) r5.j(P4.C0109q.f2646l);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj = v4.f.f24398b;
        J0.n nVar = this.f3157l;
        try {
            InterfaceC2257c b2 = b();
            I4.d.c(b2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            R4.f fVar = (R4.f) b2;
            A4.c cVar = fVar.f2975o;
            Object obj2 = fVar.f2977q;
            y4.h hVar = cVar.f166l;
            I4.d.b(hVar);
            Object g = R4.a.g(hVar, obj2);
            if (g != R4.a.e) {
                AbstractC0111t.h(cVar, hVar);
            }
            try {
                y4.h hVar2 = cVar.f166l;
                I4.d.b(hVar2);
                Object h6 = h();
                Throwable e = e(h6);
                if (e == null) {
                    int i6 = this.f2656m;
                    boolean z5 = true;
                    if (i6 != 1 && i6 != 2) {
                        z5 = false;
                    }
                }
                M m5 = null;
                if (m5 != null && !m5.a()) {
                    CancellationException o5 = ((V) m5).o();
                    a(h6, o5);
                    cVar.d(com.bumptech.glide.e.s(o5));
                } else if (e != null) {
                    cVar.d(com.bumptech.glide.e.s(e));
                } else {
                    cVar.d(f(h6));
                }
                R4.a.b(hVar, g);
                try {
                    nVar.getClass();
                } catch (Throwable th) {
                    obj = com.bumptech.glide.e.s(th);
                }
                g(null, v4.d.a(obj));
            } catch (Throwable th2) {
                R4.a.b(hVar, g);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                nVar.getClass();
            } catch (Throwable th4) {
                obj = com.bumptech.glide.e.s(th4);
            }
            g(th3, v4.d.a(obj));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
