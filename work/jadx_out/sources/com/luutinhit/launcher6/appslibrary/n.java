package com.luutinhit.launcher6.appslibrary;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.ExtendedEditText;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.LauncherRootView;
import com.luutinhit.launcher6.N1;
import com.luutinhit.launcher6.RunnableC1657u2;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.BlurSourceFrameLayout;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import i3.C1828b;
import i3.C1835i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import l3.InterfaceC1892e;
import m3.C1957e;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import r0.AbstractC2049D;
import s3.C2112a;
import t4.AbstractC2142f;
import w3.M;
import w3.P;

/* loaded from: classes.dex */
public final class n extends MotionLayout implements androidx.constraintlayout.motion.widget.y, M3.i, InterfaceC1892e {

    /* renamed from: A, reason: collision with root package name */
    public final g2.e f17718A;

    /* renamed from: B, reason: collision with root package name */
    public final InputMethodManager f17719B;

    /* renamed from: C, reason: collision with root package name */
    public final PathInterpolator f17720C;

    /* renamed from: D, reason: collision with root package name */
    public final Handler f17721D;

    /* renamed from: E, reason: collision with root package name */
    public AtomicReference f17722E;

    /* renamed from: F, reason: collision with root package name */
    public AtomicReference f17723F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f17724G;

    /* renamed from: H, reason: collision with root package name */
    public float f17725H;

    /* renamed from: I, reason: collision with root package name */
    public final int f17726I;

    /* renamed from: J, reason: collision with root package name */
    public m3.t f17727J;

    /* renamed from: K, reason: collision with root package name */
    public e f17728K;

    /* renamed from: L, reason: collision with root package name */
    public final int[] f17729L;

    /* renamed from: M, reason: collision with root package name */
    public final int[] f17730M;

    /* renamed from: N, reason: collision with root package name */
    public int f17731N;

    /* renamed from: O, reason: collision with root package name */
    public final l f17732O;

    /* renamed from: P, reason: collision with root package name */
    public int f17733P;

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f17734k;

    /* renamed from: l, reason: collision with root package name */
    public final BouncyRecyclerView f17735l;

    /* renamed from: m, reason: collision with root package name */
    public final BouncyRecyclerView f17736m;

    /* renamed from: n, reason: collision with root package name */
    public final C1828b f17737n;

    /* renamed from: o, reason: collision with root package name */
    public final IndexBarView f17738o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f17739p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f17740q;

    /* renamed from: r, reason: collision with root package name */
    public final FrameLayout f17741r;

    /* renamed from: s, reason: collision with root package name */
    public final RealTimeBlurView f17742s;

    /* renamed from: t, reason: collision with root package name */
    public final SearchBoxBackground f17743t;

    /* renamed from: u, reason: collision with root package name */
    public final ExtendedEditText f17744u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17745v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f17746w;

    /* renamed from: x, reason: collision with root package name */
    public final int f17747x;

    /* renamed from: y, reason: collision with root package name */
    public C1835i f17748y;

    /* renamed from: z, reason: collision with root package name */
    public z f17749z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [r0.D, i3.b] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, r0.J, com.luutinhit.launcher6.appslibrary.t] */
    public n(Context context) {
        super(context);
        Launcher launcher;
        int i6 = 1;
        this.f17739p = new ArrayList(14);
        this.f17740q = new ArrayList();
        this.f17745v = false;
        this.f17746w = false;
        this.f17720C = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
        this.f17721D = new Handler(Looper.getMainLooper(), new K3.b(2, this));
        this.f17724G = false;
        this.f17729L = new int[2];
        this.f17730M = new int[2];
        this.f17731N = 0;
        this.f17732O = new l(this);
        B3.s sVar = new B3.s(4, this);
        this.f17733P = M.f24670x;
        LayoutInflater.from(context).inflate(R.layout.apps_libray_layout, (ViewGroup) this, true);
        if (context instanceof Launcher) {
            this.f17734k = (Launcher) context;
        }
        setX(0.0f);
        setY(0.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setPadding(0, 0, 0, 0);
        int i7 = this.f17734k.getDeviceProfile().f17774E;
        this.f17747x = i7;
        SearchBoxBackground searchBoxBackground = (SearchBoxBackground) findViewById(R.id.search_box_apps_library);
        this.f17743t = searchBoxBackground;
        BouncyRecyclerView bouncyRecyclerView = (BouncyRecyclerView) findViewById(R.id.list_apps_library);
        this.f17735l = bouncyRecyclerView;
        ?? abstractC2049D = new AbstractC2049D();
        this.f17737n = abstractC2049D;
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.layout_list_apps_library);
        this.f17741r = frameLayout;
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.realtime_blur_search_box);
        this.f17742s = realTimeBlurView;
        ExtendedEditText extendedEditText = (ExtendedEditText) findViewById(R.id.et_search);
        this.f17744u = extendedEditText;
        BouncyRecyclerView bouncyRecyclerView2 = (BouncyRecyclerView) findViewById(R.id.apps_library_search_view);
        this.f17736m = bouncyRecyclerView2;
        this.f17738o = (IndexBarView) findViewById(R.id.index_bar_view);
        bouncyRecyclerView.setLayoutManager(new GridLayoutManager(2));
        bouncyRecyclerView.setHasFixedSize(true);
        Resources resources = getResources();
        ?? obj = new Object();
        obj.f17756k = resources;
        obj.f17757l = (i7 * 3) / 2;
        bouncyRecyclerView.l(obj);
        bouncyRecyclerView.setAdapter(abstractC2049D);
        bouncyRecyclerView2.setLayoutManager(new LinearLayoutManager(1));
        bouncyRecyclerView2.setHasFixedSize(true);
        frameLayout.setX(0.0f);
        frameLayout.setY(0.0f);
        frameLayout.setTranslationX(0.0f);
        frameLayout.setTranslationY(0.0f);
        frameLayout.setPadding(0, 0, 0, 0);
        ((ViewGroup.MarginLayoutParams) ((androidx.constraintlayout.widget.d) frameLayout.getLayoutParams())).height = this.f17734k.screenHeight;
        int i8 = i7 * 2;
        androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) searchBoxBackground.getLayoutParams();
        C1555b0 c1555b0 = this.f17734k.mDeviceProfile;
        int i9 = ((c1555b0.f17813k + c1555b0.f17781L) - c1555b0.f17776G) - c1555b0.f17778I;
        dVar.setMargins(i8, i9, i8, 0);
        searchBoxBackground.setLayoutParams(dVar);
        int i10 = i9 + ((ViewGroup.MarginLayoutParams) dVar).height + i8;
        int paddingBottom = bouncyRecyclerView.getPaddingBottom();
        bouncyRecyclerView.setPadding(i8, i10, i8, paddingBottom);
        bouncyRecyclerView2.setPadding(i8, i10, i8, paddingBottom);
        ((ViewGroup.MarginLayoutParams) ((androidx.constraintlayout.widget.d) realTimeBlurView.getLayoutParams())).height = i10 - 8;
        if (Launcher.isUseLiquidGlass && (launcher = this.f17734k) != null && launcher.getLiquidGlassBackdropManager() != null) {
            searchBoxBackground.setBackdropManager(this.f17734k.getLiquidGlassBackdropManager());
        }
        setDarkMode(this.f17734k.isDarkMode);
        if (f3.f18258k) {
            extendedEditText.setShowSoftInputOnFocus(false);
        } else {
            extendedEditText.setTextIsSelectable(true);
        }
        extendedEditText.setOnTouchListener(new B3.k(this, i6));
        searchBoxBackground.setOnClickListener(new C3.b(7, this));
        extendedEditText.addTextChangedListener(sVar);
        setTransitionListener(this);
        float f6 = getResources().getDisplayMetrics().density;
        float a02 = a0();
        this.f17725H = a02;
        m3.t tVar = this.f17727J;
        if (tVar != null) {
            tVar.e(a02);
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            eVar.g(a02);
        }
        this.f17726I = Math.round(f6 * 36.0f);
        this.f17718A = new g2.e(context, 29);
        this.f17719B = (InputMethodManager) context.getSystemService("input_method");
        realTimeBlurView.setBlurredView(frameLayout);
        realTimeBlurView.f19251A = new View[]{bouncyRecyclerView, bouncyRecyclerView2};
        realTimeBlurView.o(true);
        if (Launcher.isUseLiquidGlass && Build.VERSION.SDK_INT >= 33 && (frameLayout instanceof BlurSourceFrameLayout)) {
            BlurSourceFrameLayout blurSourceFrameLayout = (BlurSourceFrameLayout) frameLayout;
            searchBoxBackground.setLiveBackdropSource(new m2.h(19, this, blurSourceFrameLayout));
            blurSourceFrameLayout.setSecondaryInvalidatedListener(new i(this));
        }
        B3.p pVar = new B3.p(3, this);
        f5.h hVar = new f5.h(27, this);
        bouncyRecyclerView.m(pVar);
        bouncyRecyclerView.setOnOverPullListener(hVar);
        bouncyRecyclerView2.m(pVar);
        bouncyRecyclerView2.setOnOverPullListener(hVar);
        bouncyRecyclerView.setOnOverScrollListener(new i(this));
        if (Launcher.isUseLiquidGlass) {
            c0();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x00a1. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r1v2, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r1v9, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public static ArrayList D(n nVar, ArrayList arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        Set<String> set;
        ArrayList arrayList4;
        int i6;
        ArrayList arrayList5;
        ArrayList arrayList6 = arrayList;
        Thread.currentThread().getName();
        g2.e eVar = nVar.f17718A;
        Collections.sort(arrayList6, (C2112a) eVar.f21498m);
        Set<String> protectedAppsSet = nVar.getProtectedAppsSet();
        ArrayList arrayList7 = new ArrayList(arrayList6.size());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = arrayList9;
        ArrayList arrayList21 = new ArrayList();
        ArrayList arrayList22 = arrayList10;
        ArrayList arrayList23 = arrayList11;
        ArrayList arrayList24 = new ArrayList(4);
        int size = arrayList6.size();
        ArrayList arrayList25 = arrayList24;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList6.get(i7);
            int i8 = i7 + 1;
            C1558c c1558c = (C1558c) obj;
            if (c1558c != null) {
                if (c1558c.f17843F != null) {
                    if (O(c1558c, protectedAppsSet)) {
                        arrayList8.add(c1558c);
                    } else {
                        arrayList7.add(c1558c);
                        switch (nVar.M(c1558c)) {
                            case 1:
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                arrayList5.add(c1558c);
                                break;
                            case 2:
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                arrayList4.add(c1558c);
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 3:
                                arrayList3 = arrayList23;
                                arrayList3.add(c1558c);
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 4:
                                arrayList12.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 5:
                                arrayList13.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 6:
                                arrayList14.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 7:
                                arrayList15.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 8:
                                arrayList16.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 9:
                            default:
                                arrayList21.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 10:
                                arrayList17.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 11:
                                arrayList18.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                            case 12:
                                arrayList19.add(c1558c);
                                arrayList3 = arrayList23;
                                set = protectedAppsSet;
                                arrayList4 = arrayList22;
                                i6 = size;
                                arrayList5 = arrayList20;
                                break;
                        }
                        arrayList6 = arrayList;
                        arrayList20 = arrayList5;
                        size = i6;
                        arrayList22 = arrayList4;
                    }
                }
                arrayList6 = arrayList;
                i7 = i8;
            } else {
                arrayList3 = arrayList23;
                set = protectedAppsSet;
                arrayList6 = arrayList;
            }
            protectedAppsSet = set;
            arrayList23 = arrayList3;
            i7 = i8;
        }
        ArrayList arrayList26 = arrayList20;
        ArrayList arrayList27 = arrayList22;
        ArrayList arrayList28 = arrayList23;
        ?? r12 = nVar.f17722E;
        if (r12 != 0 && !r12.e()) {
            nVar.f17722E.b();
        }
        try {
            new CallableC1990a(new k(0, arrayList7)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new l(nVar), g4.b.a(), 0));
            int size2 = arrayList7.size();
            int i9 = 1;
            while (i9 <= 4) {
                int i10 = size2 - i9;
                if (i10 >= 0) {
                    arrayList2 = arrayList25;
                    arrayList2.add((C1558c) arrayList7.get(i10));
                } else {
                    arrayList2 = arrayList25;
                }
                i9++;
                arrayList25 = arrayList2;
            }
            ArrayList arrayList29 = arrayList25;
            Collections.sort(arrayList29, (C2112a) eVar.f21498m);
            ArrayList arrayList30 = new ArrayList(14);
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.recent), arrayList29, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.game), arrayList26, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.audio), arrayList27, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.video), arrayList28, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.image), arrayList12, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.social), arrayList13, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.news), arrayList14, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.maps), arrayList15, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.productivity), arrayList16, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.shopping_finance), arrayList17, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.health_fitness), arrayList18, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.education), arrayList19, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.other), arrayList21, false));
            arrayList30.add(new j3.b(nVar.getResources().getString(R.string.protect_apps), arrayList8, true));
            return arrayList30;
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    public static void F(n nVar) {
        BouncyRecyclerView bouncyRecyclerView = nVar.f17735l;
        if (bouncyRecyclerView != null) {
            int childCount = bouncyRecyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = bouncyRecyclerView.getChildAt(i6);
                if (childAt instanceof AppsLibraryItemFull) {
                    ((AppsLibraryItemFull) childAt).j0(false);
                }
            }
        }
    }

    public static void G(n nVar, boolean z5) {
        BouncyRecyclerView bouncyRecyclerView = nVar.f17736m;
        if (bouncyRecyclerView != null) {
            int childCount = bouncyRecyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = bouncyRecyclerView.getChildAt(i6);
                if (childAt != null) {
                    View findViewById = childAt.findViewById(R.id.icon);
                    if (findViewById instanceof BubbleTextView) {
                        BubbleTextView bubbleTextView = (BubbleTextView) findViewById;
                        if (z5) {
                            bubbleTextView.u0();
                        } else {
                            bubbleTextView.v0();
                        }
                    }
                }
            }
        }
    }

    public static boolean N(RecyclerView recyclerView, int i6) {
        if (recyclerView.getVisibility() == 0 && recyclerView.getAlpha() > 0.01f) {
            float translationY = recyclerView.getTranslationY() + recyclerView.getTop();
            int min = Math.min(3, recyclerView.getChildCount());
            for (int i7 = 0; i7 < min; i7++) {
                View childAt = recyclerView.getChildAt(i7);
                if (childAt != null && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f) {
                    if (childAt.getTranslationY() + childAt.getTop() + translationY < i6) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean O(C1558c c1558c, Set set) {
        ComponentName componentName = c1558c.f17842E;
        if (componentName != null && set != null && !set.isEmpty()) {
            com.luutinhit.launcher6.compat.q qVar = c1558c.f18356A;
            if (qVar == null || qVar.equals(com.luutinhit.launcher6.compat.q.b())) {
                return set.contains(componentName.flattenToString());
            }
            return false;
        }
        return false;
    }

    public static int R(int i6) {
        switch (i6) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
            default:
                return 12;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 13;
        }
    }

    public static void U(View view) {
        if (view != null) {
            if (view instanceof BubbleTextView) {
                ((BubbleTextView) view).q0();
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    U(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    private Set<String> getProtectedAppsSet() {
        HashSet hashSet = new HashSet();
        Launcher launcher = this.f17734k;
        if (launcher != null && launcher.getTinyDB() != null) {
            Iterator it = launcher.getTinyDB().d("list_protected_apps").iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
        }
        return hashSet;
    }

    public final void H(ArrayList arrayList) {
        boolean z5;
        int R5;
        if (arrayList != null && !arrayList.isEmpty()) {
            try {
                synchronized (this.f17740q) {
                    try {
                        int size = arrayList.size();
                        z5 = false;
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            C1558c c1558c = (C1558c) obj;
                            if (c1558c != null && !this.f17740q.contains(c1558c)) {
                                this.f17740q.add(c1558c);
                            }
                        }
                    } finally {
                    }
                }
                if (this.f17739p.size() == 14) {
                    Set<String> protectedAppsSet = getProtectedAppsSet();
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        C1558c c1558c2 = (C1558c) obj2;
                        if (c1558c2 != null) {
                            if (O(c1558c2, protectedAppsSet)) {
                                R5 = R(13);
                            } else {
                                R5 = R(M(c1558c2));
                            }
                            j3.b bVar = (j3.b) this.f17739p.get(R5);
                            if (bVar != null && !bVar.f21893b.contains(c1558c2)) {
                                bVar.f21893b.add(c1558c2);
                                Collections.sort(bVar.f21893b, (C2112a) this.f17718A.f21498m);
                                this.f17737n.g(R5);
                            }
                        }
                    }
                    e eVar = this.f17728K;
                    if (eVar != null) {
                        ArrayList arrayList2 = this.f17739p;
                        Launcher launcher = this.f17734k;
                        if (launcher != null && launcher.isDarkMode) {
                            z5 = true;
                        }
                        eVar.i(arrayList2, z5, Launcher.isUseLiquidGlass);
                        return;
                    }
                    return;
                }
                V();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(e eVar) {
        Bitmap bitmap;
        float computeVerticalScrollOffset;
        float translationY;
        float f6;
        Bitmap bitmap2;
        if (eVar.c()) {
            View view = null;
            if (Launcher.isUseLiquidGlass && this.f17743t != null) {
                Launcher launcher = this.f17734k;
                if (launcher != null && launcher.getLiquidGlassBackdropManager() != null && this.f17743t.getBackdropManager() != this.f17734k.getLiquidGlassBackdropManager()) {
                    this.f17743t.setBackdropManager(this.f17734k.getLiquidGlassBackdropManager());
                }
                if (P.f()) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        SearchBoxBackground searchBoxBackground = this.f17743t;
                        Bitmap bitmap3 = eVar.f17697s;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            bitmap2 = eVar.f17697s;
                        } else {
                            bitmap2 = null;
                        }
                        searchBoxBackground.U(bitmap2, eVar.f17694p, eVar.f17695q, eVar.f17696r);
                    } else {
                        this.f17743t.V(eVar.f17682b, eVar.f17694p, eVar.f17695q, this.f17726I, eVar.f17696r);
                    }
                } else {
                    this.f17743t.r();
                }
            }
            RealTimeBlurView realTimeBlurView = this.f17742s;
            if (realTimeBlurView != null) {
                Bitmap bitmap4 = eVar.f17698t;
                if (bitmap4 != null && !bitmap4.isRecycled()) {
                    bitmap = eVar.f17698t;
                } else {
                    bitmap = null;
                }
                int i6 = eVar.f17694p;
                int i7 = eVar.f17695q;
                BouncyRecyclerView bouncyRecyclerView = this.f17735l;
                if (bouncyRecyclerView == null) {
                    f6 = 0.0f;
                } else {
                    if (bouncyRecyclerView.getChildCount() > 0) {
                        view = bouncyRecyclerView.getChildAt(0);
                    }
                    if (view != null && this.f17728K != null) {
                        int Q5 = RecyclerView.Q(view);
                        e eVar2 = this.f17728K;
                        if (Q5 >= 0) {
                            if (Q5 < eVar2.f17693o) {
                                computeVerticalScrollOffset = eVar2.f17692n[Q5];
                                if (!Float.isNaN(computeVerticalScrollOffset)) {
                                    translationY = bouncyRecyclerView.getTranslationY() + view.getTop();
                                    f6 = computeVerticalScrollOffset - translationY;
                                }
                            }
                        } else {
                            eVar2.getClass();
                        }
                        computeVerticalScrollOffset = Float.NaN;
                        if (!Float.isNaN(computeVerticalScrollOffset)) {
                        }
                    }
                    computeVerticalScrollOffset = bouncyRecyclerView.computeVerticalScrollOffset();
                    translationY = bouncyRecyclerView.getTranslationY();
                    f6 = computeVerticalScrollOffset - translationY;
                }
                realTimeBlurView.m(bitmap, i6, i7, f6, P());
            }
        }
    }

    public final void J() {
        h hVar;
        Launcher launcher = this.f17734k;
        if (launcher != null && launcher.getLauncherView() != null && (hVar = (h) launcher.getLauncherView().findViewById(R.id.apps_library_folder_expand)) != null) {
            Launcher launcher2 = hVar.f17708o;
            launcher2.appsLibraryLayout.setAlpha(1.0f);
            launcher2.appsLibraryLayout.setScaleX(1.0f);
            launcher2.appsLibraryLayout.setScaleY(1.0f);
            LauncherRootView launcherRootView = (LauncherRootView) hVar.getParent();
            if (launcherRootView != null) {
                launcherRootView.removeView(hVar);
            }
        }
    }

    public final void K() {
        C1957e c1957e;
        this.f17724G = false;
        FrameLayout frameLayout = this.f17741r;
        if (frameLayout instanceof BlurSourceFrameLayout) {
            ((BlurSourceFrameLayout) frameLayout).setSecondaryCaptureEnabled(false);
        }
        m3.t tVar = this.f17727J;
        if (tVar != null) {
            Launcher launcher = this.f17734k;
            if (launcher != null) {
                c1957e = launcher.getLiquidGlassBackdropManager();
            } else {
                c1957e = null;
            }
            tVar.a(c1957e);
        }
        SearchBoxBackground searchBoxBackground = this.f17743t;
        if (searchBoxBackground != null && Build.VERSION.SDK_INT >= 33) {
            searchBoxBackground.invalidate();
        }
    }

    public final void L() {
        int i6;
        int round;
        if (this.f17735l != null && this.f17728K == null) {
            e eVar = new e(getContext());
            this.f17728K = eVar;
            eVar.e = new WeakReference(new j(this));
            float f6 = getResources().getDisplayMetrics().density;
            Launcher launcher = this.f17734k;
            if (launcher != null) {
                i6 = launcher.getDeviceProfile().f17774E / 3;
            } else {
                i6 = 8;
            }
            Launcher launcher2 = this.f17734k;
            if (launcher2 != null) {
                round = launcher2.getDeviceProfile().f17776G;
            } else {
                round = Math.round(60.0f * f6);
            }
            e eVar2 = this.f17728K;
            BouncyRecyclerView bouncyRecyclerView = this.f17735l;
            int i7 = (this.f17747x * 3) / 2;
            eVar2.getClass();
            eVar2.f17684d = new WeakReference(bouncyRecyclerView);
            boolean z5 = false;
            eVar2.g = Math.max(0, i7);
            eVar2.f17686h = Math.max(1, round);
            eVar2.f17687i = Math.max(0, i6);
            eVar2.f17688j = Math.max(8.0f, f6 * 12.0f);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(eVar2.f17688j);
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            eVar2.f17689k = Math.max(1, (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent));
            this.f17728K.g(a0());
            if (!this.f17739p.isEmpty()) {
                e eVar3 = this.f17728K;
                ArrayList arrayList = this.f17739p;
                Launcher launcher3 = this.f17734k;
                if (launcher3 != null && launcher3.isDarkMode) {
                    z5 = true;
                }
                eVar3.i(arrayList, z5, Launcher.isUseLiquidGlass);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        if (r15 == 8) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int M(C1558c c1558c) {
        int i6;
        int i7;
        int i8;
        Launcher launcher = this.f17734k;
        ComponentName componentName = c1558c.f17842E;
        ApplicationInfo applicationInfo = c1558c.f17843F;
        if (applicationInfo == null) {
            return 9;
        }
        if (launcher != null) {
            try {
                if (launcher.getIconCache() != null && componentName != null) {
                    X0 iconCache = launcher.getIconCache();
                    iconCache.getClass();
                    int i9 = 0;
                    try {
                        i9 = iconCache.f17521k.getInt(componentName.flattenToString(), 0);
                    } catch (Throwable unused) {
                    }
                    if (i9 > 0 && i9 < 13) {
                        return i9;
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (f3.f18253d) {
            i8 = applicationInfo.category;
            switch (i8) {
                case 0:
                    i6 = 1;
                    break;
                case 1:
                    i6 = 2;
                    break;
                case 2:
                    i6 = 3;
                    break;
                case 3:
                    i6 = 4;
                    break;
                case 4:
                    i6 = 5;
                    break;
                case 5:
                    i6 = 6;
                    break;
                case 6:
                    i6 = 7;
                    break;
                case 7:
                    int a6 = a.a(c1558c);
                    if (a6 == 10 || a6 == 11 || a6 == 12) {
                        i6 = a6;
                        break;
                    }
                    i6 = 8;
                    break;
            }
            if (launcher != null && launcher.getModel() != null && componentName != null) {
                LauncherModel model = launcher.getModel();
                String flattenToString = componentName.flattenToString();
                model.getClass();
                LauncherModel.h(new RunnableC1657u2(model, null, flattenToString, com.luutinhit.launcher6.compat.q.b(), i6, false));
            }
            return i6;
        }
        if ((applicationInfo.flags & 33554432) != 33554432) {
            int a7 = a.a(c1558c);
            if (a7 != 0) {
                i6 = a7;
            } else {
                if (Build.VERSION.SDK_INT >= 31) {
                    i7 = applicationInfo.category;
                }
                int i10 = applicationInfo.flags;
                if ((i10 & 1) == 0 && (i10 & 128) == 0) {
                    i6 = 9;
                }
                i6 = 8;
            }
            if (launcher != null) {
                LauncherModel model2 = launcher.getModel();
                String flattenToString2 = componentName.flattenToString();
                model2.getClass();
                LauncherModel.h(new RunnableC1657u2(model2, null, flattenToString2, com.luutinhit.launcher6.compat.q.b(), i6, false));
            }
            return i6;
        }
        i6 = 1;
        if (launcher != null) {
        }
        return i6;
    }

    public final boolean P() {
        if (!this.f17745v) {
            BouncyRecyclerView bouncyRecyclerView = this.f17736m;
            if (bouncyRecyclerView == null || bouncyRecyclerView.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void S(int i6, float f6) {
        BouncyRecyclerView bouncyRecyclerView = this.f17736m;
        BouncyRecyclerView bouncyRecyclerView2 = this.f17735l;
        if (i6 == R.id.apps_library_start) {
            bouncyRecyclerView2.setAlpha(f6);
            bouncyRecyclerView.setAlpha(1.0f - f6);
        } else if (i6 == R.id.apps_library_end) {
            bouncyRecyclerView2.setAlpha(1.0f - f6);
            bouncyRecyclerView.setAlpha(f6);
        }
        RealTimeBlurView realTimeBlurView = this.f17742s;
        if (realTimeBlurView != null) {
            realTimeBlurView.j();
        }
        d0(false);
    }

    public final void T(int i6) {
        InputMethodManager inputMethodManager = this.f17719B;
        ExtendedEditText extendedEditText = this.f17744u;
        if (i6 == R.id.apps_library_end) {
            this.f17745v = true;
            extendedEditText.requestFocus();
            extendedEditText.requestFocus();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(extendedEditText, 0);
            }
            b0();
        } else if (i6 == R.id.apps_library_start) {
            this.f17738o.setVisibility(8);
            BouncyRecyclerView bouncyRecyclerView = this.f17736m;
            bouncyRecyclerView.setVisibility(8);
            bouncyRecyclerView.setAlpha(0.0f);
            this.f17745v = false;
            extendedEditText.setText("");
            extendedEditText.clearFocus();
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(extendedEditText.getWindowToken(), 0);
            }
            b0();
        }
        RealTimeBlurView realTimeBlurView = this.f17742s;
        if (realTimeBlurView != null) {
            realTimeBlurView.j();
        }
        d0(true);
    }

    public final void V() {
        ArrayList arrayList = this.f17740q;
        if (!arrayList.isEmpty()) {
            setApps(new ArrayList<>(arrayList));
        }
    }

    public final void W() {
        this.f17733P = M.f24670x;
        BouncyRecyclerView bouncyRecyclerView = this.f17735l;
        boolean z5 = false;
        if (bouncyRecyclerView != null) {
            int childCount = bouncyRecyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f17735l.getChildAt(i6);
                if (childAt instanceof AppsLibraryItemFull) {
                    AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) childAt;
                    AppsLibraryBubbleTextView appsLibraryBubbleTextView = appsLibraryItemFull.f17623P0;
                    if (appsLibraryBubbleTextView != null) {
                        appsLibraryBubbleTextView.q0();
                    }
                    AppsLibraryBubbleTextView appsLibraryBubbleTextView2 = appsLibraryItemFull.f17624Q0;
                    if (appsLibraryBubbleTextView2 != null) {
                        appsLibraryBubbleTextView2.q0();
                    }
                    AppsLibraryBubbleTextView appsLibraryBubbleTextView3 = appsLibraryItemFull.f17625R0;
                    if (appsLibraryBubbleTextView3 != null) {
                        appsLibraryBubbleTextView3.q0();
                    }
                    AppsLibraryBubbleTextView appsLibraryBubbleTextView4 = appsLibraryItemFull.f17626S0;
                    if (appsLibraryBubbleTextView4 != null) {
                        appsLibraryBubbleTextView4.q0();
                    }
                    h hVar = appsLibraryItemFull.f17633a1;
                    if (hVar != null) {
                        hVar.c();
                    }
                }
            }
            this.f17735l.getRecycledViewPool().a();
        }
        BouncyRecyclerView bouncyRecyclerView2 = this.f17736m;
        if (bouncyRecyclerView2 != null) {
            int childCount2 = bouncyRecyclerView2.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                U(this.f17736m.getChildAt(i7));
            }
            this.f17736m.getRecycledViewPool().a();
        }
        Launcher launcher = this.f17734k;
        if (launcher != null && launcher.getLauncherView() != null) {
            View findViewById = this.f17734k.getLauncherView().findViewById(R.id.apps_library_folder_expand);
            if (findViewById instanceof h) {
                ((h) findViewById).c();
            }
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            Launcher launcher2 = this.f17734k;
            if (launcher2 != null && launcher2.isDarkMode) {
                z5 = true;
            }
            boolean z6 = Launcher.isUseLiquidGlass;
            eVar.f17690l = z5;
            eVar.f17691m = z6;
            if (!eVar.f17702x) {
                eVar.f17700v = true;
                eVar.f(100L);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v23, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v5, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v6, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public final void X() {
        if (!this.f17746w) {
            this.f17746w = true;
            J();
            ExtendedEditText extendedEditText = this.f17744u;
            if (extendedEditText != null) {
                extendedEditText.clearFocus();
                if (this.f17719B != null && this.f17744u.getWindowToken() != null) {
                    this.f17719B.hideSoftInputFromWindow(this.f17744u.getWindowToken(), 0);
                }
            }
            K();
            BouncyRecyclerView bouncyRecyclerView = this.f17735l;
            if (bouncyRecyclerView != null) {
                ArrayList arrayList = bouncyRecyclerView.f6462t0;
                if (arrayList != null) {
                    arrayList.clear();
                }
                this.f17735l.setOnOverPullListener(null);
                this.f17735l.setAdapter(null);
                this.f17735l.getRecycledViewPool().a();
            }
            BouncyRecyclerView bouncyRecyclerView2 = this.f17736m;
            if (bouncyRecyclerView2 != null) {
                ArrayList arrayList2 = bouncyRecyclerView2.f6462t0;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                this.f17736m.setOnOverPullListener(null);
                this.f17736m.setAdapter(null);
                this.f17736m.getRecycledViewPool().a();
            }
            ?? r02 = this.f17723F;
            if (r02 != 0 && !r02.e()) {
                this.f17723F.b();
            }
            ?? r03 = this.f17722E;
            if (r03 != 0 && !r03.e()) {
                this.f17722E.b();
            }
            this.f17721D.removeCallbacksAndMessages(null);
            FrameLayout frameLayout = this.f17741r;
            if (frameLayout instanceof BlurSourceFrameLayout) {
                ((BlurSourceFrameLayout) frameLayout).setSecondaryInvalidatedListener(null);
            }
            SearchBoxBackground searchBoxBackground = this.f17743t;
            if (searchBoxBackground != null) {
                searchBoxBackground.setLiveBackdropSource(null);
                this.f17743t.r();
            }
            RealTimeBlurView realTimeBlurView = this.f17742s;
            if (realTimeBlurView != null) {
                realTimeBlurView.m(null, 0, 0, 0.0f, false);
                this.f17742s.l();
                this.f17742s.setBitmapBackground(null);
            }
            e eVar = this.f17728K;
            if (eVar != null) {
                eVar.d();
                this.f17728K = null;
            }
            m3.t tVar = this.f17727J;
            if (tVar != null) {
                tVar.c();
                this.f17727J = null;
            }
            Launcher launcher = this.f17734k;
            if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                this.f17734k.getBlurWallpaperProvider().u(this);
            }
        }
    }

    public final Bitmap Y() {
        Launcher launcher = this.f17734k;
        Bitmap bitmap = null;
        if (launcher == null) {
            return null;
        }
        if (launcher.getBlurWallpaperProvider() != null) {
            bitmap = this.f17734k.getBlurWallpaperProvider().g;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        return this.f17734k.getBlurGlassWallpaper();
    }

    public final Bitmap Z() {
        Launcher launcher = this.f17734k;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
            return blurGlassWallpaper;
        }
        if (this.f17734k.getBlurWallpaperProvider() == null) {
            return null;
        }
        return this.f17734k.getBlurWallpaperProvider().g;
    }

    @Override // l3.InterfaceC1892e
    public final void a() {
        float a02 = a0();
        this.f17725H = a02;
        m3.t tVar = this.f17727J;
        if (tVar != null) {
            tVar.e(a02);
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            eVar.g(a02);
        }
        post(new B3.l(9, this));
    }

    public final float a0() {
        Launcher launcher = this.f17734k;
        if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
            return launcher.getBlurWallpaperProvider().j();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        SearchBoxBackground searchBoxBackground;
        C1957e c1957e;
        BouncyRecyclerView bouncyRecyclerView;
        View view;
        int i6;
        float f6;
        float f7;
        float translationY;
        RealTimeBlurView realTimeBlurView;
        Bitmap bitmap;
        boolean z5;
        SearchBoxBackground searchBoxBackground2;
        float f8;
        SearchBoxBackground searchBoxBackground3;
        if (P()) {
            if (this.f17724G) {
                K();
            }
            Launcher launcher = this.f17734k;
            Bitmap bitmap2 = null;
            if (launcher != null) {
                c1957e = launcher.getLiquidGlassBackdropManager();
            } else {
                c1957e = null;
            }
            if (Launcher.isUseLiquidGlass && (searchBoxBackground3 = this.f17743t) != null && c1957e != null && searchBoxBackground3.getBackdropManager() != c1957e) {
                this.f17743t.setBackdropManager(c1957e);
            }
            e eVar = this.f17728K;
            if (eVar != null && eVar.c() && (bouncyRecyclerView = this.f17735l) != null) {
                bouncyRecyclerView.getLocationOnScreen(this.f17729L);
                if (c1957e != null) {
                    c1957e.b(this.f17730M);
                } else {
                    int[] iArr = this.f17730M;
                    iArr[0] = 0;
                    iArr[1] = 0;
                }
                float f9 = this.f17729L[0] - this.f17730M[0];
                if (this.f17735l.getChildCount() > 0) {
                    view = this.f17735l.getChildAt(0);
                } else {
                    view = null;
                }
                if (view != null) {
                    this.f17735l.getClass();
                    i6 = RecyclerView.Q(view);
                } else {
                    i6 = -1;
                }
                e eVar2 = this.f17728K;
                if (i6 >= 0) {
                    if (i6 < eVar2.f17693o) {
                        f6 = eVar2.f17692n[i6];
                        if (view == null && !Float.isNaN(f6)) {
                            f7 = ((this.f17729L[1] + view.getTop()) - f6) - this.f17730M[1];
                            translationY = f6 - (this.f17735l.getTranslationY() + view.getTop());
                        } else {
                            float computeVerticalScrollOffset = this.f17735l.computeVerticalScrollOffset();
                            f7 = (this.f17729L[1] - computeVerticalScrollOffset) - this.f17730M[1];
                            translationY = computeVerticalScrollOffset - this.f17735l.getTranslationY();
                        }
                        float f10 = translationY;
                        if (Launcher.isUseLiquidGlass && (searchBoxBackground2 = this.f17743t) != null) {
                            searchBoxBackground2.b0();
                            if (!P.f()) {
                                if (N(this.f17735l, this.f17743t.getBottom() + this.f17726I)) {
                                    f8 = this.f17735l.getAlpha();
                                } else {
                                    f8 = 0.0f;
                                }
                                this.f17743t.g0(f9, f7, f8);
                            } else {
                                this.f17743t.g0(0.0f, 0.0f, 0.0f);
                            }
                        }
                        realTimeBlurView = this.f17742s;
                        if (realTimeBlurView == null) {
                            if (realTimeBlurView.f0 && (bitmap = realTimeBlurView.f19275b0) != null && !bitmap.isRecycled()) {
                                RealTimeBlurView realTimeBlurView2 = this.f17742s;
                                if (realTimeBlurView2.f0) {
                                    float f11 = realTimeBlurView2.f19254D;
                                    boolean o5 = realTimeBlurView2.o(false);
                                    if (Math.abs(realTimeBlurView2.f19278e0 - f10) >= 0.25f) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        realTimeBlurView2.f19278e0 = f10;
                                        realTimeBlurView2.f19255E = true;
                                    }
                                    if (o5 && (z5 || f11 <= 0.0f || Math.abs(f11 - realTimeBlurView2.f19254D) > 0.001f)) {
                                        realTimeBlurView2.invalidate();
                                        return;
                                    } else {
                                        if (!o5 && f11 > 0.0f) {
                                            realTimeBlurView2.f19255E = false;
                                            realTimeBlurView2.invalidate();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            RealTimeBlurView realTimeBlurView3 = this.f17742s;
                            e eVar3 = this.f17728K;
                            Bitmap bitmap3 = eVar3.f17698t;
                            if (bitmap3 != null && !bitmap3.isRecycled()) {
                                bitmap2 = eVar3.f17698t;
                            }
                            e eVar4 = this.f17728K;
                            realTimeBlurView3.m(bitmap2, eVar4.f17694p, eVar4.f17695q, f10, true);
                            return;
                        }
                        return;
                    }
                } else {
                    eVar2.getClass();
                }
                f6 = Float.NaN;
                if (view == null) {
                }
                float computeVerticalScrollOffset2 = this.f17735l.computeVerticalScrollOffset();
                f7 = (this.f17729L[1] - computeVerticalScrollOffset2) - this.f17730M[1];
                translationY = computeVerticalScrollOffset2 - this.f17735l.getTranslationY();
                float f102 = translationY;
                if (Launcher.isUseLiquidGlass) {
                    searchBoxBackground2.b0();
                    if (!P.f()) {
                    }
                }
                realTimeBlurView = this.f17742s;
                if (realTimeBlurView == null) {
                }
            }
        } else {
            if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f17743t) != null) {
                searchBoxBackground.g0(0.0f, 0.0f, 0.0f);
            }
            RealTimeBlurView realTimeBlurView4 = this.f17742s;
            if (realTimeBlurView4 != null) {
                realTimeBlurView4.m(null, 0, 0, 0.0f, false);
            }
        }
    }

    public final void c0() {
        SearchBoxBackground searchBoxBackground;
        Launcher launcher;
        if (Launcher.isUseLiquidGlass && isAttachedToWindow() && (launcher = this.f17734k) != null && launcher.getBlurWallpaperProvider() != null) {
            this.f17734k.getBlurWallpaperProvider().u(this);
            this.f17734k.getBlurWallpaperProvider().b(this);
        }
        boolean K5 = M.K();
        if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f17743t) != null) {
            searchBoxBackground.b0();
        }
        RealTimeBlurView realTimeBlurView = this.f17742s;
        if (realTimeBlurView != null) {
            realTimeBlurView.setBitmapBackground(Y());
        }
        boolean z5 = false;
        if ((Launcher.isUseLiquidGlass || K5) && this.f17735l != null) {
            for (int i6 = 0; i6 < this.f17735l.getChildCount(); i6++) {
                View childAt = this.f17735l.getChildAt(i6);
                if (childAt instanceof AppsLibraryItemFull) {
                    ((AppsLibraryItemFull) childAt).b0();
                }
            }
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            Launcher launcher2 = this.f17734k;
            if (launcher2 != null && launcher2.isDarkMode) {
                z5 = true;
            }
            boolean z6 = Launcher.isUseLiquidGlass;
            eVar.f17690l = z5;
            eVar.f17691m = z6;
            if (!eVar.f17702x) {
                eVar.f17700v = true;
                eVar.f(100L);
            }
        }
    }

    public final void d0(boolean z5) {
        int bottom;
        BouncyRecyclerView bouncyRecyclerView;
        BouncyRecyclerView bouncyRecyclerView2;
        e eVar;
        if (Launcher.isUseLiquidGlass && this.f17743t != null && this.f17741r != null) {
            if (!P.f()) {
                if (this.f17724G) {
                    K();
                }
                b0();
                return;
            }
            if (P() && (eVar = this.f17728K) != null && eVar.c()) {
                b0();
                return;
            }
            boolean z6 = false;
            if (Build.VERSION.SDK_INT >= 33) {
                SearchBoxBackground searchBoxBackground = this.f17743t;
                if (searchBoxBackground != null && (bottom = searchBoxBackground.getBottom() + this.f17726I) > 0 && (((bouncyRecyclerView = this.f17735l) != null && N(bouncyRecyclerView, bottom)) || ((bouncyRecyclerView2 = this.f17736m) != null && N(bouncyRecyclerView2, bottom)))) {
                    z6 = true;
                }
                FrameLayout frameLayout = this.f17741r;
                if (frameLayout instanceof BlurSourceFrameLayout) {
                    ((BlurSourceFrameLayout) frameLayout).setSecondaryCaptureEnabled(z6);
                }
                if (z6 != this.f17724G) {
                    this.f17724G = z6;
                    this.f17743t.invalidate();
                    return;
                } else {
                    if (z6) {
                        this.f17743t.invalidate();
                        return;
                    }
                    return;
                }
            }
            if (P()) {
                b0();
                return;
            }
            float f6 = 0.0f;
            this.f17743t.g0(0.0f, 0.0f, 0.0f);
            BouncyRecyclerView bouncyRecyclerView3 = this.f17736m;
            if (bouncyRecyclerView3 != null && N(bouncyRecyclerView3, this.f17743t.getBottom() + this.f17726I)) {
                if (this.f17727J == null) {
                    float f7 = getResources().getDisplayMetrics().density;
                    float a02 = a0();
                    SearchBoxBackground searchBoxBackground2 = this.f17743t;
                    FrameLayout frameLayout2 = this.f17741r;
                    if (f7 > 0.0f) {
                        f6 = a02 / f7;
                    }
                    m3.t tVar = new m3.t(searchBoxBackground2, frameLayout2, f6);
                    this.f17727J = tVar;
                    tVar.e(a02);
                }
                if (this.f17734k != null) {
                    m3.t tVar2 = this.f17727J;
                    Bitmap Z5 = Z();
                    Launcher launcher = this.f17734k;
                    int i6 = launcher.screenWidth;
                    int i7 = launcher.screenHeight;
                    tVar2.f22951l = Z5;
                    tVar2.f22952m = Math.max(0, i6);
                    tVar2.f22953n = Math.max(0, i7);
                }
                this.f17724G = true;
                this.f17727J.d(z5);
                return;
            }
            if (this.f17724G) {
                K();
                return;
            }
            return;
        }
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        BouncyRecyclerView bouncyRecyclerView;
        Objects.toString(keyEvent);
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && (bouncyRecyclerView = this.f17736m) != null && bouncyRecyclerView.getVisibility() == 0) {
            transitionToStart();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public N1 getCallBack() {
        return this.f17732O;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Launcher launcher;
        super.onAttachedToWindow();
        if (Launcher.isUseLiquidGlass && (launcher = this.f17734k) != null && launcher.getBlurWallpaperProvider() != null) {
            this.f17734k.getBlurWallpaperProvider().u(this);
            this.f17734k.getBlurWallpaperProvider().b(this);
        }
        try {
            loadLayoutDescription(R.xml.apps_library_layout_scene);
            androidx.constraintlayout.widget.p constraintSet = getConstraintSet(R.id.apps_library_end);
            C1555b0 c1555b0 = this.f17734k.mDeviceProfile;
            int i6 = ((c1555b0.f17813k + c1555b0.f17781L) - c1555b0.f17776G) - c1555b0.f17778I;
            int i7 = this.f17747x * 2;
            constraintSet.r(3, i6);
            constraintSet.r(6, i7);
            constraintSet.r(7, i7);
            updateState(R.id.apps_library_end, constraintSet);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v5, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v6, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v9, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        K();
        FrameLayout frameLayout = this.f17741r;
        if (frameLayout instanceof BlurSourceFrameLayout) {
            ((BlurSourceFrameLayout) frameLayout).setSecondaryInvalidatedListener(null);
        }
        SearchBoxBackground searchBoxBackground = this.f17743t;
        if (searchBoxBackground != null) {
            searchBoxBackground.setLiveBackdropSource(null);
            searchBoxBackground.r();
        }
        RealTimeBlurView realTimeBlurView = this.f17742s;
        if (realTimeBlurView != null) {
            realTimeBlurView.m(null, 0, 0, 0.0f, false);
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            eVar.d();
            this.f17728K = null;
        }
        m3.t tVar = this.f17727J;
        if (tVar != null) {
            tVar.c();
            this.f17727J = null;
        }
        super.onDetachedFromWindow();
        Launcher launcher = this.f17734k;
        if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
            launcher.getBlurWallpaperProvider().u(this);
        }
        ?? r02 = this.f17723F;
        if (r02 != 0 && !r02.e()) {
            this.f17723F.b();
        }
        ?? r03 = this.f17722E;
        if (r03 != 0 && !r03.e()) {
            this.f17722E.b();
        }
        this.f17721D.removeCallbacksAndMessages(null);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        SearchBoxBackground searchBoxBackground;
        e eVar;
        boolean z6;
        super.onLayout(z5, i6, i7, i8, i9);
        BouncyRecyclerView bouncyRecyclerView = this.f17735l;
        if (bouncyRecyclerView != null && bouncyRecyclerView.getWidth() > 0) {
            L();
            boolean z7 = true;
            if (this.f17731N != this.f17735l.getWidth()) {
                this.f17731N = this.f17735l.getWidth();
                e eVar2 = this.f17728K;
                if (eVar2 != null) {
                    Launcher launcher = this.f17734k;
                    if (launcher != null && launcher.isDarkMode) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z8 = Launcher.isUseLiquidGlass;
                    eVar2.f17690l = z6;
                    eVar2.f17691m = z8;
                    if (!eVar2.f17702x) {
                        eVar2.f17700v = true;
                        eVar2.f(100L);
                    }
                }
            } else if (isShown() && getAlpha() > 0.01f && (eVar = this.f17728K) != null) {
                Launcher launcher2 = this.f17734k;
                if (launcher2 == null || !launcher2.isDarkMode) {
                    z7 = false;
                }
                eVar.b(z7, Launcher.isUseLiquidGlass);
            }
        }
        if (Launcher.isUseLiquidGlass && (searchBoxBackground = this.f17743t) != null) {
            searchBoxBackground.b0();
            d0(false);
        } else {
            b0();
        }
    }

    @Override // l3.InterfaceC1892e
    public final void q() {
    }

    @Override // M3.i
    public final void r(View view) {
        try {
            this.f17734k.startAppShortcutOrInfoActivity(view);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v8, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public void setApps(ArrayList<C1558c> arrayList) {
        if (arrayList != null && !this.f17746w) {
            synchronized (this.f17740q) {
                this.f17740q.clear();
                this.f17740q.addAll(arrayList);
            }
            ?? r02 = this.f17723F;
            if (r02 != 0 && !r02.e()) {
                this.f17723F.b();
            }
            try {
                new CallableC1990a(new B3.m(2, this, new ArrayList(arrayList))).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new I0.j(28, this), g4.b.a(), 0));
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
    }

    public void setDarkMode(boolean z5) {
        this.f17743t.setDarkModeTransparentBackground(z5);
        if (this.f17735l != null) {
            for (int i6 = 0; i6 < this.f17735l.getChildCount(); i6++) {
                View childAt = this.f17735l.getChildAt(i6);
                if (childAt instanceof AppsLibraryItemFull) {
                    AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) childAt;
                    appsLibraryItemFull.k0();
                    appsLibraryItemFull.invalidate();
                }
            }
        }
        e eVar = this.f17728K;
        if (eVar != null) {
            boolean z6 = Launcher.isUseLiquidGlass;
            eVar.f17690l = z5;
            eVar.f17691m = z6;
            if (!eVar.f17702x) {
                eVar.f17700v = true;
                eVar.f(100L);
            }
        }
    }

    public void setUseTransparency(boolean z5) {
    }

    @Override // l3.InterfaceC1892e
    public final void j() {
    }
}
