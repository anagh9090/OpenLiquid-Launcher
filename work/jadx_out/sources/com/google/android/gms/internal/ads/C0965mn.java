package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* renamed from: com.google.android.gms.internal.ads.mn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0965mn extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final Mn f13163a;

    public C0965mn(Mn mn) {
        this.f13163a = mn;
    }

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int overrideNetworkType;
        boolean z5;
        overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        int i6 = 5;
        if (overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5) {
            z5 = true;
        } else {
            z5 = false;
        }
        Mn mn = this.f13163a;
        if (true == z5) {
            i6 = 10;
        }
        Mn.g(mn, i6);
    }
}
