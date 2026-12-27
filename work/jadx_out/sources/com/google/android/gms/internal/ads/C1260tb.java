package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.tb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1260tb extends C0339Ob implements InterfaceC0944m9 {

    /* renamed from: A, reason: collision with root package name */
    public int f14283A;

    /* renamed from: o, reason: collision with root package name */
    public final C0354Qe f14284o;

    /* renamed from: p, reason: collision with root package name */
    public final Context f14285p;

    /* renamed from: q, reason: collision with root package name */
    public final WindowManager f14286q;

    /* renamed from: r, reason: collision with root package name */
    public final C0533cs f14287r;

    /* renamed from: s, reason: collision with root package name */
    public DisplayMetrics f14288s;

    /* renamed from: t, reason: collision with root package name */
    public float f14289t;

    /* renamed from: u, reason: collision with root package name */
    public int f14290u;

    /* renamed from: v, reason: collision with root package name */
    public int f14291v;

    /* renamed from: w, reason: collision with root package name */
    public int f14292w;

    /* renamed from: x, reason: collision with root package name */
    public int f14293x;

    /* renamed from: y, reason: collision with root package name */
    public int f14294y;

    /* renamed from: z, reason: collision with root package name */
    public int f14295z;

    public C1260tb(C0354Qe c0354Qe, Context context, C0533cs c0533cs) {
        super(8, c0354Qe, "");
        this.f14290u = -1;
        this.f14291v = -1;
        this.f14293x = -1;
        this.f14294y = -1;
        this.f14295z = -1;
        this.f14283A = -1;
        this.f14284o = c0354Qe;
        this.f14285p = context;
        this.f14287r = c0533cs;
        this.f14286q = (WindowManager) context.getSystemService("window");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        boolean z5;
        JSONObject jSONObject;
        this.f14288s = new DisplayMetrics();
        Display defaultDisplay = this.f14286q.getDefaultDisplay();
        defaultDisplay.getMetrics(this.f14288s);
        this.f14289t = this.f14288s.density;
        this.f14292w = defaultDisplay.getRotation();
        E1.f fVar = C0035p.f435f.f436a;
        this.f14290u = Math.round(r11.widthPixels / this.f14288s.density);
        this.f14291v = Math.round(r11.heightPixels / this.f14288s.density);
        C0354Qe c0354Qe = this.f14284o;
        Activity d6 = c0354Qe.d();
        if (d6 != null && d6.getWindow() != null) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            int[] m5 = com.google.android.gms.ads.internal.util.J.m(d6);
            this.f14293x = Math.round(m5[0] / this.f14288s.density);
            this.f14294y = Math.round(m5[1] / this.f14288s.density);
        } else {
            this.f14293x = this.f14290u;
            this.f14294y = this.f14291v;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se.P().b()) {
            this.f14295z = this.f14290u;
            this.f14283A = this.f14291v;
        } else {
            c0354Qe.measure(0, 0);
        }
        r(this.f14290u, this.f14291v, this.f14293x, this.f14294y, this.f14289t, this.f14292w);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        C0533cs c0533cs = this.f14287r;
        boolean c6 = c0533cs.c(intent);
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean c7 = c0533cs.c(intent2);
        boolean c8 = c0533cs.c(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
        CallableC1118q7 callableC1118q7 = new CallableC1118q7(0);
        Context context = c0533cs.f11667l;
        if (((Boolean) com.bumptech.glide.d.l0(context, callableC1118q7)).booleanValue() && c2.b.a(context).f1829l.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        try {
            jSONObject = new JSONObject().put("sms", c7).put("tel", c6).put("calendar", c8).put("storePicture", z5).put("inlineVideo", true);
        } catch (JSONException unused) {
            E1.k.f();
            jSONObject = null;
        }
        c0354Qe.b("onDeviceFeaturesReceived", jSONObject);
        int[] iArr = new int[2];
        c0354Qe.getLocationOnScreen(iArr);
        C0035p c0035p = C0035p.f435f;
        E1.f fVar2 = c0035p.f436a;
        int i6 = iArr[0];
        Context context2 = this.f14285p;
        t(fVar2.e(context2, i6), c0035p.f436a.e(context2, iArr[1]));
        if (E1.k.j(2)) {
            E1.k.g("Dispatching Ready Event.");
        }
        try {
            ((InterfaceC0306Ie) this.f9613l).b("onReadyEventReceived", new JSONObject().put("js", viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o.f1050k));
        } catch (JSONException unused2) {
            E1.k.f();
        }
    }

    public final void t(int i6, int i7) {
        int i8;
        Context context = this.f14285p;
        int i9 = 0;
        if (context instanceof Activity) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            i8 = com.google.android.gms.ads.internal.util.J.n((Activity) context)[0];
        } else {
            i8 = 0;
        }
        C0354Qe c0354Qe = this.f14284o;
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se.P() == null || !viewTreeObserverOnGlobalLayoutListenerC0366Se.P().b()) {
            int width = c0354Qe.getWidth();
            int height = c0354Qe.getHeight();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14466K)).booleanValue()) {
                if (width == 0) {
                    if (viewTreeObserverOnGlobalLayoutListenerC0366Se.P() != null) {
                        width = viewTreeObserverOnGlobalLayoutListenerC0366Se.P().f1555c;
                    } else {
                        width = 0;
                    }
                }
                if (height == 0) {
                    if (viewTreeObserverOnGlobalLayoutListenerC0366Se.P() != null) {
                        i9 = viewTreeObserverOnGlobalLayoutListenerC0366Se.P().f1554b;
                    }
                    C0035p c0035p = C0035p.f435f;
                    this.f14295z = c0035p.f436a.e(context, width);
                    this.f14283A = c0035p.f436a.e(context, i9);
                }
            }
            i9 = height;
            C0035p c0035p2 = C0035p.f435f;
            this.f14295z = c0035p2.f436a.e(context, width);
            this.f14283A = c0035p2.f436a.e(context, i9);
        }
        int i10 = i7 - i8;
        int i11 = this.f14295z;
        try {
            ((InterfaceC0306Ie) this.f9613l).b("onDefaultPositionReceived", new JSONObject().put("x", i6).put("y", i10).put("width", i11).put("height", this.f14283A));
        } catch (JSONException unused) {
            E1.k.f();
        }
        C1129qb c1129qb = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.f10811G;
        if (c1129qb != null) {
            c1129qb.f13821q = i6;
            c1129qb.f13822r = i7;
        }
    }
}
