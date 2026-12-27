package G3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: k, reason: collision with root package name */
    public static final r f1390k;

    /* renamed from: l, reason: collision with root package name */
    public static final r f1391l;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ r[] f1392m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [G3.r, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v1, types: [G3.r, java.lang.Enum] */
    static {
        ?? r42 = new Enum("FIT_CENTER", 0);
        f1390k = r42;
        Enum r5 = new Enum("CENTER", 1);
        Enum r6 = new Enum("CENTER_CROP", 2);
        ?? r7 = new Enum("CENTER_INSIDE", 3);
        f1391l = r7;
        f1392m = new r[]{r42, r5, r6, r7};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f1392m.clone();
    }
}
