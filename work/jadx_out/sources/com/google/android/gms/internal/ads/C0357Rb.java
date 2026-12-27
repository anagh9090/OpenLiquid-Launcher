package com.google.android.gms.internal.ads;

import java.lang.Thread;

/* renamed from: com.google.android.gms.internal.ads.Rb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0357Rb implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9980a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f9981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f9982c;

    public /* synthetic */ C0357Rb(C0363Sb c0363Sb, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i6) {
        this.f9980a = i6;
        this.f9981b = uncaughtExceptionHandler;
        this.f9982c = c0363Sb;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        switch (this.f9980a) {
            case 0:
                uncaughtExceptionHandler = this.f9981b;
                try {
                    try {
                        this.f9982c.h(th);
                    } finally {
                    }
                } catch (Throwable unused) {
                    E1.k.e("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
            default:
                uncaughtExceptionHandler = this.f9981b;
                try {
                    try {
                        this.f9982c.h(th);
                    } finally {
                    }
                } catch (Throwable unused2) {
                    E1.k.e("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
        }
    }
}
