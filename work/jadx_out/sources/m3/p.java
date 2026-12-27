package m3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: k, reason: collision with root package name */
    public static final p f22916k;

    /* renamed from: l, reason: collision with root package name */
    public static final p f22917l;

    /* renamed from: m, reason: collision with root package name */
    public static final p f22918m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ p[] f22919n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, m3.p] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, m3.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, m3.p] */
    static {
        ?? r32 = new Enum("DEFAULT", 0);
        f22916k = r32;
        ?? r42 = new Enum("PLAIN", 1);
        f22917l = r42;
        ?? r5 = new Enum("AMBIENT", 2);
        f22918m = r5;
        f22919n = new p[]{r32, r42, r5};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f22919n.clone();
    }
}
