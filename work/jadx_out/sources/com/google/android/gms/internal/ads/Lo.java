package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Lo implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9239a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f9240b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f9241c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9242d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f9243f;

    public Lo(Wv wv, C0250Ad c0250Ad, Context context, Iq iq, FrameLayout frameLayout) {
        this.f9242d = wv;
        this.f9240b = c0250Ad;
        this.f9241c = context;
        this.e = iq;
        this.f9243f = frameLayout;
    }

    public ArrayList a() {
        int i6;
        ArrayList arrayList = new ArrayList();
        View view = (ViewGroup) this.f9243f;
        while (view != null) {
            Object parent = view.getParent();
            if (parent == null) {
                break;
            }
            if (parent instanceof ViewGroup) {
                i6 = ((ViewGroup) parent).indexOfChild(view);
            } else {
                i6 = -1;
            }
            Bundle bundle = new Bundle();
            bundle.putString("type", parent.getClass().getName());
            bundle.putInt("index_of_child", i6);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f9239a) {
            case 0:
                return 3;
            default:
                return 11;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        r2.l h6;
        switch (this.f9239a) {
            case 0:
                AbstractC1293u7.a(this.f9241c);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ca)).booleanValue()) {
                    final int i6 = 0;
                    return this.f9240b.c(new Callable(this) { // from class: com.google.android.gms.internal.ads.Ko

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ Lo f9106l;

                        {
                            this.f9106l = this;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            switch (i6) {
                                case 0:
                                    Lo lo = this.f9106l;
                                    Iq iq = (Iq) lo.e;
                                    return new Mo(lo.f9241c, iq.e, lo.a(), 0);
                                default:
                                    Lo lo2 = this.f9106l;
                                    Iq iq2 = (Iq) lo2.e;
                                    return new Mo(lo2.f9241c, iq2.e, lo2.a(), 0);
                            }
                        }
                    });
                }
                final int i7 = 1;
                return ((C0250Ad) ((Wv) this.f9242d)).c(new Callable(this) { // from class: com.google.android.gms.internal.ads.Ko

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ Lo f9106l;

                    {
                        this.f9106l = this;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        switch (i7) {
                            case 0:
                                Lo lo = this.f9106l;
                                Iq iq = (Iq) lo.e;
                                return new Mo(lo.f9241c, iq.e, lo.a(), 0);
                            default:
                                Lo lo2 = this.f9106l;
                                Iq iq2 = (Iq) lo2.e;
                                return new Mo(lo2.f9241c, iq2.e, lo2.a(), 0);
                        }
                    }
                });
            default:
                C1161r7 c1161r7 = AbstractC1293u7.f14688w2;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f14419B2)).booleanValue()) {
                        if (!((Boolean) rVar.f444c.a(AbstractC1293u7.x2)).booleanValue()) {
                            return At.X(K.k(((g2.g) this.e).h()), new C1375w1(11), AbstractC0257Bd.f7313f);
                        }
                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14413A2)).booleanValue()) {
                            AbstractC0821jb.k(this.f9241c, false);
                            synchronized (AbstractC0821jb.f12642H) {
                                h6 = AbstractC0821jb.f12640F;
                            }
                        } else {
                            h6 = ((g2.g) this.e).h();
                        }
                        if (h6 == null) {
                            return At.Q(new C0573dp(null, -1, 0));
                        }
                        W2.a Z5 = At.Z(K.k(h6), new C0373Tf(18), AbstractC0257Bd.f7313f);
                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14699y2)).booleanValue()) {
                            Z5 = At.a0(Z5, ((Long) rVar.f444c.a(AbstractC1293u7.f14705z2)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f9243f);
                        }
                        return At.I(Z5, Exception.class, new C0822jc(5, this), this.f9240b);
                    }
                }
                return At.Q(new C0573dp(null, -1, 0));
        }
    }

    public Lo(Context context, C1394wd c1394wd, ScheduledExecutorService scheduledExecutorService, C0250Ad c0250Ad) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14413A2)).booleanValue()) {
            this.e = new g2.g(context, 0);
        }
        this.f9241c = context;
        this.f9242d = c1394wd;
        this.f9243f = scheduledExecutorService;
        this.f9240b = c0250Ad;
    }
}
