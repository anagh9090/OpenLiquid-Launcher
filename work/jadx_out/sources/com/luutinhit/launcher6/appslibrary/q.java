package com.luutinhit.launcher6.appslibrary;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: k, reason: collision with root package name */
    public static final q f17752k;

    /* renamed from: l, reason: collision with root package name */
    public static final q f17753l;

    /* renamed from: m, reason: collision with root package name */
    public static final q f17754m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ q[] f17755n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.luutinhit.launcher6.appslibrary.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.luutinhit.launcher6.appslibrary.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.luutinhit.launcher6.appslibrary.q, java.lang.Enum] */
    static {
        ?? r32 = new Enum("DRAG", 0);
        f17752k = r32;
        ?? r42 = new Enum("OPEN", 1);
        f17753l = r42;
        ?? r5 = new Enum("CLOSE", 2);
        f17754m = r5;
        f17755n = new q[]{r32, r42, r5};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f17755n.clone();
    }
}
