package B2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.H0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.ConstraintLayoutRound;
import com.luutinhit.launcher6.editscreen.FrameLayoutRound;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.RecyclerViewRound;
import com.luutinhit.launcher6.util.RoundedImageView;
import com.luutinhit.launcher6.widget.view.AnalogClockView;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import m3.n;
import t3.C2133c;

/* loaded from: classes.dex */
public final class c extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f469b;

    public /* synthetic */ c(int i6, Object obj) {
        this.f468a = i6;
        this.f469b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i6;
        int i7;
        switch (this.f468a) {
            case 0:
                f fVar = ((Chip) this.f469b).f16143o;
                if (fVar != null) {
                    fVar.getOutline(outline);
                    return;
                } else {
                    outline.setAlpha(0.0f);
                    return;
                }
            case 1:
                I4.d.e(view, "view");
                I4.d.e(outline, "outline");
                int width = view.getWidth();
                int height = view.getHeight();
                if (width > 0 && height > 0) {
                    AnalogClockView analogClockView = (AnalogClockView) this.f469b;
                    if (analogClockView.d()) {
                        outline.setEmpty();
                        return;
                    }
                    float f6 = analogClockView.f19479k;
                    if (f6 <= 0.0f) {
                        f6 = C1555b0.h(analogClockView.getContext());
                    }
                    outline.setRoundRect(0, 0, width, height, f6);
                    return;
                }
                return;
            case 2:
                I4.d.e(view, "view");
                I4.d.e(outline, "outline");
                int width2 = view.getWidth();
                int height2 = view.getHeight();
                if (width2 > 0 && height2 > 0) {
                    DigitalClockView digitalClockView = (DigitalClockView) this.f469b;
                    if (digitalClockView.c()) {
                        outline.setEmpty();
                        return;
                    }
                    float f7 = digitalClockView.f19556k;
                    if (f7 <= 0.0f) {
                        f7 = C1555b0.h(digitalClockView.getContext());
                    }
                    outline.setRoundRect(0, 0, width2, height2, f7);
                    return;
                }
                return;
            case 3:
                int width3 = view.getWidth();
                int height3 = view.getHeight();
                if (width3 > 0 && height3 > 0) {
                    outline.setRoundRect(0, 0, width3, height3, n.a(((H0) this.f469b).f16954I0, 0.0f, Math.min(width3, height3) * 0.5f));
                    return;
                }
                return;
            case 4:
                LiquidGlassView liquidGlassView = (LiquidGlassView) this.f469b;
                float f8 = liquidGlassView.f17932j0;
                float f9 = liquidGlassView.f17934k0;
                outline.setRoundRect((int) f8, (int) f9, (int) (f8 + liquidGlassView.f17936l0), (int) (f9 + liquidGlassView.f17938m0), liquidGlassView.f17940n0);
                return;
            case 5:
                int width4 = view.getWidth();
                int height4 = view.getHeight();
                if (width4 > 0 && height4 > 0) {
                    ConstraintLayoutRound constraintLayoutRound = (ConstraintLayoutRound) this.f469b;
                    float f10 = constraintLayoutRound.f18024m;
                    if (f10 <= 0.0f) {
                        f10 = C1555b0.h(view.getContext());
                    }
                    float f11 = f10;
                    boolean z5 = constraintLayoutRound.f18029r;
                    if (!z5 && !constraintLayoutRound.f18030s && !constraintLayoutRound.f18031t && !constraintLayoutRound.f18032u) {
                        outline.setRect(0, 0, width4, height4);
                        return;
                    }
                    if (z5 && constraintLayoutRound.f18030s && !constraintLayoutRound.f18031t && !constraintLayoutRound.f18032u) {
                        outline.setRoundRect(0, 0, width4, height4 + ((int) Math.ceil(f11)), f11);
                        return;
                    }
                    if (!z5 && !constraintLayoutRound.f18030s && constraintLayoutRound.f18031t && constraintLayoutRound.f18032u) {
                        outline.setRoundRect(0, -((int) Math.ceil(f11)), width4, height4, f11);
                        return;
                    } else {
                        outline.setRoundRect(0, 0, width4, height4, f11);
                        return;
                    }
                }
                return;
            case 6:
                int width5 = view.getWidth();
                n3.j jVar = (n3.j) this.f469b;
                if (width5 > 0) {
                    i6 = view.getWidth();
                } else {
                    i6 = jVar.f23171V0;
                }
                int i8 = i6;
                if (view.getHeight() > 0) {
                    i7 = view.getHeight();
                } else {
                    i7 = jVar.f23173W0;
                }
                int i9 = i7;
                if (i8 > 0 && i9 > 0) {
                    outline.setRoundRect(0, 0, i8, i9, n.a(jVar.f23201u1, 0.0f, Math.min(i8, i9) * 0.5f));
                    return;
                } else {
                    outline.setEmpty();
                    return;
                }
            case 7:
                int width6 = view.getWidth();
                int height5 = view.getHeight();
                if (width6 > 0 && height5 > 0) {
                    float f12 = ((FrameLayoutRound) this.f469b).f18110m;
                    if (f12 <= 0.0f) {
                        f12 = C1555b0.h(view.getContext());
                    }
                    outline.setRoundRect(0, 0, width6, height5, f12);
                    return;
                }
                return;
            case 8:
                int width7 = view.getWidth();
                int height6 = view.getHeight();
                if (width7 > 0 && height6 > 0) {
                    LinearLayoutRound linearLayoutRound = (LinearLayoutRound) this.f469b;
                    float f13 = linearLayoutRound.f18128m;
                    if (f13 <= 0.0f) {
                        f13 = C1555b0.h(view.getContext());
                    }
                    float f14 = f13;
                    boolean z6 = linearLayoutRound.f18133r;
                    if (!z6 && !linearLayoutRound.f18134s && !linearLayoutRound.f18135t && !linearLayoutRound.f18136u) {
                        outline.setRect(0, 0, width7, height6);
                        return;
                    }
                    if (z6 && linearLayoutRound.f18134s && !linearLayoutRound.f18135t && !linearLayoutRound.f18136u) {
                        outline.setRoundRect(0, 0, width7, height6 + ((int) Math.ceil(f14)), f14);
                        return;
                    }
                    if (!z6 && !linearLayoutRound.f18134s && linearLayoutRound.f18135t && linearLayoutRound.f18136u) {
                        outline.setRoundRect(0, -((int) Math.ceil(f14)), width7, height6, f14);
                        return;
                    } else {
                        outline.setRoundRect(0, 0, width7, height6, f14);
                        return;
                    }
                }
                return;
            case 9:
                int width8 = view.getWidth();
                int height7 = view.getHeight();
                if (width8 > 0 && height7 > 0) {
                    float f15 = ((RecyclerViewRound) this.f469b).f18143W0;
                    if (f15 <= 0.0f) {
                        f15 = C1555b0.h(view.getContext());
                    }
                    outline.setRoundRect(0, 0, width8, height7, f15);
                    return;
                }
                return;
            case 10:
                C2133c c2133c = (C2133c) this.f469b;
                outline.setRoundRect(0, 0, Math.max(1, Math.round(c2133c.f24142q)), Math.max(1, Math.round(c2133c.f24143r)), n.a(c2133c.f24150y, 0.0f, Math.min(r10, r11) * 0.5f));
                return;
            default:
                int width9 = view.getWidth();
                int height8 = view.getHeight();
                if (width9 > 0 && height8 > 0) {
                    float f16 = ((RoundedImageView) this.f469b).f19296n;
                    if (f16 <= 0.0f) {
                        f16 = C1555b0.h(view.getContext());
                    }
                    outline.setRoundRect(0, 0, width9, height8, f16);
                    return;
                }
                return;
        }
    }
}
