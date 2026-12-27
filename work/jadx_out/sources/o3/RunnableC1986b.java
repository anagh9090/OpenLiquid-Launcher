package o3;

import com.luutinhit.launcher6.leftpage.database.LeftPageWidgetDatabase_Impl;
import q3.C2029a;
import q3.C2030b;
import r3.C2093a;
import x0.C2230j;

/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1986b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23315k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewOnClickListenerC1988d f23316l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C2093a f23317m;

    public /* synthetic */ RunnableC1986b(ViewOnClickListenerC1988d viewOnClickListenerC1988d, C2093a c2093a, int i6) {
        this.f23315k = i6;
        this.f23316l = viewOnClickListenerC1988d;
        this.f23317m = c2093a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23315k) {
            case 0:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23316l;
                viewOnClickListenerC1988d.f23340y.remove(this.f23317m);
                C2030b c2030b = viewOnClickListenerC1988d.f23341z;
                LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl = (LeftPageWidgetDatabase_Impl) c2030b.f23487k;
                leftPageWidgetDatabase_Impl.b();
                leftPageWidgetDatabase_Impl.c();
                try {
                    C2029a c2029a = (C2029a) c2030b.f23489m;
                    C2230j a6 = c2029a.a();
                    try {
                        a6.o(1, r2.f23900a);
                        a6.c();
                        c2029a.c(a6);
                        leftPageWidgetDatabase_Impl.m();
                        leftPageWidgetDatabase_Impl.j();
                        new Thread(new RunnableC1985a(viewOnClickListenerC1988d, 1)).start();
                        return;
                    } catch (Throwable th) {
                        c2029a.c(a6);
                        throw th;
                    }
                } catch (Throwable th2) {
                    leftPageWidgetDatabase_Impl.j();
                    throw th2;
                }
            case 1:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23316l;
                C2030b c2030b2 = viewOnClickListenerC1988d2.f23341z;
                C2093a c2093a = this.f23317m;
                c2093a.f23900a = (int) c2030b2.j(c2093a);
                viewOnClickListenerC1988d2.post(new RunnableC1986b(viewOnClickListenerC1988d2, c2093a, 2));
                return;
            default:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d3 = this.f23316l;
                if (viewOnClickListenerC1988d3.f23339x != null && viewOnClickListenerC1988d3.f23320A != null) {
                    int indexOf = viewOnClickListenerC1988d3.f23340y.indexOf(this.f23317m);
                    if (indexOf != -1) {
                        viewOnClickListenerC1988d3.f23320A.u(indexOf);
                        return;
                    } else {
                        viewOnClickListenerC1988d3.f23320A.t();
                        return;
                    }
                }
                return;
        }
    }
}
