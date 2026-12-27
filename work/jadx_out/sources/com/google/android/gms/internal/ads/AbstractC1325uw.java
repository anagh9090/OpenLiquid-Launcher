package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.uw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1325uw {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14913a = 0;

    static {
        Logger.getLogger(AbstractC1325uw.class.getName());
        new ConcurrentHashMap();
        HashSet hashSet = new HashSet();
        hashSet.add(InterfaceC0756hw.class);
        hashSet.add(InterfaceC0798iw.class);
        hashSet.add(InterfaceC1369vw.class);
        hashSet.add(InterfaceC0886kw.class);
        hashSet.add(InterfaceC0842jw.class);
        hashSet.add(InterfaceC1150qw.class);
        hashSet.add(Iy.class);
        hashSet.add(InterfaceC1237sw.class);
        hashSet.add(InterfaceC1281tw.class);
        Collections.unmodifiableSet(hashSet);
    }

    public static Object a(C1548zz c1548zz, Class cls) {
        String B5 = c1548zz.B();
        AbstractC1296uA A5 = c1548zz.A();
        Hx c6 = Bx.f7429d.c(B5);
        boolean equals = c6.f8675b.equals(cls);
        Class cls2 = c6.f8675b;
        if (equals) {
            return Sx.f10256b.b(Tx.f10359b.a(C0758hy.a(c6.f8674a, A5, c6.f8676c, Uz.RAW, null)), cls2);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + String.valueOf(Hx.class) + ", which only supports: " + cls2.toString());
    }
}
