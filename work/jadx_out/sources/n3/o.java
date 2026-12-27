package n3;

import android.view.MotionEvent;
import android.view.View;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;

/* loaded from: classes.dex */
public final class o implements View.OnTouchListener {

    /* renamed from: k, reason: collision with root package name */
    public float f23218k;

    /* renamed from: l, reason: collision with root package name */
    public float f23219l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f23220m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f23221n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23222o;

    public o(SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle, int i6) {
        this.f23222o = slidingUpCustomizeColorIconStyle;
        this.f23221n = i6;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23222o;
            A3.e eVar = A3.e.f100l;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x2 = motionEvent.getX() - this.f23218k;
                    float y5 = motionEvent.getY() - this.f23219l;
                    double hypot = Math.hypot(x2, y5);
                    int i6 = this.f23221n;
                    if (hypot > i6) {
                        this.f23220m = true;
                        if (y5 > i6) {
                            if (slidingUpCustomizeColorIconStyle.getPanelState() != eVar) {
                                slidingUpCustomizeColorIconStyle.setPanelState(eVar);
                                return true;
                            }
                            slidingUpCustomizeColorIconStyle.z();
                            return true;
                        }
                    }
                }
            } else if (!this.f23220m) {
                if (slidingUpCustomizeColorIconStyle.getPanelState() != eVar) {
                    slidingUpCustomizeColorIconStyle.setPanelState(eVar);
                    return true;
                }
                slidingUpCustomizeColorIconStyle.z();
            }
            return true;
        }
        this.f23218k = motionEvent.getX();
        this.f23219l = motionEvent.getY();
        this.f23220m = false;
        return true;
    }
}
