package X0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: k, reason: collision with root package name */
    public static final j f4044k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ j[] f4045l;

    /* JADX INFO: Fake field, exist only in values array */
    j EF2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, X0.j] */
    static {
        Enum r22 = new Enum("SRGB", 0);
        ?? r32 = new Enum("DISPLAY_P3", 1);
        f4044k = r32;
        f4045l = new j[]{r22, r32};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f4045l.clone();
    }
}
