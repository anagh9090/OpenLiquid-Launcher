package androidx.fragment.app;

import java.util.ArrayList;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class L implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6085k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M f6086l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0191h f6087m;

    public /* synthetic */ L(C0191h c0191h, M m5, int i6) {
        this.f6085k = i6;
        this.f6087m = c0191h;
        this.f6086l = m5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6085k) {
            case 0:
                ArrayList arrayList = this.f6087m.f6138b;
                M m5 = this.f6086l;
                if (arrayList.contains(m5)) {
                    AbstractC1854a.a(m5.f6088a, m5.f6090c.f6185P);
                    return;
                }
                return;
            default:
                C0191h c0191h = this.f6087m;
                ArrayList arrayList2 = c0191h.f6138b;
                M m6 = this.f6086l;
                arrayList2.remove(m6);
                c0191h.f6139c.remove(m6);
                return;
        }
    }
}
