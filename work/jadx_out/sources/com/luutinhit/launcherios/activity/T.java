package com.luutinhit.launcherios.activity;

import android.R;
import android.content.Intent;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcherios.MainActivity;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import m4.C1964a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final /* synthetic */ class T implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19933k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f19934l;

    public /* synthetic */ T(int i6, Object obj) {
        this.f19933k = i6;
        this.f19934l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6 = 1;
        Object obj = this.f19934l;
        switch (this.f19933k) {
            case 0:
                int i7 = WallpaperActivity.AnonymousClass8.f20017b;
                WallpaperActivity.AnonymousClass8 anonymousClass8 = (WallpaperActivity.AnonymousClass8) obj;
                anonymousClass8.getClass();
                int i8 = WallpaperActivity.f19971E0;
                WallpaperActivity.this.T(false);
                return;
            case 1:
                int i9 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = (IconChangeActivity) obj;
                iconChangeActivity.f19779L.setVisibility(0);
                SmoothButton smoothButton = iconChangeActivity.f19780M;
                if (smoothButton != null) {
                    smoothButton.setEnabled(false);
                }
                C2019b P5 = new C2018a(new r(iconChangeActivity, i6)).P(AbstractC2142f.f24195b);
                g4.e a6 = g4.b.a();
                C1964a c1964a = new C1964a(new C1694q(iconChangeActivity, i6), new C1694q(iconChangeActivity, 2), i6);
                try {
                    P5.N(new RunnableC1991b(c1964a, a6, 1));
                    iconChangeActivity.f19788U.a(c1964a);
                    return;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    throw Up.h(th, "subscribeActual failed", th);
                }
            case 2:
                RatingActivity ratingActivity = (RatingActivity) obj;
                ratingActivity.f19918G = null;
                if (!ratingActivity.isFinishing() && !ratingActivity.isDestroyed()) {
                    ratingActivity.finish();
                    return;
                }
                return;
            case 3:
                int i10 = SplashActivity.f19921M;
                SplashActivity splashActivity = (SplashActivity) obj;
                if (!splashActivity.isFinishing() && !splashActivity.isDestroyed()) {
                    splashActivity.startActivity(new Intent(splashActivity, (Class<?>) MainActivity.class));
                    splashActivity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    splashActivity.finish();
                    return;
                }
                return;
            default:
                androidx.work.impl.constraints.trackers.e eVar = (androidx.work.impl.constraints.trackers.e) obj;
                eVar.getClass();
                int i11 = WallpaperActivity.f19971E0;
                ((WallpaperActivity) eVar.f6653b).T(false);
                return;
        }
    }
}
