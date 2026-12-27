package b1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import f5.h;

/* renamed from: b1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0219f {
    public static final int e;

    /* renamed from: a, reason: collision with root package name */
    public final Context f6683a;

    /* renamed from: b, reason: collision with root package name */
    public final ActivityManager f6684b;

    /* renamed from: c, reason: collision with root package name */
    public final h f6685c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6686d;

    static {
        int i6;
        if (Build.VERSION.SDK_INT < 26) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        e = i6;
    }

    public C0219f(Context context) {
        this.f6686d = e;
        this.f6683a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f6684b = activityManager;
        this.f6685c = new h(25, context.getResources().getDisplayMetrics());
        if (Build.VERSION.SDK_INT >= 26 && activityManager.isLowRamDevice()) {
            this.f6686d = 0.0f;
        }
    }
}
