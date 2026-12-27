package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4890a;

    /* renamed from: b, reason: collision with root package name */
    public final h f4891b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f4892c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f4893d;
    public AlertController$RecycleListView e;

    /* renamed from: f, reason: collision with root package name */
    public View f4894f;

    /* renamed from: h, reason: collision with root package name */
    public Button f4895h;

    /* renamed from: i, reason: collision with root package name */
    public Button f4896i;

    /* renamed from: j, reason: collision with root package name */
    public Button f4897j;

    /* renamed from: k, reason: collision with root package name */
    public NestedScrollView f4898k;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f4899l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f4900m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f4901n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f4902o;

    /* renamed from: p, reason: collision with root package name */
    public View f4903p;

    /* renamed from: q, reason: collision with root package name */
    public ListAdapter f4904q;

    /* renamed from: s, reason: collision with root package name */
    public final int f4906s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4907t;

    /* renamed from: u, reason: collision with root package name */
    public final int f4908u;

    /* renamed from: v, reason: collision with root package name */
    public final int f4909v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f4910w;

    /* renamed from: x, reason: collision with root package name */
    public final e f4911x;
    public boolean g = false;

    /* renamed from: r, reason: collision with root package name */
    public int f4905r = -1;

    /* renamed from: y, reason: collision with root package name */
    public final ViewOnClickListenerC0174a f4912y = new ViewOnClickListenerC0174a(this);

    public g(Context context, h hVar, Window window) {
        this.f4890a = context;
        this.f4891b = hVar;
        this.f4892c = window;
        e eVar = new e();
        eVar.f4889b = new WeakReference(hVar);
        this.f4911x = eVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1735a.f21332f, R.attr.alertDialogStyle, 0);
        this.f4906s = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f4907t = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f4908u = obtainStyledAttributes.getResourceId(7, 0);
        this.f4909v = obtainStyledAttributes.getResourceId(3, 0);
        this.f4910w = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        hVar.a().f(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        int i6;
        int i7 = 4;
        if (view2 != null) {
            if (view.canScrollVertically(-1)) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            view2.setVisibility(i6);
        }
        if (view3 != null) {
            if (view.canScrollVertically(1)) {
                i7 = 0;
            }
            view3.setVisibility(i7);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
