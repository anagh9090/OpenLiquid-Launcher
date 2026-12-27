package e0;

import androidx.lifecycle.K;
import r.C2045k;

/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1726a extends K {

    /* renamed from: c, reason: collision with root package name */
    public final C2045k f21261c = new C2045k();

    @Override // androidx.lifecycle.K
    public final void a() {
        C2045k c2045k = this.f21261c;
        int i6 = c2045k.f23578m;
        if (i6 <= 0) {
            Object[] objArr = c2045k.f23577l;
            for (int i7 = 0; i7 < i6; i7++) {
                objArr[i7] = null;
            }
            c2045k.f23578m = 0;
            return;
        }
        c2045k.f23577l[0].getClass();
        throw new ClassCastException();
    }
}
