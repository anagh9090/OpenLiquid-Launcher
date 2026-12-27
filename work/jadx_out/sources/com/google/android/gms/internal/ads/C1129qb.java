package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;
import r.C2040f;

/* renamed from: com.google.android.gms.internal.ads.qb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1129qb extends C0339Ob {

    /* renamed from: A, reason: collision with root package name */
    public ImageView f13813A;

    /* renamed from: B, reason: collision with root package name */
    public LinearLayout f13814B;

    /* renamed from: C, reason: collision with root package name */
    public final Yi f13815C;

    /* renamed from: D, reason: collision with root package name */
    public PopupWindow f13816D;

    /* renamed from: E, reason: collision with root package name */
    public RelativeLayout f13817E;

    /* renamed from: F, reason: collision with root package name */
    public ViewGroup f13818F;

    /* renamed from: o, reason: collision with root package name */
    public String f13819o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13820p;

    /* renamed from: q, reason: collision with root package name */
    public int f13821q;

    /* renamed from: r, reason: collision with root package name */
    public int f13822r;

    /* renamed from: s, reason: collision with root package name */
    public int f13823s;

    /* renamed from: t, reason: collision with root package name */
    public int f13824t;

    /* renamed from: u, reason: collision with root package name */
    public int f13825u;

    /* renamed from: v, reason: collision with root package name */
    public int f13826v;

    /* renamed from: w, reason: collision with root package name */
    public final Object f13827w;

    /* renamed from: x, reason: collision with root package name */
    public final C0354Qe f13828x;

    /* renamed from: y, reason: collision with root package name */
    public final Activity f13829y;

    /* renamed from: z, reason: collision with root package name */
    public I2.F f13830z;

    static {
        C2040f c2040f = new C2040f(7);
        Collections.addAll(c2040f, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        Collections.unmodifiableSet(c2040f);
    }

    public C1129qb(C0354Qe c0354Qe, Yi yi) {
        super(8, c0354Qe, "resize");
        this.f13819o = "top-right";
        this.f13820p = true;
        this.f13821q = 0;
        this.f13822r = 0;
        this.f13823s = -1;
        this.f13824t = 0;
        this.f13825u = 0;
        this.f13826v = -1;
        this.f13827w = new Object();
        this.f13828x = c0354Qe;
        this.f13829y = c0354Qe.d();
        this.f13815C = yi;
    }

    public final void t(boolean z5) {
        synchronized (this.f13827w) {
            try {
                if (this.f13816D != null) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.R9)).booleanValue() && Looper.getMainLooper().getThread() != Thread.currentThread()) {
                        AbstractC0257Bd.e.a(new A1.g(this, z5, 4));
                    } else {
                        u(z5);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(boolean z5) {
        this.f13816D.dismiss();
        RelativeLayout relativeLayout = this.f13817E;
        C0354Qe c0354Qe = this.f13828x;
        relativeLayout.removeView(c0354Qe);
        ViewGroup viewGroup = this.f13818F;
        if (viewGroup != null) {
            viewGroup.removeView(this.f13813A);
            this.f13818F.addView(c0354Qe);
            c0354Qe.P0(this.f13830z);
        }
        if (z5) {
            s("default");
            Yi yi = this.f13815C;
            if (yi != null) {
                ((Qk) yi.f11062l).f9860c.g1(new Rh(0));
            }
        }
        this.f13816D = null;
        this.f13817E = null;
        this.f13818F = null;
        this.f13814B = null;
    }
}
