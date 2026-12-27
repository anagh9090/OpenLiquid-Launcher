package D;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f771a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f772b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f773c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f774d;
    public static final Method e;

    /* renamed from: f, reason: collision with root package name */
    public static final Method f775f;
    public static final Handler g;

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(2:2|3)|4|(2:5|6)|7|(2:8|9)|10|(12:33|34|13|(6:29|30|16|(3:24|25|26)|20|21)|15|16|(1:18)|24|25|26|20|21)|12|13|(0)|15|16|(0)|24|25|26|20|21) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Class<?> cls;
        Field field;
        Field field2;
        Method declaredMethod;
        Class cls2;
        Method declaredMethod2;
        Class cls3;
        int i6;
        Class<?> cls4 = Boolean.TYPE;
        g = new Handler(Looper.getMainLooper());
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f771a = cls;
        try {
            field = Activity.class.getDeclaredField("mMainThread");
            field.setAccessible(true);
        } catch (Throwable unused2) {
            field = null;
        }
        f772b = field;
        try {
            field2 = Activity.class.getDeclaredField("mToken");
            field2.setAccessible(true);
        } catch (Throwable unused3) {
            field2 = null;
        }
        f773c = field2;
        Class cls5 = f771a;
        if (cls5 != null) {
            try {
                declaredMethod = cls5.getDeclaredMethod("performStopActivity", IBinder.class, cls4, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
            }
            f774d = declaredMethod;
            cls2 = f771a;
            if (cls2 != null) {
                try {
                    declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, cls4);
                    declaredMethod2.setAccessible(true);
                } catch (Throwable unused5) {
                }
                e = declaredMethod2;
                cls3 = f771a;
                i6 = Build.VERSION.SDK_INT;
                if ((i6 != 26 || i6 == 27) && cls3 != null) {
                    Method declaredMethod3 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls4, Configuration.class, Configuration.class, cls4, cls4);
                    declaredMethod3.setAccessible(true);
                    method = declaredMethod3;
                }
                f775f = method;
            }
            declaredMethod2 = null;
            e = declaredMethod2;
            cls3 = f771a;
            i6 = Build.VERSION.SDK_INT;
            if (i6 != 26) {
            }
            Method declaredMethod32 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls4, Configuration.class, Configuration.class, cls4, cls4);
            declaredMethod32.setAccessible(true);
            method = declaredMethod32;
            f775f = method;
        }
        declaredMethod = null;
        f774d = declaredMethod;
        cls2 = f771a;
        if (cls2 != null) {
        }
        declaredMethod2 = null;
        e = declaredMethod2;
        cls3 = f771a;
        i6 = Build.VERSION.SDK_INT;
        if (i6 != 26) {
        }
        Method declaredMethod322 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls4, Configuration.class, Configuration.class, cls4, cls4);
        declaredMethod322.setAccessible(true);
        method = declaredMethod322;
        f775f = method;
    }
}
