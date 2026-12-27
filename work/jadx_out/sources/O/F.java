package O;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: k, reason: collision with root package name */
    public int f2202k;

    /* renamed from: l, reason: collision with root package name */
    public int f2203l;

    /* renamed from: m, reason: collision with root package name */
    public int f2204m;

    /* renamed from: n, reason: collision with root package name */
    public Object f2205n;

    public F() {
        if (P2.e.f2402l == null) {
            P2.e.f2402l = new P2.e(13);
        }
    }

    public int a(int i6) {
        if (i6 < this.f2204m) {
            return ((ByteBuffer) this.f2205n).getShort(this.f2203l + i6);
        }
        return 0;
    }

    public void b() {
        if (((x4.f) this.f2205n).f25066r == this.f2204m) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i6 = this.f2202k;
            x4.f fVar = (x4.f) this.f2205n;
            if (i6 < fVar.f25064p && fVar.f25061m[i6] < 0) {
                this.f2202k = i6 + 1;
            } else {
                return;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        C0069b c0069b;
        if (Build.VERSION.SDK_INT >= this.f2203l) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f2203l) {
            tag = c(view);
        } else {
            tag = view.getTag(this.f2202k);
            if (!((Class) this.f2205n).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            View.AccessibilityDelegate d6 = S.d(view);
            if (d6 == null) {
                c0069b = null;
            } else if (d6 instanceof C0068a) {
                c0069b = ((C0068a) d6).f2232a;
            } else {
                c0069b = new C0069b(d6);
            }
            if (c0069b == null) {
                c0069b = new C0069b();
            }
            S.p(view, c0069b);
            view.setTag(this.f2202k, obj);
            S.h(this.f2204m, view);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        if (this.f2202k < ((x4.f) this.f2205n).f25064p) {
            return true;
        }
        return false;
    }

    public void remove() {
        b();
        if (this.f2203l != -1) {
            x4.f fVar = (x4.f) this.f2205n;
            fVar.c();
            fVar.l(this.f2203l);
            this.f2203l = -1;
            this.f2204m = fVar.f25066r;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
