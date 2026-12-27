package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class Ev extends AbstractC1192rv {

    /* renamed from: t, reason: collision with root package name */
    public static final Ct f7937t;

    /* renamed from: u, reason: collision with root package name */
    public static final Z0.l f7938u = new Z0.l(Ev.class);

    /* renamed from: r, reason: collision with root package name */
    public volatile Set f7939r;

    /* renamed from: s, reason: collision with root package name */
    public volatile int f7940s;

    static {
        Throwable th;
        Ct ct;
        try {
            ct = new Cv(AtomicReferenceFieldUpdater.newUpdater(Ev.class, Set.class, "r"), AtomicIntegerFieldUpdater.newUpdater(Ev.class, "s"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            ct = new Ct(9);
        }
        Throwable th3 = th;
        f7937t = ct;
        if (th3 != null) {
            f7938u.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
    }
}
