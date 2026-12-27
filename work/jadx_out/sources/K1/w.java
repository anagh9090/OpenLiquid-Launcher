package K1;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class w extends LinkedHashMap {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f1991k;

    public w(y yVar) {
        this.f1991k = yVar;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        synchronized (this.f1991k) {
            try {
                int size = size();
                y yVar = this.f1991k;
                boolean z5 = false;
                if (size <= yVar.f1995a) {
                    return false;
                }
                yVar.f1999f.add(new Pair((String) entry.getKey(), ((x) entry.getValue()).f1993b));
                if (size() > this.f1991k.f1995a) {
                    z5 = true;
                }
                return z5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
