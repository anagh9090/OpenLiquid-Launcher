package g2;

import W1.AbstractC0144i;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: g2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1767b extends AbstractC0144i {
    @Override // W1.AbstractC0140e, U1.c
    public final int e() {
        return 212800000;
    }

    @Override // W1.AbstractC0140e
    public final /* synthetic */ IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        if (queryLocalInterface instanceof c) {
            return (c) queryLocalInterface;
        }
        return new c(iBinder);
    }

    @Override // W1.AbstractC0140e
    public final T1.d[] r() {
        return Q1.d.f2706b;
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.gms.appset.service.START";
    }

    @Override // W1.AbstractC0140e
    public final boolean x() {
        return true;
    }
}
