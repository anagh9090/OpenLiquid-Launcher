package d1;

import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class p extends com.google.android.gms.ads.internal.util.x {
    @Override // com.google.android.gms.ads.internal.util.x
    public final void e(Object obj, Object obj2) {
        q qVar = (q) obj;
        qVar.getClass();
        ArrayDeque arrayDeque = q.f21082b;
        synchronized (arrayDeque) {
            arrayDeque.offer(qVar);
        }
    }
}
