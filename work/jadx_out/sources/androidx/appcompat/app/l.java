package androidx.appcompat.app;

import java.lang.ref.WeakReference;
import r.C2035a;
import r.C2040f;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: k, reason: collision with root package name */
    public static final C2040f f4920k = new C2040f(0);

    /* renamed from: l, reason: collision with root package name */
    public static final Object f4921l = new Object();

    public static void e(u uVar) {
        synchronized (f4921l) {
            try {
                C2040f c2040f = f4920k;
                c2040f.getClass();
                C2035a c2035a = new C2035a(c2040f);
                while (c2035a.hasNext()) {
                    l lVar = (l) ((WeakReference) c2035a.next()).get();
                    if (lVar == uVar || lVar == null) {
                        c2035a.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract boolean f(int i6);

    public abstract void g(int i6);

    public abstract void h(CharSequence charSequence);
}
