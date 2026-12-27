package G0;

import androidx.viewpager2.widget.ViewPager2;
import r0.AbstractC2051F;

/* loaded from: classes.dex */
public final class e extends AbstractC2051F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1268b;

    public /* synthetic */ e(int i6, Object obj) {
        this.f1267a = i6;
        this.f1268b = obj;
    }

    @Override // r0.AbstractC2051F
    public final void a() {
        switch (this.f1267a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f1268b;
                viewPager2.f6565n = true;
                viewPager2.f6572u.f1266l = true;
                return;
            default:
                ((androidx.work.impl.constraints.trackers.h) this.f1268b).r();
                return;
        }
    }

    @Override // r0.AbstractC2051F
    public final void b(int i6, int i7, Object obj) {
        a();
    }

    @Override // r0.AbstractC2051F
    public final void c(int i6, int i7) {
        a();
    }

    @Override // r0.AbstractC2051F
    public final void d(int i6, int i7) {
        a();
    }

    @Override // r0.AbstractC2051F
    public final void e(int i6) {
        a();
    }
}
