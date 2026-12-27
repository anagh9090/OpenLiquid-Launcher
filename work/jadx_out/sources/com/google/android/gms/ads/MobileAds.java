package com.google.android.gms.ads;

import B1.D0;
import B1.E0;
import B1.InterfaceC0006a0;
import B1.r;
import E1.c;
import E1.k;
import H3.d;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.T7;
import java.util.ArrayList;
import u1.l;

/* loaded from: classes.dex */
public class MobileAds {
    public static void a(final Context context, d dVar) {
        final E0 f6 = E0.f();
        synchronized (f6.f309a) {
            try {
                if (f6.f310b) {
                    ((ArrayList) f6.e).add(dVar);
                    return;
                }
                if (f6.f311c) {
                    f6.d();
                    dVar.a();
                    return;
                }
                f6.f310b = true;
                ((ArrayList) f6.e).add(dVar);
                if (context != null) {
                    synchronized (f6.f312d) {
                        try {
                            f6.a(context);
                            ((InterfaceC0006a0) f6.f313f).y3(new D0(0, f6));
                            ((InterfaceC0006a0) f6.f313f).y2(new BinderC1479ya());
                            ((l) f6.g).getClass();
                            ((l) f6.g).getClass();
                        } catch (RemoteException unused) {
                            k.j(5);
                        }
                        AbstractC1293u7.a(context);
                        if (((Boolean) T7.f10279a.t()).booleanValue()) {
                            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ha)).booleanValue()) {
                                k.d("Initializing on bg thread");
                                final int i6 = 0;
                                c.f1057a.execute(new Runnable() { // from class: B1.C0
                                    private final void a() {
                                        E0 e02 = f6;
                                        Context context2 = context;
                                        synchronized (e02.f312d) {
                                            e02.p(context2);
                                        }
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i6) {
                                            case 0:
                                                a();
                                                return;
                                            default:
                                                E0 e02 = f6;
                                                Context context2 = context;
                                                synchronized (e02.f312d) {
                                                    e02.p(context2);
                                                }
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        if (((Boolean) T7.f10280b.t()).booleanValue()) {
                            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ha)).booleanValue()) {
                                final int i7 = 1;
                                c.f1058b.execute(new Runnable() { // from class: B1.C0
                                    private final void a() {
                                        E0 e02 = f6;
                                        Context context2 = context;
                                        synchronized (e02.f312d) {
                                            e02.p(context2);
                                        }
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i7) {
                                            case 0:
                                                a();
                                                return;
                                            default:
                                                E0 e02 = f6;
                                                Context context2 = context;
                                                synchronized (e02.f312d) {
                                                    e02.p(context2);
                                                }
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        k.d("Initializing on calling thread");
                        f6.p(context);
                    }
                    return;
                }
                throw new IllegalArgumentException("Context cannot be null.");
            } finally {
            }
        }
    }

    private static void setPlugin(String str) {
        boolean z5;
        E0 f6 = E0.f();
        synchronized (f6.f312d) {
            InterfaceC0006a0 interfaceC0006a0 = (InterfaceC0006a0) f6.f313f;
            if (interfaceC0006a0 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                try {
                    interfaceC0006a0.v0(str);
                } catch (RemoteException unused) {
                    k.f();
                }
            } else {
                throw new IllegalStateException("MobileAds.initialize() must be called prior to setting the plugin.");
            }
        }
    }
}
