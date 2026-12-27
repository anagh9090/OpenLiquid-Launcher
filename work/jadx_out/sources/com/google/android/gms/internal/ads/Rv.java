package com.google.android.gms.internal.ads;

import B1.C0035p;
import O.C0083p;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b1.C0217d;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import d2.InterfaceC1722a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y1.C2250b;

/* loaded from: classes.dex */
public final class Rv implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10032k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f10033l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f10034m;

    public /* synthetic */ Rv(int i6, Object obj, Object obj2) {
        this.f10032k = i6;
        this.f10033l = obj;
        this.f10034m = obj2;
    }

    private final void a() {
        C1066p c1066p = (C1066p) this.f10033l;
        KC kc = (KC) this.f10034m;
        c1066p.getClass();
        synchronized (kc) {
        }
        int i6 = AbstractC1230sp.f14158a;
        HD hd = c1066p.f13486b.f10780k.f11141A;
        DD j6 = hd.j((C1389wF) hd.f8550n.f12242o);
        hd.i(j6, 1020, new C1103pt(j6, kc, 13));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0074, code lost:
    
        if (r1 == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        N5 n5 = (N5) this.f10034m;
        View view = (View) this.f10033l;
        try {
            J5 j52 = new J5(n5.f9428p, n5.f9429q, n5.f9430r, n5.f9431s, n5.f9432t, n5.f9433u, n5.f9434v, n5.f9437y);
            Application i6 = A1.r.f67A.f72f.i();
            if (i6 != null && !TextUtils.isEmpty(n5.f9435w)) {
                String str = (String) view.getTag(i6.getResources().getIdentifier((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14489O), "id", i6.getPackageName()));
                if (str != null && str.equals(n5.f9435w)) {
                    return;
                }
            }
            C0083p b2 = n5.b(view, j52);
            j52.c();
            if (b2.f2280a != 0 || b2.f2281b != 0) {
                int i7 = b2.f2281b;
                if (i7 == 0) {
                    if (j52.f8841k == 0) {
                        return;
                    }
                }
                O3 o32 = n5.f9426n;
                synchronized (o32.f9555m) {
                    try {
                        if (((LinkedList) o32.f9556n).contains(j52)) {
                            return;
                        }
                        n5.f9426n.h(j52);
                    } finally {
                    }
                }
            }
        } catch (Exception e) {
            E1.k.f();
            A1.r.f67A.g.i("ContentFetchTask.fetchContent", e);
        }
    }

    private final void c() {
        IInterface abstractC1379w5;
        Context context = (Context) this.f10033l;
        AbstractC1293u7.a(context);
        C1161r7 c1161r7 = AbstractC1293u7.f14636n0;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("measurementEnabled", ((Boolean) rVar.f444c.a(AbstractC1293u7.f14571c0)).booleanValue());
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14614j0)).booleanValue()) {
            bundle.putString("ad_storage", "denied");
            bundle.putString("analytics_storage", "denied");
        }
        String str = (String) this.f10034m;
        W1.w.e(context);
        if (k2.r.f22047i == null) {
            synchronized (k2.r.class) {
                try {
                    if (k2.r.f22047i == null) {
                        k2.r.f22047i = new k2.r(context, str, bundle);
                    }
                } finally {
                }
            }
        }
        androidx.media.j jVar = k2.r.f22047i.f22051d;
        try {
            try {
                IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.measurement.DynamiteMeasurementManager");
                int i6 = AbstractBinderC0564df.f11863k;
                if (b2 == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
                    if (queryLocalInterface instanceof InterfaceC0607ef) {
                        abstractC1379w5 = (InterfaceC0607ef) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.measurement.IMeasurementManager", 0);
                    }
                }
                d2.b bVar = new d2.b(context);
                C9 c9 = new C9(jVar);
                C0520cf c0520cf = (C0520cf) abstractC1379w5;
                Parcel Q5 = c0520cf.Q();
                AbstractC1467y5.e(Q5, bVar);
                AbstractC1467y5.e(Q5, c9);
                c0520cf.s2(Q5, 2);
            } catch (Exception e) {
                throw new Exception(e);
            }
        } catch (E1.l e4) {
            e = e4;
            E1.k.i("#007 Could not call remote method.", e);
        } catch (RemoteException e6) {
            e = e6;
            E1.k.i("#007 Could not call remote method.", e);
        } catch (NullPointerException e7) {
            e = e7;
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    private final void d() {
        C0364Sc c0364Sc = (C0364Sc) this.f10033l;
        Bitmap bitmap = (Bitmap) this.f10034m;
        c0364Sc.getClass();
        C1208sA c1208sA = AbstractC1296uA.f14710l;
        C1252tA c1252tA = new C1252tA();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, c1252tA);
        synchronized (c0364Sc.f10144h) {
            IB ib = c0364Sc.f10139a;
            C0510cC x2 = C0597eC.x();
            AbstractC1296uA a6 = c1252tA.a();
            x2.e();
            C0597eC.z((C0597eC) x2.f8546l, a6);
            x2.e();
            C0597eC.y((C0597eC) x2.f8546l);
            x2.e();
            C0597eC.A((C0597eC) x2.f8546l);
            C0597eC c0597eC = (C0597eC) x2.b();
            ib.e();
            C0903lC.H((C0903lC) ib.f8546l, c0597eC);
        }
    }

    private final void e() {
        C0348Pe c0348Pe = new C0348Pe((C0354Qe) this.f10033l);
        C0485bn c0485bn = (C0485bn) this.f10034m;
        synchronized (c0485bn) {
            C0431ad c0431ad = c0485bn.e;
            if (c0431ad != null && c0485bn.f11507d != null) {
                A1.r.f67A.f87v.getClass();
                Si.o(new Ym(2, c0431ad, c0348Pe));
                c0485bn.e = null;
                c0485bn.f11507d.M(null);
            }
        }
    }

    private final void f() {
        boolean z5;
        Oj oj = (Oj) this.f10033l;
        Gj gj = oj.f9628d;
        if (gj.G() != null) {
            if (((ViewGroup) this.f10034m) != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int D5 = gj.D();
            Iq iq = oj.f9626b;
            com.google.android.gms.ads.internal.util.H h6 = oj.f9625a;
            if (D5 != 2 && gj.D() != 1) {
                if (gj.D() == 6) {
                    h6.j(iq.f8778f, "2", z5);
                    h6.j(iq.f8778f, "1", z5);
                    return;
                }
                return;
            }
            h6.j(iq.f8778f, String.valueOf(gj.D()), z5);
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [android.widget.RelativeLayout, android.view.View, android.view.ViewGroup, com.google.android.gms.internal.ads.n8] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    private final void g() {
        ViewGroup viewGroup;
        View view;
        View view2;
        ViewGroup viewGroup2;
        Context context;
        InterfaceC1382w8 a6;
        Drawable drawable;
        Oj oj = (Oj) this.f10033l;
        Ij ij = oj.f9627c;
        boolean e = ij.e();
        ?? r42 = (AbstractBinderC1423x5) this.f10034m;
        if (e || ij.d()) {
            String[] strArr = {"1098", "3011"};
            for (int i6 = 0; i6 < 2; i6++) {
                View Q5 = r42.Q(strArr[i6]);
                if (Q5 != null && (Q5 instanceof ViewGroup)) {
                    viewGroup = (ViewGroup) Q5;
                    break;
                }
            }
        }
        viewGroup = null;
        Context context2 = r42.c().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        Gj gj = oj.f9628d;
        synchronized (gj) {
            view = gj.f8441d;
        }
        if (view != null) {
            view2 = gj.F();
            C1119q8 c1119q8 = oj.f9631i;
            if (c1119q8 != null && viewGroup == null) {
                Oj.b(layoutParams, c1119q8.f13776o);
                view2.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (!(gj.L() instanceof BinderC0943m8)) {
            view2 = null;
        } else {
            BinderC0943m8 binderC0943m8 = (BinderC0943m8) gj.L();
            if (viewGroup == null) {
                Oj.b(layoutParams, binderC0943m8.f13094r);
                viewGroup = null;
            }
            ?? relativeLayout = new RelativeLayout(context2);
            W1.w.e(binderC0943m8);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(C0987n8.f13229l, null, null));
            shapeDrawable.getPaint().setColor(binderC0943m8.f13090n);
            relativeLayout.setLayoutParams(layoutParams);
            relativeLayout.setBackground(shapeDrawable);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            String str = binderC0943m8.f13087k;
            if (!TextUtils.isEmpty(str)) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                TextView textView = new TextView(context2);
                textView.setLayoutParams(layoutParams3);
                textView.setId(1195835393);
                textView.setTypeface(Typeface.DEFAULT);
                textView.setText(str);
                textView.setTextColor(binderC0943m8.f13091o);
                textView.setTextSize(binderC0943m8.f13092p);
                E1.f fVar = C0035p.f435f.f436a;
                textView.setPadding(E1.f.n(context2, 4), 0, E1.f.k(context2.getResources().getDisplayMetrics(), 4), 0);
                relativeLayout.addView(textView);
                layoutParams2.addRule(1, textView.getId());
            }
            ImageView imageView = new ImageView(context2);
            imageView.setLayoutParams(layoutParams2);
            imageView.setId(1195835394);
            ArrayList arrayList = binderC0943m8.f13088l;
            if (arrayList != null && arrayList.size() > 1) {
                relativeLayout.f13230k = new AnimationDrawable();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    try {
                        relativeLayout.f13230k.addFrame((Drawable) d2.b.U2(((BinderC1031o8) obj).c()), binderC0943m8.f13093q);
                    } catch (Exception unused) {
                        E1.k.f();
                    }
                }
                imageView.setBackground(relativeLayout.f13230k);
            } else if (arrayList.size() == 1) {
                try {
                    imageView.setImageDrawable((Drawable) d2.b.U2(((BinderC1031o8) arrayList.get(0)).c()));
                } catch (Exception unused2) {
                    E1.k.f();
                }
            }
            relativeLayout.addView(imageView);
            relativeLayout.setContentDescription((CharSequence) B1.r.f441d.f444c.a(AbstractC1293u7.f14679u3));
            view2 = relativeLayout;
        }
        if (view2 != null) {
            if (view2.getParent() instanceof ViewGroup) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view2);
            } else {
                RelativeLayout relativeLayout2 = new RelativeLayout(r42.c().getContext());
                relativeLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                relativeLayout2.addView(view2);
                FrameLayout g = r42.g();
                if (g != null) {
                    g.addView(relativeLayout2);
                }
            }
            r42.s2(view2, r42.k());
        }
        Iu iu = Nj.f9469z;
        int i8 = iu.f8797n;
        int i9 = 0;
        while (true) {
            if (i9 < i8) {
                View Q6 = r42.Q((String) iu.get(i9));
                i9++;
                if (Q6 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) Q6;
                    break;
                }
            } else {
                viewGroup2 = null;
                break;
            }
        }
        oj.f9630h.execute(new Rv(23, oj, viewGroup2));
        if (viewGroup2 != null) {
            if (oj.c(viewGroup2, true)) {
                if (gj.R() != null) {
                    gj.R().B0(new C1049oj(r42, viewGroup2));
                    return;
                }
                return;
            }
            C1161r7 c1161r7 = AbstractC1293u7.c9;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && oj.c(viewGroup2, false)) {
                if (gj.P() != null) {
                    gj.P().B0(new C1049oj(r42, viewGroup2));
                    return;
                }
                return;
            }
            viewGroup2.removeAllViews();
            View c6 = r42.c();
            if (c6 != null) {
                context = c6.getContext();
            } else {
                context = null;
            }
            if (context != null && (a6 = oj.f9632j.a()) != null) {
                try {
                    InterfaceC1722a d6 = a6.d();
                    if (d6 != null && (drawable = (Drawable) d2.b.U2(d6)) != null) {
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageDrawable(drawable);
                        InterfaceC1722a i10 = r42.i();
                        if (i10 != null) {
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.A5)).booleanValue()) {
                                imageView2.setScaleType((ImageView.ScaleType) d2.b.U2(i10));
                                imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                viewGroup2.addView(imageView2);
                            }
                        }
                        imageView2.setScaleType(Oj.f9624k);
                        imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        viewGroup2.addView(imageView2);
                    }
                } catch (RemoteException unused3) {
                    E1.k.h("Could not get main image drawable");
                }
            }
        }
    }

    private final void h() {
        El el = (El) this.f10033l;
        try {
            ((J9) this.f10034m).I1(el.a());
        } catch (RemoteException unused) {
            E1.k.f();
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.Bv, com.google.android.gms.internal.ads.Kv] */
    private final void i() {
        JSONObject jSONObject;
        El el = (El) ((Cl) this.f10033l).f7545l;
        String str = (String) this.f10034m;
        int i6 = 5;
        InterfaceC1320ur j6 = K.j(el.f7912f, 5);
        j6.d();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                InterfaceC1320ur j7 = K.j(el.f7912f, i6);
                j7.d();
                j7.H(next);
                Object obj = new Object();
                C0264Cd c0264Cd = new C0264Cd();
                W2.a a02 = At.a0(c0264Cd, ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14435E1)).longValue(), TimeUnit.SECONDS, el.f7916k);
                el.f7917l.b(next);
                el.f7920o.B(next);
                A1.r.f67A.f75j.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                a02.a(new Bl(el, obj, c0264Cd, next, elapsedRealtime, j7, 0), el.f7914i);
                arrayList.add(a02);
                Dl dl = new Dl(el, obj, next, elapsedRealtime, j7, c0264Cd);
                JSONObject optJSONObject = jSONObject2.optJSONObject(next);
                ArrayList arrayList2 = new ArrayList();
                if (optJSONObject != null) {
                    try {
                        JSONArray jSONArray = optJSONObject.getJSONArray("data");
                        int i7 = 0;
                        while (i7 < jSONArray.length()) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i7);
                            String optString = jSONObject3.optString("format", "");
                            JSONObject optJSONObject2 = jSONObject3.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    String next2 = keys2.next();
                                    jSONObject = jSONObject2;
                                    try {
                                        bundle.putString(next2, optJSONObject2.optString(next2, ""));
                                        jSONObject2 = jSONObject;
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            JSONObject jSONObject4 = jSONObject2;
                            arrayList2.add(new K9(optString, bundle));
                            i7++;
                            jSONObject2 = jSONObject4;
                        }
                    } catch (JSONException unused2) {
                    }
                }
                jSONObject = jSONObject2;
                el.d(next, 0, "", false);
                try {
                } catch (Kq unused3) {
                }
                try {
                    el.f7915j.execute(new R0.o(el, next, dl, el.f7913h.b(next, new JSONObject()), arrayList2, 3));
                } catch (Kq unused4) {
                    dl = dl;
                    try {
                        dl.G3("Failed to create Adapter.");
                    } catch (RemoteException unused5) {
                        E1.k.f();
                    }
                    jSONObject2 = jSONObject;
                    i6 = 5;
                }
                jSONObject2 = jSONObject;
                i6 = 5;
            }
            AbstractC1191ru m5 = AbstractC1191ru.m(arrayList);
            CallableC0808j5 callableC0808j5 = new CallableC0808j5(3, el, j6);
            Wv wv = el.f7914i;
            ?? bv = new Bv(m5, false, false);
            bv.f9115z = new Jv(bv, callableC0808j5, wv);
            bv.v();
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.E.l();
            el.f7920o.e("MalformedJson");
            C1051ol c1051ol = el.f7917l;
            synchronized (c1051ol) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue()) {
                    HashMap e4 = c1051ol.e();
                    e4.put("action", "aaia");
                    e4.put("aair", "MalformedJson");
                    c1051ol.f13424b.add(e4);
                }
                el.e.c(e);
                A1.r.f67A.g.i("AdapterInitializer.updateAdapterStatus", e);
                RunnableC1540zr runnableC1540zr = el.f7921p;
                j6.f(e);
                j6.g(false);
                runnableC1540zr.b(j6.o());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.concurrent.Future, W2.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable b2;
        C0354Qe c0354Qe;
        MediaPlayer mediaPlayer;
        MediaFormat format;
        Runnable runnable;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i6 = 3;
        IInterface iInterface = null;
        int i7 = 2;
        ?? r42 = 0;
        boolean z5 = false;
        switch (this.f10032k) {
            case 0:
                ?? r02 = (W2.a) this.f10033l;
                boolean z6 = r02 instanceof AbstractC0712gw;
                Qv qv = (Qv) this.f10034m;
                if (z6 && (b2 = ((AbstractC0712gw) r02).b()) != null) {
                    qv.w(b2);
                    return;
                }
                try {
                    qv.mo6l(At.b0(r02));
                    return;
                } catch (ExecutionException e) {
                    qv.w(e.getCause());
                    return;
                } catch (Throwable th) {
                    qv.w(th);
                    return;
                }
            case 1:
                C1066p c1066p = (C1066p) this.f10033l;
                c1066p.getClass();
                int i8 = AbstractC1230sp.f14158a;
                C1140qm c1140qm = c1066p.f13486b.f10780k.f11181v;
                c1140qm.c(25, new C1103pt(10, (C1265tg) this.f10034m));
                c1140qm.b();
                return;
            case 2:
                a();
                return;
            case 3:
                try {
                    ((C1465y3) this.f10034m).f15503l.put((I3) this.f10033l);
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 4:
                b();
                return;
            case 5:
                if (((C0897l6) this.f10034m).isCancelled()) {
                    ((W2.a) this.f10033l).cancel(true);
                    return;
                }
                return;
            case 6:
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14674t4)).booleanValue();
                com.bumptech.glide.manager.w wVar = (com.bumptech.glide.manager.w) this.f10033l;
                Context context = (Context) this.f10034m;
                if (booleanValue) {
                    try {
                        try {
                            IBinder b6 = E1.k.b(context).b("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger");
                            int i9 = A5.f7154k;
                            if (b6 != null) {
                                IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
                                if (queryLocalInterface instanceof B5) {
                                    iInterface = (B5) queryLocalInterface;
                                } else {
                                    iInterface = new AbstractC1379w5(b6, "com.google.android.gms.ads.clearcut.IClearcut", 0);
                                }
                            }
                            wVar.f6888n = iInterface;
                            ((C1511z5) ((B5) wVar.f6888n)).d3(new d2.b(context));
                            wVar.f6887m = true;
                            return;
                        } catch (E1.l | RemoteException | NullPointerException unused2) {
                            E1.k.d("Cannot dynamite load clearcut");
                            return;
                        }
                    } catch (Exception e4) {
                        throw new Exception(e4);
                    }
                }
                return;
            case 7:
                C0690ga c0690ga = (C0690ga) this.f10034m;
                W4.h hVar = (W4.h) this.f10033l;
                hVar.getClass();
                A1.r.f67A.f75j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                try {
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before createJavascriptEngine");
                    V9 v9 = new V9((Context) hVar.f3982c, (E1.a) hVar.e);
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > After createJavascriptEngine");
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before setting new engine loaded listener");
                    v9.f10526k.f9850k.f10198x.f10827r = new C0922lo(9, new C0217d(hVar, arrayList, currentTimeMillis, c0690ga, v9));
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
                    v9.k("/jsLoaded", new Z9(hVar, currentTimeMillis, c0690ga, v9));
                    androidx.media.j jVar = new androidx.media.j(i6, (boolean) r42);
                    C0428aa c0428aa = new C0428aa(hVar, v9, jVar);
                    jVar.f6352l = c0428aa;
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
                    v9.k("/requestReload", c0428aa);
                    String str = (String) hVar.f3983d;
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str)));
                    if (str.endsWith(".js")) {
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before newEngine.loadJavascript");
                        com.google.android.gms.ads.internal.util.E.k("loadJavascript on adWebView from path: ".concat(str));
                        V9.j(new T9(v9, "<!DOCTYPE html><html><head><script src=\"" + str + "\"></script></head><body></body></html>", i6));
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > After newEngine.loadJavascript");
                    } else if (str.startsWith("<html>")) {
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before newEngine.loadHtml");
                        com.google.android.gms.ads.internal.util.E.k("loadHtml on adWebView from html");
                        V9.j(new T9(v9, str, i7));
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > After newEngine.loadHtml");
                    } else {
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
                        com.google.android.gms.ads.internal.util.E.k("loadHtmlWrapper on adWebView from path: ".concat(str));
                        V9.j(new T9(v9, str, r42));
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
                    }
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
                    com.google.android.gms.ads.internal.util.J.f6997l.postDelayed(new X9(hVar, c0690ga, v9, arrayList, currentTimeMillis, 1), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14570c)).intValue());
                    return;
                } catch (Throwable th2) {
                    E1.k.f();
                    C1161r7 c1161r7 = AbstractC1293u7.S6;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        c0690ga.j("SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine", th2);
                        return;
                    } else if (((Boolean) rVar.f444c.a(AbstractC1293u7.U6)).booleanValue()) {
                        A1.r.f67A.g.h("SdkJavascriptFactory.loadJavascriptEngine", th2);
                        c0690ga.i();
                        return;
                    } else {
                        A1.r.f67A.g.i("SdkJavascriptFactory.loadJavascriptEngine", th2);
                        c0690ga.i();
                        return;
                    }
                }
            case 8:
                c();
                return;
            case 9:
                P2.e eVar = A1.r.f67A.f69b;
                P2.e.l(((zzbre) this.f10034m).f16016a, (AdOverlayInfoParcel) this.f10033l, true);
                return;
            case 10:
                ((E1.m) this.f10033l).e((String) this.f10034m);
                return;
            case 11:
                d();
                return;
            case 12:
                C0264Cd c0264Cd = (C0264Cd) this.f10034m;
                try {
                    c0264Cd.b(C2250b.a((Context) this.f10033l));
                    return;
                } catch (T1.g | T1.h | IOException | IllegalStateException e6) {
                    c0264Cd.c(e6);
                    E1.k.f();
                    return;
                }
            case 13:
                boolean booleanValue2 = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
                TextureViewSurfaceTextureListenerC0323Ld textureViewSurfaceTextureListenerC0323Ld = (TextureViewSurfaceTextureListenerC0323Ld) this.f10034m;
                if (booleanValue2 && (c0354Qe = textureViewSurfaceTextureListenerC0323Ld.f9171m) != null && (mediaPlayer = (MediaPlayer) this.f10033l) != null) {
                    try {
                        MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
                        if (trackInfo != null) {
                            HashMap hashMap = new HashMap();
                            while (r42 < trackInfo.length) {
                                MediaPlayer.TrackInfo trackInfo2 = trackInfo[r42];
                                if (trackInfo2 != null) {
                                    int trackType = trackInfo2.getTrackType();
                                    if (trackType != 1) {
                                        if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                                            if (format.containsKey("mime")) {
                                                hashMap.put("audioMime", format.getString("mime"));
                                            }
                                            if (Build.VERSION.SDK_INT >= 30 && format.containsKey("codecs-string")) {
                                                hashMap.put("audioCodec", format.getString("codecs-string"));
                                            }
                                        }
                                    } else {
                                        MediaFormat format2 = trackInfo2.getFormat();
                                        if (format2 != null) {
                                            if (format2.containsKey("frame-rate")) {
                                                try {
                                                    hashMap.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                                } catch (ClassCastException unused3) {
                                                    hashMap.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                                }
                                            }
                                            if (format2.containsKey("bitrate")) {
                                                Integer valueOf = Integer.valueOf(format2.getInteger("bitrate"));
                                                textureViewSurfaceTextureListenerC0323Ld.f9170B = valueOf;
                                                hashMap.put("bitRate", String.valueOf(valueOf));
                                            }
                                            if (format2.containsKey("width") && format2.containsKey("height")) {
                                                hashMap.put("resolution", format2.getInteger("width") + "x" + format2.getInteger("height"));
                                            }
                                            if (format2.containsKey("mime")) {
                                                hashMap.put("videoMime", format2.getString("mime"));
                                            }
                                            if (Build.VERSION.SDK_INT >= 30 && format2.containsKey("codecs-string")) {
                                                hashMap.put("videoCodec", format2.getString("codecs-string"));
                                            }
                                        }
                                    }
                                }
                                r42++;
                            }
                            if (!hashMap.isEmpty()) {
                                c0354Qe.a("onMetadataEvent", hashMap);
                            }
                        }
                    } catch (RuntimeException e7) {
                        A1.r.f67A.g.i("AdMediaPlayerView.reportMetadata", e7);
                    }
                }
                C0347Pd c0347Pd = textureViewSurfaceTextureListenerC0323Ld.f9184z;
                if (c0347Pd != null) {
                    c0347Pd.f();
                    return;
                }
                return;
            case 14:
                AtomicInteger atomicInteger = C0258Be.f7314E;
                ((InterfaceC0306Ie) this.f10033l).a("onGcacheInfoEvent", (HashMap) this.f10034m);
                return;
            case 15:
                e();
                return;
            case 16:
                ((ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.f10033l).U((String) this.f10034m);
                return;
            case 17:
                ((BinderC0378Ue) this.f10033l).f10440k.a("pubVideoCmd", (HashMap) this.f10034m);
                return;
            case 18:
                C0384Ve c0384Ve = (C0384Ve) this.f10033l;
                Uri parse = Uri.parse((String) this.f10034m);
                C0390We c0390We = ((ViewTreeObserverOnGlobalLayoutListenerC0366Se) c0384Ve.f10690b.f9559l).f10198x;
                if (c0390We == null) {
                    E1.k.e("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                    return;
                } else {
                    c0390We.q0(parse);
                    return;
                }
            case 19:
                ((InterfaceC0306Ie) this.f10033l).l("AFMA_updateActiveView", (JSONObject) this.f10034m);
                return;
            case 20:
                ((C1134qg) this.f10033l).f13841k.l("AFMA_updateActiveView", (JSONObject) this.f10034m);
                return;
            case C0898l7.zzm /* 21 */:
                G4 g42 = (G4) this.f10034m;
                AtomicReference atomicReference = (AtomicReference) g42.f8268l;
                Jg jg = (Jg) this.f10033l;
                jg.getClass();
                try {
                    W8 w8 = jg.f8910j;
                    d2.b bVar = new d2.b(g42);
                    U8 u8 = (U8) w8;
                    Parcel Q5 = u8.Q();
                    AbstractC1467y5.e(Q5, bVar);
                    Parcel f0 = u8.f0(Q5, 2);
                    if (f0.readInt() != 0) {
                        z5 = true;
                    }
                    f0.recycle();
                    if (!z5 && (runnable = (Runnable) atomicReference.getAndSet(null)) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                } catch (RemoteException unused4) {
                    Runnable runnable2 = (Runnable) atomicReference.getAndSet(null);
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
            case 22:
                try {
                    ((InterfaceC1531zi) this.f10033l).mo1k(this.f10034m);
                    return;
                } catch (Throwable th3) {
                    A1.r.f67A.g.h("EventEmitter.notify", th3);
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                ((C1007nl) this.f10033l).f13292d.e((String) this.f10034m);
                return;
            case 26:
                El el = (El) this.f10033l;
                el.getClass();
                el.f7914i.execute(new G4(28, (C0264Cd) this.f10034m));
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                Ql ql = (Ql) this.f10033l;
                String str2 = (String) this.f10034m;
                Pl pl = ql.f9876m;
                synchronized (pl) {
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.put("platform", "ANDROID");
                        if (!TextUtils.isEmpty(pl.f9756k)) {
                            jSONObject.put("sdkVersion", "afma-sdk-a-v" + pl.f9756k);
                        }
                        jSONObject.put("internalSdkVersion", pl.f9754i);
                        jSONObject.put("osVersion", Build.VERSION.RELEASE);
                        jSONObject.put("adapters", pl.f9751d.a());
                        C1161r7 c1161r72 = AbstractC1293u7.y8;
                        B1.r rVar2 = B1.r.f441d;
                        if (((Boolean) rVar2.f444c.a(c1161r72)).booleanValue()) {
                            String str3 = A1.r.f67A.g.g;
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("plugin", str3);
                            }
                        }
                        long j6 = pl.f9762q;
                        A1.r rVar3 = A1.r.f67A;
                        rVar3.f75j.getClass();
                        if (j6 < System.currentTimeMillis() / 1000) {
                            pl.f9760o = "{}";
                        }
                        jSONObject.put("networkExtras", pl.f9760o);
                        jSONObject.put("adSlots", pl.h());
                        jSONObject.put("appInfo", pl.e.a());
                        String str4 = rVar3.g.d().y().e;
                        if (!TextUtils.isEmpty(str4)) {
                            jSONObject.put("cld", new JSONObject(str4));
                        }
                        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.o8)).booleanValue() && (jSONObject2 = pl.f9761p) != null) {
                            E1.k.d("Server data: " + jSONObject2.toString());
                            jSONObject.put("serverData", pl.f9761p);
                        }
                        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
                            jSONObject.put("openAction", pl.f9767v);
                            jSONObject.put("gesture", pl.f9763r);
                        }
                        jSONObject.put("isGamRegisteredTestDevice", rVar3.f78m.j());
                        E1.f fVar = C0035p.f435f.f436a;
                        jSONObject.put("isSimulator", E1.f.l());
                        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.A8)).booleanValue()) {
                            jSONObject.put("uiStorage", new JSONObject(pl.f9769x));
                        }
                        if (!TextUtils.isEmpty((CharSequence) rVar2.f444c.a(AbstractC1293u7.C8))) {
                            jSONObject.put("gmaDisk", (JSONObject) pl.f9753h.f12122l);
                        }
                        if (!TextUtils.isEmpty((CharSequence) rVar2.f444c.a(AbstractC1293u7.B8))) {
                            jSONObject.put("userDisk", (JSONObject) pl.g.f12122l);
                        }
                    } catch (JSONException e8) {
                        A1.r.f67A.g.h("Inspector.toJson", e8);
                        E1.k.j(5);
                    } finally {
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        jSONObject.put("redirectUrl", str2);
                    } catch (JSONException unused5) {
                    }
                }
                ql.f9877n.f9850k.r0("window.inspectorInfo", jSONObject.toString());
                return;
        }
    }

    public String toString() {
        switch (this.f10032k) {
            case 0:
                Bt bt = new Bt(Rv.class.getSimpleName());
                C1049oj c1049oj = new C1049oj(29);
                ((C1049oj) bt.f7416d).f13420m = c1049oj;
                bt.f7416d = c1049oj;
                c1049oj.f13419l = (Qv) this.f10034m;
                return bt.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Rv(Oj oj, Yj yj) {
        this.f10032k = 24;
        this.f10033l = oj;
        this.f10034m = (AbstractBinderC1423x5) yj;
    }

    public /* synthetic */ Rv(Object obj, Object obj2, int i6, boolean z5) {
        this.f10032k = i6;
        this.f10033l = obj2;
        this.f10034m = obj;
    }
}
