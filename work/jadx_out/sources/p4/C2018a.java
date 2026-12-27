package p4;

import android.support.v4.media.session.i;
import com.bumptech.glide.d;
import f4.f;
import h4.C1796c;
import java.util.concurrent.Callable;
import l4.AbstractC1894a;

/* renamed from: p4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2018a extends i {

    /* renamed from: i, reason: collision with root package name */
    public final Callable f23466i;

    public C2018a(Callable callable) {
        this.f23466i = callable;
    }

    @Override // android.support.v4.media.session.i
    public final void O(f fVar) {
        C1796c c1796c = new C1796c(AbstractC1894a.f22334a);
        fVar.c(c1796c);
        if (!c1796c.e()) {
            try {
                Object call = this.f23466i.call();
                AbstractC1894a.a(call, "The callable returned a null value");
                if (!c1796c.e()) {
                    fVar.a(call);
                }
            } catch (Throwable th) {
                d.h0(th);
                if (!c1796c.e()) {
                    fVar.onError(th);
                } else {
                    i.w(th);
                }
            }
        }
    }
}
