package androidx.media;

import B1.C0051x0;
import D3.y;
import P4.C0096d;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.N1;
import com.luutinhit.launcher6.compat.u;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import com.luutinhit.launcherios.activity.AppsLibraryCategoryActivity;
import d1.C1705E;
import d1.C1709c;
import d1.InterfaceC1704D;
import d1.InterfaceC1707a;
import d1.s;
import d1.t;
import h4.InterfaceC1795b;
import h5.C1803g;
import h5.InterfaceC1799c;
import h5.InterfaceC1802f;
import h5.M;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l.MenuC1884k;
import l.SubMenuC1873C;
import l.v;
import m.C1922k;
import o3.ViewOnClickListenerC1988d;
import q1.C2022a;
import q1.C2023b;
import q1.InterfaceC2024c;
import q1.InterfaceC2025d;
import r0.AbstractC2057L;
import r0.C2058M;
import r0.m0;
import w3.j0;
import z2.InterfaceC2267a;

/* loaded from: classes.dex */
public final class j implements com.bumptech.glide.b, f4.b, t, InterfaceC1707a, InterfaceC1704D, InterfaceC1802f, v, N1, InterfaceC2025d, m0, r2.d, InterfaceC2267a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6351k;

    /* renamed from: l, reason: collision with root package name */
    public Object f6352l;

    public /* synthetic */ j(int i6, Object obj) {
        this.f6351k = i6;
        this.f6352l = obj;
    }

    @Override // r0.m0
    public int B(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        ((AbstractC2057L) this.f6352l).getClass();
        return AbstractC2057L.B(view) + ((ViewGroup.MarginLayoutParams) c2058m).rightMargin;
    }

    @Override // f4.b
    public void a(Object obj) {
        switch (this.f6351k) {
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                AppsLibraryCategoryActivity appsLibraryCategoryActivity = (AppsLibraryCategoryActivity) this.f6352l;
                if (!appsLibraryCategoryActivity.isFinishing() && !appsLibraryCategoryActivity.isDestroyed()) {
                    E3.b bVar = appsLibraryCategoryActivity.f19687O;
                    bVar.f1093o = arrayList;
                    bVar.f();
                    appsLibraryCategoryActivity.f19684L.setVisibility(8);
                    appsLibraryCategoryActivity.F();
                    return;
                }
                return;
            default:
                ((r2.e) this.f6352l).p();
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [o1.a, o1.e] */
    @Override // com.bumptech.glide.b
    public o1.e b() {
        o1.e eVar = (o1.e) this.f6352l;
        if (eVar != null) {
            return eVar;
        }
        return new o1.a();
    }

    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        ((AppsLibraryCategoryActivity) this.f6352l).f19686N.a(interfaceC1795b);
    }

    @Override // f4.b
    public void d() {
        AppsLibraryCategoryActivity appsLibraryCategoryActivity = (AppsLibraryCategoryActivity) this.f6352l;
        if (!appsLibraryCategoryActivity.isFinishing() && !appsLibraryCategoryActivity.isDestroyed()) {
            Toast.makeText(appsLibraryCategoryActivity, R.string.start_ios_launcher_firstly, 1).show();
            appsLibraryCategoryActivity.f19684L.setVisibility(8);
        }
    }

    @Override // l.v
    public void e(MenuC1884k menuC1884k, boolean z5) {
        if (menuC1884k instanceof SubMenuC1873C) {
            ((SubMenuC1873C) menuC1884k).f22118J.k().c(false);
        }
        v vVar = ((C1922k) this.f6352l).f22541o;
        if (vVar != null) {
            vVar.e(menuC1884k, z5);
        }
    }

    @Override // r0.m0
    public int f() {
        AbstractC2057L abstractC2057L = (AbstractC2057L) this.f6352l;
        return abstractC2057L.f23609n - abstractC2057L.G();
    }

    @Override // com.luutinhit.launcher6.N1
    public void g(boolean z5) {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f6352l;
        if (viewOnClickListenerC1988d.f23326k != null && viewOnClickListenerC1988d.f23330o != null) {
            if (Launcher.isUseLiquidGlass && ((ViewOnClickListenerC1988d) this.f6352l).f23326k.getBlurGlassWallpaper() != null) {
                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = (ViewOnClickListenerC1988d) this.f6352l;
                viewOnClickListenerC1988d2.f23330o.setBitmapBackground(viewOnClickListenerC1988d2.f23326k.getBlurGlassWallpaper());
            } else if (!Launcher.isUseLiquidGlass && ((ViewOnClickListenerC1988d) this.f6352l).f23326k.getBlurWallpaperProvider() != null) {
                ViewOnClickListenerC1988d viewOnClickListenerC1988d3 = (ViewOnClickListenerC1988d) this.f6352l;
                viewOnClickListenerC1988d3.f23330o.setBitmapBackground(viewOnClickListenerC1988d3.f23326k.getBlurWallpaperProvider().g);
            }
            ((ViewOnClickListenerC1988d) this.f6352l).f23330o.j();
        }
        ((ViewOnClickListenerC1988d) this.f6352l).getVisibility();
        ((ViewOnClickListenerC1988d) this.f6352l).getAlpha();
        ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getVisibility();
        ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getAlpha();
        ((ViewOnClickListenerC1988d) this.f6352l).getX();
        ((ViewOnClickListenerC1988d) this.f6352l).getY();
        ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getX();
        ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getY();
        int childCount = ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = ((ViewOnClickListenerC1988d) this.f6352l).f23339x.getChildAt(i6);
            if (childAt instanceof y) {
                ((y) childAt).j0(z5);
            }
        }
    }

    @Override // d1.InterfaceC1704D
    public com.bumptech.glide.load.data.e h(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f6352l, uri, 0);
    }

    @Override // com.luutinhit.launcher6.N1
    public void i() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f6352l;
        int childCount = viewOnClickListenerC1988d.f23339x.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewOnClickListenerC1988d.f23339x.getChildAt(i6);
            if (childAt instanceof y) {
                ((y) childAt).i0();
            }
        }
        RealTimeBlurView realTimeBlurView = viewOnClickListenerC1988d.f23330o;
        if (realTimeBlurView != null) {
            realTimeBlurView.l();
        }
        BouncyRecyclerView bouncyRecyclerView = viewOnClickListenerC1988d.f23339x;
        if (bouncyRecyclerView != null) {
            bouncyRecyclerView.getRecycledViewPool().a();
        }
        viewOnClickListenerC1988d.A();
        viewOnClickListenerC1988d.w();
        viewOnClickListenerC1988d.y();
    }

    @Override // q1.InterfaceC2025d
    public InterfaceC2024c j(int i6) {
        if (i6 == 5) {
            return C2023b.f23471k;
        }
        if (((C2022a) this.f6352l) == null) {
            this.f6352l = new Object();
        }
        return (C2022a) this.f6352l;
    }

    @Override // h5.InterfaceC1802f
    public void k(InterfaceC1799c interfaceC1799c, M m5) {
        switch (this.f6351k) {
            case 9:
                u.q((C1803g) this.f6352l, m5);
                return;
            default:
                I4.d.f(interfaceC1799c, "call");
                ((C0096d) this.f6352l).d(m5);
                return;
        }
    }

    @Override // r0.m0
    public int l(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        ((AbstractC2057L) this.f6352l).getClass();
        return AbstractC2057L.z(view) - ((ViewGroup.MarginLayoutParams) c2058m).leftMargin;
    }

    @Override // d1.InterfaceC1707a
    public com.bumptech.glide.load.data.e m(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.k(assetManager, str, 0);
    }

    public void n(Bundle bundle) {
        C0051x0 c0051x0 = (C0051x0) this.f6352l;
        c0051x0.getClass();
        c0051x0.f448b.putBundle(AdMobAdapter.class.getName(), bundle);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            c0051x0.f450d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
    }

    @Override // com.luutinhit.launcher6.N1
    public void o(float f6) {
        float f7;
        float f8;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f6352l;
        if (viewOnClickListenerC1988d.f23326k != null) {
            RealTimeBlurView realTimeBlurView = viewOnClickListenerC1988d.f23330o;
            if (viewOnClickListenerC1988d.isRtl()) {
                f7 = viewOnClickListenerC1988d.f23326k.screenWidth + f6;
            } else {
                f7 = f6 - viewOnClickListenerC1988d.f23326k.screenWidth;
            }
            realTimeBlurView.n(f7, viewOnClickListenerC1988d.isRtl());
            if (viewOnClickListenerC1988d.f23326k.screenWidth > 0) {
                f8 = Math.min(1.0f, Math.abs(f6) / viewOnClickListenerC1988d.f23326k.screenWidth);
            } else {
                f8 = 0.0f;
            }
            try {
                f8 = viewOnClickListenerC1988d.f23321B.getInterpolation(f8);
            } catch (Throwable th) {
                th.getMessage();
            }
            viewOnClickListenerC1988d.f23326k.showBlurWallpaperBackground(f8);
            viewOnClickListenerC1988d.J(f6);
        }
    }

    @Override // f4.b
    public void onError(Throwable th) {
        AppsLibraryCategoryActivity appsLibraryCategoryActivity = (AppsLibraryCategoryActivity) this.f6352l;
        if (!appsLibraryCategoryActivity.isFinishing() && !appsLibraryCategoryActivity.isDestroyed()) {
            int i6 = AppsLibraryCategoryActivity.f19682Q;
            appsLibraryCategoryActivity.getClass();
            j0.A(appsLibraryCategoryActivity);
            Toast.makeText(appsLibraryCategoryActivity, R.string.start_ios_launcher_firstly, 1).show();
            appsLibraryCategoryActivity.finish();
        }
    }

    @Override // com.luutinhit.launcher6.N1
    public void p() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f6352l;
        Launcher launcher = viewOnClickListenerC1988d.f23326k;
        if (launcher != null && launcher.isShaking()) {
            viewOnClickListenerC1988d.f23326k.cancelShakingAnimation();
        }
    }

    @Override // l.v
    public boolean q(MenuC1884k menuC1884k) {
        C1922k c1922k = (C1922k) this.f6352l;
        if (menuC1884k == c1922k.f22539m) {
            return false;
        }
        c1922k.f22536I = ((SubMenuC1873C) menuC1884k).f22119K.f22221k;
        v vVar = c1922k.f22541o;
        if (vVar == null) {
            return false;
        }
        return vVar.q(menuC1884k);
    }

    public void r(int i6) {
        RecyclerView recyclerView = (RecyclerView) this.f6352l;
        View childAt = recyclerView.getChildAt(i6);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i6);
    }

    public j2.e s() {
        return (j2.e) ((j2.h) this.f6352l).u();
    }

    @Override // r0.m0
    public View v(int i6) {
        return ((AbstractC2057L) this.f6352l).u(i6);
    }

    @Override // d1.t
    public s w(d1.y yVar) {
        switch (this.f6351k) {
            case 5:
                return new C1709c(0, (AssetManager) this.f6352l, this);
            case 6:
                return new C1709c((Resources) this.f6352l, yVar.b(Uri.class, AssetFileDescriptor.class));
            default:
                return new C1705E(this);
        }
    }

    @Override // r0.m0
    public int x() {
        return ((AbstractC2057L) this.f6352l).F();
    }

    @Override // h5.InterfaceC1802f
    public void z(InterfaceC1799c interfaceC1799c, Throwable th) {
        switch (this.f6351k) {
            case 9:
                u.s((C1803g) this.f6352l, th);
                return;
            default:
                I4.d.f(interfaceC1799c, "call");
                ((C0096d) this.f6352l).d(com.bumptech.glide.e.s(th));
                return;
        }
    }

    public /* synthetic */ j(int i6, boolean z5) {
        this.f6351k = i6;
    }

    public j(int i6) {
        this.f6351k = i6;
        switch (i6) {
            case C0898l7.zzm /* 21 */:
                this.f6352l = new LinkedHashMap(0, 0.75f, true);
                return;
            case 22:
                C0051x0 c0051x0 = new C0051x0();
                this.f6352l = c0051x0;
                c0051x0.f450d.add("B3EEABB8EE11C2BE770B684D95219ECB");
                return;
            default:
                this.f6352l = new ArrayList();
                return;
        }
    }

    public j(Context context) {
        this.f6351k = 1;
        this.f6352l = new K0.f(context, 1);
    }
}
