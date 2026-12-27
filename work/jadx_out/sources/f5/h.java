package f5;

import D.x;
import I2.InterfaceC0063g;
import O.InterfaceC0073f;
import O.InterfaceC0084q;
import O.S;
import O.l0;
import O.p0;
import P.q;
import T4.K;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.ContentInfo;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.B;
import androidx.fragment.app.o;
import androidx.fragment.app.p;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.Fv;
import com.google.android.gms.internal.ads.Gw;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC0402Ye;
import com.google.android.gms.internal.ads.J3;
import com.google.android.gms.internal.ads.K3;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.Yi;
import com.google.android.gms.internal.ads.Zi;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import h4.InterfaceC1795b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import m.Q0;
import t1.C2123b;
import t1.InterfaceC2122a;
import w3.M;
import w3.j0;
import z3.InterfaceC2272b;

/* loaded from: classes.dex */
public class h implements InterfaceC0084q, InterfaceC0402Ye, q, InterfaceC0063g, Qv, Fv, L.a, f4.b, InterfaceC0073f, InterfaceC2122a, androidx.activity.result.b, J3, InterfaceC2272b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21400k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21401l;

    public /* synthetic */ h(int i6, Object obj) {
        this.f21400k = i6;
        this.f21401l = obj;
    }

    public boolean B(int i6, int i7, Bundle bundle) {
        return false;
    }

    @Override // z3.InterfaceC2272b
    public void F() {
        com.luutinhit.launcher6.appslibrary.e eVar;
        com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f21401l;
        if (nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
            nVar.b0();
        } else {
            nVar.f17742s.j();
            nVar.d0(false);
        }
    }

    @Override // f4.b
    public void a(Object obj) {
        switch (this.f21400k) {
            case 11:
                SearchViewLayout.x((SearchViewLayout) this.f21401l, (ArrayList) obj);
                return;
            case 28:
                FavoriteContactWidget favoriteContactWidget = (FavoriteContactWidget) this.f21401l;
                if (favoriteContactWidget.isAttachedToWindow()) {
                    try {
                        C3.d dVar = favoriteContactWidget.f18636g1;
                        if (dVar != null) {
                            dVar.f750q = favoriteContactWidget.h1;
                            dVar.f();
                        }
                        favoriteContactWidget.j1 = true;
                        RecyclerView recyclerView = favoriteContactWidget.f18634e1;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(0);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th.getMessage();
                        return;
                    }
                }
                return;
            default:
                Thread.currentThread().getName();
                IconChangeActivity iconChangeActivity = (IconChangeActivity) this.f21401l;
                E3.e eVar = iconChangeActivity.f19781N;
                eVar.f1112n = (ArrayList) obj;
                eVar.f();
                iconChangeActivity.f19779L.setVisibility(8);
                iconChangeActivity.F();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        K1.g gVar = (K1.g) this.f21401l;
        return (W2.a) gVar.G3(gVar.f1922m, null, "BANNER", null, null, new Bundle()).f8592Y.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        switch (this.f21400k) {
            case 11:
                ((SearchViewLayout) this.f21401l).f20349O = (AtomicReference) interfaceC1795b;
                return;
            case 28:
                ((FavoriteContactWidget) this.f21401l).m1 = (AtomicReference) interfaceC1795b;
                return;
            default:
                ((IconChangeActivity) this.f21401l).f19788U.a(interfaceC1795b);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // L.a
    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f21401l;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                B2.a.u((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // f4.b
    public void d() {
        switch (this.f21400k) {
            case 11:
            case 28:
                return;
            default:
                IconChangeActivity iconChangeActivity = (IconChangeActivity) this.f21401l;
                Toast.makeText(iconChangeActivity, R.string.start_ios_launcher_firstly, 1).show();
                int i6 = IconChangeActivity.f19777W;
                iconChangeActivity.f19779L.setVisibility(8);
                return;
        }
    }

    @Override // O.InterfaceC0073f
    public ClipData e() {
        ClipData clip;
        clip = ((ContentInfo) this.f21401l).getClip();
        return clip;
    }

    @Override // com.google.android.gms.internal.ads.J3
    public void f(K3 k32) {
        ((C0264Cd) this.f21401l).c(k32);
    }

    @Override // P.q
    public boolean g(View view) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) ((androidx.work.impl.constraints.trackers.h) this.f21401l).f6661n;
        if (viewPager2.f6559A) {
            viewPager2.b(currentItem, true);
        }
        return true;
    }

    @Override // L.a
    public Cursor h(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f21401l;
        if (contentProviderClient != null) {
            try {
                return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
            } catch (RemoteException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // O.InterfaceC0073f
    public int i() {
        int flags;
        flags = ((ContentInfo) this.f21401l).getFlags();
        return flags;
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        boolean z5;
        boolean z6;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f21401l;
        if (!Objects.equals(coordinatorLayout.f5871x, p0Var)) {
            coordinatorLayout.f5871x = p0Var;
            if (p0Var.d() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            coordinatorLayout.f5872y = z5;
            if (!z5 && coordinatorLayout.getBackground() == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            coordinatorLayout.setWillNotDraw(z6);
            l0 l0Var = p0Var.f2283a;
            if (!l0Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = coordinatorLayout.getChildAt(i6);
                    WeakHashMap weakHashMap = S.f2213a;
                    if (childAt.getFitsSystemWindows() && ((B.f) childAt.getLayoutParams()).f175a != null && l0Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return p0Var;
    }

    @Override // O.InterfaceC0073f
    public ContentInfo k() {
        return (ContentInfo) this.f21401l;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        Zi zi = (Zi) this.f21401l;
        K1.n nVar = (K1.n) obj;
        synchronized (zi) {
            zi.g1(new Yi(0, nVar));
        }
    }

    @Override // androidx.activity.result.b
    public void m(Object obj) {
        androidx.activity.result.a aVar = (androidx.activity.result.a) obj;
        B b2 = (B) this.f21401l;
        y yVar = (y) b2.f6028w.pollFirst();
        if (yVar != null) {
            o q5 = b2.f6010c.q(yVar.f6234k);
            if (q5 == null) {
                return;
            }
            q5.r(yVar.f6235l, aVar.f4815k, aVar.f4816l);
        }
    }

    @Override // z3.InterfaceC2272b
    public void n() {
        com.luutinhit.launcher6.appslibrary.e eVar;
        com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f21401l;
        if (nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
            nVar.b0();
        } else {
            nVar.f17742s.j();
            nVar.d0(false);
        }
    }

    @Override // z3.InterfaceC2272b
    public void o() {
        com.luutinhit.launcher6.appslibrary.e eVar;
        com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f21401l;
        if (nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
            nVar.b0();
        } else {
            nVar.f17742s.j();
            nVar.d0(false);
        }
    }

    @Override // f4.b
    public void onError(Throwable th) {
        switch (this.f21400k) {
            case 11:
                int i6 = SearchViewLayout.f20334U;
                Objects.toString(th);
                return;
            case 28:
                return;
            default:
                int i7 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = (IconChangeActivity) this.f21401l;
                iconChangeActivity.getClass();
                j0.A(iconChangeActivity);
                Toast.makeText(iconChangeActivity, R.string.start_ios_launcher_firstly, 1).show();
                iconChangeActivity.finish();
                return;
        }
    }

    @Override // t1.InterfaceC2122a
    public Object p() {
        Q0 q02 = (Q0) this.f21401l;
        return new Z0.q((c1.e) q02.f22459a, (c1.e) q02.f22460b, (c1.e) q02.f22461c, (c1.e) q02.f22462d, (Z0.m) q02.e, (Z0.m) q02.f22463f, (C2123b) q02.g);
    }

    @Override // z3.InterfaceC2272b
    public void q() {
        com.luutinhit.launcher6.appslibrary.e eVar;
        boolean K5 = M.K();
        com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f21401l;
        if (K5) {
            com.luutinhit.launcher6.appslibrary.n.F(nVar);
        }
        if (nVar.P() && (eVar = nVar.f17728K) != null && eVar.c()) {
            nVar.b0();
        } else {
            nVar.f17742s.j();
            nVar.d0(true);
        }
    }

    @Override // O.InterfaceC0073f
    public int r() {
        int source;
        source = ((ContentInfo) this.f21401l).getSource();
        return source;
    }

    public synchronized void s(K k5) {
        ((LinkedHashSet) this.f21401l).remove(k5);
    }

    public P.g t(int i6) {
        return null;
    }

    public String toString() {
        switch (this.f21400k) {
            case 12:
                return "ContentInfoCompat{" + ((ContentInfo) this.f21401l) + "}";
            default:
                return super.toString();
        }
    }

    public P.g u(int i6) {
        return null;
    }

    public void v() {
        ((p) this.f21401l).f6216n.F();
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        Zi zi = (Zi) this.f21401l;
        String message = th.getMessage();
        synchronized (zi) {
            zi.g1(new Gw(message, 9));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        InterfaceC0306Ie interfaceC0306Ie = ((D1.b) this.f21401l).f834n;
        if (interfaceC0306Ie != null) {
            interfaceC0306Ie.b0();
        }
    }

    public h(int i6) {
        Handler handler;
        Handler handler2;
        this.f21400k = i6;
        switch (i6) {
            case 14:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f21401l = new P.h(this);
                    return;
                } else {
                    this.f21401l = new P.h(this);
                    return;
                }
            case 17:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                this.f21401l = new W4.f();
                return;
            case 19:
                this.f21401l = new LinkedHashSet();
                return;
            default:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler2 = x.a(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
                        handler = new Handler(mainLooper);
                    } catch (InvocationTargetException e) {
                        Throwable cause = e.getCause();
                        if (!(cause instanceof RuntimeException)) {
                            if (cause instanceof Error) {
                                throw ((Error) cause);
                            }
                            throw new RuntimeException(cause);
                        }
                        throw ((RuntimeException) cause);
                    }
                    handler2 = handler;
                }
                this.f21401l = handler2;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R0.f, O.x, java.lang.Object] */
    public h(View view) {
        this.f21400k = 13;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? fVar = new R0.f(13, view);
            fVar.f2293m = view;
            this.f21401l = fVar;
            return;
        }
        this.f21401l = new R0.f(13, view);
    }

    private final void x() {
    }

    private final void z() {
    }

    public h(EditText editText) {
        this.f21400k = 20;
        this.f21401l = new m2.h(editText);
    }

    public h(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f21400k = 15;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f21401l = new Q.f(uri, clipDescription, uri2);
        } else {
            this.f21401l = new g2.e(uri, clipDescription, uri2, 5);
        }
    }

    private final void A(Throwable th) {
    }

    public h(Context context, Uri uri) {
        this.f21400k = 10;
        this.f21401l = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public h(ContentInfo contentInfo) {
        this.f21400k = 12;
        contentInfo.getClass();
        this.f21401l = M0.b.s(contentInfo);
    }
}
