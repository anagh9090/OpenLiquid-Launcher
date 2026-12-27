package N;

import I4.d;
import u.C2144b;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f2166a;

    /* renamed from: b, reason: collision with root package name */
    public int f2167b;

    public b(int i6) {
        if (i6 > 0) {
            this.f2166a = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public Object a() {
        int i6 = this.f2167b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f2166a;
        Object obj = objArr[i7];
        d.c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i7] = null;
        this.f2167b--;
        return obj;
    }

    public void b(C2144b c2144b) {
        int i6 = this.f2167b;
        Object[] objArr = this.f2166a;
        if (i6 < objArr.length) {
            objArr[i6] = c2144b;
            this.f2167b = i6 + 1;
        }
    }

    public boolean c(Object obj) {
        Object[] objArr;
        boolean z5;
        d.e(obj, "instance");
        int i6 = this.f2167b;
        int i7 = 0;
        while (true) {
            objArr = this.f2166a;
            if (i7 < i6) {
                if (objArr[i7] == obj) {
                    z5 = true;
                    break;
                }
                i7++;
            } else {
                z5 = false;
                break;
            }
        }
        if (!z5) {
            int i8 = this.f2167b;
            if (i8 >= objArr.length) {
                return false;
            }
            objArr[i8] = obj;
            this.f2167b = i8 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    public b() {
        this.f2166a = new Object[256];
    }
}
