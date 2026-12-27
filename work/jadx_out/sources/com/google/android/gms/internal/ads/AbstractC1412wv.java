package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.wv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1412wv {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC1368vv abstractC1368vv, long j6, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC1368vv, j6, obj, obj2)) {
            if (unsafe.getObject(abstractC1368vv, j6) != obj) {
                return false;
            }
        }
        return true;
    }
}
