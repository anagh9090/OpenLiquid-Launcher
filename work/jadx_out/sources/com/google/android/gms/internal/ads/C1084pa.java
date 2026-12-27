package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.pa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1084pa implements InterfaceC1339v9 {

    /* renamed from: a, reason: collision with root package name */
    public final C0646fa f13544a;

    /* renamed from: b, reason: collision with root package name */
    public final C0264Cd f13545b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A1.c f13546c;

    public C1084pa(A1.c cVar, C0646fa c0646fa, C0264Cd c0264Cd) {
        this.f13546c = cVar;
        this.f13544a = c0646fa;
        this.f13545b = c0264Cd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1339v9
    public final void a(JSONObject jSONObject) {
        C0646fa c0646fa = this.f13544a;
        C0264Cd c0264Cd = this.f13545b;
        try {
            try {
                c0264Cd.b(((InterfaceC0908la) this.f13546c.f7b).e(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e) {
                c0264Cd.c(e);
            }
        } finally {
            c0646fa.l();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1339v9
    public final void e(String str) {
        C0646fa c0646fa = this.f13544a;
        C0264Cd c0264Cd = this.f13545b;
        try {
            if (str == null) {
                c0264Cd.c(new Exception());
            } else {
                c0264Cd.c(new Exception(str));
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            c0646fa.l();
            throw th;
        }
        c0646fa.l();
    }
}
