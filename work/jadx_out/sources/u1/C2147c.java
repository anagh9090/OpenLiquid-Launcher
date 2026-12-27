package u1;

import B1.C;
import B1.C0053y0;
import B1.X0;
import B1.r;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.T7;
import h5.RunnableC1812p;

/* renamed from: u1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2147c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f24262a;

    /* renamed from: b, reason: collision with root package name */
    public final C f24263b;

    public C2147c(Context context, C c6) {
        this.f24262a = context;
        this.f24263b = c6;
    }

    public final void a(C2148d c2148d) {
        C0053y0 c0053y0 = c2148d.f24264a;
        Context context = this.f24262a;
        AbstractC1293u7.a(context);
        if (((Boolean) T7.f10281c.t()).booleanValue()) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new RunnableC1812p(9, this, c0053y0));
                return;
            }
        }
        try {
            this.f24263b.u3(X0.a(context, c0053y0));
        } catch (RemoteException unused) {
            E1.k.f();
        }
    }
}
