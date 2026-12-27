package L4;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a implements Iterable {

    /* renamed from: k, reason: collision with root package name */
    public final int f2068k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2069l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2070m;

    public a(int i6, int i7, int i8) {
        if (i8 != 0) {
            if (i8 != Integer.MIN_VALUE) {
                this.f2068k = i6;
                if (i8 > 0) {
                    if (i6 < i7) {
                        int i9 = i7 % i8;
                        int i10 = i6 % i8;
                        int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                        i7 -= i11 < 0 ? i11 + i8 : i11;
                    }
                } else if (i8 < 0) {
                    if (i6 > i7) {
                        int i12 = -i8;
                        int i13 = i6 % i12;
                        int i14 = i7 % i12;
                        int i15 = ((i13 < 0 ? i13 + i12 : i13) - (i14 < 0 ? i14 + i12 : i14)) % i12;
                        i7 += i15 < 0 ? i15 + i12 : i15;
                    }
                } else {
                    throw new IllegalArgumentException("Step is zero.");
                }
                this.f2069l = i7;
                this.f2070m = i8;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f2068k, this.f2069l, this.f2070m);
    }
}
