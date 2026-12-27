package d1;

import P4.C0104l;
import T4.G;
import T4.J;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.RenderNode;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import e1.C1727a;
import h5.C1803g;
import h5.C1816u;
import h5.InterfaceC1799c;
import h5.InterfaceC1801e;
import h5.InterfaceC1802f;
import h5.InterfaceC1806j;
import h5.M;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k0.AbstractC1854a;
import l.InterfaceC1882i;
import l.MenuC1884k;
import m.InterfaceC1928n;
import m2.AbstractC1950b;
import m2.C1949a;
import o3.ViewOnClickListenerC1988d;
import q3.C2030b;
import r0.AbstractC2057L;
import r0.C2058M;
import r0.C2065U;
import r0.C2066a;
import r0.e0;
import r0.m0;
import r2.InterfaceC2092a;
import t0.AbstractC2121a;
import z3.InterfaceC2272b;

/* renamed from: d1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1708b implements t, InterfaceC1707a, InterfaceC1704D, InterfaceC1802f, InterfaceC1801e, InterfaceC1806j, InterfaceC1882i, InterfaceC2092a, V1.k, m3.q, InterfaceC2272b, m0 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21052k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21053l;

    public /* synthetic */ C1708b(int i6, Object obj) {
        this.f21052k = i6;
        this.f21053l = obj;
    }

    @Override // m3.q
    public boolean A() {
        return false;
    }

    @Override // r0.m0
    public int B(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        ((AbstractC2057L) this.f21053l).getClass();
        return AbstractC2057L.y(view) + ((ViewGroup.MarginLayoutParams) c2058m).bottomMargin;
    }

    @Override // h5.InterfaceC1801e
    public Object C(C1816u c1816u) {
        C1803g c1803g = new C1803g(c1816u);
        c1816u.g(new androidx.media.j(9, c1803g));
        return c1803g;
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        Location location;
        j2.h hVar = (j2.h) obj;
        r2.g gVar = (r2.g) obj2;
        C1949a c1949a = (C1949a) this.f21053l;
        boolean c6 = a2.b.c(hVar.g(), AbstractC1950b.f22670b);
        C2030b c2030b = hVar.f21875A;
        if (c6) {
            androidx.media.j jVar = (androidx.media.j) c2030b.f23487k;
            ((j2.h) jVar.f6352l).o();
            j2.e s4 = jVar.s();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(s4.f15111m);
            obtain.writeString(c1949a.f3539l);
            Parcel A22 = s4.A2(obtain, 80);
            location = (Location) j2.j.a(A22, Location.CREATOR);
            A22.recycle();
        } else {
            androidx.media.j jVar2 = (androidx.media.j) c2030b.f23487k;
            ((j2.h) jVar2.f6352l).o();
            j2.e s5 = jVar2.s();
            Parcel obtain2 = Parcel.obtain();
            obtain2.writeInterfaceToken(s5.f15111m);
            Parcel A23 = s5.A2(obtain2, 7);
            location = (Location) j2.j.a(A23, Location.CREATOR);
            A23.recycle();
        }
        gVar.b(location);
    }

    @Override // m3.q
    public long E() {
        DragLayer dragLayer;
        n3.j jVar = (n3.j) this.f21053l;
        Launcher launcher = jVar.f23163Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null && dragLayer.isBackdropTarget(jVar)) {
            return dragLayer.getEffectiveBackdropGeneration();
        }
        return 0L;
    }

    @Override // z3.InterfaceC2272b
    public void F() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f21053l;
        viewOnClickListenerC1988d.f23330o.j();
        viewOnClickListenerC1988d.J(0.0f);
    }

    @Override // m3.q
    public boolean G() {
        DragLayer dragLayer;
        Launcher launcher = ((n3.j) this.f21053l).f23163Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (Launcher.isUseLiquidGlass) {
            n3.j jVar = (n3.j) this.f21053l;
            if (jVar.f23161P0 && !jVar.f23204y1 && Build.VERSION.SDK_INT >= 33 && dragLayer != null && dragLayer.isBackdropTarget(jVar) && !dragLayer.isRecordingBackdrop() && dragLayer.hasValidFolderBackdropNode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void H(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        RecyclerView recyclerView = (RecyclerView) this.f21053l;
        int k5 = recyclerView.f6453p.k();
        int i15 = -1;
        if (i6 < i7) {
            i9 = i6;
            i8 = i7;
            i10 = -1;
        } else {
            i8 = i6;
            i9 = i7;
            i10 = 1;
        }
        for (int i16 = 0; i16 < k5; i16++) {
            e0 S5 = RecyclerView.S(recyclerView.f6453p.j(i16));
            if (S5 != null && (i14 = S5.f23683m) >= i9 && i14 <= i8) {
                if (RecyclerView.f6392L0) {
                    S5.toString();
                }
                if (S5.f23683m == i6) {
                    S5.A(i7 - i6, false);
                } else {
                    S5.A(i10, false);
                }
                recyclerView.f6458r0.f23643f = true;
            }
        }
        C2065U c2065u = recyclerView.f6447m;
        c2065u.getClass();
        if (i6 < i7) {
            i12 = i6;
            i11 = i7;
        } else {
            i11 = i6;
            i12 = i7;
            i15 = 1;
        }
        ArrayList arrayList = c2065u.f23624c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            e0 e0Var = (e0) arrayList.get(i17);
            if (e0Var != null && (i13 = e0Var.f23683m) >= i12 && i13 <= i11) {
                if (i13 == i6) {
                    e0Var.A(i7 - i6, false);
                } else {
                    e0Var.A(i15, false);
                }
                if (RecyclerView.f6392L0) {
                    e0Var.toString();
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f6464u0 = true;
    }

    public void a(AbstractC2121a... abstractC2121aArr) {
        I4.d.e(abstractC2121aArr, "migrations");
        for (AbstractC2121a abstractC2121a : abstractC2121aArr) {
            int i6 = abstractC2121a.f24100a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f21053l;
            Integer valueOf = Integer.valueOf(i6);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            int i7 = abstractC2121a.f24101b;
            if (treeMap.containsKey(Integer.valueOf(i7))) {
                Objects.toString(treeMap.get(Integer.valueOf(i7)));
                abstractC2121a.toString();
            }
            treeMap.put(Integer.valueOf(i7), abstractC2121a);
        }
    }

    @Override // l.InterfaceC1882i
    public boolean b(MenuC1884k menuC1884k, MenuItem menuItem) {
        InterfaceC1928n interfaceC1928n = ((ActionMenuView) this.f21053l).f5111I;
        if (interfaceC1928n != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((com.luutinhit.launcherios.activity.u) interfaceC1928n).f20090l).f5264Q.f22688m).iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
            return false;
        }
        return false;
    }

    public void c(C2066a c2066a) {
        int i6 = c2066a.f23635a;
        RecyclerView recyclerView = (RecyclerView) this.f21053l;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 4) {
                    if (i6 != 8) {
                        return;
                    }
                    recyclerView.f6469x.a0(c2066a.f23636b, c2066a.f23638d);
                    return;
                }
                recyclerView.f6469x.c0(c2066a.f23636b, c2066a.f23638d);
                return;
            }
            recyclerView.f6469x.b0(c2066a.f23636b, c2066a.f23638d);
            return;
        }
        recyclerView.f6469x.Y(c2066a.f23636b, c2066a.f23638d);
    }

    public e0 d(int i6) {
        RecyclerView recyclerView = (RecyclerView) this.f21053l;
        int k5 = recyclerView.f6453p.k();
        int i7 = 0;
        e0 e0Var = null;
        while (true) {
            if (i7 >= k5) {
                break;
            }
            e0 S5 = RecyclerView.S(recyclerView.f6453p.j(i7));
            if (S5 != null && !S5.w() && S5.f23683m == i6) {
                if (((ArrayList) recyclerView.f6453p.e).contains(S5.f23681k)) {
                    e0Var = S5;
                } else {
                    e0Var = S5;
                    break;
                }
            }
            i7++;
        }
        if (e0Var == null) {
            return null;
        }
        if (((ArrayList) recyclerView.f6453p.e).contains(e0Var.f23681k)) {
            boolean z5 = RecyclerView.f6391K0;
            return null;
        }
        return e0Var;
    }

    public void e(int i6, int i7, Object obj) {
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.f21053l;
        int k5 = recyclerView.f6453p.k();
        int i10 = i7 + i6;
        for (int i11 = 0; i11 < k5; i11++) {
            View j6 = recyclerView.f6453p.j(i11);
            e0 S5 = RecyclerView.S(j6);
            if (S5 != null && !S5.D() && (i9 = S5.f23683m) >= i6 && i9 < i10) {
                S5.e(2);
                if (obj == null) {
                    S5.e(1024);
                } else if ((1024 & S5.f23690t) == 0) {
                    if (S5.f23691u == null) {
                        ArrayList arrayList = new ArrayList();
                        S5.f23691u = arrayList;
                        S5.f23692v = Collections.unmodifiableList(arrayList);
                    }
                    S5.f23691u.add(obj);
                }
                ((C2058M) j6.getLayoutParams()).f23613c = true;
            }
        }
        C2065U c2065u = recyclerView.f6447m;
        ArrayList arrayList2 = c2065u.f23624c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            e0 e0Var = (e0) arrayList2.get(size);
            if (e0Var != null && (i8 = e0Var.f23683m) >= i6 && i8 < i10) {
                e0Var.e(2);
                c2065u.g(size);
            }
        }
        recyclerView.f6466v0 = true;
    }

    @Override // r0.m0
    public int f() {
        AbstractC2057L abstractC2057L = (AbstractC2057L) this.f21053l;
        return abstractC2057L.f23610o - abstractC2057L.E();
    }

    public void g(int i6, int i7) {
        RecyclerView recyclerView = (RecyclerView) this.f21053l;
        int k5 = recyclerView.f6453p.k();
        for (int i8 = 0; i8 < k5; i8++) {
            e0 S5 = RecyclerView.S(recyclerView.f6453p.j(i8));
            if (S5 != null && !S5.D() && S5.f23683m >= i6) {
                if (RecyclerView.f6392L0) {
                    S5.toString();
                }
                S5.A(i7, false);
                recyclerView.f6458r0.f23643f = true;
            }
        }
        ArrayList arrayList = recyclerView.f6447m.f23624c;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            e0 e0Var = (e0) arrayList.get(i9);
            if (e0Var != null && e0Var.f23683m >= i6) {
                if (RecyclerView.f6392L0) {
                    e0Var.toString();
                }
                e0Var.A(i7, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f6464u0 = true;
    }

    @Override // d1.InterfaceC1704D
    public com.bumptech.glide.load.data.e h(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f21053l, uri, 1);
    }

    @Override // m3.q
    public View i() {
        Launcher launcher = ((n3.j) this.f21053l).f23163Q0;
        if (launcher != null) {
            return launcher.getDragLayer();
        }
        return null;
    }

    @Override // h5.InterfaceC1806j
    public Object j(Object obj) {
        return com.luutinhit.launcher6.compat.u.j(((InterfaceC1806j) this.f21053l).j((J) obj));
    }

    @Override // h5.InterfaceC1802f
    public void k(InterfaceC1799c interfaceC1799c, M m5) {
        c4.f fVar;
        Context context;
        switch (this.f21052k) {
            case 4:
                Objects.toString(m5);
                G g = m5.f21756a;
                boolean c6 = g.c();
                com.luutinhit.launcherios.activity.u uVar = (com.luutinhit.launcherios.activity.u) this.f21053l;
                if (c6) {
                    VisualCrossingWeatherResponse visualCrossingWeatherResponse = (VisualCrossingWeatherResponse) m5.f21757b;
                    g2.g gVar = (g2.g) uVar.f20090l;
                    Objects.toString(visualCrossingWeatherResponse);
                    if (visualCrossingWeatherResponse != null && visualCrossingWeatherResponse.days != null && visualCrossingWeatherResponse.currentConditions != null) {
                        String g5 = new D1.m(2).g(visualCrossingWeatherResponse);
                        VisualCrossingWeather visualCrossingWeather = (VisualCrossingWeather) gVar.f21505m;
                        fVar = visualCrossingWeather.mWeatherInfoResult;
                        WeatherFragment weatherFragment = (WeatherFragment) fVar;
                        weatherFragment.getClass();
                        weatherFragment.k0(new D3.n(weatherFragment, (String) gVar.f21504l, visualCrossingWeatherResponse, 8));
                        context = visualCrossingWeather.mContext;
                        visualCrossingWeather.write(context, "current_visual_crossing_weather.json", g5);
                        return;
                    }
                    return;
                }
                ((g2.g) uVar.f20090l).N(new Throwable(g.f3340n));
                return;
            default:
                boolean c7 = m5.f21756a.c();
                C1803g c1803g = (C1803g) this.f21053l;
                if (c7) {
                    com.luutinhit.launcher6.compat.u.r(c1803g, m5.f21757b);
                    return;
                } else {
                    com.luutinhit.launcher6.compat.u.p(c1803g, new C0104l(m5));
                    return;
                }
        }
    }

    @Override // r0.m0
    public int l(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        ((AbstractC2057L) this.f21053l).getClass();
        return AbstractC2057L.C(view) - ((ViewGroup.MarginLayoutParams) c2058m).topMargin;
    }

    @Override // d1.InterfaceC1707a
    public com.bumptech.glide.load.data.e m(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.k(assetManager, str, 1);
    }

    @Override // z3.InterfaceC2272b
    public void n() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f21053l;
        viewOnClickListenerC1988d.f23330o.j();
        viewOnClickListenerC1988d.J(0.0f);
    }

    @Override // z3.InterfaceC2272b
    public void o() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f21053l;
        viewOnClickListenerC1988d.f23330o.j();
        viewOnClickListenerC1988d.J(0.0f);
    }

    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        boolean f6 = lVar.f();
        r2.g gVar = (r2.g) this.f21053l;
        r2.l lVar2 = gVar.f23886a;
        if (f6) {
            lVar2.j((Location) lVar.d());
        } else {
            Exception c6 = lVar.c();
            if (c6 != null) {
                gVar.a(c6);
            }
        }
        return lVar2;
    }

    @Override // z3.InterfaceC2272b
    public void q() {
        ((ViewOnClickListenerC1988d) this.f21053l).f23330o.j();
    }

    @Override // m3.q
    public Bitmap r() {
        return ((n3.j) this.f21053l).w0();
    }

    @Override // h5.InterfaceC1801e
    public Type s() {
        return (Type) this.f21053l;
    }

    @Override // m3.q
    public float t() {
        n3.j jVar = (n3.j) this.f21053l;
        Launcher launcher = jVar.f23163Q0;
        if (launcher == null || launcher.getBlurWallpaperProvider() == null || jVar.f23163Q0.getBlurWallpaperProvider().j() <= 0.5f) {
            return 0.0f;
        }
        return jVar.j1;
    }

    @Override // r0.m0
    public View v(int i6) {
        return ((AbstractC2057L) this.f21053l).u(i6);
    }

    @Override // d1.t
    public s w(y yVar) {
        switch (this.f21052k) {
            case 0:
                return new C1709c(0, (AssetManager) this.f21053l, this);
            case 1:
            default:
                return new C1727a((C1708b) this.f21053l);
            case 2:
                return new C1705E(this);
        }
    }

    @Override // r0.m0
    public int x() {
        return ((AbstractC2057L) this.f21053l).H();
    }

    @Override // m3.q
    public RenderNode y() {
        DragLayer dragLayer;
        n3.j jVar = (n3.j) this.f21053l;
        Launcher launcher = jVar.f23163Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer == null || !dragLayer.isBackdropTarget(jVar) || dragLayer.isRecordingBackdrop()) {
            return null;
        }
        return dragLayer.getEffectiveBackdropNode();
    }

    @Override // h5.InterfaceC1802f
    public void z(InterfaceC1799c interfaceC1799c, Throwable th) {
        switch (this.f21052k) {
            case 4:
                th.getMessage();
                ((g2.g) ((com.luutinhit.launcherios.activity.u) this.f21053l).f20090l).N(th);
                return;
            default:
                com.luutinhit.launcher6.compat.u.s((C1803g) this.f21053l, th);
                return;
        }
    }

    public C1708b(int i6) {
        this.f21052k = i6;
        switch (i6) {
            case 3:
                this.f21053l = new C1708b(1);
                return;
            case 11:
                this.f21053l = new ArrayList();
                return;
            case 17:
                this.f21053l = new r2.l();
                return;
            case 18:
                this.f21053l = new LinkedHashMap();
                return;
            default:
                this.f21053l = new com.google.android.gms.ads.internal.util.x(2, 500L);
                return;
        }
    }

    @Override // l.InterfaceC1882i
    public void u(MenuC1884k menuC1884k) {
    }
}
