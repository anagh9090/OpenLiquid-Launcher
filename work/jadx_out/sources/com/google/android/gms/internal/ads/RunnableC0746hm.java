package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.WebView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.google.android.gms.internal.ads.hm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0746hm implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12390k;

    /* renamed from: l, reason: collision with root package name */
    public Object f12391l;

    public /* synthetic */ RunnableC0746hm() {
        this.f12390k = 16;
    }

    private final void a() {
        BinderC1273to binderC1273to = (BinderC1273to) this.f12391l;
        synchronized (binderC1273to) {
            binderC1273to.I3(3, "Signal collection timeout.");
        }
    }

    private final void b() {
        C0363Sb c0363Sb = (C0363Sb) this.f12391l;
        if (((InterfaceC0753ht) c0363Sb.f10137t) != null) {
            ((Gw) c0363Sb.f10131n).d("Unbind from service.", new Object[0]);
            Context context = c0363Sb.f10128k;
            ServiceConnectionC1322ut serviceConnectionC1322ut = (ServiceConnectionC1322ut) c0363Sb.f10136s;
            serviceConnectionC1322ut.getClass();
            context.unbindService(serviceConnectionC1322ut);
            c0363Sb.f10129l = false;
            c0363Sb.f10137t = null;
            c0363Sb.f10136s = null;
            synchronized (((ArrayList) c0363Sb.f10132o)) {
                ((ArrayList) c0363Sb.f10132o).clear();
            }
        }
    }

    private final void c() {
        IE ie = (IE) this.f12391l;
        synchronized (ie.f8720a) {
            try {
                if (ie.f8730m) {
                    return;
                }
                long j6 = ie.f8729l - 1;
                ie.f8729l = j6;
                if (j6 > 0) {
                    return;
                }
                if (j6 < 0) {
                    IllegalStateException illegalStateException = new IllegalStateException();
                    synchronized (ie.f8720a) {
                        ie.f8731n = illegalStateException;
                    }
                    return;
                }
                ie.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        W2.a aVar;
        switch (this.f12390k) {
            case 0:
                ((C0571dm) this.f12391l).a();
                return;
            case 1:
                ((C1271tm) this.f12391l).d();
                return;
            case 2:
                ((C1271tm) this.f12391l).d();
                return;
            case 3:
                Tn tn = (Tn) this.f12391l;
                synchronized (tn) {
                    tn.f10331a.getClass();
                    tn.f10336h = SystemClock.elapsedRealtime() - tn.f10337i;
                }
                return;
            case 4:
                a();
                return;
            case 5:
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.x9)).booleanValue();
                Throwable th = (Throwable) this.f12391l;
                if (booleanValue) {
                    A1.r.f67A.g.j("TopicsSignalUnsampled.fetchTopicsSignal", th);
                    return;
                } else {
                    A1.r.f67A.g.h("TopicsSignal.fetchTopicsSignal", th);
                    return;
                }
            case 6:
                Wp wp = (Wp) this.f12391l;
                wp.getClass();
                wp.f10863d.z0(K.G(6, null, null));
                return;
            case 7:
                ((Ao) this.f12391l).a0();
                return;
            case 8:
                C1100pq c1100pq = (C1100pq) this.f12391l;
                c1100pq.getClass();
                c1100pq.f13708d.z0(K.G(6, null, null));
                return;
            case 9:
                C1275tq c1275tq = (C1275tq) this.f12391l;
                c1275tq.getClass();
                c1275tq.f14352d.z0(K.G(6, null, null));
                return;
            case 10:
                ((C1187rq) this.f12391l).a0();
                return;
            case 11:
                ((WebView) this.f12391l).destroy();
                return;
            case 12:
                C1049oj c1049oj = ((C0926ls) this.f12391l).e;
                c1049oj.getClass();
                AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms = new AbstractAsyncTaskC0970ms(c1049oj);
                Qq qq = (Qq) c1049oj.f13420m;
                abstractAsyncTaskC0970ms.f13171a = qq;
                ArrayDeque arrayDeque = (ArrayDeque) qq.f9901m;
                arrayDeque.add(abstractAsyncTaskC0970ms);
                if (((AbstractAsyncTaskC0970ms) qq.f9902n) == null) {
                    AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms2 = (AbstractAsyncTaskC0970ms) arrayDeque.poll();
                    qq.f9902n = abstractAsyncTaskC0970ms2;
                    if (abstractAsyncTaskC0970ms2 != null) {
                        abstractAsyncTaskC0970ms2.executeOnExecutor((ThreadPoolExecutor) qq.f9900l, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((r2.g) this.f12391l).b(new Qs(new Ts()));
                return;
            case 14:
                b();
                return;
            case 15:
                C0363Sb c0363Sb = ((ServiceConnectionC1322ut) this.f12391l).f14907a;
                ((Gw) c0363Sb.f10131n).d("unlinkToDeath", new Object[0]);
                InterfaceC0753ht interfaceC0753ht = (InterfaceC0753ht) c0363Sb.f10137t;
                interfaceC0753ht.getClass();
                interfaceC0753ht.asBinder().unlinkToDeath((C1234st) c0363Sb.f10134q, 0);
                c0363Sb.f10137t = null;
                c0363Sb.f10129l = false;
                return;
            case 16:
                C0580dw c0580dw = (C0580dw) this.f12391l;
                if (c0580dw != null && (aVar = c0580dw.f11921r) != null) {
                    this.f12391l = null;
                    if (aVar.isDone()) {
                        c0580dw.l(aVar);
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = c0580dw.f11922s;
                        c0580dw.f11922s = null;
                        String str = "Timed out";
                        if (scheduledFuture != null) {
                            try {
                                long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                                if (abs > 10) {
                                    str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                                }
                            } catch (Throwable th2) {
                                c0580dw.g(new TimeoutException(str));
                                throw th2;
                            }
                        }
                        c0580dw.g(new TimeoutException(str + ": " + aVar.toString()));
                        return;
                    } finally {
                        aVar.cancel(true);
                    }
                }
                return;
            case 17:
                try {
                    C0555dD.G((C1387wD) this.f12391l);
                    return;
                } catch (PC e) {
                    AbstractC0821jb.s("Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            case 18:
                HD hd = (HD) this.f12391l;
                hd.i(hd.e(), 1028, new Gy(24));
                hd.f8552p.d();
                return;
            case 19:
                C1300uE c1300uE = (C1300uE) this.f12391l;
                if (c1300uE.f14748W >= 300000) {
                    ((C1388wE) c1300uE.f14762m.f13715l).f15142R0 = true;
                    c1300uE.f14748W = 0L;
                    return;
                }
                return;
            case 20:
                c();
                return;
            default:
                CG cg = (CG) this.f12391l;
                int i6 = cg.f7471k - 1;
                cg.f7471k = i6;
                if (i6 <= 0) {
                    if (i6 >= 0) {
                        cg.f7465c.g();
                        return;
                    }
                    throw new IllegalStateException(String.valueOf(i6));
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0746hm(int i6, Object obj) {
        this.f12390k = i6;
        this.f12391l = obj;
    }

    public RunnableC0746hm(C0795is c0795is) {
        this.f12390k = 11;
        this.f12391l = c0795is.e;
    }
}
