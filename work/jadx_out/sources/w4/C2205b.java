package w4;

import com.google.android.gms.internal.ads.Up;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: w4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2205b extends AbstractC2206c implements RandomAccess {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC2206c f24937k;

    /* renamed from: l, reason: collision with root package name */
    public final int f24938l;

    /* renamed from: m, reason: collision with root package name */
    public final int f24939m;

    public C2205b(AbstractC2206c abstractC2206c, int i6, int i7) {
        this.f24937k = abstractC2206c;
        this.f24938l = i6;
        e2.e.e(i6, i7, abstractC2206c.c());
        this.f24939m = i7 - i6;
    }

    @Override // w4.AbstractC2206c
    public final int c() {
        return this.f24939m;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        int i7 = this.f24939m;
        if (i6 >= 0 && i6 < i7) {
            return this.f24937k.get(this.f24938l + i6);
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // w4.AbstractC2206c, java.util.List
    public final List subList(int i6, int i7) {
        e2.e.e(i6, i7, this.f24939m);
        int i8 = this.f24938l;
        return new C2205b(this.f24937k, i6 + i8, i8 + i7);
    }
}
