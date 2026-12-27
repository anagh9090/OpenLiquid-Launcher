package androidx.work;

import J0.b;
import J0.n;
import K0.m;
import T1.j;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import z0.InterfaceC2265b;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC2265b {
    static {
        n.e("WrkMgrInitializer");
    }

    @Override // z0.InterfaceC2265b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // z0.InterfaceC2265b
    public final Object b(Context context) {
        n.c().a(new Throwable[0]);
        m.a0(context, new b(new j(8)));
        return m.Z(context);
    }
}
