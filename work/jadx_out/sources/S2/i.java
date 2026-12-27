package S2;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class i implements E0.f {

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f3068k;

    /* renamed from: l, reason: collision with root package name */
    public int f3069l;

    /* renamed from: m, reason: collision with root package name */
    public int f3070m;

    public i(TabLayout tabLayout) {
        this.f3068k = new WeakReference(tabLayout);
    }

    @Override // E0.f
    public final void a(int i6) {
        this.f3069l = this.f3070m;
        this.f3070m = i6;
    }

    @Override // E0.f
    public final void b(int i6) {
        boolean z5;
        TabLayout tabLayout = (TabLayout) this.f3068k.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i6 && i6 < tabLayout.getTabCount()) {
            int i7 = this.f3070m;
            if (i7 != 0 && (i7 != 2 || this.f3069l != 0)) {
                z5 = false;
            } else {
                z5 = true;
            }
            tabLayout.j(tabLayout.g(i6), z5);
        }
    }

    @Override // E0.f
    public final void c(int i6, float f6) {
        boolean z5;
        TabLayout tabLayout = (TabLayout) this.f3068k.get();
        if (tabLayout != null) {
            int i7 = this.f3070m;
            boolean z6 = false;
            if (i7 == 2 && this.f3069l != 1) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (i7 != 2 || this.f3069l != 0) {
                z6 = true;
            }
            tabLayout.l(i6, f6, z5, z6);
        }
    }
}
