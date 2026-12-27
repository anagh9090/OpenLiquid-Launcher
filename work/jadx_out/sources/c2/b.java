package c2;

import K0.f;
import android.content.Context;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f6729b;

    /* renamed from: a, reason: collision with root package name */
    public f f6730a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, c2.b] */
    static {
        ?? obj = new Object();
        obj.f6730a = null;
        f6729b = obj;
    }

    public static f a(Context context) {
        f fVar;
        b bVar = f6729b;
        synchronized (bVar) {
            try {
                if (bVar.f6730a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f6730a = new f(context, 2);
                }
                fVar = bVar.f6730a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }
}
