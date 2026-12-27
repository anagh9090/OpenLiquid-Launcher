package com.luutinhit.launcherios.themestudio;

import android.content.Intent;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20486k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ThemeStudioActivity f20487l;

    public /* synthetic */ k(ThemeStudioActivity themeStudioActivity, int i6) {
        this.f20486k = i6;
        this.f20487l = themeStudioActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20486k) {
            case 0:
                ThemeStudioActivity themeStudioActivity = this.f20487l;
                if (!themeStudioActivity.f20420N && themeStudioActivity.f20455x0 != null) {
                    ArrayList e = P3.g.e(themeStudioActivity.f20416K.f2565b);
                    themeStudioActivity.f20419M = e;
                    O3.b bVar = themeStudioActivity.f20455x0;
                    ArrayList arrayList = bVar.f2320o;
                    arrayList.clear();
                    arrayList.addAll(e);
                    bVar.f2326u++;
                    bVar.f2325t.clear();
                    bVar.f2324s.evictAll();
                    bVar.f();
                    return;
                }
                return;
            case 1:
                this.f20487l.finish();
                return;
            case 2:
                int i6 = ThemeStudioActivity.f20401L0;
                this.f20487l.R();
                return;
            case 3:
                ThemeStudioActivity themeStudioActivity2 = this.f20487l;
                themeStudioActivity2.f20410H.post(new k(themeStudioActivity2, 0));
                return;
            case 4:
                ThemeStudioActivity themeStudioActivity3 = this.f20487l;
                if (!themeStudioActivity3.f20420N && themeStudioActivity3.f20435c0 != themeStudioActivity3.f20434b0) {
                    themeStudioActivity3.f0.setImageDrawable(null);
                    ThemeStudioActivity.L(themeStudioActivity3.f20435c0);
                    themeStudioActivity3.f20435c0 = null;
                    return;
                }
                return;
            case 5:
                ThemeStudioActivity themeStudioActivity4 = this.f20487l;
                if (!themeStudioActivity4.f20420N && themeStudioActivity4.f20435c0 != themeStudioActivity4.f20434b0) {
                    themeStudioActivity4.f20437e0.setImageDrawable(null);
                    ThemeStudioActivity.L(themeStudioActivity4.f20435c0);
                    themeStudioActivity4.f20435c0 = null;
                    return;
                }
                return;
            case 6:
                int i7 = ThemeStudioActivity.f20401L0;
                this.f20487l.G();
                return;
            default:
                int i8 = ThemeStudioActivity.f20401L0;
                ThemeStudioActivity themeStudioActivity5 = this.f20487l;
                themeStudioActivity5.f20405D0.Y(new Intent(themeStudioActivity5, (Class<?>) WallpaperActivity.class));
                themeStudioActivity5.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                return;
        }
    }
}
