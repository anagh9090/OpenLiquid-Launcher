package V1;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class z extends s {

    /* renamed from: b, reason: collision with root package name */
    public final r2.g f3759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3760c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3761d;

    public z(int i6, r2.g gVar) {
        super(i6);
        this.f3759b = gVar;
    }

    @Override // V1.s
    public final boolean a(o oVar) {
        switch (this.f3760c) {
            case 0:
                ((w) this.f3761d).f3748a.getClass();
                return true;
            default:
                if (((w) oVar.f3725p.get((g) this.f3761d)) != null) {
                    return true;
                }
                return false;
        }
    }

    @Override // V1.s
    public final T1.d[] b(o oVar) {
        switch (this.f3760c) {
            case 0:
                ((w) this.f3761d).f3748a.getClass();
                return null;
            default:
                return null;
        }
    }

    @Override // V1.s
    public final void c(Status status) {
        this.f3759b.c(new U1.d(status));
    }

    @Override // V1.s
    public final void d(RuntimeException runtimeException) {
        this.f3759b.c(runtimeException);
    }

    @Override // V1.s
    public final void e(o oVar) {
        try {
            h(oVar);
        } catch (DeadObjectException e) {
            c(s.g(e));
            throw e;
        } catch (RemoteException e4) {
            c(s.g(e4));
        } catch (RuntimeException e6) {
            this.f3759b.c(e6);
        }
    }

    @Override // V1.s
    public final /* bridge */ /* synthetic */ void f(m2.h hVar, boolean z5) {
        int i6 = this.f3760c;
    }

    public final void h(o oVar) {
        switch (this.f3760c) {
            case 0:
                g2.g gVar = ((w) this.f3761d).f3748a;
                ((A1.p) ((D1.g) gVar.f21505m).f862c).D(oVar.f3721l, this.f3759b);
                g gVar2 = (g) ((i) ((w) this.f3761d).f3748a.f21504l).f3708c;
                if (gVar2 != null) {
                    oVar.f3725p.put(gVar2, (w) this.f3761d);
                    return;
                }
                return;
            default:
                w wVar = (w) oVar.f3725p.remove((g) this.f3761d);
                r2.g gVar3 = this.f3759b;
                if (wVar != null) {
                    ((M.f) ((D1.g) wVar.f3749b.f2873l).f863d).D(oVar.f3721l, gVar3);
                    i iVar = (i) wVar.f3748a.f21504l;
                    iVar.f3707b = null;
                    iVar.f3708c = null;
                    return;
                }
                gVar3.f23886a.j(Boolean.FALSE);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(g gVar, r2.g gVar2) {
        this(4, gVar2);
        this.f3760c = 1;
        this.f3761d = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(w wVar, r2.g gVar) {
        this(3, gVar);
        this.f3760c = 0;
        this.f3761d = wVar;
    }

    private final /* bridge */ /* synthetic */ void i(m2.h hVar, boolean z5) {
    }

    private final /* bridge */ /* synthetic */ void j(m2.h hVar, boolean z5) {
    }
}
