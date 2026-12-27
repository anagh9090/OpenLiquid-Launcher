package r;

import java.util.ConcurrentModificationException;
import s.AbstractC2098a;

/* renamed from: r.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2043i {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f23571a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f23572b = new Object();

    public static final void a(C2040f c2040f, int i6) {
        I4.d.e(c2040f, "<this>");
        c2040f.f23560k = new int[i6];
        c2040f.f23561l = new Object[i6];
    }

    public static final int b(C2040f c2040f, Object obj, int i6) {
        I4.d.e(c2040f, "<this>");
        int i7 = c2040f.f23562m;
        if (i7 == 0) {
            return -1;
        }
        try {
            int a6 = AbstractC2098a.a(c2040f.f23562m, i6, c2040f.f23560k);
            if (a6 < 0 || I4.d.a(obj, c2040f.f23561l[a6])) {
                return a6;
            }
            int i8 = a6 + 1;
            while (i8 < i7 && c2040f.f23560k[i8] == i6) {
                if (I4.d.a(obj, c2040f.f23561l[i8])) {
                    return i8;
                }
                i8++;
            }
            for (int i9 = a6 - 1; i9 >= 0 && c2040f.f23560k[i9] == i6; i9--) {
                if (I4.d.a(obj, c2040f.f23561l[i9])) {
                    return i9;
                }
            }
            return ~i8;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
