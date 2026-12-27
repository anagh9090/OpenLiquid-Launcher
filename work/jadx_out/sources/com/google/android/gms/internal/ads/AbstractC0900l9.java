package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.l9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0900l9 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0726h9 f12892a = new C0726h9(1);

    /* renamed from: b, reason: collision with root package name */
    public static final C0726h9 f12893b = new C0726h9(2);

    /* renamed from: c, reason: collision with root package name */
    public static final C0726h9 f12894c = new C0726h9(4);

    /* renamed from: d, reason: collision with root package name */
    public static final C0726h9 f12895d = new C0726h9(18);
    public static final C0726h9 e = new C0726h9(19);

    /* renamed from: f, reason: collision with root package name */
    public static final C0726h9 f12896f = new C0726h9(5);
    public static final C0726h9 g = new C0726h9(20);

    /* renamed from: h, reason: collision with root package name */
    public static final C0726h9 f12897h = new C0726h9(21);

    /* renamed from: i, reason: collision with root package name */
    public static final C0726h9 f12898i = new C0726h9(3);

    /* renamed from: j, reason: collision with root package name */
    public static final C0726h9 f12899j = new C0726h9(22);

    /* renamed from: k, reason: collision with root package name */
    public static final C0726h9 f12900k = new C0726h9(23);

    /* renamed from: l, reason: collision with root package name */
    public static final C0738he f12901l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public static final C0726h9 f12902m = new C0726h9(26);

    /* renamed from: n, reason: collision with root package name */
    public static final C0726h9 f12903n = new C0726h9(0);

    /* renamed from: o, reason: collision with root package name */
    public static final C0812j9 f12904o = new C0812j9();

    /* renamed from: p, reason: collision with root package name */
    public static final C0726h9 f12905p = new C0726h9(24);

    /* renamed from: q, reason: collision with root package name */
    public static final C0726h9 f12906q = new C0726h9(25);

    /* renamed from: r, reason: collision with root package name */
    public static final C0726h9 f12907r = new C0726h9(6);

    /* renamed from: s, reason: collision with root package name */
    public static final C0726h9 f12908s = new C0726h9(7);

    /* renamed from: t, reason: collision with root package name */
    public static final C0726h9 f12909t = new C0726h9(8);

    /* renamed from: u, reason: collision with root package name */
    public static final C0726h9 f12910u = new C0726h9(9);

    /* renamed from: v, reason: collision with root package name */
    public static final C0726h9 f12911v = new C0726h9(10);

    /* renamed from: w, reason: collision with root package name */
    public static final C0726h9 f12912w = new C0726h9(11);

    /* renamed from: x, reason: collision with root package name */
    public static final C0726h9 f12913x = new C0726h9(12);

    /* renamed from: y, reason: collision with root package name */
    public static final C0726h9 f12914y = new C0726h9(13);

    /* renamed from: z, reason: collision with root package name */
    public static final C0726h9 f12915z = new C0726h9(14);

    /* renamed from: A, reason: collision with root package name */
    public static final C0726h9 f12889A = new C0726h9(15);

    /* renamed from: B, reason: collision with root package name */
    public static final C0726h9 f12890B = new C0726h9(16);

    /* renamed from: C, reason: collision with root package name */
    public static final C0726h9 f12891C = new C0726h9(17);

    public static W2.a a(InterfaceC0306Ie interfaceC0306Ie, String str) {
        String str2;
        Uri parse = Uri.parse(str);
        try {
            L4 g02 = interfaceC0306Ie.g0();
            Jq S5 = interfaceC0306Ie.S();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Xa)).booleanValue() && S5 != null) {
                if (g02 != null && g02.c(parse)) {
                    parse = S5.a(parse, interfaceC0306Ie.getContext(), interfaceC0306Ie.L(), interfaceC0306Ie.d());
                }
            } else if (g02 != null && g02.c(parse)) {
                parse = g02.a(parse, interfaceC0306Ie.getContext(), interfaceC0306Ie.L(), interfaceC0306Ie.d());
            }
        } catch (M4 unused) {
            E1.k.h("Unable to append parameter to URL: ".concat(str));
        }
        HashMap hashMap = new HashMap();
        if (interfaceC0306Ie.q() != null) {
            hashMap = interfaceC0306Ie.q().f15985w0;
        }
        Context context = interfaceC0306Ie.getContext();
        A1.r rVar = A1.r.f67A;
        if (!rVar.f88w.g(context)) {
            str2 = parse.toString();
        } else {
            C0562dd c0562dd = rVar.f88w;
            String a6 = c0562dd.a(context);
            if (a6 == null) {
                str2 = parse.toString();
            } else {
                C1161r7 c1161r7 = AbstractC1293u7.f14551Z;
                B1.r rVar2 = B1.r.f441d;
                String str3 = (String) rVar2.f444c.a(c1161r7);
                String uri = parse.toString();
                C1161r7 c1161r72 = AbstractC1293u7.f14545Y;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar2.f444c;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && uri.contains(str3)) {
                    c0562dd.d(context, a6, (Map) hashMap.get("_ac"));
                    str2 = K.K(context, uri).replace(str3, a6);
                } else if (TextUtils.isEmpty(parse.getQueryParameter("fbs_aeid")) && !((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14539X)).booleanValue()) {
                    String uri2 = K.f(K.K(context, uri), "fbs_aeid", a6).toString();
                    c0562dd.d(context, a6, (Map) hashMap.get("_ac"));
                    str2 = uri2;
                } else {
                    str2 = uri;
                }
            }
        }
        long longValue = ((Long) U7.e.t()).longValue();
        if (longValue > 0 && longValue <= 242402501) {
            Ov r5 = Ov.r(interfaceC0306Ie.T());
            C1375w1 c1375w1 = new C1375w1(2);
            C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
            return At.I(At.X(At.I(r5, Throwable.class, c1375w1, c0250Ad), new C0770i9(str2, 0), c0250Ad), Throwable.class, new C0770i9(str2, 1), c0250Ad);
        }
        return At.Q(str2);
    }

    public static void b(Map map, Ri ri) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.N9)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && ri != null) {
            ri.j0();
        }
    }
}
