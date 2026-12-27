package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Oj {

    /* renamed from: k, reason: collision with root package name */
    public static final ImageView.ScaleType f9624k = ImageView.ScaleType.CENTER_INSIDE;

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f9625a;

    /* renamed from: b, reason: collision with root package name */
    public final Iq f9626b;

    /* renamed from: c, reason: collision with root package name */
    public final Ij f9627c;

    /* renamed from: d, reason: collision with root package name */
    public final Gj f9628d;
    public final Uj e;

    /* renamed from: f, reason: collision with root package name */
    public final Xj f9629f;
    public final Executor g;

    /* renamed from: h, reason: collision with root package name */
    public final Wv f9630h;

    /* renamed from: i, reason: collision with root package name */
    public final C1119q8 f9631i;

    /* renamed from: j, reason: collision with root package name */
    public final Ej f9632j;

    public Oj(com.google.android.gms.ads.internal.util.H h6, Iq iq, Ij ij, Gj gj, Uj uj, Xj xj, Executor executor, Wv wv, Ej ej) {
        this.f9625a = h6;
        this.f9626b = iq;
        this.f9631i = iq.f8780i;
        this.f9627c = ij;
        this.f9628d = gj;
        this.e = uj;
        this.f9629f = xj;
        this.g = executor;
        this.f9630h = wv;
        this.f9632j = ej;
    }

    public static void b(RelativeLayout.LayoutParams layoutParams, int i6) {
        if (i6 != 0) {
            if (i6 != 2) {
                if (i6 != 3) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    return;
                } else {
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    return;
                }
            }
            layoutParams.addRule(12);
            layoutParams.addRule(11);
            return;
        }
        layoutParams.addRule(10);
        layoutParams.addRule(9);
    }

    public final void a(Yj yj) {
        if (yj != null) {
            Context context = yj.c().getContext();
            if (c2.a.k0(context, this.f9627c.f8742a)) {
                if (!(context instanceof Activity)) {
                    E1.k.d("Activity context is needed for policy validator.");
                    return;
                }
                Xj xj = this.f9629f;
                if (xj != null && yj.g() != null) {
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.addView(xj.a(yj.g(), windowManager), c2.a.e0());
                    } catch (C0336Ne unused) {
                        com.google.android.gms.ads.internal.util.E.l();
                    }
                }
            }
        }
    }

    public final boolean c(ViewGroup viewGroup, boolean z5) {
        View view;
        View view2;
        FrameLayout.LayoutParams layoutParams;
        if (z5) {
            view2 = this.f9628d.G();
        } else {
            Gj gj = this.f9628d;
            synchronized (gj) {
                view = gj.f8451p;
            }
            view2 = view;
        }
        if (view2 == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view2.getParent() instanceof ViewGroup) {
            ((ViewGroup) view2.getParent()).removeView(view2);
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14689w3)).booleanValue()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        }
        viewGroup.addView(view2, layoutParams);
        return true;
    }
}
