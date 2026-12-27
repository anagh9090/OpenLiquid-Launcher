package Q4;

import P4.AbstractC0108p;
import P4.AbstractC0117z;
import P4.C0109q;
import P4.InterfaceC0115x;
import P4.M;
import P4.V;
import R4.m;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.Up;
import java.util.concurrent.CancellationException;
import y4.h;

/* loaded from: classes.dex */
public final class c extends AbstractC0108p implements InterfaceC0115x {
    private volatile c _immediate;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f2825m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f2826n;

    /* renamed from: o, reason: collision with root package name */
    public final c f2827o;

    public c(Handler handler, boolean z5) {
        c cVar;
        this.f2825m = handler;
        this.f2826n = z5;
        if (z5) {
            cVar = this;
        } else {
            cVar = null;
        }
        this._immediate = cVar;
        c cVar2 = this._immediate;
        if (cVar2 == null) {
            cVar2 = new c(handler, true);
            this._immediate = cVar2;
        }
        this.f2827o = cVar2;
    }

    @Override // P4.AbstractC0108p
    public final void c(h hVar, Runnable runnable) {
        if (!this.f2825m.post(runnable)) {
            CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
            M m5 = (M) hVar.j(C0109q.f2646l);
            if (m5 != null) {
                ((V) m5).f(cancellationException);
            }
            AbstractC0117z.f2658b.c(hVar, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof c) && ((c) obj).f2825m == this.f2825m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2825m);
    }

    @Override // P4.AbstractC0108p
    public final String toString() {
        c cVar;
        String str;
        S4.d dVar = AbstractC0117z.f2657a;
        c cVar2 = m.f3000a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f2827o;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            if (this == cVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.f2825m.toString();
            if (this.f2826n) {
                return Up.n(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }

    @Override // P4.AbstractC0108p
    public final boolean y() {
        if (this.f2826n && I4.d.a(Looper.myLooper(), this.f2825m.getLooper())) {
            return false;
        }
        return true;
    }
}
