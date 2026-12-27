package c4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: k, reason: collision with root package name */
    public static final e f6749k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ e[] f6750l;

    /* JADX INFO: Fake field, exist only in values array */
    e EF2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, c4.e] */
    static {
        Enum r22 = new Enum("FAHRENHEIT", 0);
        ?? r32 = new Enum("CELSIUS", 1);
        f6749k = r32;
        f6750l = new e[]{r22, r32};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f6750l.clone();
    }
}
