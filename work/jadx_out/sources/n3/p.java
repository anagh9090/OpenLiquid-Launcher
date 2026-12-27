package n3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.editscreen.CustomizeDarkModeSwitchView;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import com.luutinhit.launcherios.customui.ColorSeekBar;

/* loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f23223k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f23224l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f23225m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f23226n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23227o;

    public p(SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle, boolean z5, float f6, boolean z6, float f7) {
        this.f23227o = slidingUpCustomizeColorIconStyle;
        this.f23223k = z5;
        this.f23224l = f6;
        this.f23225m = z6;
        this.f23226n = f7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i6;
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23227o;
        slidingUpCustomizeColorIconStyle.f18161E0 = null;
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = slidingUpCustomizeColorIconStyle.f18172h0;
        int i7 = 4;
        if (customizeDarkModeSwitchView != null) {
            boolean z5 = this.f23223k;
            if (z5) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            customizeDarkModeSwitchView.setVisibility(i6);
            slidingUpCustomizeColorIconStyle.f18172h0.setEnabled(z5);
            slidingUpCustomizeColorIconStyle.f18172h0.setAlpha(this.f23224l);
        }
        ColorSeekBar colorSeekBar = slidingUpCustomizeColorIconStyle.f18173i0;
        if (colorSeekBar != null) {
            boolean z6 = this.f23225m;
            if (z6) {
                i7 = 0;
            }
            colorSeekBar.setVisibility(i7);
            slidingUpCustomizeColorIconStyle.f18173i0.setEnabled(z6);
            slidingUpCustomizeColorIconStyle.f18173i0.setAlpha(this.f23226n);
        }
        if (slidingUpCustomizeColorIconStyle.f18167b0.B()) {
            slidingUpCustomizeColorIconStyle.f18167b0.b0();
        }
    }
}
