package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* loaded from: classes.dex */
public final /* synthetic */ class Yl implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0910lc f11066b;

    public /* synthetic */ Yl(C0910lc c0910lc, int i6) {
        this.f11065a = i6;
        this.f11066b = c0910lc;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        InputStream inputStream = (InputStream) obj;
        switch (this.f11065a) {
            case 0:
                return At.Q(new C1052om(inputStream, this.f11066b));
            case 1:
                return At.Q(new C1052om(inputStream, this.f11066b));
            default:
                String str = new String(Zu.a(inputStream), AbstractC1498yt.f15670c);
                C0910lc c0910lc = this.f11066b;
                c0910lc.f12939t = str;
                return At.Q(c0910lc);
        }
    }
}
