package w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static final d f24427k;

    /* renamed from: l, reason: collision with root package name */
    public static final d f24428l;

    /* renamed from: m, reason: collision with root package name */
    public static final d f24429m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f24430n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ d[] f24431o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, w.d] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, w.d] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, w.d] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, w.d] */
    static {
        ?? r42 = new Enum("FIXED", 0);
        f24427k = r42;
        ?? r5 = new Enum("WRAP_CONTENT", 1);
        f24428l = r5;
        ?? r6 = new Enum("MATCH_CONSTRAINT", 2);
        f24429m = r6;
        ?? r7 = new Enum("MATCH_PARENT", 3);
        f24430n = r7;
        f24431o = new d[]{r42, r5, r6, r7};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f24431o.clone();
    }
}
