package c4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static final d f6745k;

    /* renamed from: l, reason: collision with root package name */
    public static final d f6746l;

    /* renamed from: m, reason: collision with root package name */
    public static final d f6747m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ d[] f6748n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, c4.d] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, c4.d] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, c4.d] */
    static {
        ?? r5 = new Enum("ConnectionFailed", 0);
        f6745k = r5;
        ?? r6 = new Enum("NoLocationFound", 1);
        f6746l = r6;
        Enum r7 = new Enum("ParsingFailed", 2);
        ?? r8 = new Enum("NoLocationPermissionOrFunction", 3);
        f6747m = r8;
        f6748n = new d[]{r5, r6, r7, r8, new Enum("Unknown", 4)};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f6748n.clone();
    }
}
