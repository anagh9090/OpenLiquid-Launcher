package androidx.constraintlayout.motion.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: k, reason: collision with root package name */
    public static final z f5578k;

    /* renamed from: l, reason: collision with root package name */
    public static final z f5579l;

    /* renamed from: m, reason: collision with root package name */
    public static final z f5580m;

    /* renamed from: n, reason: collision with root package name */
    public static final z f5581n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ z[] f5582o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, androidx.constraintlayout.motion.widget.z] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, androidx.constraintlayout.motion.widget.z] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, androidx.constraintlayout.motion.widget.z] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, androidx.constraintlayout.motion.widget.z] */
    static {
        ?? r42 = new Enum("UNDEFINED", 0);
        f5578k = r42;
        ?? r5 = new Enum("SETUP", 1);
        f5579l = r5;
        ?? r6 = new Enum("MOVING", 2);
        f5580m = r6;
        ?? r7 = new Enum("FINISHED", 3);
        f5581n = r7;
        f5582o = new z[]{r42, r5, r6, r7};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f5582o.clone();
    }
}
