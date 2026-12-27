package A1;

import B1.I;
import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0044u;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import B1.O;
import B1.S;
import B1.S0;
import B1.U;
import B1.V0;
import B1.Y0;
import B1.b1;
import W1.w;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.B7;
import com.google.android.gms.internal.ads.C1261tc;
import com.google.android.gms.internal.ads.I7;
import com.google.android.gms.internal.ads.InterfaceC0417a6;
import com.google.android.gms.internal.ads.L4;
import d2.InterfaceC1722a;
import java.util.Iterator;
import java.util.TreeMap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class q extends I {

    /* renamed from: k, reason: collision with root package name */
    public final E1.a f58k;

    /* renamed from: l, reason: collision with root package name */
    public final Y0 f59l;

    /* renamed from: m, reason: collision with root package name */
    public final W2.a f60m = AbstractC0257Bd.f7309a.c(new n(0, this));

    /* renamed from: n, reason: collision with root package name */
    public final Context f61n;

    /* renamed from: o, reason: collision with root package name */
    public final p f62o;

    /* renamed from: p, reason: collision with root package name */
    public WebView f63p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC0050x f64q;

    /* renamed from: r, reason: collision with root package name */
    public L4 f65r;

    /* renamed from: s, reason: collision with root package name */
    public AsyncTask f66s;

    public q(Context context, Y0 y02, String str, E1.a aVar) {
        this.f61n = context;
        this.f58k = aVar;
        this.f59l = y02;
        this.f63p = new WebView(context);
        this.f62o = new p(context, str);
        G3(0);
        this.f63p.setVerticalScrollBarEnabled(false);
        this.f63p.getSettings().setJavaScriptEnabled(true);
        this.f63p.setWebViewClient(new l(0, this));
        this.f63p.setOnTouchListener(new m(0, this));
    }

    @Override // B1.J
    public final void C() {
        w.b("resume must be called on the main UI thread.");
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
        this.f64q = interfaceC0050x;
    }

    @Override // B1.J
    public final void D1() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void D2(S0 s02) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void D3(O o5) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final String F() {
        return null;
    }

    @Override // B1.J
    public final void F0(S s4) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void G() {
        throw new IllegalStateException("Unused method");
    }

    public final void G3(int i6) {
        if (this.f63p == null) {
            return;
        }
        this.f63p.setLayoutParams(new ViewGroup.LayoutParams(-1, i6));
    }

    @Override // B1.J
    public final void I() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void R() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void T() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void T1(B7 b7) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final void U0(C1261tc c1261tc) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final boolean W2(V0 v02) {
        Bundle bundle;
        TreeMap treeMap;
        w.f(this.f63p, "This Search Ad has already been torn down");
        p pVar = this.f62o;
        pVar.getClass();
        pVar.f53l = v02.f355t.f329k;
        Bundle bundle2 = v02.f358w;
        if (bundle2 != null) {
            bundle = bundle2.getBundle(AdMobAdapter.class.getName());
        } else {
            bundle = null;
        }
        if (bundle != null) {
            String str = (String) I7.f8711c.t();
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                treeMap = (TreeMap) pVar.f57p;
                if (!hasNext) {
                    break;
                }
                String next = it.next();
                if (str.equals(next)) {
                    pVar.f55n = bundle.getString(next);
                } else if (next.startsWith("csa_")) {
                    treeMap.put(next.substring(4), bundle.getString(next));
                }
            }
            treeMap.put("SDKVersion", this.f58k.f1050k);
            if (((Boolean) I7.f8709a.t()).booleanValue()) {
                Bundle V5 = e5.b.V((Context) pVar.f54m, (String) I7.f8710b.t());
                for (String str2 : V5.keySet()) {
                    treeMap.put(str2, V5.get(str2).toString());
                }
            }
        }
        this.f66s = new o(0, this).execute(new Void[0]);
        return true;
    }

    @Override // B1.J
    public final void Y1(boolean z5) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final boolean b0() {
        return false;
    }

    @Override // B1.J
    public final void b2(b1 b1Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final boolean b3() {
        return false;
    }

    @Override // B1.J
    public final InterfaceC0050x d() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // B1.J
    public final void e0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final Y0 h() {
        return this.f59l;
    }

    @Override // B1.J
    public final void h0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final O i() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // B1.J
    public final void i0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final Bundle j() {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final InterfaceC0039r0 k() {
        return null;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
        throw new IllegalStateException("Unused method");
    }

    @Override // B1.J
    public final InterfaceC0045u0 l() {
        return null;
    }

    @Override // B1.J
    public final void l1() {
        w.b("pause must be called on the main UI thread.");
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        w.b("getAdFrame must be called on the main UI thread.");
        return new d2.b(this.f63p);
    }

    @Override // B1.J
    public final String s() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    public final String u() {
        String str = (String) this.f62o.f55n;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        return AbstractC1854a.o("https://", str, (String) I7.f8712d.t());
    }

    @Override // B1.J
    public final void u1(Y0 y02) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // B1.J
    public final boolean u2() {
        return false;
    }

    @Override // B1.J
    public final String w() {
        return null;
    }

    @Override // B1.J
    public final void z() {
        w.b("destroy must be called on the main UI thread.");
        this.f66s.cancel(true);
        this.f60m.cancel(false);
        this.f63p.destroy();
        this.f63p = null;
    }

    @Override // B1.J
    public final void M2(InterfaceC1722a interfaceC1722a) {
    }

    @Override // B1.J
    public final void o1(U u4) {
    }

    @Override // B1.J
    public final void t3(boolean z5) {
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
    }

    @Override // B1.J
    public final void p2(V0 v02, InterfaceC0054z interfaceC0054z) {
    }
}
