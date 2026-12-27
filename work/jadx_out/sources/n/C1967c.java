package n;

import D.x;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k2.n;

/* renamed from: n.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1967c extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final Object f23112o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final ExecutorService f23113p = Executors.newFixedThreadPool(4, new n(1));

    /* renamed from: q, reason: collision with root package name */
    public volatile Handler f23114q;

    public static Handler o0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return x.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
