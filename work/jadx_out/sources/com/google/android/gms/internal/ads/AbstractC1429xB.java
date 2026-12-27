package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.xB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1429xB {

    /* renamed from: l, reason: collision with root package name */
    public static MessageDigest f15281l;

    /* renamed from: k, reason: collision with root package name */
    public final Object f15282k;

    public AbstractC1429xB(int i6) {
        switch (i6) {
            case 5:
                this.f15282k = new C0353Qd();
                return;
            default:
                this.f15282k = new Object();
                return;
        }
    }

    public abstract byte R0(long j6);

    public MessageDigest S0() {
        synchronized (this.f15282k) {
            MessageDigest messageDigest = f15281l;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i6 = 0; i6 < 2; i6++) {
                try {
                    f15281l = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return f15281l;
        }
    }

    public abstract void T0(int i6, long j6);

    public abstract double U0(long j6, Object obj);

    public abstract float V0(long j6, Object obj);

    public abstract int W0();

    public abstract void X0(long j6, byte[] bArr, long j7, long j8);

    public abstract void Y0(Object obj, long j6, boolean z5);

    public abstract void Z0(Object obj, long j6, byte b2);

    public abstract void a1(Object obj, long j6, double d6);

    public abstract void b1(Object obj, long j6, float f6);

    public abstract boolean c1(long j6, Object obj);

    public synchronized void d1(Oi oi) {
        f1(oi.f9622a, oi.f9623b);
    }

    public abstract AbstractC0519ce e1();

    public synchronized void f1(Object obj, Executor executor) {
        ((HashMap) this.f15282k).put(obj, executor);
    }

    public abstract void g();

    public synchronized void g1(InterfaceC1531zi interfaceC1531zi) {
        for (Map.Entry entry : ((HashMap) this.f15282k).entrySet()) {
            ((Executor) entry.getValue()).execute(new Rv(22, interfaceC1531zi, entry.getKey()));
        }
    }

    public abstract void h1();

    public AbstractC1429xB(View view) {
        this.f15282k = new WeakReference(view);
    }

    public AbstractC1429xB(Set set) {
        this.f15282k = new HashMap();
        synchronized (this) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                d1((Oi) it.next());
            }
        }
    }
}
