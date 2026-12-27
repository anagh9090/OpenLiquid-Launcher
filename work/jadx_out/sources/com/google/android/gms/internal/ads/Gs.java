package com.google.android.gms.internal.ads;

import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* loaded from: classes.dex */
public final class Gs extends A1.b {

    /* renamed from: y, reason: collision with root package name */
    public final int f8473y;

    public Gs(int i6, InterfaceC0137b interfaceC0137b, InterfaceC0138c interfaceC0138c, Context context, Looper looper) {
        super(116, interfaceC0137b, interfaceC0138c, context, looper);
        this.f8473y = i6;
    }

    @Override // W1.AbstractC0140e, U1.c
    public final int e() {
        return this.f8473y;
    }

    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        if (queryLocalInterface instanceof Js) {
            return (Js) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.gass.internal.IGassService", 0);
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.gms.gass.START";
    }
}
