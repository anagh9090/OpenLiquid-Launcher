package f5;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f21402d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public Object f21403a;

    /* renamed from: b, reason: collision with root package name */
    public n f21404b;

    /* renamed from: c, reason: collision with root package name */
    public i f21405c;

    /* JADX WARN: Type inference failed for: r0v1, types: [f5.i, java.lang.Object] */
    public static i a(n nVar, Object obj) {
        ArrayList arrayList = f21402d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size > 0) {
                    i iVar = (i) arrayList.remove(size - 1);
                    iVar.f21403a = obj;
                    iVar.f21404b = nVar;
                    iVar.f21405c = null;
                    return iVar;
                }
                ?? obj2 = new Object();
                obj2.f21403a = obj;
                obj2.f21404b = nVar;
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
