package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.ig, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783ig implements Eh, Vh, Oh, InterfaceC0005a, Mh, Ni {

    /* renamed from: k, reason: collision with root package name */
    public final Context f12512k;

    /* renamed from: l, reason: collision with root package name */
    public final Wv f12513l;

    /* renamed from: m, reason: collision with root package name */
    public final Executor f12514m;

    /* renamed from: n, reason: collision with root package name */
    public final ScheduledExecutorService f12515n;

    /* renamed from: o, reason: collision with root package name */
    public final Eq f12516o;

    /* renamed from: p, reason: collision with root package name */
    public final C1539zq f12517p;

    /* renamed from: q, reason: collision with root package name */
    public final Mr f12518q;

    /* renamed from: r, reason: collision with root package name */
    public final Lq f12519r;

    /* renamed from: s, reason: collision with root package name */
    public final L4 f12520s;

    /* renamed from: t, reason: collision with root package name */
    public final F7 f12521t;

    /* renamed from: u, reason: collision with root package name */
    public final WeakReference f12522u;

    /* renamed from: v, reason: collision with root package name */
    public final WeakReference f12523v;

    /* renamed from: w, reason: collision with root package name */
    public final Qq f12524w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f12525x;

    /* renamed from: y, reason: collision with root package name */
    public final AtomicBoolean f12526y = new AtomicBoolean();

    public C0783ig(Context context, Wv wv, Executor executor, ScheduledExecutorService scheduledExecutorService, Eq eq, C1539zq c1539zq, Mr mr, Lq lq, View view, InterfaceC0306Ie interfaceC0306Ie, L4 l42, F7 f7, Qq qq) {
        this.f12512k = context;
        this.f12513l = wv;
        this.f12514m = executor;
        this.f12515n = scheduledExecutorService;
        this.f12516o = eq;
        this.f12517p = c1539zq;
        this.f12518q = mr;
        this.f12519r = lq;
        this.f12520s = l42;
        this.f12522u = new WeakReference(view);
        this.f12523v = new WeakReference(interfaceC0306Ie);
        this.f12521t = f7;
        this.f12524w = qq;
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
        C1539zq c1539zq = this.f12517p;
        this.f12519r.a(this.f12518q.a(this.f12516o, c1539zq, c1539zq.f15956i));
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final synchronized void a0() {
        Qq qq;
        try {
            if (this.f12525x) {
                ArrayList arrayList = new ArrayList(e());
                arrayList.addAll(this.f12517p.f15952f);
                this.f12519r.a(this.f12518q.b(this.f12516o, this.f12517p, true, null, null, arrayList));
            } else {
                Lq lq = this.f12519r;
                Mr mr = this.f12518q;
                Eq eq = this.f12516o;
                C1539zq c1539zq = this.f12517p;
                lq.a(mr.a(eq, c1539zq, c1539zq.f15964m));
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14623k3)).booleanValue() && (qq = this.f12524w) != null) {
                    List list = ((C1539zq) qq.f9901m).f15964m;
                    String c6 = ((Tn) qq.f9902n).c();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Mr.c((String) it.next(), "@gw_adnetstatus@", c6));
                    }
                    long a6 = ((Tn) this.f12524w.f9902n).a();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        arrayList3.add(Mr.c((String) obj, "@gw_ttr@", Long.toString(a6, 10)));
                    }
                    Lq lq2 = this.f12519r;
                    Mr mr2 = this.f12518q;
                    Qq qq2 = this.f12524w;
                    lq2.a(mr2.a((Eq) qq2.f9900l, (C1539zq) qq2.f9901m, arrayList3));
                }
                Lq lq3 = this.f12519r;
                Mr mr3 = this.f12518q;
                Eq eq2 = this.f12516o;
                C1539zq c1539zq2 = this.f12517p;
                lq3.a(mr3.a(eq2, c1539zq2, c1539zq2.f15952f));
            }
            this.f12525x = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
        C1539zq c1539zq = this.f12517p;
        this.f12519r.a(this.f12518q.a(this.f12516o, c1539zq, c1539zq.g));
    }

    public final List e() {
        Integer num;
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ua)).booleanValue();
        C1539zq c1539zq = this.f12517p;
        if (booleanValue) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            Context context = this.f12512k;
            if (com.google.android.gms.ads.internal.util.J.b(context)) {
                Object systemService = context.getSystemService("display");
                if (systemService instanceof DisplayManager) {
                    num = Integer.valueOf(((DisplayManager) systemService).getDisplays().length);
                } else {
                    num = null;
                }
                if (num != null) {
                    int min = Math.min(num.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c1539zq.f15949d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(min)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return c1539zq.f15949d;
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
        Fq fq;
        C1539zq c1539zq = this.f12517p;
        List list = c1539zq.f15954h;
        Mr mr = this.f12518q;
        mr.getClass();
        ArrayList arrayList = new ArrayList();
        mr.f9379h.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = binderC1130qc.f13831k;
            String num = Integer.toString(binderC1130qc.f13832l);
            boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14598g3)).booleanValue();
            Dt dt = C1410wt.f15240k;
            if (booleanValue) {
                Gq gq = mr.g;
                if (gq != null && (fq = gq.f8472a) != null) {
                    dt = new Gt(fq);
                }
            } else {
                Fq fq2 = mr.f9378f;
                if (fq2 != null) {
                    dt = new Gt(fq2);
                }
            }
            String str4 = (String) dt.a(new C1375w1(20)).b();
            String str5 = (String) dt.a(new C1375w1(21)).b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(K.B(Mr.c(Mr.c(Mr.c(Mr.c(Mr.c(Mr.c((String) it.next(), "@gw_rwd_userid@", Uri.encode(str4)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(currentTimeMillis)), "@gw_rwd_itm@", Uri.encode(str3)), "@gw_rwd_amt@", num), "@gw_sdkver@", mr.f9375b), mr.e, c1539zq.f15939W, c1539zq.f15985w0));
            }
        } catch (RemoteException unused) {
            E1.k.f();
        }
        this.f12519r.a(arrayList);
    }

    public final void k() {
        int i6;
        C1539zq c1539zq = this.f12517p;
        List list = c1539zq.f15949d;
        if (list != null && !list.isEmpty()) {
            C1161r7 c1161r7 = AbstractC1293u7.f14592f3;
            B1.r rVar = B1.r.f441d;
            String str = null;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                str = this.f12520s.f9146b.d(this.f12512k, (View) this.f12522u.get(), null);
            }
            String str2 = str;
            C1161r7 c1161r72 = AbstractC1293u7.f14607i0;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if ((((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && ((Bq) this.f12516o.f7933b.f23488l).f7402h) || !((Boolean) U7.f10386h.t()).booleanValue()) {
                this.f12519r.a(this.f12518q.b(this.f12516o, this.f12517p, false, str2, null, e()));
                return;
            }
            if (((Boolean) U7.g.t()).booleanValue() && ((i6 = c1539zq.f15945b) == 1 || i6 == 2 || i6 == 5)) {
            }
            Ov ov = (Ov) At.a0(Ov.r(Tv.f10353l), ((Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14478M0)).longValue(), TimeUnit.MILLISECONDS, this.f12515n);
            ov.a(new Rv(0, ov, new C0339Ob(this, str2, 12, false)), this.f12513l);
        }
    }

    public final void l(int i6, int i7) {
        View view;
        if (i6 > 0 && ((view = (View) this.f12522u.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            this.f12515n.schedule(new RunnableC0740hg(this, i6, i7, 1), i7, TimeUnit.MILLISECONDS);
        } else {
            k();
        }
    }

    @Override // com.google.android.gms.internal.ads.Mh
    public final void p(B1.A0 a02) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14627l1)).booleanValue()) {
            int i6 = a02.f289k;
            C1539zq c1539zq = this.f12517p;
            List list = c1539zq.f15968o;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Mr.c((String) it.next(), "@gw_mpe@", "2." + i6));
            }
            this.f12519r.a(this.f12518q.a(this.f12516o, c1539zq, arrayList));
        }
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        if (!this.f12526y.compareAndSet(false, true)) {
            return;
        }
        C1161r7 c1161r7 = AbstractC1293u7.f14644o3;
        B1.r rVar = B1.r.f441d;
        int intValue = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (intValue > 0) {
            l(intValue, ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14650p3)).intValue());
        } else if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14638n3)).booleanValue()) {
            this.f12514m.execute(new RunnableC0696gg(this, 0));
        } else {
            k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // com.google.android.gms.internal.ads.Ni
    public final void w() {
        C1539zq c1539zq = this.f12517p;
        this.f12519r.a(this.f12518q.a(this.f12516o, c1539zq, c1539zq.f15981u0));
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14607i0)).booleanValue();
        Eq eq = this.f12516o;
        if ((!booleanValue || !((Bq) eq.f7933b.f23488l).f7402h) && ((Boolean) U7.f10384d.t()).booleanValue()) {
            F7 f7 = this.f12521t;
            f7.getClass();
            C0797iv I5 = At.I(Ov.r((Ov) At.a0(Ov.r(Tv.f10353l), ((Long) U7.f10383c.t()).longValue(), TimeUnit.MILLISECONDS, f7.f8152c)), Throwable.class, new C1375w1(4), AbstractC0257Bd.f7313f);
            I5.a(new Rv(0, I5, new O4(23, this)), this.f12513l);
            return;
        }
        C1539zq c1539zq = this.f12517p;
        ArrayList a6 = this.f12518q.a(eq, c1539zq, c1539zq.f15947c);
        int i6 = 1;
        if (true == A1.r.f67A.g.a(this.f12512k)) {
            i6 = 2;
        }
        this.f12519r.c(i6, a6);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
    }
}
