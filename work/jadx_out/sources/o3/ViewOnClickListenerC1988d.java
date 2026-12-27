package o3;

import B3.p;
import B3.q;
import B3.t;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media.j;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.N1;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.leftpage.database.LeftPageWidgetDatabase;
import com.luutinhit.launcher6.leftpage.widgets.r;
import com.luutinhit.launcher6.util.CustomZoomButton;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import d1.C1708b;
import java.util.ArrayList;
import p3.C2011f;
import p3.C2012g;
import p3.C2015j;
import q3.C2030b;
import r0.e0;
import s0.l;
import w3.M;
import w3.k0;

/* renamed from: o3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1988d extends ConstraintLayout implements View.OnClickListener, SharedPreferences.OnSharedPreferenceChangeListener, f {

    /* renamed from: A, reason: collision with root package name */
    public final C2012g f23320A;

    /* renamed from: B, reason: collision with root package name */
    public final PathInterpolator f23321B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f23322C;

    /* renamed from: D, reason: collision with root package name */
    public int f23323D;

    /* renamed from: E, reason: collision with root package name */
    public int f23324E;

    /* renamed from: F, reason: collision with root package name */
    public final j f23325F;

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f23326k;

    /* renamed from: l, reason: collision with root package name */
    public final k0 f23327l;

    /* renamed from: m, reason: collision with root package name */
    public final int f23328m;

    /* renamed from: n, reason: collision with root package name */
    public final FrameLayout f23329n;

    /* renamed from: o, reason: collision with root package name */
    public final RealTimeBlurView f23330o;

    /* renamed from: p, reason: collision with root package name */
    public final CustomZoomButton f23331p;

    /* renamed from: q, reason: collision with root package name */
    public final CustomZoomButton f23332q;

    /* renamed from: r, reason: collision with root package name */
    public SlidingUpWidgetsList f23333r;

    /* renamed from: s, reason: collision with root package name */
    public SlidingUpWidgetsAppStyle f23334s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f23335t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f23336u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f23337v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f23338w;

    /* renamed from: x, reason: collision with root package name */
    public final BouncyRecyclerView f23339x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f23340y;

    /* renamed from: z, reason: collision with root package name */
    public final C2030b f23341z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1988d(Context context) {
        super(context, null, 0);
        int i6 = 0;
        this.f23335t = false;
        this.f23336u = false;
        this.f23337v = false;
        this.f23338w = false;
        ArrayList arrayList = new ArrayList();
        this.f23340y = arrayList;
        this.f23321B = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
        this.f23322C = false;
        this.f23323D = -1;
        this.f23324E = -1;
        this.f23325F = new j(16, this);
        LayoutInflater.from(context).inflate(R.layout.layout_custom_content, (ViewGroup) this, true);
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            this.f23326k = launcher;
            this.f23327l = launcher.getTinyDB();
        }
        setX(0.0f);
        setY(0.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        this.f23328m = this.f23326k.getDeviceProfile().f17774E;
        BouncyRecyclerView bouncyRecyclerView = (BouncyRecyclerView) findViewById(R.id.recycler_view_list_widget);
        this.f23339x = bouncyRecyclerView;
        bouncyRecyclerView.setFocusableInTouchMode(false);
        this.f23329n = (FrameLayout) findViewById(R.id.layout_list_widget_left_page);
        this.f23330o = (RealTimeBlurView) findViewById(R.id.realtime_blur_search_box_custom_content);
        this.f23332q = (CustomZoomButton) findViewById(R.id.add_widgets_done);
        CustomZoomButton customZoomButton = (CustomZoomButton) findViewById(R.id.add_widgets);
        this.f23331p = customZoomButton;
        if (customZoomButton != null) {
            customZoomButton.k0(this.f23326k.isDarkMode, Launcher.isUseLiquidGlass);
        }
        CustomZoomButton customZoomButton2 = this.f23332q;
        if (customZoomButton2 != null) {
            customZoomButton2.k0(this.f23326k.isDarkMode, Launcher.isUseLiquidGlass);
        }
        this.f23330o.setBlurredView(this.f23329n);
        RealTimeBlurView realTimeBlurView = this.f23330o;
        realTimeBlurView.f19251A = new View[]{this.f23339x};
        realTimeBlurView.o(true);
        this.f23339x.m(new p(5, this));
        this.f23339x.setOnOverPullListener(new C1708b(13, this));
        Context applicationContext = this.f23326k.getApplicationContext();
        LeftPageWidgetDatabase leftPageWidgetDatabase = LeftPageWidgetDatabase.f18461k;
        if (leftPageWidgetDatabase == null) {
            synchronized (LeftPageWidgetDatabase.class) {
                try {
                    leftPageWidgetDatabase = LeftPageWidgetDatabase.f18461k;
                    if (leftPageWidgetDatabase == null) {
                        l p5 = e5.b.p(applicationContext.getApplicationContext(), LeftPageWidgetDatabase.class, "Room-database");
                        p5.f23948k = 2;
                        p5.f23949l = false;
                        p5.f23950m = true;
                        LeftPageWidgetDatabase leftPageWidgetDatabase2 = (LeftPageWidgetDatabase) p5.b();
                        LeftPageWidgetDatabase.f18461k = leftPageWidgetDatabase2;
                        leftPageWidgetDatabase = leftPageWidgetDatabase2;
                    }
                } finally {
                }
            }
        }
        this.f23341z = leftPageWidgetDatabase.o();
        F();
        C2012g c2012g = new C2012g(this, arrayList);
        this.f23320A = c2012g;
        c2012g.f23454q = this;
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager();
        staggeredGridLayoutManager.c(null);
        if (2 != staggeredGridLayoutManager.f6477C) {
            staggeredGridLayoutManager.f6477C = 2;
            staggeredGridLayoutManager.o0();
        }
        this.f23339x.setLayoutManager(staggeredGridLayoutManager);
        this.f23339x.setItemAnimator(null);
        this.f23339x.setAdapter(this.f23320A);
        new Thread(new RunnableC1985a(this, i6)).start();
    }

    public static void K(View view, float f6) {
        if (view != null) {
            if (view instanceof D3.d) {
                ((D3.d) view).E0(f6);
                return;
            }
            if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                if (liquidGlassView.B()) {
                    liquidGlassView.b0();
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    K(viewGroup.getChildAt(i6), f6);
                }
            }
        }
    }

    public final void A() {
        this.f23332q.setVisibility(8);
        this.f23331p.setVisibility(8);
    }

    public final void D() {
        if (!this.f23338w) {
            this.f23338w = true;
            w();
            A();
            SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = this.f23334s;
            if (slidingUpWidgetsAppStyle != null) {
                slidingUpWidgetsAppStyle.clearFocus();
                this.f23334s.setVisibility(8);
                this.f23334s.v();
            }
            SlidingUpWidgetsList slidingUpWidgetsList = this.f23333r;
            if (slidingUpWidgetsList != null) {
                slidingUpWidgetsList.clearFocus();
                this.f23333r.setVisibility(8);
                this.f23333r.v();
            }
            k0 k0Var = this.f23327l;
            if (k0Var != null && this.f23337v) {
                k0Var.l(this);
                this.f23337v = false;
            }
            CustomZoomButton customZoomButton = this.f23331p;
            if (customZoomButton != null) {
                customZoomButton.setOnClickListener(null);
            }
            CustomZoomButton customZoomButton2 = this.f23332q;
            if (customZoomButton2 != null) {
                customZoomButton2.setOnClickListener(null);
            }
            BouncyRecyclerView bouncyRecyclerView = this.f23339x;
            if (bouncyRecyclerView != null) {
                ArrayList arrayList = bouncyRecyclerView.f6462t0;
                if (arrayList != null) {
                    arrayList.clear();
                }
                this.f23339x.setOnOverPullListener(null);
                this.f23339x.setAdapter(null);
                this.f23339x.getRecycledViewPool().a();
            }
            RealTimeBlurView realTimeBlurView = this.f23330o;
            if (realTimeBlurView != null) {
                realTimeBlurView.l();
                this.f23330o.setBitmapBackground(null);
            }
        }
    }

    public final void F() {
        C1555b0 c1555b0;
        Launcher launcher = this.f23326k;
        if (launcher != null && (c1555b0 = launcher.mDeviceProfile) != null) {
            int i6 = launcher.screenHeight;
            int i7 = c1555b0.f17813k;
            if (i6 > 0) {
                int max = Math.max(i7, (((c1555b0.f17781L + i7) - c1555b0.f17776G) - c1555b0.f17778I) - this.f23328m);
                int paddingBottom = this.f23339x.getPaddingBottom();
                androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) this.f23329n.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) dVar).height != i6) {
                    ((ViewGroup.MarginLayoutParams) dVar).height = i6;
                    this.f23329n.setLayoutParams(dVar);
                }
                SlidingUpWidgetsList slidingUpWidgetsList = this.f23333r;
                if (slidingUpWidgetsList != null) {
                    androidx.constraintlayout.widget.d dVar2 = (androidx.constraintlayout.widget.d) slidingUpWidgetsList.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) dVar2).height != i6) {
                        ((ViewGroup.MarginLayoutParams) dVar2).height = i6;
                        this.f23333r.setLayoutParams(dVar2);
                    }
                }
                SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = this.f23334s;
                if (slidingUpWidgetsAppStyle != null) {
                    androidx.constraintlayout.widget.d dVar3 = (androidx.constraintlayout.widget.d) slidingUpWidgetsAppStyle.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) dVar3).height != i6) {
                        ((ViewGroup.MarginLayoutParams) dVar3).height = i6;
                        this.f23334s.setLayoutParams(dVar3);
                    }
                }
                if (this.f23339x.getPaddingLeft() != this.f23328m || this.f23339x.getPaddingTop() != max || this.f23339x.getPaddingRight() != this.f23328m || this.f23339x.getPaddingBottom() != paddingBottom) {
                    BouncyRecyclerView bouncyRecyclerView = this.f23339x;
                    int i8 = this.f23328m;
                    bouncyRecyclerView.setPadding(i8, max, i8, paddingBottom);
                }
                androidx.constraintlayout.widget.d dVar4 = (androidx.constraintlayout.widget.d) this.f23331p.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) dVar4).topMargin != i7) {
                    ((ViewGroup.MarginLayoutParams) dVar4).topMargin = i7;
                    this.f23331p.setLayoutParams(dVar4);
                }
                androidx.constraintlayout.widget.d dVar5 = (androidx.constraintlayout.widget.d) this.f23332q.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) dVar5).topMargin != i7) {
                    ((ViewGroup.MarginLayoutParams) dVar5).topMargin = i7;
                    this.f23332q.setLayoutParams(dVar5);
                }
                int max2 = Math.max(0, max - 8);
                androidx.constraintlayout.widget.d dVar6 = (androidx.constraintlayout.widget.d) this.f23330o.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) dVar6).height != max2) {
                    ((ViewGroup.MarginLayoutParams) dVar6).height = max2;
                    this.f23330o.setLayoutParams(dVar6);
                }
                this.f23323D = i6;
                this.f23324E = i7;
                this.f23330o.j();
            }
        }
    }

    public final void G() {
        if (this.f23320A != null) {
            this.f23322C = true;
            for (int i6 = 0; i6 < this.f23339x.getChildCount(); i6++) {
                View childAt = this.f23339x.getChildAt(i6);
                if (childAt != null && this.f23320A != null) {
                    e0 R5 = this.f23339x.R(childAt);
                    if (R5 instanceof C2011f) {
                        ((C2011f) R5).H();
                    }
                }
            }
            this.f23339x.setLongPressDragEnabled(true);
        }
    }

    public final void H() {
        boolean z5;
        if (this.f23326k != null && this.f23330o != null) {
            if (Launcher.isUseLiquidGlass && this.f23326k.getBlurGlassWallpaper() != null) {
                this.f23330o.setBitmapBackground(this.f23326k.getBlurGlassWallpaper());
            } else if (!Launcher.isUseLiquidGlass && this.f23326k.getBlurWallpaperProvider() != null) {
                this.f23330o.setBitmapBackground(this.f23326k.getBlurWallpaperProvider().g);
            }
            this.f23330o.j();
        }
        Launcher launcher = this.f23326k;
        if (launcher != null && launcher.isDarkMode) {
            z5 = true;
        } else {
            z5 = false;
        }
        CustomZoomButton customZoomButton = this.f23331p;
        if (customZoomButton != null) {
            customZoomButton.k0(z5, Launcher.isUseLiquidGlass);
        }
        CustomZoomButton customZoomButton2 = this.f23332q;
        if (customZoomButton2 != null) {
            customZoomButton2.k0(z5, Launcher.isUseLiquidGlass);
        }
        BouncyRecyclerView bouncyRecyclerView = this.f23339x;
        if (bouncyRecyclerView != null) {
            int childCount = bouncyRecyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f23339x.getChildAt(i6);
                if (childAt instanceof D3.d) {
                    ((D3.d) childAt).C0();
                } else if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                        View childAt2 = viewGroup.getChildAt(i7);
                        if (childAt2 instanceof D3.d) {
                            ((D3.d) childAt2).C0();
                        }
                    }
                }
            }
        }
    }

    public final void I(int i6) {
        if (i6 >= 20) {
            RealTimeBlurView realTimeBlurView = this.f23330o;
            if (realTimeBlurView != null) {
                realTimeBlurView.l();
                Launcher launcher = this.f23326k;
                if (launcher == null || !launcher.isOnCustomContent()) {
                    this.f23330o.setBitmapBackground(null);
                }
            }
            SlidingUpWidgetsList slidingUpWidgetsList = this.f23333r;
            if (slidingUpWidgetsList != null && slidingUpWidgetsList.getVisibility() != 0) {
                this.f23333r.v();
            }
            SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = this.f23334s;
            if (slidingUpWidgetsAppStyle != null && slidingUpWidgetsAppStyle.getVisibility() != 0) {
                this.f23334s.v();
            }
            BouncyRecyclerView bouncyRecyclerView = this.f23339x;
            if (bouncyRecyclerView != null) {
                bouncyRecyclerView.getRecycledViewPool().a();
            }
        }
    }

    public final void J(float f6) {
        if (Launcher.isUseLiquidGlass || r.f18955j || M.K()) {
            CustomZoomButton customZoomButton = this.f23331p;
            if (customZoomButton != null && customZoomButton.B()) {
                this.f23331p.b0();
            }
            CustomZoomButton customZoomButton2 = this.f23332q;
            if (customZoomButton2 != null && customZoomButton2.B()) {
                this.f23332q.b0();
            }
            BouncyRecyclerView bouncyRecyclerView = this.f23339x;
            if (bouncyRecyclerView != null) {
                int childCount = bouncyRecyclerView.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    K(this.f23339x.getChildAt(i6), f6);
                }
            }
        }
    }

    public N1 getCallBack() {
        return this.f23325F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k0 k0Var = this.f23327l;
        if (k0Var != null && !this.f23337v) {
            k0Var.k(this);
            this.f23337v = true;
        }
        final int i6 = 0;
        this.f23332q.setOnClickListener(new View.OnClickListener(this) { // from class: o3.c

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ViewOnClickListenerC1988d f23319l;

            {
                this.f23319l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23319l;
                        viewOnClickListenerC1988d.A();
                        viewOnClickListenerC1988d.w();
                        viewOnClickListenerC1988d.y();
                        return;
                    default:
                        ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23319l;
                        if (viewOnClickListenerC1988d2.f23333r == null) {
                            ViewStub viewStub = (ViewStub) viewOnClickListenerC1988d2.findViewById(R.id.stub_left_page_sliding_up_widgets_list);
                            if (viewStub != null) {
                                View inflate = viewStub.inflate();
                                if (inflate instanceof SlidingUpWidgetsList) {
                                    viewOnClickListenerC1988d2.f23333r = (SlidingUpWidgetsList) inflate;
                                }
                            } else {
                                viewOnClickListenerC1988d2.f23333r = (SlidingUpWidgetsList) viewOnClickListenerC1988d2.findViewById(R.id.left_page_sliding_up_widgets_list);
                            }
                            SlidingUpWidgetsList slidingUpWidgetsList = viewOnClickListenerC1988d2.f23333r;
                            if (slidingUpWidgetsList != null) {
                                slidingUpWidgetsList.setVisibility(8);
                                Launcher launcher = viewOnClickListenerC1988d2.f23326k;
                                if (launcher != null && launcher.screenHeight > 0) {
                                    androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) viewOnClickListenerC1988d2.f23333r.getLayoutParams();
                                    if (dVar != null) {
                                        int i7 = ((ViewGroup.MarginLayoutParams) dVar).height;
                                        int i8 = viewOnClickListenerC1988d2.f23326k.screenHeight;
                                        if (i7 != i8) {
                                            ((ViewGroup.MarginLayoutParams) dVar).height = i8;
                                            viewOnClickListenerC1988d2.f23333r.setLayoutParams(dVar);
                                        }
                                    }
                                    viewOnClickListenerC1988d2.f23333r.setDarkMode(viewOnClickListenerC1988d2.f23326k.isDarkMode);
                                }
                            }
                        }
                        SlidingUpWidgetsList slidingUpWidgetsList2 = viewOnClickListenerC1988d2.f23333r;
                        if (slidingUpWidgetsList2 != null && !viewOnClickListenerC1988d2.f23335t) {
                            viewOnClickListenerC1988d2.f23335t = true;
                            slidingUpWidgetsList2.setOnItemClickListener(viewOnClickListenerC1988d2);
                            viewOnClickListenerC1988d2.f23333r.a(new q(viewOnClickListenerC1988d2, 2));
                        }
                        SlidingUpWidgetsList slidingUpWidgetsList3 = viewOnClickListenerC1988d2.f23333r;
                        if (slidingUpWidgetsList3 != null) {
                            C2015j c2015j = slidingUpWidgetsList3.f18455W;
                            if (c2015j == null) {
                                C2015j c2015j2 = new C2015j(slidingUpWidgetsList3.f18457b0, slidingUpWidgetsList3.f18459d0);
                                slidingUpWidgetsList3.f18455W = c2015j2;
                                c2015j2.f23462s = slidingUpWidgetsList3;
                            } else {
                                c2015j.f23458o = slidingUpWidgetsList3.f18459d0;
                            }
                            RecyclerView recyclerView = slidingUpWidgetsList3.f18456a0;
                            if (recyclerView != null && recyclerView.getAdapter() == null) {
                                slidingUpWidgetsList3.f18456a0.setAdapter(slidingUpWidgetsList3.f18455W);
                            }
                            slidingUpWidgetsList3.postOnAnimation(new t(29, viewOnClickListenerC1988d2, slidingUpWidgetsList3));
                            return;
                        }
                        return;
                }
            }
        });
        final int i7 = 1;
        this.f23331p.setOnClickListener(new View.OnClickListener(this) { // from class: o3.c

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ViewOnClickListenerC1988d f23319l;

            {
                this.f23319l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23319l;
                        viewOnClickListenerC1988d.A();
                        viewOnClickListenerC1988d.w();
                        viewOnClickListenerC1988d.y();
                        return;
                    default:
                        ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23319l;
                        if (viewOnClickListenerC1988d2.f23333r == null) {
                            ViewStub viewStub = (ViewStub) viewOnClickListenerC1988d2.findViewById(R.id.stub_left_page_sliding_up_widgets_list);
                            if (viewStub != null) {
                                View inflate = viewStub.inflate();
                                if (inflate instanceof SlidingUpWidgetsList) {
                                    viewOnClickListenerC1988d2.f23333r = (SlidingUpWidgetsList) inflate;
                                }
                            } else {
                                viewOnClickListenerC1988d2.f23333r = (SlidingUpWidgetsList) viewOnClickListenerC1988d2.findViewById(R.id.left_page_sliding_up_widgets_list);
                            }
                            SlidingUpWidgetsList slidingUpWidgetsList = viewOnClickListenerC1988d2.f23333r;
                            if (slidingUpWidgetsList != null) {
                                slidingUpWidgetsList.setVisibility(8);
                                Launcher launcher = viewOnClickListenerC1988d2.f23326k;
                                if (launcher != null && launcher.screenHeight > 0) {
                                    androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) viewOnClickListenerC1988d2.f23333r.getLayoutParams();
                                    if (dVar != null) {
                                        int i72 = ((ViewGroup.MarginLayoutParams) dVar).height;
                                        int i8 = viewOnClickListenerC1988d2.f23326k.screenHeight;
                                        if (i72 != i8) {
                                            ((ViewGroup.MarginLayoutParams) dVar).height = i8;
                                            viewOnClickListenerC1988d2.f23333r.setLayoutParams(dVar);
                                        }
                                    }
                                    viewOnClickListenerC1988d2.f23333r.setDarkMode(viewOnClickListenerC1988d2.f23326k.isDarkMode);
                                }
                            }
                        }
                        SlidingUpWidgetsList slidingUpWidgetsList2 = viewOnClickListenerC1988d2.f23333r;
                        if (slidingUpWidgetsList2 != null && !viewOnClickListenerC1988d2.f23335t) {
                            viewOnClickListenerC1988d2.f23335t = true;
                            slidingUpWidgetsList2.setOnItemClickListener(viewOnClickListenerC1988d2);
                            viewOnClickListenerC1988d2.f23333r.a(new q(viewOnClickListenerC1988d2, 2));
                        }
                        SlidingUpWidgetsList slidingUpWidgetsList3 = viewOnClickListenerC1988d2.f23333r;
                        if (slidingUpWidgetsList3 != null) {
                            C2015j c2015j = slidingUpWidgetsList3.f18455W;
                            if (c2015j == null) {
                                C2015j c2015j2 = new C2015j(slidingUpWidgetsList3.f18457b0, slidingUpWidgetsList3.f18459d0);
                                slidingUpWidgetsList3.f18455W = c2015j2;
                                c2015j2.f23462s = slidingUpWidgetsList3;
                            } else {
                                c2015j.f23458o = slidingUpWidgetsList3.f18459d0;
                            }
                            RecyclerView recyclerView = slidingUpWidgetsList3.f18456a0;
                            if (recyclerView != null && recyclerView.getAdapter() == null) {
                                slidingUpWidgetsList3.f18456a0.setAdapter(slidingUpWidgetsList3.f18455W);
                            }
                            slidingUpWidgetsList3.postOnAnimation(new t(29, viewOnClickListenerC1988d2, slidingUpWidgetsList3));
                            return;
                        }
                        return;
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        k0 k0Var = this.f23327l;
        if (k0Var != null && this.f23337v) {
            k0Var.l(this);
            this.f23337v = false;
        }
        RealTimeBlurView realTimeBlurView = this.f23330o;
        if (realTimeBlurView != null) {
            realTimeBlurView.l();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        C1555b0 c1555b0;
        super.onSizeChanged(i6, i7, i8, i9);
        Launcher launcher = this.f23326k;
        if (launcher != null && (c1555b0 = launcher.mDeviceProfile) != null) {
            if (launcher.screenHeight != this.f23323D || c1555b0.f17813k != this.f23324E) {
                F();
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
    }

    public void setDarkMode(boolean z5) {
        CustomZoomButton customZoomButton = this.f23331p;
        if (customZoomButton != null) {
            customZoomButton.k0(z5, Launcher.isUseLiquidGlass);
        }
        CustomZoomButton customZoomButton2 = this.f23332q;
        if (customZoomButton2 != null) {
            customZoomButton2.k0(z5, Launcher.isUseLiquidGlass);
        }
        SlidingUpWidgetsList slidingUpWidgetsList = this.f23333r;
        if (slidingUpWidgetsList != null) {
            slidingUpWidgetsList.setDarkMode(z5);
        }
        SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = this.f23334s;
        if (slidingUpWidgetsAppStyle != null) {
            slidingUpWidgetsAppStyle.setDarkMode(z5);
        }
    }

    public final void w() {
        if (this.f23320A != null) {
            this.f23322C = false;
            for (int i6 = 0; i6 < this.f23339x.getChildCount(); i6++) {
                View childAt = this.f23339x.getChildAt(i6);
                if (childAt != null && this.f23320A != null) {
                    e0 R5 = this.f23339x.R(childAt);
                    if (R5 instanceof C2011f) {
                        ((C2011f) R5).F();
                    }
                }
            }
            this.f23339x.setLongPressDragEnabled(false);
        }
    }

    public final void x() {
        SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = this.f23334s;
        if (slidingUpWidgetsAppStyle != null && slidingUpWidgetsAppStyle.getVisibility() == 0) {
            this.f23334s.postOnAnimation(new RunnableC1985a(this, 3));
        }
    }

    public final void y() {
        SlidingUpWidgetsList slidingUpWidgetsList = this.f23333r;
        if (slidingUpWidgetsList != null && slidingUpWidgetsList.getVisibility() == 0) {
            this.f23333r.postOnAnimation(new RunnableC1985a(this, 2));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
