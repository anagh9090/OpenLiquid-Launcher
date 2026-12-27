package G3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: k, reason: collision with root package name */
    public static final k f1384k;

    /* renamed from: l, reason: collision with root package name */
    public static final k f1385l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ k[] f1386m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Enum, G3.k] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, G3.k] */
    static {
        ?? r22 = new Enum("RECTANGLE", 0);
        f1384k = r22;
        ?? r32 = new Enum("OVAL", 1);
        f1385l = r32;
        f1386m = new k[]{r22, r32};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f1386m.clone();
    }
}
