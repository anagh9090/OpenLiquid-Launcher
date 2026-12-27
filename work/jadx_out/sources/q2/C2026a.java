package q2;

import A1.p;
import U1.g;
import U1.h;
import W1.AbstractC0144i;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.internal.ads.AbstractC1379w5;

/* renamed from: q2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2026a extends AbstractC0144i implements U1.c {

    /* renamed from: A, reason: collision with root package name */
    public final p f23473A;

    /* renamed from: B, reason: collision with root package name */
    public final Bundle f23474B;

    /* renamed from: C, reason: collision with root package name */
    public final Integer f23475C;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f23476z;

    public C2026a(Context context, Looper looper, p pVar, Bundle bundle, g gVar, h hVar) {
        super(context, looper, 44, pVar, gVar, hVar);
        this.f23476z = true;
        this.f23473A = pVar;
        this.f23474B = bundle;
        this.f23475C = (Integer) pVar.f57p;
    }

    @Override // W1.AbstractC0140e, U1.c
    public final int e() {
        return 12451000;
    }

    @Override // W1.AbstractC0140e, U1.c
    public final boolean l() {
        return this.f23476z;
    }

    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof C2028c) {
            return (C2028c) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // W1.AbstractC0140e
    public final Bundle s() {
        p pVar = this.f23473A;
        boolean equals = this.f3843c.getPackageName().equals((String) pVar.f52k);
        Bundle bundle = this.f23474B;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) pVar.f52k);
        }
        return bundle;
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.gms.signin.service.START";
    }
}
