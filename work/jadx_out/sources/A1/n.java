package A1;

import K1.C0064a;
import android.content.Context;
import android.net.Uri;
import com.google.android.gms.ads.internal.util.F;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.K4;
import com.google.android.gms.internal.ads.L4;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* loaded from: classes.dex */
public final class n implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f48k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f49l;

    public /* synthetic */ n(int i6, Object obj) {
        this.f48k = i6;
        this.f49l = obj;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [I0.h, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f48k) {
            case 0:
                q qVar = (q) this.f49l;
                String str = qVar.f58k.f1050k;
                Context context = qVar.f61n;
                K4.t(context, false);
                return new L4(new K4(context, str, false));
            case 1:
                ?? obj = new Object();
                obj.f1532a = (JsReplyProxyBoundaryInterface) this.f49l;
                return obj;
            case 2:
                return ((C0064a) this.f49l).getViewSignals();
            case 3:
                synchronized (((V0.d) this.f49l)) {
                    try {
                        V0.d dVar = (V0.d) this.f49l;
                        if (dVar.f3653s != null) {
                            dVar.F();
                            if (((V0.d) this.f49l).y()) {
                                ((V0.d) this.f49l).D();
                                ((V0.d) this.f49l).f3655u = 0;
                            }
                            return null;
                        }
                        return null;
                    } finally {
                    }
                }
            default:
                F f6 = J.f6997l;
                J j6 = r.f67A.f70c;
                return J.l((Uri) this.f49l);
        }
    }
}
