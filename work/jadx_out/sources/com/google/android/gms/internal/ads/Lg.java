package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Lg extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: k, reason: collision with root package name */
    public final Context f9212k;

    /* renamed from: l, reason: collision with root package name */
    public View f9213l;

    public Lg(Context context) {
        super(context);
        this.f9212k = context;
    }

    public static Lg a(Context context, View view, C1539zq c1539zq) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        DisplayMetrics displayMetrics;
        Lg lg = new Lg(context);
        List list = c1539zq.f15980u;
        boolean isEmpty = list.isEmpty();
        Context context2 = lg.f9212k;
        if (!isEmpty && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            float f6 = ((Aq) list.get(0)).f7241a;
            float f7 = displayMetrics.density;
            lg.setLayoutParams(new FrameLayout.LayoutParams((int) (f6 * f7), (int) (r5.f7242b * f7)));
        }
        lg.f9213l = view;
        lg.addView(view);
        C0515ca c0515ca = A1.r.f67A.f91z;
        ViewTreeObserverOnScrollChangedListenerC0305Id viewTreeObserverOnScrollChangedListenerC0305Id = new ViewTreeObserverOnScrollChangedListenerC0305Id(lg, lg);
        View view2 = (View) ((WeakReference) viewTreeObserverOnScrollChangedListenerC0305Id.f15282k).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            viewTreeObserverOnScrollChangedListenerC0305Id.i1(viewTreeObserver);
        }
        ViewTreeObserverOnGlobalLayoutListenerC0299Hd viewTreeObserverOnGlobalLayoutListenerC0299Hd = new ViewTreeObserverOnGlobalLayoutListenerC0299Hd(lg, lg);
        View view3 = (View) ((WeakReference) viewTreeObserverOnGlobalLayoutListenerC0299Hd.f15282k).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            viewTreeObserverOnGlobalLayoutListenerC0299Hd.i1(viewTreeObserver3);
        }
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        JSONObject jSONObject = c1539zq.f15955h0;
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        if (optJSONObject != null) {
            lg.b(optJSONObject, relativeLayout, 10);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("footer");
        if (optJSONObject2 != null) {
            lg.b(optJSONObject2, relativeLayout, 12);
        }
        lg.addView(relativeLayout);
        return lg;
    }

    public final void b(JSONObject jSONObject, RelativeLayout relativeLayout, int i6) {
        Context context = this.f9212k;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double optDouble = jSONObject.optDouble("padding", 0.0d);
        C0035p c0035p = C0035p.f435f;
        E1.f fVar = c0035p.f436a;
        int n2 = E1.f.n(context, (int) optDouble);
        textView.setPadding(0, n2, 0, n2);
        double optDouble2 = jSONObject.optDouble("height", 15.0d);
        E1.f fVar2 = c0035p.f436a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, E1.f.n(context, (int) optDouble2));
        layoutParams.addRule(i6);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        getLocationInWindow(new int[2]);
        this.f9213l.setY(-r0[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        getLocationInWindow(new int[2]);
        this.f9213l.setY(-r0[1]);
    }
}
