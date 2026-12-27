package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.pw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1106pw {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f13719a = new CopyOnWriteArrayList();

    public static void a(String str) {
        Iterator it = f13719a.iterator();
        if (it.hasNext()) {
            throw AbstractC1854a.m(it);
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
