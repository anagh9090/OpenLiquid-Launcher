package V1;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class A extends s {

    /* renamed from: b, reason: collision with root package name */
    public final l f3666b;

    /* renamed from: c, reason: collision with root package name */
    public final r2.g f3667c;

    /* renamed from: d, reason: collision with root package name */
    public final C0132a f3668d;

    public A(int i6, l lVar, r2.g gVar, C0132a c0132a) {
        super(i6);
        this.f3667c = gVar;
        this.f3666b = lVar;
        this.f3668d = c0132a;
        if (i6 == 2 && lVar.f3710b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // V1.s
    public final boolean a(o oVar) {
        return this.f3666b.f3710b;
    }

    @Override // V1.s
    public final T1.d[] b(o oVar) {
        return (T1.d[]) this.f3666b.f3709a;
    }

    @Override // V1.s
    public final void c(Status status) {
        U1.d dVar;
        this.f3668d.getClass();
        if (status.f7102m != null) {
            dVar = new U1.d(status);
        } else {
            dVar = new U1.d(status);
        }
        this.f3667c.c(dVar);
    }

    @Override // V1.s
    public final void d(RuntimeException runtimeException) {
        this.f3667c.c(runtimeException);
    }

    @Override // V1.s
    public final void e(o oVar) {
        r2.g gVar = this.f3667c;
        try {
            l lVar = this.f3666b;
            ((k) ((l) lVar.f3712d).f3712d).D(oVar.f3721l, gVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e4) {
            c(s.g(e4));
        } catch (RuntimeException e6) {
            gVar.c(e6);
        }
    }

    @Override // V1.s
    public final void f(m2.h hVar, boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        Map map = (Map) hVar.f22688m;
        r2.g gVar = this.f3667c;
        map.put(gVar, valueOf);
        g2.g gVar2 = new g2.g(hVar, gVar, 8, false);
        r2.l lVar = gVar.f23886a;
        lVar.getClass();
        lVar.f23896b.h(new r2.i(r2.h.f23887a, gVar2));
        lVar.l();
    }
}
