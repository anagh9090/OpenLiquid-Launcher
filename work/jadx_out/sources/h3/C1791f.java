package h3;

import P.g;
import R0.f;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.InterfaceC1631o;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.allapps.AllAppsContainerView;
import com.luutinhit.launcher6.allapps.AllAppsGridAdapter$AppsGridLayoutManager;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.P;
import h3.C1791f;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.C2065U;
import r0.a0;
import r0.e0;

/* renamed from: h3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1791f extends AbstractC2049D {

    /* renamed from: A, reason: collision with root package name */
    public final Paint f21640A;

    /* renamed from: B, reason: collision with root package name */
    public final int f21641B;

    /* renamed from: C, reason: collision with root package name */
    public int f21642C;

    /* renamed from: D, reason: collision with root package name */
    public C1787b f21643D;

    /* renamed from: E, reason: collision with root package name */
    public final String f21644E;

    /* renamed from: n, reason: collision with root package name */
    public final Launcher f21645n;

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f21646o;

    /* renamed from: p, reason: collision with root package name */
    public final l f21647p;

    /* renamed from: q, reason: collision with root package name */
    public final AllAppsGridAdapter$AppsGridLayoutManager f21648q;

    /* renamed from: r, reason: collision with root package name */
    public final C1789d f21649r;

    /* renamed from: s, reason: collision with root package name */
    public final AllAppsContainerView f21650s;

    /* renamed from: t, reason: collision with root package name */
    public final Launcher f21651t;

    /* renamed from: u, reason: collision with root package name */
    public final AllAppsContainerView f21652u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f21653v = new Rect();

    /* renamed from: w, reason: collision with root package name */
    public final boolean f21654w;

    /* renamed from: x, reason: collision with root package name */
    public final int f21655x;

    /* renamed from: y, reason: collision with root package name */
    public final int f21656y;

    /* renamed from: z, reason: collision with root package name */
    public final Paint f21657z;

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.recyclerview.widget.GridLayoutManager, com.luutinhit.launcher6.allapps.AllAppsGridAdapter$AppsGridLayoutManager] */
    public C1791f(Launcher launcher, l lVar, AllAppsContainerView allAppsContainerView, Launcher launcher2, AllAppsContainerView allAppsContainerView2) {
        Resources resources = launcher.getResources();
        this.f21645n = launcher;
        this.f21647p = lVar;
        this.f21644E = resources.getString(R.string.all_apps_loading_message);
        P p5 = new P(this);
        ?? r12 = new GridLayoutManager() { // from class: com.luutinhit.launcher6.allapps.AllAppsGridAdapter$AppsGridLayoutManager
            {
                super(1, 0);
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, r0.AbstractC2057L
            public final int K(C2065U c2065u, a0 a0Var) {
                return super.K(c2065u, a0Var) - s1(-1);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
            public final void U(AccessibilityEvent accessibilityEvent) {
                super.U(accessibilityEvent);
                int s12 = s1(-1);
                accessibilityEvent.setFromIndex(accessibilityEvent.getFromIndex() - s12);
                accessibilityEvent.setToIndex(accessibilityEvent.getToIndex() - s12);
                accessibilityEvent.setItemCount(C1791f.this.f21647p.f21672d.size());
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, r0.AbstractC2057L
            public final void X(C2065U c2065u, a0 a0Var, View view, g gVar) {
                f fVar;
                int i6 = RecyclerView.S(view).f23686p;
                if (i6 == 1 || i6 == 2) {
                    super.X(c2065u, a0Var, view, gVar);
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = gVar.f2382a.getCollectionItemInfo();
                    if (collectionItemInfo != null) {
                        fVar = new f(14, collectionItemInfo);
                    } else {
                        fVar = null;
                    }
                    if (fVar != null) {
                        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) fVar.f2873l;
                        gVar.j(f.z(collectionItemInfo2.getRowIndex() - s1(i6), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), collectionItemInfo2.isHeading(), collectionItemInfo2.isSelected()));
                    }
                }
            }

            public final int s1(int i6) {
                C1791f c1791f = C1791f.this;
                c1791f.f21647p.getClass();
                ArrayList arrayList = c1791f.f21647p.f21674h;
                if (arrayList == null || arrayList.size() <= 0 || i6 == 2 || i6 != 1) {
                    return 1;
                }
                return 2;
            }
        };
        this.f21648q = r12;
        r12.f6374K = p5;
        this.f21649r = new C1789d(this);
        this.f21646o = LayoutInflater.from(launcher);
        this.f21650s = allAppsContainerView;
        this.f21651t = launcher2;
        this.f21652u = allAppsContainerView2;
        this.f21655x = resources.getDimensionPixelSize(R.dimen.all_apps_grid_view_start_margin);
        this.f21656y = resources.getDimensionPixelSize(R.dimen.all_apps_grid_section_y_offset);
        this.f21654w = f3.z(resources);
        Paint paint = new Paint(1);
        this.f21657z = paint;
        paint.setTextSize(resources.getDimensionPixelSize(R.dimen.all_apps_grid_section_text_size));
        paint.setColor(resources.getColor(R.color.all_apps_grid_section_text_color));
        Paint paint2 = new Paint(1);
        this.f21640A = paint2;
        paint2.setStrokeWidth(Math.round(TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics())));
        paint2.setColor(503316480);
        this.f21641B = (resources.getDimensionPixelSize(R.dimen.all_apps_icon_top_bottom_padding) + (-resources.getDimensionPixelSize(R.dimen.all_apps_prediction_icon_bottom_padding))) / 2;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f21647p.e.size();
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        return ((C1793h) this.f21647p.e.get(i6)).f21659b;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        C1790e c1790e = (C1790e) e0Var;
        int i7 = c1790e.f23686p;
        KeyEvent.Callback callback = c1790e.f21639E;
        l lVar = this.f21647p;
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 == 5) {
                        ((TextView) callback).setVisibility(8);
                    }
                } else {
                    TextView textView = (TextView) callback;
                    textView.setText(this.f21644E);
                    lVar.getClass();
                    textView.setGravity(8388627);
                }
            } else {
                BubbleTextView bubbleTextView = (BubbleTextView) callback;
                bubbleTextView.k0(((C1793h) lVar.e.get(i6)).g);
                bubbleTextView.setAccessibilityDelegate(T1.b().f17369f);
            }
        } else {
            BubbleTextView bubbleTextView2 = (BubbleTextView) callback;
            bubbleTextView2.k0(((C1793h) lVar.e.get(i6)).g);
            bubbleTextView2.setAccessibilityDelegate(T1.b().f17369f);
        }
        C1787b c1787b = this.f21643D;
        if (c1787b != null) {
            if ((c1787b.f21628d != null || c1787b.e != null) && (callback instanceof InterfaceC1631o)) {
                InterfaceC1631o interfaceC1631o = (InterfaceC1631o) callback;
                c1787b.b(interfaceC1631o, c1790e.q(), false);
                c1787b.f21630h.add(interfaceC1631o);
            }
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        if (i6 != 0) {
            AllAppsContainerView allAppsContainerView = this.f21652u;
            Launcher launcher = this.f21651t;
            AllAppsContainerView allAppsContainerView2 = this.f21650s;
            LayoutInflater layoutInflater = this.f21646o;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 == 5) {
                                View inflate = layoutInflater.inflate(R.layout.all_apps_search_market, viewGroup, false);
                                inflate.setOnClickListener(new ViewOnClickListenerC1788c(this));
                                return new C1790e(inflate);
                            }
                            throw new RuntimeException("Unexpected view type");
                        }
                        return new C1790e(layoutInflater.inflate(R.layout.all_apps_search_market_divider, viewGroup, false));
                    }
                    return new C1790e(layoutInflater.inflate(R.layout.all_apps_empty_search, viewGroup, false));
                }
                BubbleTextView bubbleTextView = (BubbleTextView) layoutInflater.inflate(R.layout.all_apps_prediction_bar_icon, viewGroup, false);
                bubbleTextView.setOnTouchListener(allAppsContainerView2);
                bubbleTextView.setOnClickListener(launcher);
                bubbleTextView.setOnLongClickListener(allAppsContainerView);
                bubbleTextView.setLongPressTimeout(ViewConfiguration.getLongPressTimeout());
                bubbleTextView.setFocusable(true);
                return new C1790e(bubbleTextView);
            }
            BubbleTextView bubbleTextView2 = (BubbleTextView) layoutInflater.inflate(R.layout.all_apps_icon, viewGroup, false);
            bubbleTextView2.setOnTouchListener(allAppsContainerView2);
            bubbleTextView2.setOnClickListener(launcher);
            bubbleTextView2.setOnLongClickListener(allAppsContainerView);
            bubbleTextView2.setLongPressTimeout(ViewConfiguration.getLongPressTimeout());
            bubbleTextView2.setFocusable(true);
            return new C1790e(bubbleTextView2);
        }
        return new C1790e(new View(viewGroup.getContext()));
    }

    @Override // r0.AbstractC2049D
    public final /* bridge */ /* synthetic */ boolean n(e0 e0Var) {
        return true;
    }
}
