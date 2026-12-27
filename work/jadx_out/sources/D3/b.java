package D3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: k, reason: collision with root package name */
    public static final b f891k;

    /* renamed from: l, reason: collision with root package name */
    public static final b f892l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ b[] f893m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, D3.b] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, D3.b] */
    static {
        ?? r5 = new Enum("LIGHT", 0);
        f891k = r5;
        ?? r6 = new Enum("DARK", 1);
        f892l = r6;
        b[] bVarArr = {r5, r6, new Enum("YELLOW", 2), new Enum("NAVY", 3), new Enum("AUTO", 4)};
        f893m = bVarArr;
        e2.e.p(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f893m.clone();
    }
}
