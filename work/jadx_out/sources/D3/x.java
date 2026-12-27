package D3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: k, reason: collision with root package name */
    public static final x f1025k;

    /* renamed from: l, reason: collision with root package name */
    public static final x f1026l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ x[] f1027m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, D3.x] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, D3.x] */
    static {
        ?? r5 = new Enum("LIGHT", 0);
        f1025k = r5;
        ?? r6 = new Enum("DARK", 1);
        f1026l = r6;
        x[] xVarArr = {r5, r6, new Enum("YELLOW", 2), new Enum("NAVY", 3), new Enum("AUTO", 4)};
        f1027m = xVarArr;
        e2.e.p(xVarArr);
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f1027m.clone();
    }
}
