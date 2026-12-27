package r;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import r0.AbstractC2057L;
import w4.AbstractC2210g;

/* renamed from: r.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2041g {

    /* renamed from: a, reason: collision with root package name */
    public int f23563a;

    /* renamed from: b, reason: collision with root package name */
    public int f23564b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f23565c;

    /* renamed from: d, reason: collision with root package name */
    public int f23566d;

    public C2041g() {
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f23566d = highestOneBit - 1;
        this.f23565c = new int[highestOneBit];
    }

    public void a(int i6) {
        int[] iArr = this.f23565c;
        int i7 = this.f23564b;
        iArr[i7] = i6;
        int i8 = this.f23566d & (i7 + 1);
        this.f23564b = i8;
        int i9 = this.f23563a;
        if (i8 == i9) {
            int length = iArr.length;
            int i10 = length - i9;
            int i11 = length << 1;
            if (i11 >= 0) {
                int[] iArr2 = new int[i11];
                AbstractC2210g.Y(0, i9, length, iArr, iArr2);
                AbstractC2210g.Y(i10, 0, this.f23563a, this.f23565c, iArr2);
                this.f23565c = iArr2;
                this.f23563a = 0;
                this.f23564b = length;
                this.f23566d = i11 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public void b(int i6, int i7) {
        if (i6 >= 0) {
            if (i7 >= 0) {
                int i8 = this.f23566d;
                int i9 = i8 * 2;
                int[] iArr = this.f23565c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f23565c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i9 >= iArr.length) {
                    int[] iArr3 = new int[i8 * 4];
                    this.f23565c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f23565c;
                iArr4[i9] = i6;
                iArr4[i9 + 1] = i7;
                this.f23566d++;
                return;
            }
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        throw new IllegalArgumentException("Layout positions must be non-negative");
    }

    public void c(RecyclerView recyclerView, boolean z5) {
        this.f23566d = 0;
        int[] iArr = this.f23565c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC2057L abstractC2057L = recyclerView.f6469x;
        if (recyclerView.f6467w != null && abstractC2057L != null && abstractC2057L.f23604i) {
            if (z5) {
                if (!recyclerView.f6451o.k()) {
                    abstractC2057L.i(recyclerView.f6467w.c(), this);
                }
            } else if (!recyclerView.W()) {
                abstractC2057L.h(this.f23563a, this.f23564b, recyclerView.f6458r0, this);
            }
            int i6 = this.f23566d;
            if (i6 > abstractC2057L.f23605j) {
                abstractC2057L.f23605j = i6;
                abstractC2057L.f23606k = z5;
                recyclerView.f6447m.m();
            }
        }
    }
}
