package V;

import P.g;
import T1.j;
import android.graphics.Rect;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class c implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final Rect f3609k = new Rect();

    /* renamed from: l, reason: collision with root package name */
    public final Rect f3610l = new Rect();

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3611m;

    /* renamed from: n, reason: collision with root package name */
    public final j f3612n;

    public c(boolean z5, j jVar) {
        this.f3611m = z5;
        this.f3612n = jVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f3612n.getClass();
        Rect rect = this.f3609k;
        ((g) obj).f(rect);
        Rect rect2 = this.f3610l;
        ((g) obj2).f(rect2);
        int i6 = rect.top;
        int i7 = rect2.top;
        if (i6 >= i7) {
            if (i6 <= i7) {
                int i8 = rect.left;
                int i9 = rect2.left;
                boolean z5 = this.f3611m;
                if (i8 < i9) {
                    if (!z5) {
                        return -1;
                    }
                    return 1;
                }
                if (i8 > i9) {
                    if (z5) {
                        return -1;
                    }
                    return 1;
                }
                int i10 = rect.bottom;
                int i11 = rect2.bottom;
                if (i10 >= i11) {
                    if (i10 <= i11) {
                        int i12 = rect.right;
                        int i13 = rect2.right;
                        if (i12 < i13) {
                            if (!z5) {
                                return -1;
                            }
                            return 1;
                        }
                        if (i12 > i13) {
                            if (z5) {
                                return -1;
                            }
                            return 1;
                        }
                        return 0;
                    }
                    return 1;
                }
                return -1;
            }
            return 1;
        }
        return -1;
    }
}
