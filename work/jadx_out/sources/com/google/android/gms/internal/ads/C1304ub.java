package com.google.android.gms.internal.ads;

import B1.C0016f0;
import B1.InterfaceC0014e0;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.ub, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304ub extends J1.c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0420a9 f14786a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f14787b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f14788c = new ArrayList();

    public C1304ub(InterfaceC0420a9 interfaceC0420a9) {
        InterfaceC0014e0 interfaceC0014e0;
        InterfaceC1470y8 interfaceC1470y8;
        this.f14786a = interfaceC0420a9;
        try {
            List t5 = interfaceC0420a9.t();
            if (t5 != null) {
                for (Object obj : t5) {
                    if (obj instanceof IBinder) {
                        interfaceC1470y8 = BinderC1031o8.G3((IBinder) obj);
                    } else {
                        interfaceC1470y8 = null;
                    }
                    if (interfaceC1470y8 != null) {
                        this.f14787b.add(new O4(interfaceC1470y8));
                    }
                }
            }
        } catch (RemoteException unused) {
            E1.k.f();
        }
        try {
            List x2 = this.f14786a.x();
            if (x2 != null) {
                for (Object obj2 : x2) {
                    if (obj2 instanceof IBinder) {
                        interfaceC0014e0 = B1.F0.G3((IBinder) obj2);
                    } else {
                        interfaceC0014e0 = null;
                    }
                    if (interfaceC0014e0 != null) {
                        this.f14788c.add(new C0016f0(interfaceC0014e0));
                    }
                }
            }
        } catch (RemoteException unused2) {
            E1.k.f();
        }
        try {
            InterfaceC1470y8 k5 = this.f14786a.k();
            if (k5 != null) {
                new O4(k5);
            }
        } catch (RemoteException unused3) {
            E1.k.f();
        }
        try {
            if (this.f14786a.d() != null) {
                new C0922lo(this.f14786a.d());
            }
        } catch (RemoteException unused4) {
            E1.k.f();
        }
    }
}
