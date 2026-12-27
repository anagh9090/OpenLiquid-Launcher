package o4;

import android.support.v4.media.session.i;
import com.bumptech.glide.d;
import h4.C1796c;
import java.util.concurrent.Callable;
import l4.AbstractC1894a;

/* renamed from: o4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC1990a extends e5.b implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final Callable f23343k;

    public CallableC1990a(Callable callable) {
        this.f23343k = callable;
    }

    @Override // e5.b
    public final void S(f4.b bVar) {
        C1796c c1796c = new C1796c(AbstractC1894a.f22334a);
        bVar.c(c1796c);
        if (!c1796c.e()) {
            try {
                Object call = this.f23343k.call();
                if (!c1796c.e()) {
                    if (call == null) {
                        bVar.d();
                    } else {
                        bVar.a(call);
                    }
                }
            } catch (Throwable th) {
                d.h0(th);
                if (!c1796c.e()) {
                    bVar.onError(th);
                } else {
                    i.w(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f23343k.call();
    }
}
