package D3;

import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.G;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.LiquidGlassConfigActivity;
import java.util.Collections;
import java.util.List;
import t3.C2136f;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f914k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f915l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f916m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f917n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f918o;

    public /* synthetic */ i(FrameLayout frameLayout, int i6, Object obj, Object obj2, int i7) {
        this.f914k = i7;
        this.f916m = frameLayout;
        this.f915l = i6;
        this.f917n = obj;
        this.f918o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Drawable drawable;
        Drawable drawable2;
        LauncherApps launcherApps;
        switch (this.f914k) {
            case 0:
                s sVar = (s) this.f916m;
                int i6 = this.f915l;
                String str = (String) this.f917n;
                String str2 = (String) this.f918o;
                sVar.getClass();
                List list = s.f958t0;
                if (list == null) {
                    list = Collections.unmodifiableList(s.d());
                    synchronized (s.f959u0) {
                        try {
                            if (s.f958t0 == null) {
                                s.f958t0 = list;
                            } else {
                                list = s.f958t0;
                            }
                        } finally {
                        }
                    }
                }
                sVar.post(new l(sVar, i6, list, str, str2));
                return;
            case 1:
                G g = (G) this.f916m;
                Bitmap bitmap = (Bitmap) this.f917n;
                int i7 = this.f915l;
                Bitmap bitmap2 = (Bitmap) this.f918o;
                LiquidGlassConfigActivity liquidGlassConfigActivity = (LiquidGlassConfigActivity) g.f6965l;
                if (!liquidGlassConfigActivity.f19857f1 && liquidGlassConfigActivity.f19844Y0 == bitmap) {
                    Bitmap bitmap3 = (Bitmap) liquidGlassConfigActivity.f19846Z0.get(Integer.valueOf(i7));
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        if (bitmap3 != bitmap2 && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        bitmap2 = bitmap3;
                    } else {
                        liquidGlassConfigActivity.f19846Z0.put(Integer.valueOf(i7), bitmap2);
                    }
                    if (liquidGlassConfigActivity.f19856e1 == i7 && liquidGlassConfigActivity.f19806A0.f20204r && !liquidGlassConfigActivity.f19857f1 && !bitmap2.isRecycled()) {
                        liquidGlassConfigActivity.f19859g1 = i7;
                        liquidGlassConfigActivity.f19848a1 = bitmap2;
                        liquidGlassConfigActivity.L(bitmap2);
                        return;
                    }
                    return;
                }
                if (bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    return;
                }
                return;
            case 2:
                ShortcutInfo shortcutInfo = (ShortcutInfo) this.f917n;
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f916m;
                int i8 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.w1;
                int i9 = this.f915l;
                if (i9 == i8) {
                    if (f3.e && (launcherApps = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24164b1) != null) {
                        try {
                            drawable = launcherApps.getShortcutIconDrawable(shortcutInfo, 0);
                        } catch (Throwable unused) {
                        }
                        drawable2 = drawable;
                        if (drawable2 == null) {
                            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.post(new i(sharedPreferencesOnSharedPreferenceChangeListenerC2135e, i9, (C2136f) this.f918o, drawable2, 3));
                            return;
                        }
                        return;
                    }
                    drawable = null;
                    drawable2 = drawable;
                    if (drawable2 == null) {
                    }
                } else {
                    return;
                }
                break;
            default:
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f916m;
                if (this.f915l == sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.w1 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24153P0) {
                    C2136f c2136f = (C2136f) this.f917n;
                    if (c2136f.getParent() == sharedPreferencesOnSharedPreferenceChangeListenerC2135e2) {
                        c2136f.setIcon((Drawable) this.f918o);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ i(G g, Bitmap bitmap, int i6, Bitmap bitmap2) {
        this.f914k = 1;
        this.f916m = g;
        this.f917n = bitmap;
        this.f915l = i6;
        this.f918o = bitmap2;
    }
}
