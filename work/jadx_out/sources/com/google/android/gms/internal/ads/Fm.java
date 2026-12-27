package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Fm implements InterfaceC0837jr {

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f8220n = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);

    /* renamed from: k, reason: collision with root package name */
    public final String f8221k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1320ur f8222l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1496yr f8223m;

    public Fm(String str, RunnableC1496yr runnableC1496yr, InterfaceC1320ur interfaceC1320ur) {
        this.f8221k = str;
        this.f8223m = runnableC1496yr;
        this.f8222l = interfaceC1320ur;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public final Object k(Object obj) {
        Xl xl;
        String str;
        String str2;
        Em em = (Em) obj;
        int optInt = em.f7923a.optInt("http_timeout_millis", 60000);
        C0954mc c0954mc = em.f7924b;
        int i6 = c0954mc.g;
        InterfaceC1320ur interfaceC1320ur = this.f8222l;
        RunnableC1496yr runnableC1496yr = this.f8223m;
        if (i6 == -2) {
            HashMap hashMap = new HashMap();
            if (c0954mc.e) {
                String str3 = this.f8221k;
                if (!TextUtils.isEmpty(str3)) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14445G0)).booleanValue()) {
                        if (TextUtils.isEmpty(str3)) {
                            str2 = "";
                        } else {
                            Matcher matcher = f8220n.matcher(str3);
                            str2 = "";
                            while (matcher.find()) {
                                String group = matcher.group(1);
                                if (group != null) {
                                    Locale locale = Locale.ROOT;
                                    if (group.toLowerCase(locale).startsWith("id=") || group.toLowerCase(locale).startsWith("ide=")) {
                                        if (!TextUtils.isEmpty(str2)) {
                                            str2 = str2.concat("; ");
                                        }
                                        str2 = str2.concat(group);
                                    }
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            hashMap.put("Cookie", str2);
                        }
                    } else {
                        hashMap.put("Cookie", str3);
                    }
                }
            }
            if (c0954mc.f13120d) {
                Cl.f(hashMap, em.f7923a);
            }
            String str4 = c0954mc.f13119c;
            if (TextUtils.isEmpty(str4)) {
                str4 = "";
            }
            interfaceC1320ur.g(true);
            runnableC1496yr.a(interfaceC1320ur);
            return new Cm(c0954mc.f13121f, optInt, hashMap, str4.getBytes(AbstractC1498yt.f15670c), "", c0954mc.f13120d);
        }
        if (i6 == 1) {
            List list = c0954mc.f13117a;
            if (list == null) {
                str = "";
            } else {
                str = TextUtils.join(", ", list);
                E1.k.e(str);
            }
            xl = new Xl(2, "Error building request URL: ".concat(String.valueOf(str)));
        } else {
            xl = new Xl(1);
        }
        interfaceC1320ur.f(xl);
        interfaceC1320ur.g(false);
        runnableC1496yr.a(interfaceC1320ur);
        throw xl;
    }
}
