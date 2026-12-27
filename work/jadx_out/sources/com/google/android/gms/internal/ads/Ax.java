package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class Ax {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f7252a = Logger.getLogger(Ax.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f7253b = new AtomicBoolean(false);

    public static boolean a() {
        if (f7253b.get()) {
            return true;
        }
        return false;
    }
}
