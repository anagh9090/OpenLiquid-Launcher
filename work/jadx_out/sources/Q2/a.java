package Q2;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2707k;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2707k) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                if ((motionEvent.getAction() & 255) == 0) {
                    view.performHapticFeedback(1);
                    return false;
                }
                return false;
        }
    }
}
