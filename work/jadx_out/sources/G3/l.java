package G3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: k, reason: collision with root package name */
    public static final l f1387k;

    /* renamed from: l, reason: collision with root package name */
    public static final l f1388l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ l[] f1389m;

    /* JADX INFO: Fake field, exist only in values array */
    l EF3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, G3.l] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, G3.l] */
    static {
        Enum r32 = new Enum("OFF", 0);
        ?? r42 = new Enum("ON_TOUCH", 1);
        f1387k = r42;
        ?? r5 = new Enum("ON", 2);
        f1388l = r5;
        f1389m = new l[]{r32, r42, r5};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f1389m.clone();
    }
}
