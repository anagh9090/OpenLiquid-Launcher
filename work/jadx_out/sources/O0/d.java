package O0;

import J0.n;
import Q0.i;
import android.os.Build;

/* loaded from: classes.dex */
public final class d extends b {
    static {
        n.e("NetworkNotRoamingCtrlr");
    }

    @Override // O0.b
    public final boolean a(i iVar) {
        if (iVar.f2683j.f1752a == 4) {
            return true;
        }
        return false;
    }

    @Override // O0.b
    public final boolean b(Object obj) {
        N0.a aVar = (N0.a) obj;
        if (Build.VERSION.SDK_INT < 24) {
            n.c().a(new Throwable[0]);
            return !aVar.f2169a;
        }
        if (!aVar.f2169a || !aVar.f2172d) {
            return true;
        }
        return false;
    }
}
