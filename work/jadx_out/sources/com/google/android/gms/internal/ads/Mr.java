package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Mr {

    /* renamed from: a, reason: collision with root package name */
    public final Tn f9374a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9375b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9376c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9377d;
    public final Context e;

    /* renamed from: f, reason: collision with root package name */
    public final Fq f9378f;
    public final Gq g;

    /* renamed from: h, reason: collision with root package name */
    public final C0162a f9379h;

    /* renamed from: i, reason: collision with root package name */
    public final L4 f9380i;

    public Mr(Tn tn, E1.a aVar, String str, String str2, Context context, Fq fq, Gq gq, C0162a c0162a, L4 l42) {
        this.f9374a = tn;
        this.f9375b = aVar.f1050k;
        this.f9376c = str;
        this.f9377d = str2;
        this.e = context;
        this.f9378f = fq;
        this.g = gq;
        this.f9379h = c0162a;
        this.f9380i = l42;
    }

    public static String c(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final ArrayList a(Eq eq, C1539zq c1539zq, List list) {
        return b(eq, c1539zq, false, "", "", list);
    }

    public final ArrayList b(Eq eq, C1539zq c1539zq, boolean z5, String str, String str2, List list) {
        String str3;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z6 = true;
            if (true != z5) {
                str3 = "0";
            } else {
                str3 = "1";
            }
            String c6 = c(c(c((String) it.next(), "@gw_adlocid@", ((Iq) eq.f7932a.f11062l).f8778f), "@gw_adnetrefresh@", str3), "@gw_sdkver@", this.f9375b);
            if (c1539zq != null) {
                c6 = K.B(c(c(c(c6, "@gw_qdata@", c1539zq.f15987y), "@gw_adnetid@", c1539zq.f15986x), "@gw_allocid@", c1539zq.f15984w), this.e, c1539zq.f15939W, c1539zq.f15985w0);
            }
            Tn tn = this.f9374a;
            String c7 = c(c(c(c(c6, "@gw_adnetstatus@", tn.c()), "@gw_ttr@", Long.toString(tn.a(), 10)), "@gw_seqnum@", this.f9376c), "@gw_sessid@", this.f9377d);
            boolean z7 = false;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14592f3)).booleanValue() && !TextUtils.isEmpty(str)) {
                z7 = true;
            }
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean z8 = !isEmpty;
            if (!z7) {
                if (isEmpty) {
                    arrayList.add(c7);
                }
            } else {
                z6 = z8;
            }
            if (this.f9380i.c(Uri.parse(c7))) {
                Uri.Builder buildUpon = Uri.parse(c7).buildUpon();
                if (z7) {
                    buildUpon = buildUpon.appendQueryParameter("ms", str);
                }
                if (z6) {
                    buildUpon = buildUpon.appendQueryParameter("attok", str2);
                }
                c7 = buildUpon.build().toString();
            }
            arrayList.add(c7);
        }
        return arrayList;
    }
}
