package L3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: k, reason: collision with root package name */
    public static final f f2063k;

    /* renamed from: l, reason: collision with root package name */
    public static final f f2064l;

    /* renamed from: m, reason: collision with root package name */
    public static final f f2065m;

    /* renamed from: n, reason: collision with root package name */
    public static final f f2066n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ f[] f2067o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, L3.f] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, L3.f] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, L3.f] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, L3.f] */
    static {
        ?? r42 = new Enum("OPENING", 0);
        f2063k = r42;
        ?? r5 = new Enum("OPENED", 1);
        f2064l = r5;
        ?? r6 = new Enum("CLOSING", 2);
        f2065m = r6;
        ?? r7 = new Enum("CLOSED", 3);
        f2066n = r7;
        f2067o = new f[]{r42, r5, r6, r7};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2067o.clone();
    }
}
