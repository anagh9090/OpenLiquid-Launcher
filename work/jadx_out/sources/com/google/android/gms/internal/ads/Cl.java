package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Cl implements Qv, InterfaceC1183rm, InterfaceC1029o6, Fo, Fv, InterfaceC0880kq, r2.b, Lt, Ul {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7544k;

    /* renamed from: l, reason: collision with root package name */
    public Object f7545l;

    public /* synthetic */ Cl(int i6, Object obj) {
        this.f7544k = i6;
        this.f7545l = obj;
    }

    public static void f(HashMap hashMap, JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("pii");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optJSONObject.optString("doritos", ""))) {
                    hashMap.put("x-afma-drt-cookie", optJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(optJSONObject.optString("doritos_v2", ""))) {
                    hashMap.put("x-afma-drt-v2-cookie", optJSONObject.optString("doritos_v2", ""));
                    return;
                }
                return;
            }
            com.google.android.gms.ads.internal.util.E.k("DSID signal does not exist.");
        }
    }

    private final W2.a i(C0910lc c0910lc) {
        C0832jm c0832jm = (C0832jm) ((C0679g6) this.f7545l).f12239l;
        String str = c0910lc.f12937r;
        synchronized (c0832jm.f12281l) {
            try {
                int i6 = c0832jm.f12705r;
                if (i6 != 1 && i6 != 3) {
                    return At.N(new Xl(2));
                }
                if (c0832jm.f12282m) {
                    return c0832jm.f12280k;
                }
                c0832jm.f12705r = 3;
                c0832jm.f12282m = true;
                c0832jm.f12704q = str;
                c0832jm.f12285p.n();
                C0264Cd c0264Cd = c0832jm.f12280k;
                c0264Cd.f7474k.a(new RunnableC0789im(c0832jm, 1), AbstractC0257Bd.f7313f);
                return c0832jm.f12280k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void n() {
        synchronized (((Do) this.f7545l)) {
            ((Do) this.f7545l).f7836t = null;
        }
    }

    public static Cl q(C1454xt c1454xt) {
        return new Cl(19, new C1103pt(1, c1454xt));
    }

    private final /* bridge */ /* synthetic */ void t(Sg sg) {
        C0524cj c0524cj = (C0524cj) sg;
        synchronized (((Do) this.f7545l)) {
            ((Do) this.f7545l).f7836t = c0524cj;
            c0524cj.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.Fo
    public void a(Sg sg) {
        switch (this.f7544k) {
            case 8:
                t(sg);
                return;
            default:
                synchronized (((BinderC1407wq) this.f7545l)) {
                    try {
                        ((BinderC1407wq) this.f7545l).f15224t = (Jk) sg;
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14598g3)).booleanValue()) {
                            ((Jk) sg).f8922s.f8472a = ((BinderC1407wq) this.f7545l).f15219o;
                        }
                        ((BinderC1407wq) this.f7545l).f15224t.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [com.google.android.gms.internal.ads.Bv, W2.a, com.google.android.gms.internal.ads.Kv] */
    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        String str;
        Bundle bundle;
        Ap ap = (Ap) this.f7545l;
        C1161r7 c1161r7 = AbstractC1293u7.T9;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            str = ap.e.f8778f.toLowerCase(Locale.ROOT);
        } else {
            str = ap.e.f8778f;
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14671t1)).booleanValue()) {
            Fl fl = ap.f7239h;
            synchronized (fl) {
                bundle = new Bundle(fl.f8219k);
            }
        } else {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        ArrayList arrayList = new ArrayList();
        if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f14424C1)).booleanValue()) {
            Iterator it = ((Ku) ap.f7236c.b(ap.f7240i, str).entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                List list = (List) entry.getValue();
                Bundle bundle3 = ap.e.f8777d.f358w;
                arrayList.add(ap.a(str2, list, bundle3 != null ? bundle3.getBundle(str2) : null, true, true));
            }
            ap.c(arrayList, ap.f7236c.c());
        } else {
            ap.c(arrayList, ap.f7236c.a(ap.f7240i, str));
        }
        AbstractC1191ru m5 = AbstractC1191ru.m(arrayList);
        CallableC0808j5 callableC0808j5 = new CallableC0808j5(8, arrayList, bundle2);
        C0250Ad c0250Ad = ap.f7234a;
        ?? bv = new Bv(m5, true, false);
        bv.f9115z = new Jv(bv, callableC0808j5, c0250Ad);
        bv.v();
        return bv;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1183rm
    public W2.a c(C0910lc c0910lc) {
        W2.a aVar;
        switch (this.f7544k) {
            case 1:
                return i(c0910lc);
            default:
                C0832jm c0832jm = (C0832jm) this.f7545l;
                synchronized (c0832jm.f12281l) {
                    try {
                        int i6 = c0832jm.f12705r;
                        if (i6 != 1 && i6 != 2) {
                            aVar = At.N(new Xl(2));
                        } else if (c0832jm.f12282m) {
                            aVar = c0832jm.f12280k;
                        } else {
                            c0832jm.f12705r = 2;
                            c0832jm.f12282m = true;
                            c0832jm.f12284o = c0910lc;
                            c0832jm.f12285p.n();
                            C0264Cd c0264Cd = c0832jm.f12280k;
                            c0264Cd.f7474k.a(new RunnableC0789im(c0832jm, 0), AbstractC0257Bd.f7313f);
                            aVar = c0832jm.f12280k;
                        }
                    } finally {
                    }
                }
                return aVar;
        }
    }

    @Override // r2.b
    public void d(r2.l lVar) {
        C0577dt c0577dt = (C0577dt) this.f7545l;
        if (lVar.f23898d) {
            c0577dt.cancel(false);
            return;
        }
        if (lVar.f()) {
            c0577dt.f(lVar.d());
            return;
        }
        Exception c6 = lVar.c();
        if (c6 != null) {
            c0577dt.g(c6);
            return;
        }
        throw new IllegalStateException();
    }

    public JSONObject e(View view) {
        if (view == null) {
            return AbstractC0838js.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int[] iArr = (int[]) this.f7545l;
        view.getLocationOnScreen(iArr);
        return AbstractC0838js.a(iArr[0], iArr[1], width, height);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* bridge */ /* synthetic */ W2.a g(C0339Ob c0339Ob, Yi yi) {
        return p(c0339Ob, yi, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1029o6
    public void h(C0854k7 c0854k7) {
        C0724h7 c0724h7 = (C0724h7) ((C0898l7) c0854k7.f8546l).H().l();
        H6 h6 = (H6) this.f7545l;
        c0724h7.e();
        C0768i7.x((C0768i7) c0724h7.f8546l, h6);
        c0854k7.e();
        C0898l7.A((C0898l7) c0854k7.f8546l, (C0768i7) c0724h7.b());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* synthetic */ Object j() {
        return (InterfaceC1442xh) this.f7545l;
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ED ed = (ED) obj;
        switch (this.f7544k) {
            case 25:
                ed.f((IOException) this.f7545l);
                return;
            case 26:
                C1265tg c1265tg = (C1265tg) this.f7545l;
                ed.j(c1265tg);
                int i6 = c1265tg.f14312a;
                return;
            default:
                ed.n();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        switch (this.f7544k) {
            case 0:
                String str = (String) obj;
                synchronized (this) {
                    El el = (El) this.f7545l;
                    el.f7910c = true;
                    A1.r.f67A.f75j.getClass();
                    el.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - ((El) this.f7545l).f7911d), "", true);
                    ((El) this.f7545l).f7914i.execute(new Rv(28, this, str));
                }
                return;
            case 3:
                ((C0785ii) ((Q0.j) this.f7545l).f2692a).k((Eq) obj);
                return;
            case 6:
                ((AbstractC1397wg) obj).a();
                return;
            default:
                ((InterfaceC1320ur) this.f7545l).d();
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.lq, java.lang.Object] */
    public W2.a p(C0339Ob c0339Ob, Yi yi, InterfaceC1442xh interfaceC1442xh) {
        C1396wf K5 = yi.K((InterfaceC0836jq) c0339Ob.f9614m);
        ?? obj = new Object();
        switch (K5.f15184a) {
            case 0:
                K5.f15186c = obj;
                break;
            default:
                K5.f15186c = obj;
                break;
        }
        InterfaceC1442xh interfaceC1442xh2 = (InterfaceC1442xh) K5.c();
        this.f7545l = interfaceC1442xh2;
        C0653fh e = interfaceC1442xh2.e();
        Object obj2 = new Object();
        Ov r5 = Ov.r(e.b());
        C1215sa c1215sa = new C1215sa(14, obj2, e);
        Lv lv = Lv.f9260k;
        return At.X(At.Z(r5, c1215sa, lv), new C0822jc(9, obj2), lv);
    }

    public void r() {
        W2.a s4 = ((C0031n) this.f7545l).s();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T6)).booleanValue()) {
            C0974mw c0974mw = new C0974mw("persistFlags", 6);
            s4.a(new Rv(0, s4, c0974mw), AbstractC0257Bd.f7313f);
            return;
        }
        L.n(s4, "persistFlags");
    }

    public void s(AbstractC1296uA abstractC1296uA) {
        if (abstractC1296uA.k()) {
            int binarySearch = Arrays.binarySearch(C1078pB.f13520r, abstractC1296uA.h());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.f7545l;
            int u4 = C1078pB.u(binarySearch + 1);
            if (!arrayDeque.isEmpty() && ((AbstractC1296uA) arrayDeque.peek()).h() < u4) {
                int u5 = C1078pB.u(binarySearch);
                AbstractC1296uA abstractC1296uA2 = (AbstractC1296uA) arrayDeque.pop();
                while (!arrayDeque.isEmpty() && ((AbstractC1296uA) arrayDeque.peek()).h() < u5) {
                    abstractC1296uA2 = new C1078pB((AbstractC1296uA) arrayDeque.pop(), abstractC1296uA2);
                }
                C1078pB c1078pB = new C1078pB(abstractC1296uA2, abstractC1296uA);
                while (!arrayDeque.isEmpty()) {
                    int binarySearch2 = Arrays.binarySearch(C1078pB.f13520r, c1078pB.f13521m);
                    if (binarySearch2 < 0) {
                        binarySearch2 = (-(binarySearch2 + 1)) - 1;
                    }
                    if (((AbstractC1296uA) arrayDeque.peek()).h() >= C1078pB.u(binarySearch2 + 1)) {
                        break;
                    } else {
                        c1078pB = new C1078pB((AbstractC1296uA) arrayDeque.pop(), c1078pB);
                    }
                }
                arrayDeque.push(c1078pB);
                return;
            }
            arrayDeque.push(abstractC1296uA);
            return;
        }
        if (abstractC1296uA instanceof C1078pB) {
            C1078pB c1078pB2 = (C1078pB) abstractC1296uA;
            s(c1078pB2.f13522n);
            s(c1078pB2.f13523o);
            return;
        }
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(abstractC1296uA.getClass())));
    }

    public int u() {
        int optInt = ((JSONObject) this.f7545l).optInt("media_type", -1);
        if (optInt != 0) {
            if (optInt == 1) {
                return 1;
            }
            return 3;
        }
        return 2;
    }

    public List v(CharSequence charSequence) {
        charSequence.getClass();
        Iterator m5 = ((Kt) this.f7545l).m(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Jt jt = (Jt) m5;
            if (jt.hasNext()) {
                arrayList.add((String) jt.next());
            } else {
                return Collections.unmodifiableList(arrayList);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        switch (this.f7544k) {
            case 0:
                synchronized (this) {
                    El el = (El) this.f7545l;
                    el.f7910c = true;
                    A1.r.f67A.f75j.getClass();
                    el.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - ((El) this.f7545l).f7911d), "Internal Error.", false);
                    ((El) this.f7545l).e.c(new Exception());
                }
                return;
            case 3:
                return;
            case 6:
                C1360vn c1360vn = (C1360vn) this.f7545l;
                B1.A0 s4 = K.s(th, ((C0653fh) c1360vn.f15035b.f15872t0.e()).f12142l);
                ((Gh) c1360vn.e).z0(s4);
                L.H(s4.f289k, "DelayedBannerAd.onFailure", th);
                return;
            default:
                return;
        }
    }

    public void x(int i6, Object obj, InterfaceC1122qB interfaceC1122qB) {
        AA aa = (AA) this.f7545l;
        aa.n0(i6, 3);
        interfaceC1122qB.h((AbstractC0901lA) obj, aa.f7168l);
        aa.n0(i6, 4);
    }

    public /* synthetic */ Cl(DD dd, C1265tg c1265tg) {
        this.f7544k = 26;
        this.f7545l = c1265tg;
    }

    public /* synthetic */ Cl(DD dd, C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5) {
        this.f7544k = 25;
        this.f7545l = iOException;
    }

    public /* synthetic */ Cl(DD dd, Object obj, long j6) {
        this.f7544k = 27;
        this.f7545l = obj;
    }

    public Cl(int i6) {
        this.f7544k = i6;
        switch (i6) {
            case 12:
                return;
            case 17:
                this.f7545l = new int[2];
                return;
            case C0898l7.zzm /* 21 */:
                this.f7545l = new ArrayDeque();
                return;
            default:
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
                int i7 = AbstractC1230sp.f14158a;
                if (i7 >= 29) {
                    AbstractC0285Fd.a(usage, 1);
                }
                if (i7 >= 32) {
                    AbstractC0872ki.a(usage, 0);
                }
                this.f7545l = usage.build();
                return;
        }
    }

    public Cl(AA aa) {
        this.f7544k = 20;
        Charset charset = RA.f9955a;
        this.f7545l = aa;
        aa.f7168l = this;
    }

    private final void m(Throwable th) {
    }

    private final void o(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        switch (this.f7544k) {
            case 22:
                return (C1439xe) this.f7545l;
            default:
                return Boolean.valueOf(((C0555dD) this.f7545l).f11786H);
        }
    }

    @Override // com.google.android.gms.internal.ads.Fo
    /* renamed from: b, reason: collision with other method in class */
    public void mo0b() {
        switch (this.f7544k) {
            case 8:
                n();
                return;
            default:
                synchronized (((BinderC1407wq) this.f7545l)) {
                    ((BinderC1407wq) this.f7545l).f15224t = null;
                }
                return;
        }
    }
}
