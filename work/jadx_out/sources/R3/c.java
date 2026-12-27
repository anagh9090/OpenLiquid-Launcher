package R3;

import com.luutinhit.launcherios.themestudio.ui.LiquidTabPillBar;

/* loaded from: classes.dex */
public final class c extends com.bumptech.glide.e {
    @Override // com.bumptech.glide.e
    public final float I(Object obj) {
        return ((LiquidTabPillBar) obj).f20589a1;
    }

    @Override // com.bumptech.glide.e
    public final void U(Object obj, float f6) {
        LiquidTabPillBar liquidTabPillBar = (LiquidTabPillBar) obj;
        liquidTabPillBar.f20589a1 = f6;
        liquidTabPillBar.j0();
        liquidTabPillBar.invalidate();
    }
}
