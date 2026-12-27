package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.ads.Lb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0321Lb extends AbstractBinderC1423x5 implements InterfaceC0327Mb {
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Mb, com.google.android.gms.internal.ads.w5] */
    public static InterfaceC0327Mb G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        if (queryLocalInterface instanceof InterfaceC0327Mb) {
            return (InterfaceC0327Mb) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback", 0);
    }
}
