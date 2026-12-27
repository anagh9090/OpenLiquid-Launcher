package A1;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.L4;
import m.C1895A;
import m.C1923k0;

/* loaded from: classes.dex */
public final class m implements View.OnTouchListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f46k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f47l;

    public /* synthetic */ m(int i6, Object obj) {
        this.f46k = i6;
        this.f47l = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1895A c1895a;
        switch (this.f46k) {
            case 0:
                L4 l42 = ((q) this.f47l).f65r;
                if (l42 != null) {
                    l42.f9146b.a(motionEvent);
                    return false;
                }
                return false;
            default:
                int action = motionEvent.getAction();
                int x2 = (int) motionEvent.getX();
                int y5 = (int) motionEvent.getY();
                C1923k0 c1923k0 = (C1923k0) this.f47l;
                if (action == 0 && (c1895a = c1923k0.f22564I) != null && c1895a.isShowing() && x2 >= 0 && x2 < c1923k0.f22564I.getWidth() && y5 >= 0 && y5 < c1923k0.f22564I.getHeight()) {
                    c1923k0.f22560E.postDelayed(c1923k0.f22556A, 250L);
                    return false;
                }
                if (action == 1) {
                    c1923k0.f22560E.removeCallbacks(c1923k0.f22556A);
                    return false;
                }
                return false;
        }
    }
}
