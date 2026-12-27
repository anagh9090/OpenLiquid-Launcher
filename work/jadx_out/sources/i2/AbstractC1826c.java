package i2;

import android.os.Build;

/* renamed from: i2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1826c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f21841a;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 23) {
            i6 = 67108864;
        } else {
            i6 = 0;
        }
        f21841a = i6;
    }
}
