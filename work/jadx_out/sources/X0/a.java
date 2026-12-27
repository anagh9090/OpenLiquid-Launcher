package X0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: k, reason: collision with root package name */
    public static final a f4033k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f4034l;

    /* renamed from: m, reason: collision with root package name */
    public static final a f4035m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a[] f4036n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X0.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X0.a, java.lang.Enum] */
    static {
        ?? r22 = new Enum("PREFER_ARGB_8888", 0);
        f4033k = r22;
        ?? r32 = new Enum("PREFER_RGB_565", 1);
        f4034l = r32;
        f4036n = new a[]{r22, r32};
        f4035m = r22;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4036n.clone();
    }
}
