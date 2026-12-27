package O0;

import J0.n;
import Q0.i;
import android.os.Build;

/* loaded from: classes.dex */
public final class c extends b {
    static {
        n.e("NetworkMeteredCtrlr");
    }

    @Override // O0.b
    public final boolean a(i iVar) {
        if (iVar.f2683j.f1752a == 5) {
            return true;
        }
        return false;
    }

    @Override // O0.b
    public final boolean b(Object obj) {
        N0.a aVar = (N0.a) obj;
        if (Build.VERSION.SDK_INT < 26) {
            n.c().a(new Throwable[0]);
            return !aVar.f2169a;
        }
        if (!aVar.f2169a || !aVar.f2171c) {
            return true;
        }
        return false;
    }
}
