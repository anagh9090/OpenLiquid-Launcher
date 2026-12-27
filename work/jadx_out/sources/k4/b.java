package k4;

import h4.InterfaceC1795b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b implements InterfaceC1795b {

    /* renamed from: k, reason: collision with root package name */
    public static final b f22097k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ b[] f22098l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Enum, k4.b] */
    static {
        ?? r22 = new Enum("INSTANCE", 0);
        f22097k = r22;
        f22098l = new b[]{r22, new Enum("NEVER", 1)};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f22098l.clone();
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        if (this == f22097k) {
            return true;
        }
        return false;
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
    }
}
