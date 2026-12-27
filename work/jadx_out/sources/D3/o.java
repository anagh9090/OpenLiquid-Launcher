package D3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.widget.view.AnalogClockView;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import w3.F;

/* loaded from: classes.dex */
public final class o implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f934k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f935l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f936m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int[] f937n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int[] f938o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f939p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ s f940q;

    public o(s sVar, float f6, View view, View view2, int[] iArr, int[] iArr2, View view3) {
        this.f940q = sVar;
        this.f934k = f6;
        this.f935l = view;
        this.f936m = view2;
        this.f937n = iArr;
        this.f938o = iArr2;
        this.f939p = view3;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i6;
        int i7;
        float f6;
        float f7;
        boolean z5;
        int i8;
        s sVar = this.f940q;
        if (sVar.getViewTreeObserver().isAlive()) {
            sVar.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        sVar.f976P = sVar.f1008v.getWidth();
        int height = sVar.f1008v.getHeight();
        sVar.f977Q = height;
        if (sVar.f976P <= 0 || height <= 0) {
            if (sVar.getWidth() > 0) {
                i6 = sVar.getWidth();
            } else {
                i6 = sVar.getResources().getDisplayMetrics().widthPixels;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
            if (sVar.getHeight() > 0) {
                i7 = sVar.getHeight();
            } else {
                i7 = sVar.getResources().getDisplayMetrics().heightPixels;
            }
            sVar.f1008v.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
            sVar.f976P = sVar.f1008v.getMeasuredWidth();
            sVar.f977Q = sVar.f1008v.getMeasuredHeight();
        }
        if (sVar.f976P <= 0 || sVar.f977Q <= 0) {
            float f8 = this.f934k;
            sVar.f976P = Math.round(300.0f * f8);
            sVar.f977Q = Math.round(f8 * 320.0f);
        }
        sVar.f1008v.setPivotX(sVar.f976P * 0.5f);
        sVar.f1008v.setPivotY(sVar.f977Q * 0.5f);
        sVar.f1008v.setTranslationX(0.0f);
        sVar.f1008v.setTranslationY(0.0f);
        float f9 = 1.0f;
        sVar.f1008v.setScaleX(1.0f);
        sVar.f1008v.setScaleY(1.0f);
        sVar.f1008v.setRotationY(0.0f);
        View view = this.f935l;
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotationY(0.0f);
        }
        View view2 = this.f936m;
        int[] iArr = this.f937n;
        int[] iArr2 = this.f938o;
        sVar.e(view2, iArr, iArr2);
        int i9 = iArr2[0];
        if (i9 > 0 && (i8 = iArr2[1]) > 0) {
            sVar.f974N = i9;
            sVar.f975O = i8;
        }
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = sVar.f974N;
            if (i10 != i11 || layoutParams.height != sVar.f975O) {
                layoutParams.width = i11;
                layoutParams.height = sVar.f975O;
                view.setLayoutParams(layoutParams);
            }
            view.setPivotX(sVar.f974N * 0.5f);
            view.setPivotY(sVar.f975O * 0.5f);
        }
        int i12 = iArr[0];
        int[] iArr3 = sVar.f993k;
        iArr3[0] = i12;
        iArr3[1] = iArr[1];
        int i13 = iArr[0];
        int i14 = iArr[1];
        if (sVar.f1005s) {
            AnalogClockView analogClockView = sVar.f1004r;
            if (analogClockView != null) {
                int[] iArr4 = analogClockView.f19495s;
                iArr4[0] = i13;
                iArr4[1] = i14;
                analogClockView.f19497t = true;
            }
        } else {
            DigitalClockView digitalClockView = sVar.f1003q;
            if (digitalClockView != null) {
                int[] iArr5 = digitalClockView.f19569s;
                iArr5[0] = i13;
                iArr5[1] = i14;
                digitalClockView.f19570t = true;
            }
        }
        float f10 = (sVar.f974N * 0.5f) + iArr[0];
        float f11 = (sVar.f975O * 0.5f) + iArr[1];
        sVar.f1008v.getLocationOnScreen(new int[2]);
        LiquidGlassView liquidGlassView = sVar.f1008v;
        if (liquidGlassView != null) {
            liquidGlassView.q();
        }
        float f12 = (sVar.f976P * 0.5f) + r11[0];
        float f13 = (sVar.f977Q * 0.5f) + r11[1];
        if (view != null) {
            view.getLocationOnScreen(new int[2]);
            f7 = (sVar.f974N * 0.5f) + r7[0];
            f6 = (sVar.f975O * 0.5f) + r7[1];
            if (view instanceof LiquidGlassView) {
                ((LiquidGlassView) view).q();
            }
        } else {
            f6 = f13;
            f7 = f12;
        }
        sVar.f970J = f10 - f7;
        sVar.f971K = f11 - f6;
        sVar.f972L = f10 - f12;
        sVar.f973M = f11 - f13;
        Launcher launcher = sVar.f997m;
        if ((launcher != null && launcher.isRTL) || sVar.getLayoutDirection() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (sVar.f970J > 0.0f) {
            f9 = -1.0f;
        }
        if (z5) {
            f9 = -f9;
        }
        sVar.f978R = f9;
        int i15 = sVar.getResources().getDisplayMetrics().widthPixels;
        int i16 = sVar.getResources().getDisplayMetrics().heightPixels;
        View view3 = this.f939p;
        if (view3 != null) {
            int[] iArr6 = sVar.f995l;
            view3.getLocationOnScreen(iArr6);
            int[] iArr7 = s.f955q0;
            iArr7[0] = iArr6[0];
            iArr7[1] = iArr6[1];
            s.f956r0 = i15;
            s.f957s0 = i16;
            if (view3 instanceof LiquidGlassView) {
                ((LiquidGlassView) view3).q();
            }
        }
        View view4 = sVar.f999n;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        F f14 = sVar.f968H;
        if (f14 != null) {
            f14.f24566c = sVar.f999n;
            f14.j(true);
        }
        sVar.b(0.0f);
        this.f940q.a(1.0f, 538L, s.f953o0, new n(this, view, view3, 0));
        return false;
    }
}
