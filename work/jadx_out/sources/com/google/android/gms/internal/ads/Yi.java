package com.google.android.gms.internal.ads;

import B1.C0016f0;
import B1.C0031n;
import B1.InterfaceC0045u0;
import android.app.UiModeManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.C0245n;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class Yi implements InterfaceC1531zi, Qv, InterfaceC1075p8, A1.k, InterfaceC0837jr, Rg, InterfaceC0402Ye, A1.f, Fo, Fv, r2.c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11061k;

    /* renamed from: l, reason: collision with root package name */
    public Object f11062l;

    public /* synthetic */ Yi() {
        this.f11061k = 12;
    }

    private final void a0() {
        synchronized (((BinderC1493yo) this.f11062l)) {
            ((BinderC1493yo) this.f11062l).f15641s = null;
        }
    }

    private final void f0() {
        synchronized (((Qq) this.f11062l)) {
        }
    }

    private final void j0() {
        synchronized (((Zp) this.f11062l)) {
            ((Zp) this.f11062l).f11245u = null;
        }
    }

    private final void k0(Object obj) {
        Eq eq = (Eq) obj;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.B5)).booleanValue()) {
            ((C0527cm) this.f11062l).e.f(((Bq) eq.f7933b.f23488l).f7401f);
            Km km = ((C0527cm) this.f11062l).e;
            long j6 = ((Bq) eq.f7933b.f23488l).g;
            synchronized (km.f9102h) {
                km.f9099c = j6;
            }
        }
    }

    private final void n0(Sg sg) {
        AbstractC1397wg abstractC1397wg = (AbstractC1397wg) sg;
        synchronized (((BinderC1493yo) this.f11062l)) {
            AbstractC1397wg abstractC1397wg2 = ((BinderC1493yo) this.f11062l).f15641s;
            if (abstractC1397wg2 != null) {
                Qh qh = abstractC1397wg2.f10205c;
                qh.getClass();
                qh.g1(new C0533cs(null, 4));
            }
            ((BinderC1493yo) this.f11062l).f15641s = abstractC1397wg;
            abstractC1397wg.a();
        }
    }

    private final void q0(Sg sg) {
        synchronized (((Qq) this.f11062l)) {
            ((Qq) this.f11062l).f9902n = sg.f10207f;
            sg.a();
        }
    }

    private final void r0(Sg sg) {
        C1309ug c1309ug = (C1309ug) sg;
        synchronized (((Zp) this.f11062l)) {
            try {
                C1309ug c1309ug2 = ((Zp) this.f11062l).f11245u;
                if (c1309ug2 != null) {
                    c1309ug2.b();
                }
                Zp zp = (Zp) this.f11062l;
                zp.f11245u = c1309ug;
                C0354Qe c0354Qe = c1309ug.f14863j;
                if (c0354Qe != null) {
                    c0354Qe.O(zp);
                }
                Zp zp2 = (Zp) this.f11062l;
                zp2.f11240p.b(new BinderC1353vg(c1309ug, zp2, zp2.f11240p, zp2.f11242r));
                c1309ug.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A1.k
    public void B() {
        C0742hi c0742hi = ((Rk) this.f11062l).g;
        synchronized (c0742hi) {
            try {
                if (!c0742hi.f12381s) {
                    ScheduledFuture scheduledFuture = c0742hi.f12382t;
                    if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                        c0742hi.f12382t.cancel(false);
                        long j6 = c0742hi.f12377o;
                        c0742hi.f12376n.getClass();
                        c0742hi.f12379q = j6 - SystemClock.elapsedRealtime();
                    } else {
                        c0742hi.f12379q = -1L;
                    }
                    ScheduledFuture scheduledFuture2 = c0742hi.f12383u;
                    if (scheduledFuture2 != null && !scheduledFuture2.isCancelled()) {
                        c0742hi.f12383u.cancel(false);
                        long j7 = c0742hi.f12378p;
                        c0742hi.f12376n.getClass();
                        c0742hi.f12380r = j7 - SystemClock.elapsedRealtime();
                    } else {
                        c0742hi.f12380r = -1L;
                    }
                    c0742hi.f12381s = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // r2.c
    public void H(Exception exc) {
        C0031n c0031n = (C0031n) this.f11062l;
        c0031n.getClass();
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        ((V0.b) c0031n.f431n).g(2025, -1L, exc);
    }

    public C1396wf K(InterfaceC0836jq interfaceC0836jq) {
        switch (this.f11061k) {
            case 18:
                return ((Wp) this.f11062l).b(interfaceC0836jq);
            default:
                return ((C1275tq) this.f11062l).b(interfaceC0836jq);
        }
    }

    public JSONObject O(View view) {
        int i6;
        int currentModeType;
        boolean z5 = false;
        JSONObject a6 = AbstractC0838js.a(0, 0, 0, 0);
        UiModeManager uiModeManager = L.f9129b;
        if (uiModeManager != null && (currentModeType = uiModeManager.getCurrentModeType()) != 1 && currentModeType == 4) {
            i6 = K.f8968a;
        } else {
            i6 = 2;
        }
        int i7 = i6 - 1;
        if (i6 != 0) {
            if (i7 == 0) {
                z5 = true;
            }
            try {
                a6.put("noOutputDevice", z5);
            } catch (JSONException unused) {
            }
            return a6;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.Fo
    public void a(Sg sg) {
        switch (this.f11061k) {
            case 15:
                n0(sg);
                return;
            case 16:
                q0(sg);
                return;
            case 17:
            case 18:
            default:
                synchronized (((BinderC1451xq) this.f11062l)) {
                    try {
                        ((BinderC1451xq) this.f11062l).f15453n = (Jk) sg;
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14598g3)).booleanValue()) {
                            ((Jk) sg).f8922s.f8472a = ((BinderC1451xq) this.f11062l).f15452m;
                        }
                        ((BinderC1451xq) this.f11062l).f15453n.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 19:
                r0(sg);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    /* renamed from: b, reason: collision with other method in class */
    public JSONObject mo7b() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    public JSONObject e() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8, A1.f
    public void f() {
        switch (this.f11061k) {
            case 3:
                Cj cj = ((BinderC1401wk) this.f11062l).f15198n;
                if (cj != null) {
                    cj.e("_videoMediaView");
                    return;
                }
                return;
            default:
                C0266Cf c0266Cf = (C0266Cf) this.f11062l;
                ((Nh) c0266Cf.f7505v.e()).f();
                ((Ti) c0266Cf.f7476B.e()).f();
                return;
        }
    }

    @Override // A1.k
    public void j() {
        C0742hi c0742hi = ((Rk) this.f11062l).g;
        synchronized (c0742hi) {
            try {
                if (c0742hi.f12381s) {
                    if (c0742hi.f12379q > 0 && c0742hi.f12382t.isCancelled()) {
                        c0742hi.k1(c0742hi.f12379q);
                    }
                    if (c0742hi.f12380r > 0 && c0742hi.f12383u.isCancelled()) {
                        c0742hi.l1(c0742hi.f12380r);
                    }
                    c0742hi.f12381s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        switch (this.f11061k) {
            case 0:
                ((Xi) obj).b((K1.n) this.f11062l);
                return;
            default:
                C0925lr c0925lr = (C0925lr) this.f11062l;
                ((InterfaceC1232sr) obj).e(c0925lr.f13030l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        C0264Cd c0264Cd;
        switch (this.f11061k) {
            case 1:
                Cj cj = (Cj) this.f11062l;
                cj.f7523k.p((InterfaceC0306Ie) obj);
                Gj gj = cj.f7523k;
                synchronized (gj) {
                    c0264Cd = gj.f8449n;
                }
                C0528cn y5 = cj.y("Google", true);
                if (y5 != null && c0264Cd != null) {
                    c0264Cd.b(y5);
                    return;
                } else {
                    if (c0264Cd != null) {
                        c0264Cd.cancel(false);
                        return;
                    }
                    return;
                }
            case 2:
                try {
                    InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) ((List) obj).get(0);
                    if (interfaceC0306Ie != null) {
                        C0438ak c0438ak = (C0438ak) this.f11062l;
                        c0438ak.getClass();
                        c0438ak.f11348m.execute(new RunnableC0481bj(interfaceC0306Ie, 1));
                        return;
                    }
                    return;
                } catch (ClassCastException | IndexOutOfBoundsException e) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14460I4)).booleanValue()) {
                        A1.r.f67A.g.i("omid native display exp", e);
                        return;
                    }
                    return;
                }
            case 7:
                k0(obj);
                return;
            case 8:
                ((C0920lm) this.f11062l).f13021c.k((Eq) obj);
                return;
            default:
                try {
                    ((InterfaceC0692gc) this.f11062l).K((ParcelFileDescriptor) obj);
                    return;
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
        }
    }

    public void s0(long j6) {
        C0679g6 c0679g6 = new C0679g6("creation");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "nativeObjectNotCreated";
        t0(c0679g6);
    }

    public void t0(C0679g6 c0679g6) {
        String b2 = C0679g6.b(c0679g6);
        E1.k.g("Dispatching AFMA event on publisher webview: ".concat(b2));
        C1427x9 c1427x9 = (C1427x9) this.f11062l;
        Parcel Q5 = c1427x9.Q();
        Q5.writeString(b2);
        c1427x9.s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        String message;
        switch (this.f11061k) {
            case 1:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14460I4)).booleanValue()) {
                    A1.r.f67A.g.h("omid native display exp", th);
                    return;
                }
                return;
            case 2:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14460I4)).booleanValue()) {
                    A1.r.f67A.g.i("omid native display exp", th);
                    return;
                }
                return;
            case 7:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.B5)).booleanValue()) {
                    Matcher matcher = C0527cm.f11647h.matcher(th.getMessage());
                    if (matcher.matches()) {
                        ((C0527cm) this.f11062l).e.f(Integer.parseInt(matcher.group(1)));
                        return;
                    }
                    return;
                }
                return;
            case 8:
                return;
            default:
                try {
                    InterfaceC0692gc interfaceC0692gc = (InterfaceC0692gc) this.f11062l;
                    B1.A0 e = K.e(th);
                    if (At.k(th.getMessage())) {
                        message = e.f290l;
                    } else {
                        message = th.getMessage();
                    }
                    interfaceC0692gc.S(new C0245n(message, e.f289k));
                    return;
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        C0354Qe c0354Qe = (C0354Qe) this.f11062l;
        c0354Qe.r();
        c0354Qe.f9850k.f10198x.s0();
    }

    public /* synthetic */ Yi(int i6, Object obj) {
        this.f11061k = i6;
        this.f11062l = obj;
    }

    @Override // com.google.android.gms.internal.ads.Rg
    public InterfaceC0045u0 b() {
        try {
            return ((Rq) this.f11062l).f10023a.g();
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    @Override // A1.f
    /* renamed from: e, reason: collision with other method in class */
    public void mo8e() {
        ((Ch) ((C0266Cf) this.f11062l).f7509z.e()).y();
    }

    public /* synthetic */ Yi(Si si, C0354Qe c0354Qe) {
        this.f11061k = 13;
        this.f11062l = c0354Qe;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        Bp bp = (Bp) this.f11062l;
        C1308uf c1308uf = bp.f7396f.f14827b;
        ?? obj = new Object();
        obj.f15890a = bp.f7395d;
        Hq hq = new Hq();
        hq.f8647c = "adUnitId";
        hq.f8645a = bp.e.f8777d;
        hq.f8646b = new B1.Y0();
        hq.f8661s = true;
        obj.f15891b = hq.a();
        C1530zh c1530zh = new C1530zh(obj);
        C0016f0 c0016f0 = new C0016f0(1);
        c0016f0.f404b = bp.f7392a;
        B1.G0 g02 = new B1.G0(c0016f0);
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        Ov ov = (Ov) At.a0(Ov.r((W2.a) new C0301Hf(c1308uf, g02, c1530zh).f8592Y.e()), ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.t6)).longValue(), TimeUnit.MILLISECONDS, bp.f7394c);
        C1375w1 c1375w1 = new C1375w1(12);
        C0250Ad c0250Ad = bp.f7393b;
        return At.I(At.X(ov, c1375w1, c0250Ad), Exception.class, new C1375w1(13), c0250Ad);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        switch (this.f11061k) {
            case 10:
                Qm.g((SQLiteDatabase) obj, (E1.m) this.f11062l);
                return null;
            default:
                if (((Boolean) O7.f9566c.t()).booleanValue()) {
                    ((InterfaceC1320ur) this.f11062l).d();
                }
                return obj;
        }
    }

    private final void U(Throwable th) {
    }

    @Override // A1.f
    public void p(View view) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    public void r(MotionEvent motionEvent) {
    }

    @Override // com.google.android.gms.internal.ads.Fo
    /* renamed from: b */
    public void mo0b() {
        switch (this.f11061k) {
            case 15:
                a0();
                return;
            case 16:
                f0();
                return;
            case 17:
            case 18:
            default:
                synchronized (((BinderC1451xq) this.f11062l)) {
                    ((BinderC1451xq) this.f11062l).f15453n = null;
                }
                return;
            case 19:
                j0();
                return;
        }
    }
}
