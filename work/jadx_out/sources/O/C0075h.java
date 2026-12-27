package O;

import android.view.View;
import android.view.ViewGroup;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import com.luutinhit.launcherios.LauncherIOSApplication;
import com.luutinhit.launcherios.activity.BaseActivity;
import com.luutinhit.weather.WeatherFragment;
import i4.C1839d;
import j4.InterfaceC1843a;
import j4.InterfaceC1844b;
import java.io.IOException;
import java.net.SocketException;
import y4.C2256b;
import y4.C2258d;
import y4.InterfaceC2259e;
import y4.InterfaceC2260f;

/* renamed from: O.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0075h implements InterfaceC1844b, InterfaceC1843a, InterfaceC0084q, r2.d, H4.p {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2260k;

    public /* synthetic */ C0075h(int i6) {
        this.f2260k = i6;
    }

    @Override // r2.d
    public void a(Object obj) {
        J4.b bVar = WeatherFragment.f20814Y0;
    }

    @Override // H4.p
    public Object e(Object obj, Object obj2) {
        C2256b c2256b;
        switch (this.f2260k) {
            case 14:
                String str = (String) obj;
                InterfaceC2260f interfaceC2260f = (InterfaceC2260f) obj2;
                I4.d.e(str, "acc");
                if (str.length() == 0) {
                    return interfaceC2260f.toString();
                }
                return str + ", " + interfaceC2260f;
            default:
                y4.h hVar = (y4.h) obj;
                InterfaceC2260f interfaceC2260f2 = (InterfaceC2260f) obj2;
                I4.d.e(hVar, "acc");
                y4.h p5 = hVar.p(interfaceC2260f2.getKey());
                y4.i iVar = y4.i.f25139k;
                if (p5 != iVar) {
                    C2258d c2258d = C2258d.f25138k;
                    InterfaceC2259e interfaceC2259e = (InterfaceC2259e) p5.j(c2258d);
                    if (interfaceC2259e == null) {
                        c2256b = new C2256b(interfaceC2260f2, p5);
                    } else {
                        y4.h p6 = p5.p(c2258d);
                        if (p6 == iVar) {
                            return new C2256b(interfaceC2259e, interfaceC2260f2);
                        }
                        c2256b = new C2256b(interfaceC2259e, new C2256b(interfaceC2260f2, p6));
                    }
                    return c2256b;
                }
                return interfaceC2260f2;
        }
    }

    @Override // j4.InterfaceC1844b
    public void f(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.f2260k) {
            case 2:
                int i6 = PhotoWidget.f18762k1;
                return;
            case 3:
            case 5:
            case 10:
            default:
                J4.b bVar = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 4:
                String str = LauncherIOSApplication.f19646l;
                if (th instanceof C1839d) {
                    th = th.getCause();
                }
                if (!(th instanceof IOException) && !(th instanceof SocketException) && !(th instanceof InterruptedException)) {
                    if (!(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException)) {
                        if (th instanceof IllegalStateException) {
                            Thread.currentThread().getUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
                            return;
                        }
                        return;
                    }
                    Thread.currentThread().getUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
                    return;
                }
                return;
            case 6:
                J4.b bVar2 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 7:
                J4.b bVar3 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 8:
                J4.b bVar4 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 9:
                J4.b bVar5 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 11:
                J4.b bVar6 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
            case 12:
                J4.b bVar7 = WeatherFragment.f20814Y0;
                th.getMessage();
                return;
        }
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        int i6 = BaseActivity.f19691J;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            }
        }
        return p0.f2282b;
    }

    @Override // j4.InterfaceC1843a
    public void run() {
        int i6 = PhotoWidget.f18762k1;
    }
}
