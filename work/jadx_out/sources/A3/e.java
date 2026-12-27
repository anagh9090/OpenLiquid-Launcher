package A3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: k, reason: collision with root package name */
    public static final e f99k;

    /* renamed from: l, reason: collision with root package name */
    public static final e f100l;

    /* renamed from: m, reason: collision with root package name */
    public static final e f101m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f102n;

    /* renamed from: o, reason: collision with root package name */
    public static final e f103o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ e[] f104p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, A3.e] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, A3.e] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, A3.e] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, A3.e] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, A3.e] */
    static {
        ?? r5 = new Enum("EXPANDED", 0);
        f99k = r5;
        ?? r6 = new Enum("COLLAPSED", 1);
        f100l = r6;
        ?? r7 = new Enum("ANCHORED", 2);
        f101m = r7;
        ?? r8 = new Enum("HIDDEN", 3);
        f102n = r8;
        ?? r9 = new Enum("DRAGGING", 4);
        f103o = r9;
        f104p = new e[]{r5, r6, r7, r8, r9};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f104p.clone();
    }
}
