package g2;

import A1.r;
import D1.m;
import I2.C;
import L.l;
import O.G;
import O.InterfaceC0084q;
import O.S;
import O.X;
import O.l0;
import O.p0;
import R0.h;
import X0.i;
import a1.C0153c;
import a1.InterfaceC0151a;
import a1.InterfaceC0158h;
import android.animation.Animator;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.appcompat.app.u;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.WorkDatabase_Impl;
import b1.C0215b;
import b1.C0216c;
import com.google.android.gms.ads.internal.util.F;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.C0893l2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.gson.reflect.TypeToken;
import com.luutinhit.launcher6.InterfaceC1569e2;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.testing.LauncherExtension;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import f1.C1738c;
import g1.o;
import g1.w;
import g1.z;
import h5.C1807k;
import h5.InterfaceC1799c;
import h5.InterfaceC1802f;
import h5.M;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import k.AbstractC1845a;
import k.C1849e;
import l.MenuC1884k;
import m2.C1949a;
import r.C2044j;
import r0.m0;
import s0.n;

/* loaded from: classes.dex */
public final class g implements Q1.a, InterfaceC0084q, r2.b, E1.e, o, InterfaceC1802f, r2.e, InterfaceC1569e2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21503k;

    /* renamed from: l, reason: collision with root package name */
    public Object f21504l;

    /* renamed from: m, reason: collision with root package name */
    public Object f21505m;

    public /* synthetic */ g(int i6, Object obj, Object obj2) {
        this.f21503k = i6;
        this.f21504l = obj;
        this.f21505m = obj2;
    }

    public static z A(ImageDecoder.Source source, int i6, int i7, i iVar) {
        Drawable decodeDrawable;
        decodeDrawable = ImageDecoder.decodeDrawable(source, new C1738c(i6, i7, iVar));
        if (h.y(decodeDrawable)) {
            return new z(2, h.i(decodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    public synchronized void B(f5.i iVar) {
        try {
            f5.i iVar2 = (f5.i) this.f21505m;
            if (iVar2 != null) {
                iVar2.f21405c = iVar;
                this.f21505m = iVar;
            } else if (((f5.i) this.f21504l) == null) {
                this.f21505m = iVar;
                this.f21504l = iVar;
            } else {
                throw new IllegalStateException("Head present, but no tail");
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public View C(int i6, int i7, int i8, int i9) {
        int i10;
        m0 m0Var = (m0) this.f21504l;
        int x2 = m0Var.x();
        int f6 = m0Var.f();
        if (i7 > i6) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        View view = null;
        while (i6 != i7) {
            View v5 = m0Var.v(i6);
            int l2 = m0Var.l(v5);
            int B5 = m0Var.B(v5);
            C0893l2 c0893l2 = (C0893l2) this.f21505m;
            c0893l2.f12881b = x2;
            c0893l2.f12882c = f6;
            c0893l2.f12883d = l2;
            c0893l2.e = B5;
            if (i8 != 0) {
                c0893l2.f12880a = i8;
                if (c0893l2.a()) {
                    return v5;
                }
            }
            if (i9 != 0) {
                c0893l2.f12880a = i9;
                if (c0893l2.a()) {
                    view = v5;
                }
            }
            i6 += i10;
        }
        return view;
    }

    public Object D(InterfaceC0158h interfaceC0158h) {
        int i6;
        HashMap hashMap = (HashMap) this.f21505m;
        C0153c c0153c = (C0153c) hashMap.get(interfaceC0158h);
        if (c0153c == null) {
            c0153c = new C0153c(interfaceC0158h);
            hashMap.put(interfaceC0158h, c0153c);
        } else {
            interfaceC0158h.a();
        }
        C0153c c0153c2 = c0153c.f4578d;
        c0153c2.f4577c = c0153c.f4577c;
        c0153c.f4577c.f4578d = c0153c2;
        C0153c c0153c3 = (C0153c) this.f21504l;
        c0153c.f4578d = c0153c3;
        C0153c c0153c4 = c0153c3.f4577c;
        c0153c.f4577c = c0153c4;
        c0153c4.f4578d = c0153c;
        c0153c.f4578d.f4577c = c0153c;
        ArrayList arrayList = c0153c.f4576b;
        if (arrayList != null) {
            i6 = arrayList.size();
        } else {
            i6 = 0;
        }
        if (i6 > 0) {
            return c0153c.f4576b.remove(i6 - 1);
        }
        return null;
    }

    public Long E(String str) {
        n g = n.g(1, "SELECT long_value FROM Preference where `key`=?");
        g.f(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21504l;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            Long l5 = null;
            if (l2.moveToFirst() && !l2.isNull(0)) {
                l5 = Long.valueOf(l2.getLong(0));
            }
            return l5;
        } finally {
            l2.close();
            g.j();
        }
    }

    public synchronized List F(String str) {
        List list;
        if (!((ArrayList) this.f21504l).contains(str)) {
            ((ArrayList) this.f21504l).add(str);
        }
        list = (List) ((HashMap) this.f21505m).get(str);
        if (list == null) {
            list = new ArrayList();
            ((HashMap) this.f21505m).put(str, list);
        }
        return list;
    }

    public float G(float f6) {
        com.luutinhit.wallpaper.livewallpaper.a aVar = (com.luutinhit.wallpaper.livewallpaper.a) this.f21504l;
        float f7 = aVar.f20760d;
        com.luutinhit.wallpaper.livewallpaper.a aVar2 = (com.luutinhit.wallpaper.livewallpaper.a) this.f21505m;
        float f8 = aVar2.f20760d;
        float f9 = (f7 * f6) - (f6 * f8);
        float f10 = aVar.e;
        float f11 = aVar2.e;
        return (((f8 * f10) + f9) - (f7 * f11)) / (f10 - f11);
    }

    public float H(float f6) {
        com.luutinhit.wallpaper.livewallpaper.a aVar = (com.luutinhit.wallpaper.livewallpaper.a) this.f21504l;
        float f7 = aVar.e;
        com.luutinhit.wallpaper.livewallpaper.a aVar2 = (com.luutinhit.wallpaper.livewallpaper.a) this.f21505m;
        float f8 = aVar2.e;
        float f9 = (f7 * f6) - (f6 * f8);
        float f10 = aVar.f20760d;
        float f11 = aVar2.f20760d;
        return (((f8 * f10) + f9) - (f7 * f11)) / (f10 - f11);
    }

    public synchronized ArrayList I(Class cls, Class cls2) {
        ArrayList arrayList;
        boolean z5;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f21504l;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            List<n1.c> list = (List) ((HashMap) this.f21505m).get((String) obj);
            if (list != null) {
                for (n1.c cVar : list) {
                    if (cVar.f23121a.isAssignableFrom(cls) && cls2.isAssignableFrom(cVar.f23122b)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 && !arrayList.contains(cVar.f23122b)) {
                        arrayList.add(cVar.f23122b);
                    }
                }
            }
        }
        return arrayList;
    }

    public ArrayList J(String str) {
        n g = n.g(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            g.h(1);
        } else {
            g.f(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21504l;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                arrayList.add(l2.getString(0));
            }
            return arrayList;
        } finally {
            l2.close();
            g.j();
        }
    }

    public void K(Q0.c cVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21504l;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((Q0.b) this.f21505m).e(cVar);
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
        }
    }

    public boolean L(View view) {
        m0 m0Var = (m0) this.f21504l;
        int x2 = m0Var.x();
        int f6 = m0Var.f();
        int l2 = m0Var.l(view);
        int B5 = m0Var.B(view);
        C0893l2 c0893l2 = (C0893l2) this.f21505m;
        c0893l2.f12881b = x2;
        c0893l2.f12882c = f6;
        c0893l2.f12883d = l2;
        c0893l2.e = B5;
        c0893l2.f12880a = 24579;
        return c0893l2.a();
    }

    public void M(AbstractC1845a abstractC1845a) {
        androidx.work.impl.constraints.trackers.h hVar = (androidx.work.impl.constraints.trackers.h) this.f21504l;
        ((ActionMode.Callback) hVar.f6658k).onDestroyActionMode(hVar.j(abstractC1845a));
        u uVar = (u) this.f21505m;
        if (uVar.f4998z != null) {
            uVar.f4987o.getDecorView().removeCallbacks(uVar.f4952A);
        }
        if (uVar.f4997y != null) {
            X x2 = uVar.f4953B;
            if (x2 != null) {
                x2.b();
            }
            X a6 = S.a(uVar.f4997y);
            a6.a(0.0f);
            uVar.f4953B = a6;
            a6.d(new androidx.appcompat.app.o(2, this));
        }
        uVar.f4996x = null;
        ViewGroup viewGroup = uVar.f4955D;
        WeakHashMap weakHashMap = S.f2213a;
        G.c(viewGroup);
    }

    public void N(Throwable th) {
        Context context;
        Context context2;
        Object d6;
        c4.f fVar;
        th.getMessage();
        VisualCrossingWeather visualCrossingWeather = (VisualCrossingWeather) this.f21505m;
        context = visualCrossingWeather.mContext;
        if (visualCrossingWeather.isFilePresent(context, "current_visual_crossing_weather.json")) {
            m mVar = new m(2);
            context2 = visualCrossingWeather.mContext;
            String read = VisualCrossingWeather.read(context2, "current_visual_crossing_weather.json");
            TypeToken typeToken = TypeToken.get(VisualCrossingWeatherResponse.class);
            if (read == null) {
                d6 = null;
            } else {
                d6 = mVar.d(new StringReader(read), typeToken);
            }
            VisualCrossingWeatherResponse visualCrossingWeatherResponse = (VisualCrossingWeatherResponse) Z2.d.j(VisualCrossingWeatherResponse.class).cast(d6);
            fVar = visualCrossingWeather.mWeatherInfoResult;
            WeatherFragment weatherFragment = (WeatherFragment) fVar;
            weatherFragment.getClass();
            if (visualCrossingWeatherResponse != null) {
                weatherFragment.k0(new D3.n(weatherFragment, (String) this.f21504l, visualCrossingWeatherResponse, 8));
            }
        }
    }

    public boolean O(AbstractC1845a abstractC1845a, MenuC1884k menuC1884k) {
        ViewGroup viewGroup = ((u) this.f21505m).f4955D;
        WeakHashMap weakHashMap = S.f2213a;
        G.c(viewGroup);
        androidx.work.impl.constraints.trackers.h hVar = (androidx.work.impl.constraints.trackers.h) this.f21504l;
        C1849e j6 = hVar.j(abstractC1845a);
        C2044j c2044j = (C2044j) hVar.f6661n;
        Menu menu = (Menu) c2044j.get(menuC1884k);
        if (menu == null) {
            menu = new l.z((Context) hVar.f6659l, menuC1884k);
            c2044j.put(menuC1884k, menu);
        }
        return ((ActionMode.Callback) hVar.f6658k).onPrepareActionMode(j6, menu);
    }

    public void P(L.g gVar) {
        int i6 = gVar.f2030b;
        l lVar = (l) this.f21505m;
        R0.f fVar = (R0.f) this.f21504l;
        if (i6 == 0) {
            lVar.execute(new A1.d(9, fVar, gVar.f2029a));
        } else {
            lVar.execute(new G0.n(i6, 1, fVar));
        }
    }

    public synchronized f5.i Q() {
        f5.i iVar;
        iVar = (f5.i) this.f21504l;
        if (iVar != null) {
            f5.i iVar2 = iVar.f21405c;
            this.f21504l = iVar2;
            if (iVar2 == null) {
                this.f21505m = null;
            }
        }
        return iVar;
    }

    public synchronized f5.i R() {
        try {
            if (((f5.i) this.f21504l) == null) {
                wait(1000);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Q();
    }

    public void S(InterfaceC0158h interfaceC0158h, Object obj) {
        HashMap hashMap = (HashMap) this.f21505m;
        C0153c c0153c = (C0153c) hashMap.get(interfaceC0158h);
        if (c0153c == null) {
            c0153c = new C0153c(interfaceC0158h);
            c0153c.f4578d = c0153c;
            C0153c c0153c2 = (C0153c) this.f21504l;
            c0153c.f4578d = c0153c2.f4578d;
            c0153c.f4577c = c0153c2;
            c0153c2.f4578d = c0153c;
            c0153c.f4578d.f4577c = c0153c;
            hashMap.put(interfaceC0158h, c0153c);
        } else {
            interfaceC0158h.a();
        }
        if (c0153c.f4576b == null) {
            c0153c.f4576b = new ArrayList();
        }
        c0153c.f4576b.add(obj);
    }

    public void T(String str) {
        C0215b c0215b;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f21504l).get(str);
                s1.f.c(obj, "Argument must not be null");
                c0215b = (C0215b) obj;
                int i6 = c0215b.f6675b;
                if (i6 >= 1) {
                    int i7 = i6 - 1;
                    c0215b.f6675b = i7;
                    if (i7 == 0) {
                        C0215b c0215b2 = (C0215b) ((HashMap) this.f21504l).remove(str);
                        if (c0215b2.equals(c0215b)) {
                            ((C0216c) this.f21505m).b(c0215b2);
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c0215b + ", but actually removed: " + c0215b2 + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c0215b.f6675b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c0215b.f6674a.unlock();
    }

    public Object U() {
        int i6;
        C0153c c0153c = (C0153c) this.f21504l;
        C0153c c0153c2 = c0153c.f4578d;
        while (true) {
            Object obj = null;
            if (c0153c2.equals(c0153c)) {
                return null;
            }
            ArrayList arrayList = c0153c2.f4576b;
            if (arrayList != null) {
                i6 = arrayList.size();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                obj = c0153c2.f4576b.remove(i6 - 1);
            }
            if (obj != null) {
                return obj;
            }
            C0153c c0153c3 = c0153c2.f4578d;
            c0153c3.f4577c = c0153c2.f4577c;
            c0153c2.f4577c.f4578d = c0153c3;
            HashMap hashMap = (HashMap) this.f21505m;
            InterfaceC0158h interfaceC0158h = c0153c2.f4575a;
            hashMap.remove(interfaceC0158h);
            interfaceC0158h.a();
            c0153c2 = c0153c2.f4578d;
        }
    }

    @Override // r2.b
    public void d(r2.l lVar) {
        ((Map) ((m2.h) this.f21505m).f22688m).remove((r2.g) this.f21504l);
    }

    @Override // E1.e
    public boolean e(String str) {
        F f6 = J.f6997l;
        J j6 = r.f67A.f70c;
        J.j((Context) this.f21504l, (String) this.f21505m, str);
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public boolean f() {
        return false;
    }

    @Override // Q1.a
    public r2.l h() {
        return ((f) this.f21504l).h().b(new com.luutinhit.launcherios.activity.u(7, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    @Override // O.InterfaceC0084q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p0 j(View view, p0 p0Var) {
        boolean z5;
        boolean z6;
        int i6;
        switch (this.f21503k) {
            case 1:
                p0 k5 = S.k(view, p0Var);
                if (!k5.f2283a.m()) {
                    int b2 = k5.b();
                    Rect rect = (Rect) this.f21504l;
                    rect.left = b2;
                    rect.top = k5.d();
                    rect.right = k5.c();
                    rect.bottom = k5.a();
                    ViewPager viewPager = (ViewPager) this.f21505m;
                    int childCount = viewPager.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        p0 b6 = S.b(viewPager.getChildAt(i7), k5);
                        rect.left = Math.min(b6.b(), rect.left);
                        rect.top = Math.min(b6.d(), rect.top);
                        rect.right = Math.min(b6.c(), rect.right);
                        rect.bottom = Math.min(b6.a(), rect.bottom);
                    }
                    return k5.f(rect.left, rect.top, rect.right, rect.bottom);
                }
                return k5;
            default:
                I2.F f6 = (I2.F) this.f21505m;
                int i8 = f6.f1553a;
                M.f fVar = (M.f) this.f21504l;
                l0 l0Var = p0Var.f2283a;
                H.b f7 = l0Var.f(519);
                H.b f8 = l0Var.f(32);
                int i9 = f7.f1412b;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) fVar.f2089l;
                bottomSheetBehavior.f16102v = i9;
                boolean f9 = C.f(view);
                int paddingBottom = view.getPaddingBottom();
                int paddingLeft = view.getPaddingLeft();
                int paddingRight = view.getPaddingRight();
                boolean z7 = bottomSheetBehavior.f16094n;
                if (z7) {
                    int a6 = p0Var.a();
                    bottomSheetBehavior.f16101u = a6;
                    paddingBottom = a6 + f6.f1555c;
                }
                int i10 = f6.f1554b;
                boolean z8 = bottomSheetBehavior.f16095o;
                int i11 = f7.f1411a;
                if (z8) {
                    if (f9) {
                        i6 = i10;
                    } else {
                        i6 = i8;
                    }
                    paddingLeft = i6 + i11;
                }
                boolean z9 = bottomSheetBehavior.f16096p;
                int i12 = f7.f1413c;
                if (z9) {
                    if (!f9) {
                        i8 = i10;
                    }
                    paddingRight = i8 + i12;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                boolean z10 = true;
                if (bottomSheetBehavior.f16098r && marginLayoutParams.leftMargin != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (bottomSheetBehavior.f16099s && marginLayoutParams.rightMargin != i12) {
                    marginLayoutParams.rightMargin = i12;
                    z5 = true;
                }
                if (bottomSheetBehavior.f16100t) {
                    int i13 = marginLayoutParams.topMargin;
                    int i14 = f7.f1412b;
                    if (i13 != i14) {
                        marginLayoutParams.topMargin = i14;
                        if (z10) {
                            view.setLayoutParams(marginLayoutParams);
                        }
                        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                        z6 = fVar.f2088k;
                        if (z6) {
                            bottomSheetBehavior.f16092l = f8.f1414d;
                        }
                        if (!z7 || z6) {
                            bottomSheetBehavior.H();
                        }
                        return p0Var;
                    }
                }
                z10 = z5;
                if (z10) {
                }
                view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                z6 = fVar.f2088k;
                if (z6) {
                }
                if (!z7) {
                }
                bottomSheetBehavior.H();
                return p0Var;
        }
    }

    @Override // h5.InterfaceC1802f
    public void k(InterfaceC1799c interfaceC1799c, M m5) {
        ((C1807k) this.f21505m).f21780k.execute(new D3.n(this, (InterfaceC1802f) this.f21504l, m5, 11));
    }

    @Override // g1.o
    public void m(InterfaceC0151a interfaceC0151a, Bitmap bitmap) {
        IOException iOException = ((s1.e) this.f21505m).f23983l;
        if (iOException != null) {
            if (bitmap != null) {
                interfaceC0151a.c(bitmap);
                throw iOException;
            }
            throw iOException;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void n() {
        LauncherExtension launcherExtension = (LauncherExtension) this.f21505m;
        FrameLayout frameLayout = new FrameLayout(launcherExtension);
        frameLayout.setBackgroundColor(-7829368);
        launcherExtension.addToCustomContentPage(frameLayout, (com.bumptech.glide.manager.e) this.f21504l, "", 1);
    }

    @Override // r2.e
    public void p() {
        ((C1949a) this.f21504l).d((m2.h) this.f21505m);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public boolean r() {
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public boolean t() {
        return true;
    }

    public String toString() {
        int i6;
        switch (this.f21503k) {
            case 12:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                C0153c c0153c = (C0153c) this.f21504l;
                C0153c c0153c2 = c0153c.f4577c;
                boolean z5 = false;
                while (!c0153c2.equals(c0153c)) {
                    sb.append('{');
                    sb.append(c0153c2.f4575a);
                    sb.append(':');
                    ArrayList arrayList = c0153c2.f4576b;
                    if (arrayList != null) {
                        i6 = arrayList.size();
                    } else {
                        i6 = 0;
                    }
                    sb.append(i6);
                    sb.append("}, ");
                    c0153c2 = c0153c2.f4577c;
                    z5 = true;
                }
                if (z5) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            case 28:
                String str = "[ ";
                if (((u.g) this.f21504l) != null) {
                    for (int i7 = 0; i7 < 9; i7++) {
                        str = str + ((u.g) this.f21504l).f24234r[i7] + " ";
                    }
                }
                return str + "] " + ((u.g) this.f21504l);
            default:
                return super.toString();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void u() {
        w();
        n();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void w() {
        LauncherExtension launcherExtension = (LauncherExtension) this.f21505m;
        FrameLayout frameLayout = new FrameLayout(launcherExtension);
        frameLayout.setBackgroundColor(-7829368);
        launcherExtension.addToCustomContentPage(frameLayout, (com.bumptech.glide.manager.e) this.f21504l, "", 0);
    }

    @Override // g1.o
    public void y() {
        w wVar = (w) this.f21504l;
        synchronized (wVar) {
            wVar.f21484m = wVar.f21482k.length;
        }
    }

    @Override // h5.InterfaceC1802f
    public void z(InterfaceC1799c interfaceC1799c, Throwable th) {
        ((C1807k) this.f21505m).f21780k.execute(new D3.n(this, (InterfaceC1802f) this.f21504l, th, 12));
    }

    public g(D1.g gVar, V1.i iVar, int i6) {
        this.f21503k = 9;
        this.f21505m = gVar;
        this.f21504l = iVar;
    }

    public g(Context context, int i6) {
        e eVar;
        this.f21503k = i6;
        switch (i6) {
            case 18:
                Object obj = null;
                try {
                    if (f3.f18254f) {
                        obj = new com.luutinhit.launcher6.compat.b(context);
                    }
                } catch (Exception unused) {
                }
                if (obj == null) {
                    try {
                        obj = new com.luutinhit.launcher6.compat.a(context);
                    } catch (Exception unused2) {
                    }
                }
                this.f21504l = obj == null ? new Object() : obj;
                if (context.getResources().getConfiguration().locale.getLanguage().equals(Locale.JAPANESE.getLanguage())) {
                    this.f21505m = "他";
                    return;
                } else {
                    this.f21505m = "∙";
                    return;
                }
            default:
                this.f21504l = new f(context, T1.f.f3189b);
                synchronized (e.class) {
                    try {
                        if (e.f21494o == null) {
                            e.f21494o = new e(context.getApplicationContext(), 0);
                        }
                        eVar = e.f21494o;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f21505m = eVar;
                return;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, int i6, boolean z5) {
        this.f21503k = i6;
        this.f21505m = obj;
        this.f21504l = obj2;
    }

    public g(WorkDatabase_Impl workDatabase_Impl, int i6) {
        this.f21503k = i6;
        switch (i6) {
            case 6:
                this.f21504l = workDatabase_Impl;
                this.f21505m = new Q0.b(workDatabase_Impl, 6);
                return;
            default:
                this.f21504l = workDatabase_Impl;
                this.f21505m = new Q0.b(workDatabase_Impl, 1);
                return;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void a() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void b() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void c() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void g() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void i() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void l() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void o() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void onCreate() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void onDestroy() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void onPause() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void onResume() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void q() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void s() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void v() {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void x() {
    }

    public g(LauncherExtension launcherExtension) {
        this.f21503k = 29;
        this.f21505m = launcherExtension;
        this.f21504l = new com.bumptech.glide.manager.e(22);
    }

    public g(u.e eVar) {
        this.f21503k = 28;
        this.f21505m = eVar;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void bindAllApplications(ArrayList arrayList) {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public void onWindowFocusChanged(boolean z5) {
    }

    public g(int i6) {
        this.f21503k = i6;
        switch (i6) {
            case 11:
                T1.e eVar = T1.e.f3187d;
                this.f21504l = new SparseIntArray();
                this.f21505m = eVar;
                return;
            case 12:
                this.f21504l = new C0153c(null);
                this.f21505m = new HashMap();
                return;
            case 15:
                this.f21504l = new HashMap();
                this.f21505m = new C0216c(0);
                return;
            case 20:
                return;
            case 26:
                this.f21504l = new ArrayList();
                this.f21505m = new HashMap();
                return;
            default:
                this.f21504l = new ArrayList();
                this.f21505m = new ArrayList();
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.l2, java.lang.Object] */
    public g(m0 m0Var) {
        this.f21503k = 27;
        this.f21504l = m0Var;
        ?? obj = new Object();
        obj.f12880a = 0;
        this.f21505m = obj;
    }

    public g(Animation animation) {
        this.f21503k = 14;
        this.f21504l = animation;
        this.f21505m = null;
    }

    public g(Animator animator) {
        this.f21503k = 14;
        this.f21504l = null;
        this.f21505m = animator;
    }

    public g(ViewPager viewPager) {
        this.f21503k = 1;
        this.f21505m = viewPager;
        this.f21504l = new Rect();
    }
}
