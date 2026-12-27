package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.r5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractCallableC1159r5 implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final X4 f13923k;

    /* renamed from: l, reason: collision with root package name */
    public final String f13924l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13925m;

    /* renamed from: n, reason: collision with root package name */
    public final C0677g4 f13926n;

    /* renamed from: o, reason: collision with root package name */
    public Method f13927o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13928p;

    /* renamed from: q, reason: collision with root package name */
    public final int f13929q;

    public AbstractCallableC1159r5(X4 x42, String str, String str2, C0677g4 c0677g4, int i6, int i7) {
        this.f13923k = x42;
        this.f13924l = str;
        this.f13925m = str2;
        this.f13926n = c0677g4;
        this.f13928p = i6;
        this.f13929q = i7;
    }

    public abstract void a();

    public void b() {
        int i6;
        X4 x42 = this.f13923k;
        try {
            long nanoTime = System.nanoTime();
            Method c6 = x42.c(this.f13924l, this.f13925m);
            this.f13927o = c6;
            if (c6 != null) {
                a();
                I4 i42 = x42.f10908l;
                if (i42 != null && (i6 = this.f13928p) != Integer.MIN_VALUE) {
                    i42.a(this.f13929q, i6, (System.nanoTime() - nanoTime) / 1000, null, null);
                }
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        b();
        return null;
    }
}
