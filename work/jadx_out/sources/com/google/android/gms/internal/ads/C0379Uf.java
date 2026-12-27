package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Uf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379Uf implements InterfaceC0343Of {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10454a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10455b;

    public /* synthetic */ C0379Uf(int i6, Object obj) {
        this.f10454a = i6;
        this.f10455b = obj;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0343Of
    public final void a(HashMap hashMap) {
        switch (this.f10454a) {
            case 0:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w9)).booleanValue()) {
                    At.L(Ov.r(((C0533cs) this.f10455b).a(true)), Throwable.class, new C0373Tf(0), AbstractC0257Bd.f7309a);
                    return;
                }
                return;
            case 1:
                String str = (String) hashMap.get("render_in_browser");
                if (!TextUtils.isEmpty(str)) {
                    try {
                        C1495yq c1495yq = (C1495yq) this.f10455b;
                        if (Boolean.parseBoolean(str)) {
                            c1495yq.c(1, 2);
                        } else {
                            c1495yq.c(2, 1);
                        }
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Invalid render_in_browser state", e);
                    }
                }
                return;
            default:
                CookieManager cookieManager = (CookieManager) this.f10455b;
                if (cookieManager != null) {
                    if (((String) hashMap.get("clear")) != null) {
                        String str2 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14440F0);
                        String cookie = cookieManager.getCookie(str2);
                        if (cookie != null) {
                            List v5 = Cl.q(new C1454xt(';')).v(cookie);
                            for (int i6 = 0; i6 < v5.size(); i6++) {
                                String str3 = (String) v5.get(i6);
                                Cl q5 = Cl.q(new C1454xt('='));
                                str3.getClass();
                                Jt jt = (Jt) ((Kt) q5.f7545l).m(q5, str3);
                                if (jt.hasNext()) {
                                    cookieManager.setCookie(str2, String.valueOf((String) jt.next()).concat(String.valueOf((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14659r0))));
                                } else {
                                    throw new IndexOutOfBoundsException("position (0) must be less than the number of elements that remained (0)");
                                }
                            }
                            return;
                        }
                        return;
                    }
                    String str4 = (String) hashMap.get("cookie");
                    if (!TextUtils.isEmpty(str4)) {
                        cookieManager.setCookie((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14440F0), str4);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public C0379Uf() {
        this.f10454a = 2;
        A1.r.f67A.e.getClass();
        this.f10455b = com.bumptech.glide.manager.e.m();
    }
}
