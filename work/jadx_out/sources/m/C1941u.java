package m;

import O.AbstractC0070c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import l.C1875b;

/* renamed from: m.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1941u extends ViewGroup {

    /* renamed from: k, reason: collision with root package name */
    public final C1937s f22627k;

    /* renamed from: l, reason: collision with root package name */
    public final ViewOnClickListenerC1939t f22628l;

    /* renamed from: m, reason: collision with root package name */
    public final View f22629m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f22630n;

    /* renamed from: o, reason: collision with root package name */
    public final FrameLayout f22631o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f22632p;

    /* renamed from: q, reason: collision with root package name */
    public final FrameLayout f22633q;

    /* renamed from: r, reason: collision with root package name */
    public final int f22634r;

    /* renamed from: s, reason: collision with root package name */
    public AbstractC0070c f22635s;

    /* renamed from: t, reason: collision with root package name */
    public final C1934q f22636t;

    /* renamed from: u, reason: collision with root package name */
    public final K2.a f22637u;

    /* renamed from: v, reason: collision with root package name */
    public C1923k0 f22638v;

    /* renamed from: w, reason: collision with root package name */
    public PopupWindow.OnDismissListener f22639w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f22640x;

    /* renamed from: y, reason: collision with root package name */
    public int f22641y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22642z;

    public C1941u(Context context) {
        super(context, null, 0);
        this.f22636t = new C1934q(this, 0);
        this.f22637u = new K2.a(3, this);
        this.f22641y = 4;
        int[] iArr = AbstractC1735a.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, 0, 0);
        O.S.o(this, context, iArr, null, obtainStyledAttributes, 0);
        this.f22641y = obtainStyledAttributes.getInt(1, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        ViewOnClickListenerC1939t viewOnClickListenerC1939t = new ViewOnClickListenerC1939t(this);
        this.f22628l = viewOnClickListenerC1939t;
        View findViewById = findViewById(R.id.activity_chooser_view_content);
        this.f22629m = findViewById;
        this.f22630n = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.default_activity_button);
        this.f22633q = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC1939t);
        frameLayout.setOnLongClickListener(viewOnClickListenerC1939t);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.expand_activities_button);
        frameLayout2.setOnClickListener(viewOnClickListenerC1939t);
        frameLayout2.setAccessibilityDelegate(new View.AccessibilityDelegate());
        frameLayout2.setOnTouchListener(new C1875b(this, frameLayout2, 2));
        this.f22631o = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(R.id.image);
        this.f22632p = imageView;
        imageView.setImageDrawable(drawable);
        C1937s c1937s = new C1937s(this);
        this.f22627k = c1937s;
        c1937s.registerDataSetObserver(new C1934q(this, 1));
        Resources resources = context.getResources();
        this.f22634r = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }

    public final void a() {
        if (b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f22637u);
            }
        }
    }

    public final boolean b() {
        return getListPopupWindow().f22564I.isShowing();
    }

    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int, boolean] */
    public final void c(int i6) {
        ?? r12;
        C1937s c1937s = this.f22627k;
        if (c1937s.f22614k != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f22637u);
            if (this.f22633q.getVisibility() == 0) {
                r12 = 1;
            } else {
                r12 = 0;
            }
            int e = c1937s.f22614k.e();
            if (i6 != Integer.MAX_VALUE && e > i6 + r12) {
                if (!c1937s.f22618o) {
                    c1937s.f22618o = true;
                    c1937s.notifyDataSetChanged();
                }
                int i7 = i6 - 1;
                if (c1937s.f22615l != i7) {
                    c1937s.f22615l = i7;
                    c1937s.notifyDataSetChanged();
                }
            } else {
                if (c1937s.f22618o) {
                    c1937s.f22618o = false;
                    c1937s.notifyDataSetChanged();
                }
                if (c1937s.f22615l != i6) {
                    c1937s.f22615l = i6;
                    c1937s.notifyDataSetChanged();
                }
            }
            C1923k0 listPopupWindow = getListPopupWindow();
            if (!listPopupWindow.f22564I.isShowing()) {
                if (!this.f22640x && r12 != 0) {
                    if (c1937s.f22616m || c1937s.f22617n) {
                        c1937s.f22616m = false;
                        c1937s.f22617n = false;
                        c1937s.notifyDataSetChanged();
                    }
                } else if (!c1937s.f22616m || c1937s.f22617n != r12) {
                    c1937s.f22616m = true;
                    c1937s.f22617n = r12;
                    c1937s.notifyDataSetChanged();
                }
                int i8 = c1937s.f22615l;
                c1937s.f22615l = Integer.MAX_VALUE;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                int count = c1937s.getCount();
                View view = null;
                int i9 = 0;
                for (int i10 = 0; i10 < count; i10++) {
                    view = c1937s.getView(i10, view, null);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i9 = Math.max(i9, view.getMeasuredWidth());
                }
                c1937s.f22615l = i8;
                listPopupWindow.r(Math.min(i9, this.f22634r));
                listPopupWindow.c();
                AbstractC0070c abstractC0070c = this.f22635s;
                if (abstractC0070c != null) {
                    abstractC0070c.i(true);
                }
                listPopupWindow.f22567m.setContentDescription(getContext().getString(R.string.abc_activitychooserview_choose_application));
                listPopupWindow.f22567m.setSelector(new ColorDrawable(0));
                return;
            }
            return;
        }
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    public C1932p getDataModel() {
        return this.f22627k.f22614k;
    }

    public C1923k0 getListPopupWindow() {
        if (this.f22638v == null) {
            C1923k0 c1923k0 = new C1923k0(getContext());
            this.f22638v = c1923k0;
            c1923k0.o(this.f22627k);
            C1923k0 c1923k02 = this.f22638v;
            c1923k02.f22579y = this;
            c1923k02.f22563H = true;
            c1923k02.f22564I.setFocusable(true);
            C1923k0 c1923k03 = this.f22638v;
            ViewOnClickListenerC1939t viewOnClickListenerC1939t = this.f22628l;
            c1923k03.f22580z = viewOnClickListenerC1939t;
            c1923k03.f22564I.setOnDismissListener(viewOnClickListenerC1939t);
        }
        return this.f22638v;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1932p c1932p = this.f22627k.f22614k;
        if (c1932p != null) {
            c1932p.registerObserver(this.f22636t);
        }
        this.f22642z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1932p c1932p = this.f22627k.f22614k;
        if (c1932p != null) {
            c1932p.unregisterObserver(this.f22636t);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f22637u);
        }
        if (b()) {
            a();
        }
        this.f22642z = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f22629m.layout(0, 0, i8 - i6, i9 - i7);
        if (!b()) {
            a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        if (this.f22633q.getVisibility() != 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7), 1073741824);
        }
        View view = this.f22629m;
        measureChild(view, i6, i7);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(C1932p c1932p) {
        C1937s c1937s = this.f22627k;
        C1941u c1941u = c1937s.f22619p;
        C1932p c1932p2 = c1941u.f22627k.f22614k;
        C1934q c1934q = c1941u.f22636t;
        if (c1932p2 != null && c1941u.isShown()) {
            c1932p2.unregisterObserver(c1934q);
        }
        c1937s.f22614k = c1932p;
        if (c1932p != null && c1941u.isShown()) {
            c1932p.registerObserver(c1934q);
        }
        c1937s.notifyDataSetChanged();
        if (b()) {
            a();
            if (!b() && this.f22642z) {
                this.f22640x = false;
                c(this.f22641y);
            }
        }
    }

    public void setExpandActivityOverflowButtonContentDescription(int i6) {
        this.f22632p.setContentDescription(getContext().getString(i6));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f22632p.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i6) {
        this.f22641y = i6;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f22639w = onDismissListener;
    }

    public void setProvider(AbstractC0070c abstractC0070c) {
        this.f22635s = abstractC0070c;
    }

    public void setDefaultActionButtonContentDescription(int i6) {
    }
}
