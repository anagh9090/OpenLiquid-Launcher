package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.qp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1143qp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final String f13895a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13896b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13897c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13898d;
    public final boolean e;

    public C1143qp(String str, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f13895a = str;
        this.f13896b = z5;
        this.f13897c = z6;
        this.f13898d = z7;
        this.e = z8;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f13895a;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean z5 = this.f13896b;
        bundle.putInt("test_mode", z5 ? 1 : 0);
        boolean z6 = this.f13897c;
        bundle.putInt("linked_device", z6 ? 1 : 0);
        if (z5 || z6) {
            C1161r7 c1161r7 = AbstractC1293u7.o8;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                bundle.putInt("risd", !this.f13898d ? 1 : 0);
            }
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.s8)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.e);
            }
        }
    }
}
