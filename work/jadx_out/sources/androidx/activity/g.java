package androidx.activity;

import A3.h;
import androidx.fragment.app.B;
import androidx.fragment.app.u;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final h f4809a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f4810b = new ArrayDeque();

    public g(h hVar) {
        this.f4809a = hVar;
    }

    public final void a(r rVar, u uVar) {
        t u4 = rVar.u();
        if (u4.f6293c == EnumC0210m.f6282k) {
            return;
        }
        uVar.f6227b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, u4, uVar));
    }

    public final void b() {
        Iterator descendingIterator = this.f4810b.descendingIterator();
        while (descendingIterator.hasNext()) {
            u uVar = (u) descendingIterator.next();
            if (uVar.f6226a) {
                switch (uVar.f6228c) {
                    case 0:
                        B b2 = (B) uVar.f6229d;
                        b2.t(true);
                        if (b2.f6013h.f6226a) {
                            b2.G();
                            return;
                        } else {
                            b2.g.b();
                            return;
                        }
                    case 1:
                        int i6 = WallpaperActivity.f19971E0;
                        WallpaperActivity wallpaperActivity = (WallpaperActivity) uVar.f6229d;
                        if (!wallpaperActivity.f20006p0.get()) {
                            if (wallpaperActivity.Y()) {
                                wallpaperActivity.X();
                                return;
                            } else {
                                if (wallpaperActivity.f0) {
                                    wallpaperActivity.R(true);
                                    return;
                                }
                                uVar.f6226a = false;
                                wallpaperActivity.finish();
                                wallpaperActivity.overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
                                return;
                            }
                        }
                        return;
                    case 2:
                        int i7 = PopularThemesActivity.f20371k0;
                        PopularThemesActivity popularThemesActivity = (PopularThemesActivity) uVar.f6229d;
                        if (popularThemesActivity.f20398h0) {
                            popularThemesActivity.G(false);
                            return;
                        } else {
                            popularThemesActivity.finish();
                            popularThemesActivity.overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
                            return;
                        }
                    default:
                        int i8 = ThemeStudioActivity.f20401L0;
                        ((ThemeStudioActivity) uVar.f6229d).I();
                        return;
                }
            }
        }
        h hVar = this.f4809a;
        if (hVar != null) {
            hVar.run();
        }
    }
}
