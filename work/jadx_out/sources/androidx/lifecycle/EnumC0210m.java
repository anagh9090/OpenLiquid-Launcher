package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0210m {

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC0210m f6282k;

    /* renamed from: l, reason: collision with root package name */
    public static final EnumC0210m f6283l;

    /* renamed from: m, reason: collision with root package name */
    public static final EnumC0210m f6284m;

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0210m f6285n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0210m f6286o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ EnumC0210m[] f6287p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, androidx.lifecycle.m] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, androidx.lifecycle.m] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, androidx.lifecycle.m] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, androidx.lifecycle.m] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, androidx.lifecycle.m] */
    static {
        ?? r5 = new Enum("DESTROYED", 0);
        f6282k = r5;
        ?? r6 = new Enum("INITIALIZED", 1);
        f6283l = r6;
        ?? r7 = new Enum("CREATED", 2);
        f6284m = r7;
        ?? r8 = new Enum("STARTED", 3);
        f6285n = r8;
        ?? r9 = new Enum("RESUMED", 4);
        f6286o = r9;
        f6287p = new EnumC0210m[]{r5, r6, r7, r8, r9};
    }

    public static EnumC0210m valueOf(String str) {
        return (EnumC0210m) Enum.valueOf(EnumC0210m.class, str);
    }

    public static EnumC0210m[] values() {
        return (EnumC0210m[]) f6287p.clone();
    }
}
