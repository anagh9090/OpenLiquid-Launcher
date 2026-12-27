package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Fg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0288Fg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8204a;

    /* renamed from: b, reason: collision with root package name */
    public final Ah f8205b;

    public /* synthetic */ C0288Fg(Ah ah, int i6) {
        this.f8204a = i6;
        this.f8205b = ah;
    }

    public Boolean a() {
        boolean z5 = true;
        if (this.f8205b.a().a() == null) {
            if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14533V4)).booleanValue()) {
                z5 = false;
            }
        }
        return Boolean.valueOf(z5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) == false) goto L21;
     */
    @Override // com.google.android.gms.internal.ads.CC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e() {
        String valueOf;
        switch (this.f8204a) {
            case 0:
                return a();
            case 1:
                if (this.f8205b.a().f8786o.f1772l == 3) {
                    return EnumC1117q6.REWARDED_INTERSTITIAL;
                }
                return EnumC1117q6.REWARD_BASED_VIDEO_AD;
            case 2:
                if (this.f8205b.a().f8786o.f1772l == 3) {
                    return "rewarded_interstitial";
                }
                return "rewarded";
            case 3:
                Iq a6 = this.f8205b.a();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.y6)).booleanValue()) {
                    B1.V0 v02 = a6.f8777d;
                    String str = v02.f343H;
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            valueOf = new JSONObject(str).getString("request_id");
                            break;
                        } catch (JSONException unused) {
                        }
                    }
                    B1.N n2 = v02.f338C;
                    if (n2 != null) {
                        try {
                            valueOf = new JSONObject(n2.f325k).getString("request_id");
                            break;
                        } catch (JSONException unused2) {
                        }
                    }
                }
                valueOf = String.valueOf(C0035p.f435f.e.nextInt() & Integer.MAX_VALUE);
                Ct.C(valueOf);
                return valueOf;
            case 4:
                Ct.C(AbstractC0257Bd.f7309a);
                return new Io(2, this.f8205b.a());
            default:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new Po(c0250Ad, this.f8205b.a(), 1);
        }
    }
}
