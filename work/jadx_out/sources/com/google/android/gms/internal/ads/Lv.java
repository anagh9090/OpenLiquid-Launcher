package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Lv implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public static final Lv f9260k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ Lv[] f9261l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, com.google.android.gms.internal.ads.Lv] */
    static {
        ?? r12 = new Enum("INSTANCE", 0);
        f9260k = r12;
        f9261l = new Lv[]{r12};
    }

    public static Lv[] values() {
        return (Lv[]) f9261l.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
