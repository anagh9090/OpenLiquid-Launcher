package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2149e;

/* renamed from: com.google.android.gms.internal.ads.kk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0874kk {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12818a;

    /* renamed from: b, reason: collision with root package name */
    public final C0612ek f12819b;

    /* renamed from: c, reason: collision with root package name */
    public final L4 f12820c;

    /* renamed from: d, reason: collision with root package name */
    public final E1.a f12821d;
    public final m2.h e;

    /* renamed from: f, reason: collision with root package name */
    public final C1073p6 f12822f;
    public final Wv g;

    /* renamed from: h, reason: collision with root package name */
    public final C1119q8 f12823h;

    /* renamed from: i, reason: collision with root package name */
    public final C1138qk f12824i;

    /* renamed from: j, reason: collision with root package name */
    public final Rk f12825j;

    /* renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f12826k;

    /* renamed from: l, reason: collision with root package name */
    public final Gk f12827l;

    /* renamed from: m, reason: collision with root package name */
    public final C0875kl f12828m;

    /* renamed from: n, reason: collision with root package name */
    public final Nr f12829n;

    /* renamed from: o, reason: collision with root package name */
    public final Qm f12830o;

    /* renamed from: p, reason: collision with root package name */
    public final Vm f12831p;

    /* renamed from: q, reason: collision with root package name */
    public final Jq f12832q;

    public C0874kk(Context context, C0612ek c0612ek, L4 l42, E1.a aVar, m2.h hVar, C1073p6 c1073p6, Wv wv, Iq iq, C1138qk c1138qk, Rk rk, ScheduledExecutorService scheduledExecutorService, C0875kl c0875kl, Nr nr, Qm qm, Gk gk, Vm vm, Jq jq) {
        this.f12818a = context;
        this.f12819b = c0612ek;
        this.f12820c = l42;
        this.f12821d = aVar;
        this.e = hVar;
        this.f12822f = c1073p6;
        this.g = wv;
        this.f12823h = iq.f8780i;
        this.f12824i = c1138qk;
        this.f12825j = rk;
        this.f12826k = scheduledExecutorService;
        this.f12828m = c0875kl;
        this.f12829n = nr;
        this.f12830o = qm;
        this.f12827l = gk;
        this.f12831p = vm;
        this.f12832q = jq;
    }

    public static Integer d(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final B1.F0 e(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString("reason");
            String optString2 = jSONObject.optString("ping_url");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                return new B1.F0(optString, optString2);
            }
            return null;
        }
        return null;
    }

    public final W2.a a(JSONObject jSONObject, boolean z5) {
        if (jSONObject == null) {
            return Tv.f10353l;
        }
        final String optString = jSONObject.optString("url");
        if (TextUtils.isEmpty(optString)) {
            return Tv.f10353l;
        }
        final double optDouble = jSONObject.optDouble("scale", 1.0d);
        final boolean optBoolean = jSONObject.optBoolean("is_transparent", true);
        final int optInt = jSONObject.optInt("width", -1);
        final int optInt2 = jSONObject.optInt("height", -1);
        if (z5) {
            return At.Q(new BinderC1031o8(null, Uri.parse(optString), optDouble, optInt, optInt2));
        }
        final C0612ek c0612ek = this.f12819b;
        c0612ek.f12037a.getClass();
        C0264Cd c0264Cd = new C0264Cd();
        com.google.android.gms.ads.internal.util.t.f7067a.b(new com.google.android.gms.ads.internal.util.s(optString, c0264Cd));
        C1544zv X5 = At.X(At.X(c0264Cd, new InterfaceC1542zt() { // from class: com.google.android.gms.internal.ads.dk
            @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
            public final Object a(Object obj) {
                C0612ek c0612ek2 = C0612ek.this;
                c0612ek2.getClass();
                byte[] bArr = ((G3) obj).f8264b;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inDensity = (int) (optDouble * 160.0d);
                if (!optBoolean) {
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                }
                C1161r7 c1161r7 = AbstractC1293u7.y5;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    options.inJustDecodeBounds = true;
                    c0612ek2.a(bArr, options);
                    options.inJustDecodeBounds = false;
                    int i6 = options.outWidth * options.outHeight;
                    if (i6 > 0) {
                        options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i6 - 1) / ((Integer) rVar.f444c.a(AbstractC1293u7.z5)).intValue())) / 2);
                    }
                }
                return c0612ek2.a(bArr, options);
            }
        }, c0612ek.f12039c), new InterfaceC1542zt() { // from class: com.google.android.gms.internal.ads.gk
            @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
            public final Object a(Object obj) {
                return new BinderC1031o8(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(optString), optDouble, optInt, optInt2);
            }
        }, this.g);
        if (jSONObject.optBoolean("require")) {
            return At.Z(X5, new D9(7, X5), AbstractC0257Bd.f7313f);
        }
        return At.L(X5, Exception.class, new C0373Tf(2), AbstractC0257Bd.f7313f);
    }

    public final W2.a b(JSONArray jSONArray, boolean z5, boolean z6) {
        int i6;
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            if (z6) {
                i6 = jSONArray.length();
            } else {
                i6 = 1;
            }
            for (int i7 = 0; i7 < i6; i7++) {
                arrayList.add(a(jSONArray.optJSONObject(i7), z5));
            }
            return At.X(new Hv(AbstractC1191ru.m(arrayList), true), new C1375w1(7), this.g);
        }
        return At.Q(Collections.EMPTY_LIST);
    }

    public final C1500yv c(JSONObject jSONObject, C1539zq c1539zq, Bq bq) {
        B1.Y0 y02;
        String optString = jSONObject.optString("base_url");
        String optString2 = jSONObject.optString("html");
        int i6 = 0;
        int optInt = jSONObject.optInt("width", 0);
        int optInt2 = jSONObject.optInt("height", 0);
        if (optInt == 0) {
            if (optInt2 == 0) {
                y02 = B1.Y0.c();
                C1138qk c1138qk = this.f12824i;
                c1138qk.getClass();
                C1500yv Z5 = At.Z(Tv.f10353l, new C0787ik(c1138qk, y02, c1539zq, bq, optString, optString2, 1), c1138qk.f13871b);
                return At.Z(Z5, new C0744hk(Z5, 0), AbstractC0257Bd.f7313f);
            }
        } else {
            i6 = optInt;
        }
        y02 = new B1.Y0(this.f12818a, new C2149e(i6, optInt2));
        C1138qk c1138qk2 = this.f12824i;
        c1138qk2.getClass();
        C1500yv Z52 = At.Z(Tv.f10353l, new C0787ik(c1138qk2, y02, c1539zq, bq, optString, optString2, 1), c1138qk2.f13871b);
        return At.Z(Z52, new C0744hk(Z52, 0), AbstractC0257Bd.f7313f);
    }
}
