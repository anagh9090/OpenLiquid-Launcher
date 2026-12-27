package I3;

import android.view.View;
import com.luutinhit.launcher6.leftpage.widgets.B;
import o3.ViewOnClickListenerC1988d;
import p3.C2012g;
import r3.C2093a;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1715k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f1716l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1717m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1718n;

    public /* synthetic */ n(Object obj, int i6, Object obj2, int i7) {
        this.f1715k = i7;
        this.f1717m = obj;
        this.f1716l = i6;
        this.f1718n = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1715k) {
            case 0:
                ((r) this.f1717m).b(this.f1716l);
                ((androidx.appcompat.app.h) this.f1718n).dismiss();
                return;
            default:
                C2012g c2012g = (C2012g) this.f1717m;
                if (c2012g.f23454q != null) {
                    int size = c2012g.f23452o.size();
                    int i6 = this.f1716l;
                    if (i6 < size) {
                        ViewOnClickListenerC1988d viewOnClickListenerC1988d = c2012g.f23454q;
                        viewOnClickListenerC1988d.getClass();
                        viewOnClickListenerC1988d.post(new B(viewOnClickListenerC1988d, i6, (C2093a) this.f1718n, 4));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
