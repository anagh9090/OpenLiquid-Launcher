package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0209l {
    private static final /* synthetic */ EnumC0209l[] $VALUES;
    public static final C0207j Companion;
    public static final EnumC0209l ON_ANY;
    public static final EnumC0209l ON_CREATE;
    public static final EnumC0209l ON_DESTROY;
    public static final EnumC0209l ON_PAUSE;
    public static final EnumC0209l ON_RESUME;
    public static final EnumC0209l ON_START;
    public static final EnumC0209l ON_STOP;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, androidx.lifecycle.j] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    static {
        ?? r7 = new Enum("ON_CREATE", 0);
        ON_CREATE = r7;
        ?? r8 = new Enum("ON_START", 1);
        ON_START = r8;
        ?? r9 = new Enum("ON_RESUME", 2);
        ON_RESUME = r9;
        ?? r10 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r10;
        ?? r11 = new Enum("ON_STOP", 4);
        ON_STOP = r11;
        ?? r12 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r12;
        ?? r13 = new Enum("ON_ANY", 6);
        ON_ANY = r13;
        $VALUES = new EnumC0209l[]{r7, r8, r9, r10, r11, r12, r13};
        Companion = new Object();
    }

    public static EnumC0209l valueOf(String str) {
        return (EnumC0209l) Enum.valueOf(EnumC0209l.class, str);
    }

    public static EnumC0209l[] values() {
        return (EnumC0209l[]) $VALUES.clone();
    }

    public final EnumC0210m a() {
        switch (AbstractC0208k.f6281a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0210m.f6284m;
            case 3:
            case 4:
                return EnumC0210m.f6285n;
            case 5:
                return EnumC0210m.f6286o;
            case 6:
                return EnumC0210m.f6282k;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
