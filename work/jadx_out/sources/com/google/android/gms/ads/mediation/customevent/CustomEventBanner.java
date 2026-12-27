package com.google.android.gms.ads.mediation.customevent;

import G1.d;
import H1.a;
import H1.b;
import android.content.Context;
import android.os.Bundle;
import u1.C2149e;

@Deprecated
/* loaded from: classes.dex */
public interface CustomEventBanner extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, b bVar, String str, C2149e c2149e, d dVar, Bundle bundle);
}
