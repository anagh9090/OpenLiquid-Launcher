package androidx.work.impl.constraints.trackers;

import A1.r;
import B1.C0035p;
import O.S;
import T4.C0131l;
import T4.F;
import W4.k;
import Z4.A;
import Z4.C0148a;
import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AF;
import com.google.android.gms.internal.ads.AbstractC0776iF;
import com.google.android.gms.internal.ads.AbstractC0900l9;
import com.google.android.gms.internal.ads.AbstractC1230sp;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.An;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C0521cg;
import com.google.android.gms.internal.ads.C0620es;
import com.google.android.gms.internal.ads.C0646fa;
import com.google.android.gms.internal.ads.C0724h7;
import com.google.android.gms.internal.ads.C0747hn;
import com.google.android.gms.internal.ads.C0768i7;
import com.google.android.gms.internal.ads.C0854k7;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C0994nF;
import com.google.android.gms.internal.ads.C1064oy;
import com.google.android.gms.internal.ads.C1084pa;
import com.google.android.gms.internal.ads.C1160r6;
import com.google.android.gms.internal.ads.C1204s6;
import com.google.android.gms.internal.ads.C1257tF;
import com.google.android.gms.internal.ads.C1389wF;
import com.google.android.gms.internal.ads.C1421x3;
import com.google.android.gms.internal.ads.C1465y3;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.CE;
import com.google.android.gms.internal.ads.EnumC1117q6;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Gw;
import com.google.android.gms.internal.ads.H6;
import com.google.android.gms.internal.ads.I3;
import com.google.android.gms.internal.ads.InterfaceC0278Ed;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC0778ia;
import com.google.android.gms.internal.ads.InterfaceC0877kn;
import com.google.android.gms.internal.ads.InterfaceC0881kr;
import com.google.android.gms.internal.ads.InterfaceC0952ma;
import com.google.android.gms.internal.ads.InterfaceC1029o6;
import com.google.android.gms.internal.ads.Lw;
import com.google.android.gms.internal.ads.N3;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.Qm;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.Rv;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import k.AbstractC1845a;
import k.C1849e;
import l.MenuC1884k;
import l.z;
import org.json.JSONObject;
import r.C2044j;

/* loaded from: classes.dex */
public final class h implements InterfaceC0278Ed, InterfaceC1029o6, InterfaceC0881kr, Qv, AF, CE {

    /* renamed from: o, reason: collision with root package name */
    public static h f6657o;

    /* renamed from: k, reason: collision with root package name */
    public Object f6658k;

    /* renamed from: l, reason: collision with root package name */
    public Object f6659l;

    /* renamed from: m, reason: collision with root package name */
    public Object f6660m;

    /* renamed from: n, reason: collision with root package name */
    public Object f6661n;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f6658k = obj;
        this.f6659l = obj2;
        this.f6660m = obj3;
        this.f6661n = obj4;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    public static synchronized h m(Context context, T0.a aVar) {
        h hVar;
        synchronized (h.class) {
            try {
                if (f6657o == null) {
                    ?? obj = new Object();
                    Context applicationContext = context.getApplicationContext();
                    obj.f6658k = new c(applicationContext, aVar);
                    obj.f6659l = new c(applicationContext, aVar);
                    obj.f6660m = new f(applicationContext, aVar);
                    obj.f6661n = new c(applicationContext, aVar);
                    f6657o = obj;
                }
                hVar = f6657o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public C1257tF A(C1257tF c1257tF, C1389wF c1389wF) {
        AbstractC0776iF abstractC0776iF = (AbstractC0776iF) this.f6661n;
        Integer num = (Integer) this.f6658k;
        long j6 = c1257tF.f14261c;
        abstractC0776iF.v(num, j6);
        long j7 = c1257tF.f14262d;
        abstractC0776iF.v(num, j7);
        if (j6 == c1257tF.f14261c && j7 == c1257tF.f14262d) {
            return c1257tF;
        }
        return new C1257tF(c1257tF.f14259a, c1257tF.f14260b, j6, j7);
    }

    public boolean B(C1389wF c1389wF) {
        C1389wF c1389wF2;
        Integer num = (Integer) this.f6658k;
        AbstractC0776iF abstractC0776iF = (AbstractC0776iF) this.f6661n;
        if (c1389wF != null) {
            c1389wF2 = abstractC0776iF.w(num, c1389wF);
            if (c1389wF2 == null) {
                return false;
            }
        } else {
            c1389wF2 = null;
        }
        abstractC0776iF.u(num);
        C1064oy c1064oy = (C1064oy) this.f6659l;
        c1064oy.getClass();
        if (!AbstractC1230sp.c((C1389wF) c1064oy.f13483k, c1389wF2)) {
            this.f6659l = new C1064oy((CopyOnWriteArrayList) abstractC0776iF.f11825c.f13484l, c1389wF2);
        }
        C0620es c0620es = (C0620es) this.f6660m;
        c0620es.getClass();
        if (!AbstractC1230sp.c((C1389wF) c0620es.f12061k, c1389wF2)) {
            this.f6660m = new C0620es((CopyOnWriteArrayList) abstractC0776iF.f11826d.f12062l, c1389wF2);
            return true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void a(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        if (B(c1389wF)) {
            ((C1064oy) this.f6659l).m(c0994nF, A(c1257tF, c1389wF));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
        ((InterfaceC0877kn) ((An) this.f6658k).f7222c).b((Eq) this.f6659l, (C1539zq) this.f6660m, (C0747hn) this.f6661n);
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void c(int i6, C1389wF c1389wF, C1257tF c1257tF) {
        if (B(c1389wF)) {
            ((C1064oy) this.f6659l).l(A(c1257tF, c1389wF));
        }
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void d(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        if (B(c1389wF)) {
            ((C1064oy) this.f6659l).n(c0994nF, A(c1257tF, c1389wF));
        }
    }

    public IOException e(boolean z5, boolean z6, IOException iOException) {
        if (iOException != null) {
            q(iOException);
        }
        C0131l c0131l = (C0131l) this.f6659l;
        if (z6) {
            if (iOException != null) {
                c0131l.getClass();
            } else {
                c0131l.getClass();
            }
        }
        if (z5) {
            if (iOException != null) {
                c0131l.getClass();
            } else {
                c0131l.getClass();
            }
        }
        return ((k) this.f6658k).c(this, z6, z5, iOException);
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void f(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5) {
        if (B(c1389wF)) {
            ((C1064oy) this.f6659l).p(c0994nF, A(c1257tF, c1389wF), iOException, z5);
        }
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void g(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        if (B(c1389wF)) {
            ((C1064oy) this.f6659l).q(c0994nF, A(c1257tF, c1389wF));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1029o6
    public void h(C0854k7 c0854k7) {
        C1160r6 c1160r6 = (C1160r6) ((C0898l7) c0854k7.f8546l).G().l();
        c1160r6.e();
        C1204s6.A((C1204s6) c1160r6.f8546l, (EnumC1117q6) this.f6658k);
        c0854k7.e();
        C0898l7.B((C0898l7) c0854k7.f8546l, (C1204s6) c1160r6.b());
        C0724h7 c0724h7 = (C0724h7) ((C0898l7) c0854k7.f8546l).H().l();
        c0724h7.e();
        C0768i7.z((C0768i7) c0724h7.f8546l, (String) this.f6659l);
        H6 h6 = (H6) this.f6660m;
        c0724h7.e();
        C0768i7.x((C0768i7) c0724h7.f8546l, h6);
        c0854k7.e();
        C0898l7.A((C0898l7) c0854k7.f8546l, (C0768i7) c0724h7.b());
        c0854k7.e();
        C0898l7.x((C0898l7) c0854k7.f8546l, (String) this.f6661n);
    }

    public void i(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (!hashSet.contains(obj)) {
            hashSet.add(obj);
            ArrayList arrayList2 = (ArrayList) ((C2044j) this.f6659l).get(obj);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    i(arrayList2.get(i6), arrayList, hashSet);
                }
            }
            hashSet.remove(obj);
            arrayList.add(obj);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    public C1849e j(AbstractC1845a abstractC1845a) {
        ArrayList arrayList = (ArrayList) this.f6660m;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C1849e c1849e = (C1849e) arrayList.get(i6);
            if (c1849e != null && c1849e.f21908b == abstractC1845a) {
                return c1849e;
            }
        }
        C1849e c1849e2 = new C1849e((Context) this.f6659l, abstractC1845a);
        arrayList.add(c1849e2);
        return c1849e2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public void k(Object obj) {
        InterfaceC0778ia interfaceC0778ia = (InterfaceC0778ia) obj;
        E.k("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.f6659l;
        C0264Cd c0264Cd = (C0264Cd) this.f6660m;
        A1.c cVar = (A1.c) this.f6661n;
        C0646fa c0646fa = (C0646fa) this.f6658k;
        try {
            J j6 = r.f67A.f70c;
            String uuid = UUID.randomUUID().toString();
            AbstractC0900l9.f12904o.b(uuid, new C1084pa(cVar, c0646fa, c0264Cd));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uuid);
            jSONObject.put("args", ((InterfaceC0952ma) cVar.f8c).l(obj2));
            interfaceC0778ia.l((String) cVar.e, jSONObject);
        } catch (Exception e) {
            try {
                c0264Cd.c(e);
                E1.k.f();
            } finally {
                c0646fa.l();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        String str;
        int i6;
        C0521cg c0521cg;
        String str2 = (String) obj;
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f6658k;
        if (!interfaceC0306Ie.q().f15957i0) {
            boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d9)).booleanValue();
            Nr nr = (Nr) this.f6660m;
            if (booleanValue && (c0521cg = (C0521cg) this.f6659l) != null && C0521cg.b(str2)) {
                Random random = C0035p.f435f.e;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                W2.a a02 = At.a0(c0521cg.c(str2, c0521cg.f11626d.f10463a, random), ((Integer) r0.f444c.a(AbstractC1293u7.q9)).intValue(), TimeUnit.MILLISECONDS, c0521cg.g);
                a02.a(new Rv(0, a02, new Qq(c0521cg, nr, str2, 9)), c0521cg.e);
                return;
            }
            nr.a(str2, null);
            return;
        }
        r rVar = r.f67A;
        rVar.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        String str3 = interfaceC0306Ie.i0().f7398b;
        if (!rVar.g.a(interfaceC0306Ie.getContext())) {
            if ((!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.D5)).booleanValue() || !interfaceC0306Ie.q().f15935S) && interfaceC0306Ie.q().f15950d0 == null) {
                str = str3;
                i6 = 1;
                P3.h hVar = new P3.h(currentTimeMillis, str, str2, i6);
                Qm qm = (Qm) this.f6661n;
                qm.getClass();
                qm.c(new C0339Ob(24, qm, hVar));
            }
        }
        str = str3;
        i6 = 2;
        P3.h hVar2 = new P3.h(currentTimeMillis, str, str2, i6);
        Qm qm2 = (Qm) this.f6661n;
        qm2.getClass();
        qm2.c(new C0339Ob(24, qm2, hVar2));
    }

    public boolean n(AbstractC1845a abstractC1845a, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f6658k).onActionItemClicked(j(abstractC1845a), new l.r((Context) this.f6659l, (J.a) menuItem));
    }

    public boolean o(AbstractC1845a abstractC1845a, MenuC1884k menuC1884k) {
        C1849e j6 = j(abstractC1845a);
        C2044j c2044j = (C2044j) this.f6661n;
        Menu menu = (Menu) c2044j.get(menuC1884k);
        if (menu == null) {
            menu = new z((Context) this.f6659l, menuC1884k);
            c2044j.put(menuC1884k, menu);
        }
        return ((ActionMode.Callback) this.f6658k).onCreateActionMode(j6, menu);
    }

    public F p(boolean z5) {
        try {
            F g = ((X4.b) this.f6661n).g(z5);
            if (g != null) {
                C0131l.f3435c.getClass();
                g.f3336m = this;
                return g;
            }
            return g;
        } catch (IOException e) {
            ((C0131l) this.f6659l).getClass();
            q(e);
            throw e;
        }
    }

    public void q(IOException iOException) {
        boolean z5;
        ((W4.d) this.f6660m).f();
        W4.e h6 = ((X4.b) this.f6661n).h();
        synchronized (h6.f3959b) {
            try {
                if (iOException instanceof A) {
                    int i6 = ((A) iOException).f4393k;
                    if (i6 == 5) {
                        int i7 = h6.f3969n + 1;
                        h6.f3969n = i7;
                        if (i7 > 1) {
                            h6.f3966k = true;
                            h6.f3967l++;
                        }
                    } else if (i6 != 6) {
                        h6.f3966k = true;
                        h6.f3967l++;
                    }
                } else {
                    if (h6.f3963h != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5 || (iOException instanceof C0148a)) {
                        h6.f3966k = true;
                        if (h6.f3968m == 0) {
                            if (iOException != null) {
                                h6.f3959b.b(h6.f3960c, iOException);
                            }
                            h6.f3967l++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        int c6;
        int i6;
        ViewPager2 viewPager2 = (ViewPager2) this.f6661n;
        int i7 = R.id.accessibilityActionPageLeft;
        S.m(R.id.accessibilityActionPageLeft, viewPager2);
        boolean z5 = false;
        S.h(0, viewPager2);
        S.m(R.id.accessibilityActionPageRight, viewPager2);
        S.h(0, viewPager2);
        S.m(R.id.accessibilityActionPageUp, viewPager2);
        S.h(0, viewPager2);
        S.m(R.id.accessibilityActionPageDown, viewPager2);
        S.h(0, viewPager2);
        if (viewPager2.getAdapter() != null && (c6 = viewPager2.getAdapter().c()) != 0 && viewPager2.f6559A) {
            int orientation = viewPager2.getOrientation();
            f5.h hVar = (f5.h) this.f6659l;
            R0.f fVar = (R0.f) this.f6658k;
            if (orientation == 0) {
                if (viewPager2.f6567p.D() == 1) {
                    z5 = true;
                }
                if (z5) {
                    i6 = R.id.accessibilityActionPageLeft;
                } else {
                    i6 = R.id.accessibilityActionPageRight;
                }
                if (z5) {
                    i7 = R.id.accessibilityActionPageRight;
                }
                if (viewPager2.f6564m < c6 - 1) {
                    S.n(viewPager2, new P.e(i6), fVar);
                }
                if (viewPager2.f6564m > 0) {
                    S.n(viewPager2, new P.e(i7), hVar);
                    return;
                }
                return;
            }
            if (viewPager2.f6564m < c6 - 1) {
                S.n(viewPager2, new P.e(R.id.accessibilityActionPageDown), fVar);
            }
            if (viewPager2.f6564m > 0) {
                S.n(viewPager2, new P.e(R.id.accessibilityActionPageUp), hVar);
            }
        }
    }

    public void s(int i6) {
        if (i6 != 12 && i6 != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i6)));
        }
        this.f6659l = Integer.valueOf(i6);
    }

    public synchronized void t(I3 i32) {
        try {
            HashMap hashMap = (HashMap) this.f6658k;
            String b2 = i32.b();
            List list = (List) hashMap.remove(b2);
            if (list != null && !list.isEmpty()) {
                if (N3.f9418a) {
                    N3.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), b2);
                }
                I3 i33 = (I3) list.remove(0);
                ((HashMap) this.f6658k).put(b2, list);
                i33.j(this);
                try {
                    ((PriorityBlockingQueue) this.f6660m).put(i33);
                } catch (InterruptedException e) {
                    N3.b("Couldn't add request to queue. %s", e.toString());
                    Thread.currentThread().interrupt();
                    C1465y3 c1465y3 = (C1465y3) this.f6659l;
                    c1465y3.f15505n = true;
                    c1465y3.interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void u(int i6) {
        if (i6 != 16 && i6 != 24 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i6)));
        }
        this.f6658k = Integer.valueOf(i6);
    }

    public void v(I3 i32, V0.b bVar) {
        List list;
        C1421x3 c1421x3 = (C1421x3) bVar.f3638m;
        if (c1421x3 != null && c1421x3.e >= System.currentTimeMillis()) {
            String b2 = i32.b();
            synchronized (this) {
                list = (List) ((HashMap) this.f6658k).remove(b2);
            }
            if (list != null) {
                if (N3.f9418a) {
                    N3.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), b2);
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((O4) this.f6661n).j((I3) it.next(), bVar, null);
                }
                return;
            }
            return;
        }
        t(i32);
    }

    public void x() {
        this.f6660m = 16;
    }

    public synchronized boolean y(I3 i32) {
        try {
            HashMap hashMap = (HashMap) this.f6658k;
            String b2 = i32.b();
            if (hashMap.containsKey(b2)) {
                List list = (List) ((HashMap) this.f6658k).get(b2);
                if (list == null) {
                    list = new ArrayList();
                }
                i32.d("waiting-for-response");
                list.add(i32);
                ((HashMap) this.f6658k).put(b2, list);
                if (N3.f9418a) {
                    N3.b("Request for cacheKey=%s is in flight, putting on hold.", b2);
                }
                return true;
            }
            ((HashMap) this.f6658k).put(b2, null);
            i32.j(this);
            if (N3.f9418a) {
                N3.b("new request, sending to network %s", b2);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Lw z() {
        Integer num = (Integer) this.f6658k;
        if (num != null) {
            if (((Integer) this.f6659l) != null) {
                if (((Integer) this.f6660m) != null) {
                    int intValue = num.intValue();
                    int intValue2 = ((Integer) this.f6659l).intValue();
                    ((Integer) this.f6660m).getClass();
                    return new Lw(intValue, intValue2, (Gw) this.f6661n);
                }
                throw new GeneralSecurityException("Tag size is not set");
            }
            throw new GeneralSecurityException("IV size is not set");
        }
        throw new GeneralSecurityException("Key size is not set");
    }

    public h(int i6) {
        switch (i6) {
            case 10:
                this.f6658k = null;
                this.f6659l = null;
                this.f6660m = null;
                this.f6661n = Gw.f8490t;
                return;
            default:
                this.f6658k = new N.b(10);
                this.f6659l = new C2044j(0);
                this.f6660m = new ArrayList();
                this.f6661n = new HashSet();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
    }
}
