package Y1;

import A1.p;
import W1.AbstractC0144i;
import W1.o;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import h2.AbstractC1784b;

/* loaded from: classes.dex */
public final class d extends AbstractC0144i {

    /* renamed from: z, reason: collision with root package name */
    public final o f4109z;

    public d(Context context, Looper looper, p pVar, o oVar, V1.o oVar2, V1.o oVar3) {
        super(context, looper, 270, pVar, oVar2, oVar3);
        this.f4109z = oVar;
    }

    @Override // W1.AbstractC0140e, U1.c
    public final int e() {
        return 203400000;
    }

    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 1);
    }

    @Override // W1.AbstractC0140e
    public final T1.d[] r() {
        return AbstractC1784b.f21621b;
    }

    @Override // W1.AbstractC0140e
    public final Bundle s() {
        this.f4109z.getClass();
        return new Bundle();
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // W1.AbstractC0140e
    public final boolean x() {
        return true;
    }
}
