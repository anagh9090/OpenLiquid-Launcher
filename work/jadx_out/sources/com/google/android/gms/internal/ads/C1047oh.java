package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.oh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1047oh implements InterfaceC0828ji, Xi {

    /* renamed from: k, reason: collision with root package name */
    public C0031n f13410k;

    /* renamed from: m, reason: collision with root package name */
    public final Context f13412m;

    /* renamed from: n, reason: collision with root package name */
    public final RunnableC1540zr f13413n;

    /* renamed from: o, reason: collision with root package name */
    public final E1.a f13414o;

    /* renamed from: p, reason: collision with root package name */
    public final Wv f13415p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13416q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13417r = false;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f13411l = new AtomicBoolean();

    public C1047oh(Context context, RunnableC1540zr runnableC1540zr, E1.a aVar, Wv wv) {
        this.f13412m = context;
        this.f13413n = runnableC1540zr;
        this.f13414o = aVar;
        this.f13415p = wv;
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void a(String str) {
        c();
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void b(K1.n nVar) {
        c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (android.text.TextUtils.equals(r0, "service") != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        C0031n c0031n;
        int i6;
        int i7;
        C1040oa p5;
        if (!this.f13411l.getAndSet(true)) {
            if (!((Boolean) V7.f10523k.t()).booleanValue()) {
                i6 = 3;
                if (!((Boolean) V7.f10524l.t()).booleanValue()) {
                    if (((Boolean) V7.f10522j.t()).booleanValue()) {
                        try {
                            String optString = new JSONObject(A1.r.f67A.g.d().y().e).optString("local_flag_write");
                            if (TextUtils.equals(optString, "client")) {
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    i6 = 1;
                }
                i7 = i6 - 1;
                RunnableC1540zr runnableC1540zr = this.f13413n;
                Context context = this.f13412m;
                if (i7 == 1) {
                    if (i7 == 2) {
                        p5 = A1.r.f67A.f81p.r(context, E1.a.b(), runnableC1540zr);
                    }
                } else {
                    p5 = A1.r.f67A.f81p.p(context, E1.a.b(), runnableC1540zr);
                }
                C0515ca c0515ca = AbstractC0996na.f13248b;
                this.f13410k = new C0031n(context, p5.a("google.afma.sdkConstants.getSdkConstants", c0515ca, c0515ca), this.f13414o);
                this.f13416q = true;
            }
            i6 = 2;
            i7 = i6 - 1;
            RunnableC1540zr runnableC1540zr2 = this.f13413n;
            Context context2 = this.f13412m;
            if (i7 == 1) {
            }
            C0515ca c0515ca2 = AbstractC0996na.f13248b;
            this.f13410k = new C0031n(context2, p5.a("google.afma.sdkConstants.getSdkConstants", c0515ca2, c0515ca2), this.f13414o);
            this.f13416q = true;
        }
        if (this.f13416q && (c0031n = this.f13410k) != null) {
            W2.a s4 = c0031n.s();
            if (!this.f13417r && ((Boolean) N7.f9445i.t()).booleanValue()) {
                s4.a(new G4(22, this), this.f13415p);
            }
            L.n(s4, "persistFlagsClient");
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
        c();
    }
}
