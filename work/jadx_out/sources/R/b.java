package R;

import android.os.Build;

/* loaded from: classes.dex */
public interface b {
    public static final boolean e;

    static {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 27) {
            z5 = true;
        } else {
            z5 = false;
        }
        e = z5;
    }
}
