package D3;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ArrayAdapter;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import w3.F;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f908k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ s f909l;

    public /* synthetic */ e(s sVar, int i6) {
        this.f908k = i6;
        this.f909l = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f908k) {
            case 0:
                s sVar = this.f909l;
                sVar.f967G = false;
                sVar.f985b0++;
                sVar.f987d0 = null;
                sVar.f988e0 = null;
                sVar.f0 = null;
                sVar.f983W.clear();
                ArrayAdapter arrayAdapter = sVar.f984a0;
                if (arrayAdapter != null) {
                    arrayAdapter.notifyDataSetChanged();
                }
                F f6 = sVar.f968H;
                if (f6 != null) {
                    f6.e();
                }
                sVar.n();
                LiquidGlassView liquidGlassView = sVar.f1008v;
                if (liquidGlassView != null) {
                    liquidGlassView.q();
                    sVar.f1008v.setTranslationX(0.0f);
                    sVar.f1008v.setTranslationY(0.0f);
                    sVar.f1008v.setScaleX(1.0f);
                    sVar.f1008v.setScaleY(1.0f);
                    sVar.f1008v.setRotationY(0.0f);
                }
                DigitalClockWidget_2x2 digitalClockWidget_2x2 = sVar.f1001o;
                if (digitalClockWidget_2x2 != null) {
                    digitalClockWidget_2x2.q();
                }
                AnalogClockWidget_2x2 analogClockWidget_2x2 = sVar.f1002p;
                if (analogClockWidget_2x2 != null) {
                    analogClockWidget_2x2.q();
                }
                DigitalClockWidget_2x2 digitalClockWidget_2x22 = sVar.f1012z;
                if (digitalClockWidget_2x22 != null) {
                    digitalClockWidget_2x22.q();
                    sVar.f1012z.setTranslationX(0.0f);
                    sVar.f1012z.setTranslationY(0.0f);
                    sVar.f1012z.setScaleX(1.0f);
                    sVar.f1012z.setScaleY(1.0f);
                    sVar.f1012z.setRotationY(0.0f);
                }
                AnalogClockWidget_2x2 analogClockWidget_2x22 = sVar.f961A;
                if (analogClockWidget_2x22 != null) {
                    analogClockWidget_2x22.q();
                    sVar.f961A.setTranslationX(0.0f);
                    sVar.f961A.setTranslationY(0.0f);
                    sVar.f961A.setScaleX(1.0f);
                    sVar.f961A.setScaleY(1.0f);
                    sVar.f961A.setRotationY(0.0f);
                }
                DigitalClockWidget_2x2 digitalClockWidget_2x23 = sVar.f1010x;
                if (digitalClockWidget_2x23 != null) {
                    digitalClockWidget_2x23.q();
                }
                AnalogClockWidget_2x2 analogClockWidget_2x23 = sVar.f1011y;
                if (analogClockWidget_2x23 != null) {
                    analogClockWidget_2x23.q();
                }
                ViewGroup viewGroup = sVar.f1007u;
                if (viewGroup != null) {
                    viewGroup.removeView(sVar);
                    return;
                }
                ViewParent parent = sVar.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(sVar);
                    return;
                }
                return;
            default:
                LiquidGlassView liquidGlassView2 = this.f909l.f1008v;
                if (liquidGlassView2 != null) {
                    liquidGlassView2.setLayerType(0, null);
                    return;
                }
                return;
        }
    }
}
