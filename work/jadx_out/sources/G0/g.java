package G0;

import android.view.View;
import android.view.ViewGroup;
import r0.C2058M;
import r0.InterfaceC2059N;

/* loaded from: classes.dex */
public final class g implements InterfaceC2059N {
    @Override // r0.InterfaceC2059N
    public final void a(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) c2058m).width == -1 && ((ViewGroup.MarginLayoutParams) c2058m).height == -1) {
        } else {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    @Override // r0.InterfaceC2059N
    public final void c(View view) {
    }
}
