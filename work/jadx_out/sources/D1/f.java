package D1;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.internal.util.C0240i;

/* loaded from: classes.dex */
public final class f extends RelativeLayout {

    /* renamed from: k, reason: collision with root package name */
    public final C0240i f858k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f859l;

    public f(Context context, String str, String str2, String str3) {
        super(context);
        C0240i c0240i = new C0240i(context);
        c0240i.f7032c = str;
        this.f858k = c0240i;
        c0240i.e = str2;
        c0240i.f7033d = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f859l) {
            this.f858k.a(motionEvent);
            return false;
        }
        return false;
    }
}
