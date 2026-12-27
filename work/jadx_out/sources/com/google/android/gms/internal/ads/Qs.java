package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes.dex */
public final class Qs {

    /* renamed from: a, reason: collision with root package name */
    public final Ss f9909a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9910b = true;

    public Qs(Ss ss) {
        this.f9909a = ss;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.Ss] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static Qs a(Context context, String str) {
        ?? abstractC1379w5;
        try {
            try {
                try {
                    IBinder b2 = e2.d.c(context, e2.d.f21279b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (b2 == null) {
                        abstractC1379w5 = 0;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        if (queryLocalInterface instanceof Ss) {
                            abstractC1379w5 = (Ss) queryLocalInterface;
                        } else {
                            abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.gass.internal.clearcut.IGassClearcut", 0);
                        }
                    }
                    abstractC1379w5.t1(new d2.b(context), str);
                    return new Qs(abstractC1379w5);
                } catch (RemoteException | Es | NullPointerException | SecurityException unused) {
                    return new Qs(new Ts());
                }
            } catch (Exception e) {
                throw new Exception(e);
            }
        } catch (Exception e4) {
            throw new Exception(e4);
        }
    }
}
