package B0;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f278a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f279b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f280c;

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z5 = true;
        f278a = true;
        f279b = true;
        if (i6 < 28) {
            z5 = false;
        }
        f280c = z5;
    }
}
