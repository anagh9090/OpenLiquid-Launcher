package z4;

import e2.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2273a {

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC2273a f25177k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC2273a[] f25178l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, z4.a] */
    static {
        ?? r32 = new Enum("COROUTINE_SUSPENDED", 0);
        f25177k = r32;
        EnumC2273a[] enumC2273aArr = {r32, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
        f25178l = enumC2273aArr;
        e.p(enumC2273aArr);
    }

    public static EnumC2273a valueOf(String str) {
        return (EnumC2273a) Enum.valueOf(EnumC2273a.class, str);
    }

    public static EnumC2273a[] values() {
        return (EnumC2273a[]) f25178l.clone();
    }
}
