package o3;

import B3.t;
import android.view.View;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import java.util.ArrayList;
import r3.C2093a;

/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1985a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23313k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewOnClickListenerC1988d f23314l;

    public /* synthetic */ RunnableC1985a(ViewOnClickListenerC1988d viewOnClickListenerC1988d, int i6) {
        this.f23313k = i6;
        this.f23314l = viewOnClickListenerC1988d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [r3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [r3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [r3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [r3.a, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23313k) {
            case 0:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23314l;
                ArrayList i6 = viewOnClickListenerC1988d.f23341z.i();
                if (i6.isEmpty()) {
                    i6 = viewOnClickListenerC1988d.f23341z.i();
                }
                if (i6.isEmpty()) {
                    try {
                        ?? obj = new Object();
                        obj.e = 11;
                        obj.f23902c = 0;
                        viewOnClickListenerC1988d.f23341z.j(obj);
                        ?? obj2 = new Object();
                        obj2.e = 60;
                        obj2.f23902c = 1;
                        viewOnClickListenerC1988d.f23341z.j(obj2);
                        ?? obj3 = new Object();
                        obj3.e = 22;
                        obj3.f23902c = 2;
                        viewOnClickListenerC1988d.f23341z.j(obj3);
                        ?? obj4 = new Object();
                        obj4.e = 71;
                        obj4.f23902c = 3;
                        viewOnClickListenerC1988d.f23341z.j(obj4);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    i6 = viewOnClickListenerC1988d.f23341z.i();
                }
                viewOnClickListenerC1988d.post(new t(28, viewOnClickListenerC1988d, i6));
                return;
            case 1:
                int i7 = 0;
                while (true) {
                    ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23314l;
                    ArrayList arrayList = viewOnClickListenerC1988d2.f23340y;
                    try {
                        if (i7 < arrayList.size()) {
                            C2093a c2093a = (C2093a) arrayList.get(i7);
                            int indexOf = arrayList.indexOf(c2093a);
                            c2093a.f23902c = indexOf;
                            viewOnClickListenerC1988d2.f23341z.o(c2093a.f23900a, indexOf);
                            i7++;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                        return;
                    }
                }
            case 2:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d3 = this.f23314l;
                if (viewOnClickListenerC1988d3.f23333r != null) {
                    SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = viewOnClickListenerC1988d3.f23334s;
                    if (slidingUpWidgetsAppStyle != null && slidingUpWidgetsAppStyle.isShown()) {
                        viewOnClickListenerC1988d3.x();
                    }
                    viewOnClickListenerC1988d3.f23333r.clearFocus();
                    viewOnClickListenerC1988d3.f23333r.setVisibility(8);
                    viewOnClickListenerC1988d3.f23333r.setPanelStateInternal(A3.e.f100l);
                    viewOnClickListenerC1988d3.f23333r.q();
                    viewOnClickListenerC1988d3.f23333r.v();
                    View dragView = viewOnClickListenerC1988d3.f23333r.getDragView();
                    if (dragView != null) {
                        dragView.setScaleX(1.0f);
                        dragView.setScaleY(1.0f);
                        return;
                    }
                    return;
                }
                return;
            default:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d4 = this.f23314l;
                SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle2 = viewOnClickListenerC1988d4.f23334s;
                if (slidingUpWidgetsAppStyle2 != null) {
                    slidingUpWidgetsAppStyle2.clearFocus();
                    viewOnClickListenerC1988d4.f23334s.setVisibility(8);
                    viewOnClickListenerC1988d4.f23334s.setPanelStateInternal(A3.e.f100l);
                    viewOnClickListenerC1988d4.f23334s.q();
                    viewOnClickListenerC1988d4.f23334s.v();
                    return;
                }
                return;
        }
    }
}
