package f5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f21414a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final D1.m[] f21415b = new D1.m[4];

    public static ArrayList a(D1.m mVar) {
        ArrayList arrayList = new ArrayList((ArrayList) mVar.f874m);
        ((ArrayList) mVar.f874m).clear();
        ((HashMap) mVar.f875n).clear();
        ((HashMap) mVar.f876o).clear();
        int i6 = 0;
        ((StringBuilder) mVar.f877p).setLength(0);
        mVar.f878q = null;
        mVar.f873l = false;
        synchronized (f21415b) {
            while (true) {
                if (i6 >= 4) {
                    break;
                }
                try {
                    D1.m[] mVarArr = f21415b;
                    if (mVarArr[i6] == null) {
                        mVarArr[i6] = mVar;
                        break;
                    }
                    i6++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public static D1.m b() {
        synchronized (f21415b) {
            for (int i6 = 0; i6 < 4; i6++) {
                try {
                    D1.m[] mVarArr = f21415b;
                    D1.m mVar = mVarArr[i6];
                    if (mVar != null) {
                        mVarArr[i6] = null;
                        return mVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new D1.m(4);
        }
    }
}
