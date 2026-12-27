package n3;

import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements b, I3.e, I3.g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23210k;

    public /* synthetic */ m(SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle) {
        this.f23210k = slidingUpCustomizeColorIconStyle;
    }

    @Override // I3.e
    public void d(int i6, int i7, int i8) {
        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23210k;
        slidingUpCustomizeColorIconStyle.f18188x0 = i6;
        slidingUpCustomizeColorIconStyle.f18189y0 = i7;
        slidingUpCustomizeColorIconStyle.f18187w0 = i8;
        slidingUpCustomizeColorIconStyle.f18157A0 = true;
        if (slidingUpCustomizeColorIconStyle.f18185u0 != 2) {
            slidingUpCustomizeColorIconStyle.f18185u0 = 2;
            slidingUpCustomizeColorIconStyle.I(false);
        }
        if (!slidingUpCustomizeColorIconStyle.f18160D0) {
            slidingUpCustomizeColorIconStyle.f18160D0 = true;
            slidingUpCustomizeColorIconStyle.postOnAnimation(slidingUpCustomizeColorIconStyle.f18163G0);
        }
    }
}
