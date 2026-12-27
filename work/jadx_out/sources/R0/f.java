package R0;

import O.C0074g;
import O.InterfaceC0071d;
import O.InterfaceC0084q;
import O.S;
import O.l0;
import O.p0;
import P4.C0104l;
import android.R;
import android.content.ClipData;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Base64;
import android.util.JsonWriter;
import android.util.Pair;
import android.view.ContentInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.B;
import androidx.fragment.app.y;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import h2.AbstractC1783a;
import h4.InterfaceC1795b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import l.MenuC1884k;
import l.v;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import t1.C2123b;
import t1.InterfaceC2122a;

/* loaded from: classes.dex */
public class f implements f4.b, E1.i, P.q, I0.o, InterfaceC0084q, Qv, L.a, m3.q, InterfaceC0071d, V1.k, InterfaceC2122a, Z2.n, v, androidx.activity.result.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2872k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2873l;

    public /* synthetic */ f() {
        this.f2872k = 5;
    }

    public static f z(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        return new f(14, AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z5, z6));
    }

    @Override // m3.q
    public /* synthetic */ boolean A() {
        return false;
    }

    public void B(int i6, View view) {
        int height;
        Objects.toString(view);
        A3.f fVar = (A3.f) this.f2873l;
        A3.e eVar = fVar.f107B;
        A3.e eVar2 = A3.e.f103o;
        if (eVar != eVar2) {
            fVar.f108C = eVar;
        }
        fVar.setPanelStateInternal(eVar2);
        fVar.f109D = fVar.f(i6);
        fVar.b();
        synchronized (fVar.f119N) {
            try {
                Iterator it = fVar.f119N.iterator();
                while (it.hasNext()) {
                    ((A3.d) it.next()).b(fVar.f109D);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        A3.c cVar = (A3.c) fVar.f106A.getLayoutParams();
        int height2 = ((fVar.getHeight() - fVar.getPaddingBottom()) - fVar.getPaddingTop()) - fVar.f130o;
        if (fVar.f109D <= 0.0f && !fVar.f134s) {
            if (fVar.f133r) {
                height = i6 - fVar.getPaddingBottom();
            } else {
                height = ((fVar.getHeight() - fVar.getPaddingBottom()) - fVar.f141z.getMeasuredHeight()) - i6;
            }
            ((ViewGroup.MarginLayoutParams) cVar).height = height;
            if (height == height2) {
                ((ViewGroup.MarginLayoutParams) cVar).height = -1;
            }
            fVar.f106A.requestLayout();
        } else if (((ViewGroup.MarginLayoutParams) cVar).height != -1 && !fVar.f134s) {
            ((ViewGroup.MarginLayoutParams) cVar).height = -1;
            fVar.f106A.requestLayout();
        }
        ((A3.f) this.f2873l).invalidate();
    }

    public void C() {
        View view;
        View view2 = (View) this.f2873l;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new I3.m(1, view));
            }
        }
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        r2.g gVar = (r2.g) obj2;
        Y1.a aVar = (Y1.a) ((Y1.d) obj).u();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(aVar.f15111m);
        int i6 = AbstractC1783a.f21619a;
        W1.n nVar = (W1.n) this.f2873l;
        if (nVar == null) {
            obtain.writeInt(0);
        } else {
            obtain.writeInt(1);
            nVar.writeToParcel(obtain, 0);
        }
        try {
            aVar.f15110l.transact(1, obtain, null, 1);
            obtain.recycle();
            gVar.b(null);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // m3.q
    public long E() {
        OverScrollLayout overScrollLayout = ((SearchViewLayout) this.f2873l).f20340F;
        if (overScrollLayout != null) {
            return overScrollLayout.getContentGeneration();
        }
        return 0L;
    }

    public synchronized void F(U3.f fVar) {
        fVar.f3565m = true;
        U3.f fVar2 = (U3.f) this.f2873l;
        if (fVar2.f3566n == fVar) {
            fVar2.f3566n = null;
        }
        notifyAll();
    }

    @Override // m3.q
    public boolean G() {
        OverScrollLayout overScrollLayout;
        if (Launcher.isUseLiquidGlass) {
            SearchViewLayout searchViewLayout = (SearchViewLayout) this.f2873l;
            if (searchViewLayout.f20342H && (overScrollLayout = searchViewLayout.f20340F) != null && overScrollLayout.hasValidContentNode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public synchronized boolean H(U3.f fVar) {
        U3.f fVar2 = (U3.f) this.f2873l;
        U3.f fVar3 = fVar2.f3566n;
        if (fVar3 != fVar && fVar3 != null) {
            return false;
        }
        fVar2.f3566n = fVar;
        notifyAll();
        return true;
    }

    @Override // f4.b
    public void a(Object obj) {
        ((WidgetsContainerView) this.f2873l).post(new B3.t(0, this, (B3.u) obj));
    }

    @Override // O.InterfaceC0071d
    public C0074g b() {
        return new C0074g(new f5.h(M0.b.r((ContentInfo.Builder) this.f2873l)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        ((WidgetsContainerView) this.f2873l).f19422q0 = (AtomicReference) interfaceC1795b;
    }

    @Override // L.a
    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f2873l;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // I0.o
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) e5.b.e(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2873l).createWebView(webView));
    }

    @Override // l.v
    public void e(MenuC1884k menuC1884k, boolean z5) {
        ((androidx.appcompat.app.u) this.f2873l).l(menuC1884k);
    }

    @Override // I0.o
    public String[] f() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2873l).getSupportedFeatures();
    }

    @Override // P.q
    public boolean g(View view) {
        switch (this.f2872k) {
            case 4:
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = (ViewPager2) ((androidx.work.impl.constraints.trackers.h) this.f2873l).f6661n;
                if (viewPager2.f6559A) {
                    viewPager2.b(currentItem, true);
                }
                return true;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) this.f2873l;
                if (drawerLayout.isDrawerOpen(view) && drawerLayout.getDrawerLockMode(view) != 2) {
                    drawerLayout.closeDrawer(view);
                    return true;
                }
                return false;
        }
    }

    @Override // I0.o
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) e5.b.e(DropDataContentProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2873l).getDropDataProvider());
    }

    @Override // I0.o
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) e5.b.e(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2873l).getStatics());
    }

    @Override // L.a
    public Cursor h(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f2873l;
        if (contentProviderClient != null) {
            try {
                return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
            } catch (RemoteException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // m3.q
    public View i() {
        return ((SearchViewLayout) this.f2873l).f20340F;
    }

    @Override // O.InterfaceC0084q
    public p0 j(View view, p0 p0Var) {
        int i6;
        NavigationView navigationView = (NavigationView) this.f2873l;
        if (navigationView.f1663l == null) {
            navigationView.f1663l = new Rect();
        }
        navigationView.f1663l.set(p0Var.b(), p0Var.d(), p0Var.c(), p0Var.a());
        I2.t tVar = navigationView.f16283q;
        tVar.getClass();
        int d6 = p0Var.d();
        boolean z5 = false;
        if (tVar.f1642H != d6) {
            tVar.f1642H = d6;
            if (tVar.f1647l.getChildCount() == 0 && tVar.f1640F) {
                i6 = tVar.f1642H;
            } else {
                i6 = 0;
            }
            NavigationMenuView navigationMenuView = tVar.f1646k;
            navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = tVar.f1646k;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, p0Var.a());
        S.b(tVar.f1647l, p0Var);
        l0 l0Var = p0Var.f2283a;
        if (l0Var.j().equals(H.b.e) || navigationView.f1662k == null) {
            z5 = true;
        }
        navigationView.setWillNotDraw(z5);
        navigationView.postInvalidateOnAnimation();
        return l0Var.c();
    }

    @Override // E1.i
    public void k(JsonWriter jsonWriter) {
        Object obj = E1.j.f1072b;
        jsonWriter.name("params").beginObject();
        byte[] bArr = (byte[]) this.f2873l;
        int length = bArr.length;
        String encodeToString = Base64.encodeToString(bArr, 0);
        if (length < 10000) {
            jsonWriter.name("body").value(encodeToString);
        } else {
            String a6 = E1.f.a(encodeToString, "MD5");
            if (a6 != null) {
                jsonWriter.name("bodydigest").value(a6);
            }
        }
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        E1.k.d("Initialized webview successfully for SDKCore.");
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.M8)).booleanValue()) {
            K1.g gVar = (K1.g) this.f2873l;
            com.bumptech.glide.d.o0(gVar.f1931v, "sgs", new Pair("se", "query_g"), new Pair("ad_format", "BANNER"), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("sgi_rn", Integer.toString(gVar.f1918N.get())));
            gVar.f1917M.set(true);
        }
    }

    @Override // androidx.activity.result.b
    public void m(Object obj) {
        int i6;
        Map map = (Map) obj;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            if (((Boolean) arrayList.get(i7)).booleanValue()) {
                i6 = 0;
            } else {
                i6 = -1;
            }
            iArr[i7] = i6;
        }
        B b2 = (B) this.f2873l;
        y yVar = (y) b2.f6028w.pollFirst();
        if (yVar == null) {
            return;
        }
        b2.f6010c.q(yVar.f6234k);
    }

    @Override // O.InterfaceC0071d
    public void n(Bundle bundle) {
        M0.b.B((ContentInfo.Builder) this.f2873l, bundle);
    }

    @Override // O.InterfaceC0071d
    public void o(Uri uri) {
        M0.b.A((ContentInfo.Builder) this.f2873l, uri);
    }

    @Override // f4.b
    public void onError(Throwable th) {
        th.getMessage();
    }

    @Override // t1.InterfaceC2122a
    public Object p() {
        G.d dVar = (G.d) this.f2873l;
        return new Z0.i((Z0.l) dVar.f1219c, (C2123b) dVar.f1220d);
    }

    @Override // l.v
    public boolean q(MenuC1884k menuC1884k) {
        Window.Callback callback = ((androidx.appcompat.app.u) this.f2873l).f4987o.getCallback();
        if (callback != null) {
            callback.onMenuOpened(108, menuC1884k);
            return true;
        }
        return true;
    }

    @Override // m3.q
    public Bitmap r() {
        int i6 = SearchViewLayout.f20334U;
        return ((SearchViewLayout) this.f2873l).L();
    }

    @Override // O.InterfaceC0071d
    public void s(int i6) {
        M0.b.z((ContentInfo.Builder) this.f2873l, i6);
    }

    @Override // m3.q
    public float t() {
        return ((SearchViewLayout) this.f2873l).f20343I;
    }

    public void u() {
        View view = (View) this.f2873l;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // Z2.n
    public Object v() {
        switch (this.f2872k) {
            case 22:
                Class cls = (Class) this.f2873l;
                try {
                    return Z2.s.f4382a.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
                }
            default:
                Type type = (Type) this.f2873l;
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return new EnumMap((Class) type2);
                    }
                    throw new C0104l("Invalid EnumMap type: " + type.toString(), 2);
                }
                throw new C0104l("Invalid EnumMap type: " + type.toString(), 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        A1.r.f67A.g.i("SignalGeneratorImpl.initializeWebViewForSignalCollection", th);
        K1.g gVar = (K1.g) this.f2873l;
        C1007nl c1007nl = gVar.f1931v;
        Pair pair = new Pair("sgf_reason", th.getMessage());
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", "true");
        AtomicInteger atomicInteger = gVar.f1918N;
        com.bumptech.glide.d.o0(c1007nl, "sgf", pair, pair2, pair3, pair4, pair5, new Pair("sgi_rn", Integer.toString(atomicInteger.get())));
        E1.k.f();
        C1161r7 c1161r7 = AbstractC1293u7.M8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && !gVar.f1917M.get() && atomicInteger.getAndIncrement() < ((Integer) rVar.f444c.a(AbstractC1293u7.N8)).intValue()) {
            gVar.I3();
        }
    }

    public int x(int i6) {
        WorkDatabase workDatabase;
        int i7;
        int i8;
        int i9;
        synchronized (f.class) {
            try {
                workDatabase = (WorkDatabase) this.f2873l;
                workDatabase.c();
                Long E5 = workDatabase.p().E("next_job_scheduler_id");
                i7 = 0;
                if (E5 != null) {
                    i8 = E5.intValue();
                } else {
                    i8 = 0;
                }
                if (i8 == Integer.MAX_VALUE) {
                    i9 = 0;
                } else {
                    i9 = i8 + 1;
                }
                workDatabase.p().K(new Q0.c("next_job_scheduler_id", i9));
                workDatabase.m();
                workDatabase.j();
                if (i8 >= 0 && i8 <= i6) {
                    i7 = i8;
                }
                ((WorkDatabase) this.f2873l).p().K(new Q0.c("next_job_scheduler_id", 1));
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            } finally {
            }
        }
        return i7;
    }

    @Override // m3.q
    public RenderNode y() {
        OverScrollLayout overScrollLayout = ((SearchViewLayout) this.f2873l).f20340F;
        if (overScrollLayout != null) {
            return overScrollLayout.getContentNode();
        }
        return null;
    }

    public /* synthetic */ f(int i6, Object obj) {
        this.f2872k = i6;
        this.f2873l = obj;
    }

    public f(D1.g gVar, V1.g gVar2) {
        this.f2872k = 19;
        this.f2873l = gVar;
    }

    public f(Context context, Uri uri) {
        this.f2872k = 10;
        this.f2873l = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public f(ClipData clipData, int i6) {
        this.f2872k = 12;
        this.f2873l = M0.b.q(clipData, i6);
    }

    @Override // f4.b
    public void d() {
    }
}
