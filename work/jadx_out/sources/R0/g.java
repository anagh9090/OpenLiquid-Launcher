package R0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public abstract class g {
    static {
        J0.n.e("PackageManagerHelper");
    }

    public static void a(Context context, Class cls, boolean z5) {
        int i6;
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z5) {
                i6 = 1;
            } else {
                i6 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i6, 1);
            J0.n.c().a(new Throwable[0]);
        } catch (Exception e) {
            J0.n.c().a(e);
        }
    }
}
