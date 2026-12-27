package com.google.android.gms.ads.internal.util;

import B1.C0035p;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;

/* loaded from: classes.dex */
public class K extends com.bumptech.glide.manager.e {
    @Override // com.bumptech.glide.manager.e
    public final boolean q(Activity activity, Configuration configuration) {
        int i6;
        boolean z5;
        boolean isInMultiWindowMode;
        C1161r7 c1161r7 = AbstractC1293u7.f14645o4;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            return false;
        }
        C1161r7 c1161r72 = AbstractC1293u7.f14657q4;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
            isInMultiWindowMode = activity.isInMultiWindowMode();
            return isInMultiWindowMode;
        }
        E1.f fVar = C0035p.f435f.f436a;
        int n2 = E1.f.n(activity, configuration.screenHeightDp);
        int k5 = E1.f.k(activity.getResources().getDisplayMetrics(), configuration.screenWidthDp);
        WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
        J j6 = A1.r.f67A.f70c;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i7 = displayMetrics.heightPixels;
        int i8 = displayMetrics.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            i6 = activity.getResources().getDimensionPixelSize(identifier);
        } else {
            i6 = 0;
        }
        int intValue = ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14634m4)).intValue() * ((int) Math.round(activity.getResources().getDisplayMetrics().density + 0.5d));
        if (Math.abs(i7 - (n2 + i6)) <= intValue) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && Math.abs(i8 - k5) <= intValue) {
            return false;
        }
        return true;
    }
}
