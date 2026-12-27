package m3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: k, reason: collision with root package name */
    public static final o f22911k;

    /* renamed from: l, reason: collision with root package name */
    public static final o f22912l;

    /* renamed from: m, reason: collision with root package name */
    public static final o f22913m;

    /* renamed from: n, reason: collision with root package name */
    public static final o f22914n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ o[] f22915o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, m3.o] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, m3.o] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, m3.o] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, m3.o] */
    static {
        ?? r42 = new Enum("PLUS", 0);
        f22911k = r42;
        ?? r5 = new Enum("SCREEN", 1);
        f22912l = r5;
        ?? r6 = new Enum("SRC_OVER", 2);
        f22913m = r6;
        ?? r7 = new Enum("OVERLAY", 3);
        f22914n = r7;
        f22915o = new o[]{r42, r5, r6, r7};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f22915o.clone();
    }
}
