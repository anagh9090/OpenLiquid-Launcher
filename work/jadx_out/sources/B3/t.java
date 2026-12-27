package B3;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.location.Location;
import android.os.BatteryManager;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.G;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1674z;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.BaseWeatherWidget;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcherios.activity.AnimationsActivity;
import com.luutinhit.launcherios.activity.LiquidGlassConfigActivity;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.weather.WeatherActivity;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Daily;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Temp;
import d4.AbstractC1725a;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import l3.C1893f;
import o3.ViewOnClickListenerC1988d;
import p3.C2012g;
import r0.AbstractC2049D;
import s3.C2119h;
import t3.C2136f;
import w3.AbstractC2185g;
import w3.O;
import w3.P;
import w3.j0;
import w3.k0;

/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f591k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f592l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f593m;

    public /* synthetic */ t(int i6, Object obj, Object obj2) {
        this.f591k = i6;
        this.f592l = obj;
        this.f593m = obj2;
    }

    private final void a() {
        int i6;
        Intent registerReceiver;
        BatteryWidget batteryWidget = (BatteryWidget) this.f592l;
        Context context = (Context) this.f593m;
        if (context != null) {
            int i7 = BatteryWidget.f18522I1;
            batteryWidget.getClass();
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager == null || (i6 = batteryManager.getIntProperty(4)) <= 0) {
                try {
                    if (f3.f18256i) {
                        registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
                    } else {
                        registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    }
                    i6 = BatteryWidget.K0(registerReceiver);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            batteryWidget.f18531b1.post(new G.l(i6, 2, batteryWidget));
        }
        i6 = 0;
        batteryWidget.f18531b1.post(new G.l(i6, 2, batteryWidget));
    }

    private final void b() {
        k0 k0Var = (k0) this.f592l;
        int i6 = k0Var.f24797a.getInt("current_weather_code", -1);
        if (i6 >= 0) {
            int q5 = com.luutinhit.weather.network.n.q(i6, k0Var.f("current_weather_icon"));
            ImageView imageView = (ImageView) this.f593m;
            imageView.postOnAnimation(new G.l(q5, 3, imageView));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (r2.isRecycled() != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        r2.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        boolean z5;
        Context context = (Context) this.f592l;
        WallpaperManager wallpaperManager = (WallpaperManager) this.f593m;
        int i6 = AnimationsActivity.f19667Y;
        Bitmap bitmap = null;
        try {
            int[] n2 = C1893f.n(context);
            int i7 = n2[0];
            int i8 = n2[1];
            File o5 = C1893f.o(context);
            if (o5 != null && o5.exists() && o5.length() > 0) {
                bitmap = C1893f.g(o5, i7, i8);
            }
            if (bitmap == null) {
                bitmap = C1893f.h(context, i7, i8);
                z5 = true;
            } else {
                z5 = false;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                if (z5) {
                    C1893f.w(context, "wallpaper", bitmap, 100);
                }
                C1893f.q(context, wallpaperManager, bitmap.getWidth(), bitmap.getHeight());
                boolean z6 = f3.f18254f;
                if (z6) {
                    com.luutinhit.launcher6.compat.u.k(wallpaperManager, bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
                } else {
                    wallpaperManager.setBitmap(bitmap);
                }
                if (z6) {
                    int a6 = com.luutinhit.launcher6.compat.u.a(wallpaperManager);
                    e5.b.x(context).edit().putInt("wallpaper_id", a6).apply();
                    Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                    intent.setPackage(context.getPackageName());
                    intent.putExtra("extra_sync_prefs_only", true);
                    intent.putExtra("extra_wallpaper_id", a6);
                    context.sendBroadcast(intent);
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }

    private final void d() {
        Bitmap bitmap;
        LiquidGlassConfigActivity liquidGlassConfigActivity = (LiquidGlassConfigActivity) this.f592l;
        ArrayList arrayList = (ArrayList) this.f593m;
        synchronized (liquidGlassConfigActivity.f19842X0) {
            try {
                bitmap = liquidGlassConfigActivity.f19844Y0;
                liquidGlassConfigActivity.f19844Y0 = null;
                Bitmap bitmap2 = liquidGlassConfigActivity.j1;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    liquidGlassConfigActivity.j1.recycle();
                }
                liquidGlassConfigActivity.j1 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            Bitmap bitmap3 = (Bitmap) obj;
            if (bitmap3 != null && !bitmap3.isRecycled() && bitmap3 != bitmap) {
                bitmap3.recycle();
            }
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    private final void e() {
        int i6 = WallpaperActivity.f19971E0;
        ((InputMethodManager) this.f592l).showSoftInput((View) this.f593m, 1);
    }

    private final void f() {
        PopularThemesActivity popularThemesActivity = (PopularThemesActivity) this.f592l;
        P3.d dVar = (P3.d) this.f593m;
        if (popularThemesActivity.f20399i0) {
            dVar.e();
            return;
        }
        P3.d dVar2 = popularThemesActivity.f20377L;
        popularThemesActivity.f20377L = dVar;
        O3.e eVar = popularThemesActivity.f20394c0;
        eVar.f2354p = dVar;
        eVar.f2360v++;
        eVar.f2359u.clear();
        eVar.f2358t.evictAll();
        eVar.f();
        if (dVar2 != null && dVar2 != dVar && !popularThemesActivity.f20372G.isShutdown()) {
            try {
                popularThemesActivity.f20372G.execute(new l(15, dVar2));
            } catch (Throwable unused) {
            }
        }
    }

    private final void g() {
        PopularThemesActivity popularThemesActivity = (PopularThemesActivity) this.f592l;
        Context context = (Context) this.f593m;
        if (popularThemesActivity.f20399i0) {
            return;
        }
        popularThemesActivity.f20373H.post(new t(14, popularThemesActivity, P3.d.b(context)));
    }

    private final void h() {
        ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f592l;
        Context context = (Context) this.f593m;
        if (themeStudioActivity.f20420N) {
            return;
        }
        themeStudioActivity.f20410H.post(new t(19, themeStudioActivity, P3.d.b(context)));
    }

    private final void i() {
        int i6 = ThemeStudioActivity.f20401L0;
        ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f592l;
        themeStudioActivity.getClass();
        LinearLayout linearLayout = (LinearLayout) this.f593m;
        linearLayout.setAlpha(1.0f);
        linearLayout.setTranslationX(0.0f);
        themeStudioActivity.R();
    }

    private final void j() {
        ImageView imageView;
        ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f592l;
        Bitmap[] bitmapArr = (Bitmap[]) this.f593m;
        int i6 = 0;
        if (themeStudioActivity.f20420N) {
            int length = bitmapArr.length;
            while (i6 < length) {
                ThemeStudioActivity.L(bitmapArr[i6]);
                i6++;
            }
            return;
        }
        themeStudioActivity.f20436d0 = bitmapArr;
        Q3.n nVar = themeStudioActivity.f20451t0;
        nVar.getClass();
        while (i6 < Math.min(3, bitmapArr.length)) {
            Bitmap bitmap = bitmapArr[i6];
            if (bitmap != null && !bitmap.isRecycled() && (imageView = nVar.g[i6]) != null) {
                imageView.setImageBitmap(bitmapArr[i6]);
            }
            i6++;
        }
    }

    private final void k() {
        ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f592l;
        P3.d dVar = (P3.d) this.f593m;
        if (themeStudioActivity.f20420N) {
            dVar.e();
            return;
        }
        P3.d dVar2 = themeStudioActivity.f20414J;
        if (dVar2 != null) {
            dVar2.e();
        }
        themeStudioActivity.f20414J = dVar;
        themeStudioActivity.f20445n0.setHomeScreenSnapshot(dVar);
    }

    private final void l() {
        int i6 = WeatherActivity.f20788g0;
        MobileAds.a((Context) this.f592l, new H3.d(1, (WeakReference) this.f593m));
    }

    private final void m() {
        J4.b bVar = WeatherFragment.f20814Y0;
        if (((WeatherFragment) this.f592l).g0()) {
            ((Runnable) this.f593m).run();
        }
    }

    private final void n() {
        CopyOnWriteArrayList copyOnWriteArrayList = ((d4.m) this.f592l).f21197c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            com.luutinhit.weather.network.o oVar = (com.luutinhit.weather.network.o) weakReference.get();
            if (oVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                oVar.h((DailyResponse) this.f593m);
            }
        }
    }

    private final void o() {
        Location e;
        com.luutinhit.weather.network.d dVar;
        String str;
        d4.m mVar = (d4.m) this.f592l;
        Context context = (Context) this.f593m;
        mVar.getClass();
        try {
            if (j0.y(context) && com.luutinhit.weather.network.c.c(context) && !AbstractC1725a.b(context) && (e = com.luutinhit.weather.network.j.e(context, 1800000L)) != null) {
                double latitude = e.getLatitude();
                double longitude = e.getLongitude();
                if (com.luutinhit.weather.network.n.w(context, latitude, longitude)) {
                    boolean v5 = com.luutinhit.weather.network.n.v(context);
                    if (v5) {
                        dVar = com.luutinhit.weather.network.d.f20909l;
                    } else {
                        dVar = com.luutinhit.weather.network.d.f20908k;
                    }
                    mVar.f21195a = dVar;
                    if (v5) {
                        str = "C";
                    } else {
                        str = "F";
                    }
                    String str2 = str;
                    String e4 = com.luutinhit.weather.network.n.e();
                    String str3 = str2 + "|" + e4;
                    synchronized (mVar.f21198d) {
                        try {
                            if (mVar.l(str3)) {
                                mVar.f21199f = true;
                                return;
                            }
                            mVar.e = true;
                            mVar.f21199f = false;
                            mVar.g = SystemClock.elapsedRealtime();
                            mVar.f21200h = str3;
                            int i6 = mVar.f21203k + 1;
                            mVar.f21203k = i6;
                            mVar.p(context, latitude, longitude, true, v5, str2, e4, i6);
                            com.luutinhit.weather.network.n.H(context, latitude, longitude);
                        } finally {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private final void p() {
        CopyOnWriteArrayList copyOnWriteArrayList = ((d4.m) this.f592l).f21197c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            com.luutinhit.weather.network.o oVar = (com.luutinhit.weather.network.o) weakReference.get();
            if (oVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                oVar.e((HourlyResponse) this.f593m);
            }
        }
    }

    private final void q() {
        com.luutinhit.weather.network.m mVar = (com.luutinhit.weather.network.m) this.f592l;
        CurrentResponse currentResponse = mVar.f20956b;
        com.luutinhit.weather.network.o oVar = (com.luutinhit.weather.network.o) this.f593m;
        if (currentResponse != null) {
            String str = mVar.f20955a;
            if (TextUtils.isEmpty(str)) {
                str = currentResponse.getName();
            }
            oVar.f(str, currentResponse, null);
        }
        HourlyResponse hourlyResponse = mVar.f20957c;
        if (hourlyResponse != null) {
            oVar.e(hourlyResponse);
        }
        DailyResponse dailyResponse = mVar.f20958d;
        if (dailyResponse != null) {
            oVar.h(dailyResponse);
        }
    }

    private final void r() {
        if (((AtomicBoolean) this.f592l).compareAndSet(false, true)) {
            ((d4.j) this.f593m).a(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x022b A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:4:0x0014, B:6:0x001a, B:9:0x0022, B:11:0x007d, B:14:0x0087, B:16:0x008d, B:17:0x00a0, B:19:0x00aa, B:20:0x00bc, B:22:0x00e5, B:23:0x00ec, B:25:0x00f2, B:26:0x00f9, B:29:0x0114, B:32:0x012a, B:33:0x013b, B:35:0x015b, B:36:0x0161, B:38:0x01a4, B:41:0x01ab, B:42:0x01aa, B:43:0x01b4, B:45:0x01bb, B:46:0x01c4, B:48:0x01c8, B:49:0x01d1, B:51:0x01d5, B:52:0x01de, B:54:0x01e2, B:66:0x0215, B:68:0x022b, B:69:0x022e, B:74:0x0236, B:77:0x0201, B:80:0x012f, B:82:0x00f7, B:83:0x00ea, B:84:0x009d, B:65:0x0204), top: B:3:0x0014, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void s() {
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        int min;
        int i8;
        n3.g gVar;
        float f6;
        View view = (View) this.f593m;
        n3.j jVar = (n3.j) this.f592l;
        float f7 = jVar.f23177Y0;
        int[] iArr = jVar.f23174W1;
        int[] iArr2 = jVar.f23176X1;
        Launcher launcher = jVar.f23163Q0;
        if (launcher != null) {
            try {
                if (launcher.isShaking() && launcher.showingEditMenu) {
                    n3.d dVar = jVar.f23191i1;
                    jVar.removeCallbacks(dVar);
                    jVar.o0();
                    jVar.x0();
                    jVar.f23150C1 = view;
                    jVar.f23153F1 = view.isClickable();
                    jVar.f23202v1 = false;
                    jVar.w1 = false;
                    jVar.f23203x1 = true;
                    jVar.f23204y1 = false;
                    jVar.f23205z1 = 0.0f;
                    jVar.f23148A1 = 0.0f;
                    jVar.f23152E1 = false;
                    view.animate().cancel();
                    view.setVisibility(0);
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    jVar.f23154G1 = view.getLeft();
                    jVar.f23155H1 = view.getTop();
                    jVar.f23156I1 = view.getRight();
                    int bottom = view.getBottom();
                    jVar.f23157J1 = bottom;
                    if (jVar.f23156I1 > jVar.f23154G1 && bottom > jVar.f23155H1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    jVar.f23151D1 = z5;
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        jVar.f23158K1 = textView.getTextColors();
                        jVar.L1 = textView.getCurrentTextColor();
                    } else {
                        jVar.f23158K1 = null;
                    }
                    jVar.f23179Z0 = launcher.isDarkMode;
                    if (launcher.getDeviceProfile() != null) {
                        jVar.U0 = launcher.getDeviceProfile().f();
                        jVar.f23166S0 = launcher.getDeviceProfile().f17776G;
                    }
                    int dimensionPixelSize = jVar.getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height) * 4;
                    jVar.f23173W0 = dimensionPixelSize;
                    view.getLocationOnScreen(iArr2);
                    launcher.getDragLayer().getLocationOnScreen(iArr);
                    int i9 = iArr2[0] - iArr[0];
                    int i10 = iArr2[1] - iArr[1];
                    if (view.getWidth() > 0) {
                        i6 = view.getWidth();
                    } else {
                        i6 = jVar.f23166S0;
                    }
                    if (view.getHeight() > 0) {
                        i7 = view.getHeight();
                    } else {
                        i7 = jVar.f23166S0;
                    }
                    jVar.f23159M1 = i9;
                    jVar.f23160N1 = i10;
                    float f8 = i6 * 0.5f;
                    view.setPivotX(f8);
                    float f9 = i7 * 0.5f;
                    view.setPivotY(f9);
                    if (i9 < jVar.U0 / 2) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    jVar.O1 = z6;
                    int round = i10 + i7 + Math.round(6.0f * f7);
                    boolean z7 = jVar.O1;
                    int i11 = jVar.f23171V0;
                    int i12 = jVar.f23168T0;
                    if (z7) {
                        min = Math.max(i12, i9);
                    } else {
                        min = Math.min((jVar.U0 - i11) - i12, (i9 + i6) - i11);
                    }
                    int max = Math.max(i12, Math.min(min, (jVar.U0 - i11) - i12));
                    int max2 = Math.max(i12, round);
                    int height = launcher.getDragLayer().getHeight();
                    if (height > (i12 * 2) + dimensionPixelSize) {
                        max2 = Math.min(max2, (height - dimensionPixelSize) - i12);
                    }
                    int i13 = max2;
                    jVar.f23170U1 = max;
                    jVar.f23172V1 = i13;
                    float max3 = Math.max(20.0f * f7, Math.min(i6, i7) * 0.78f);
                    jVar.f23162P1 = max3;
                    float f10 = max3 * 0.5f;
                    float f11 = i9 + f8;
                    float f12 = i10 + f9;
                    jVar.f23164Q1 = f11 - f10;
                    jVar.R1 = f12 - f10;
                    jVar.f23167S1 = f11 + f10;
                    jVar.f23169T1 = f12 + f10;
                    DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) jVar.getLayoutParams();
                    ((FrameLayout.LayoutParams) layoutParams).width = i11;
                    ((FrameLayout.LayoutParams) layoutParams).height = dimensionPixelSize;
                    layoutParams.f16728b = max;
                    layoutParams.f16729c = i13;
                    jVar.setLayoutParams(layoutParams);
                    n3.g gVar2 = jVar.f23183b1;
                    if (gVar2 != null) {
                        if (jVar.O1) {
                            f6 = 0.0f;
                        } else {
                            f6 = i11;
                        }
                        gVar2.setPivotX(f6);
                        jVar.f23183b1.setPivotY(0.0f);
                    }
                    jVar.m0();
                    C2136f c2136f = jVar.f23184c1;
                    if (c2136f != null) {
                        c2136f.setPressed(false);
                        jVar.f23184c1.jumpDrawablesToCurrentState();
                    }
                    C2136f c2136f2 = jVar.f23186d1;
                    if (c2136f2 != null) {
                        c2136f2.setPressed(false);
                        jVar.f23186d1.jumpDrawablesToCurrentState();
                    }
                    C2136f c2136f3 = jVar.f23188e1;
                    if (c2136f3 != null) {
                        c2136f3.setPressed(false);
                        jVar.f23188e1.jumpDrawablesToCurrentState();
                    }
                    C2136f c2136f4 = jVar.f23189f1;
                    if (c2136f4 != null) {
                        c2136f4.setPressed(false);
                        jVar.f23189f1.jumpDrawablesToCurrentState();
                    }
                    try {
                        if (jVar.getParent() != null) {
                            launcher.getDragLayer().removeView(jVar);
                        }
                        i8 = 0;
                        try {
                            jVar.f23161P0 = false;
                        } catch (Throwable th) {
                            th = th;
                            th.getMessage();
                            jVar.setVisibility(i8);
                            jVar.setAlpha(0.0f);
                            launcher.getDragLayer().addView(jVar, layoutParams);
                            jVar.f23161P0 = true;
                            jVar.s0(max, i13);
                            jVar.setScaleX(1.0f);
                            jVar.setScaleY(1.0f);
                            jVar.setTranslationX(0.0f);
                            jVar.setTranslationY(0.0f);
                            gVar = jVar.f23183b1;
                            if (gVar != null) {
                            }
                            jVar.removeCallbacks(dVar);
                            jVar.post(dVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i8 = 0;
                    }
                    try {
                        jVar.setVisibility(i8);
                        jVar.setAlpha(0.0f);
                        launcher.getDragLayer().addView(jVar, layoutParams);
                        jVar.f23161P0 = true;
                        jVar.s0(max, i13);
                        jVar.setScaleX(1.0f);
                        jVar.setScaleY(1.0f);
                        jVar.setTranslationX(0.0f);
                        jVar.setTranslationY(0.0f);
                        gVar = jVar.f23183b1;
                        if (gVar != null) {
                            gVar.setAlpha(0.0f);
                        }
                        jVar.removeCallbacks(dVar);
                        jVar.post(dVar);
                    } catch (Throwable th3) {
                        th3.getMessage();
                    }
                }
            } catch (Throwable th4) {
                th4.getMessage();
            }
        }
    }

    private final void t() {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f592l;
        ArrayList arrayList = (ArrayList) this.f593m;
        if (!viewOnClickListenerC1988d.f23338w && viewOnClickListenerC1988d.isAttachedToWindow()) {
            arrayList.size();
            C2012g c2012g = viewOnClickListenerC1988d.f23320A;
            if (c2012g != null) {
                c2012g.w(arrayList);
            }
            RealTimeBlurView realTimeBlurView = viewOnClickListenerC1988d.f23330o;
            if (realTimeBlurView != null) {
                realTimeBlurView.post(new l(25, realTimeBlurView));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x03b3 A[Catch: all -> 0x02c8, TRY_LEAVE, TryCatch #7 {all -> 0x02c8, blocks: (B:106:0x0291, B:108:0x0295, B:110:0x029f, B:112:0x02c4, B:113:0x02cd, B:117:0x02d5, B:121:0x03ab, B:123:0x03b3, B:130:0x0312, B:132:0x0343, B:136:0x035b, B:139:0x0395), top: B:105:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0558 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0563 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x056e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017c A[Catch: all -> 0x0181, TryCatch #3 {all -> 0x0181, blocks: (B:84:0x0136, B:87:0x0158, B:90:0x0163, B:94:0x017c, B:95:0x018a, B:96:0x01be, B:99:0x01e3, B:310:0x016b, B:312:0x016f, B:315:0x0174, B:318:0x0190, B:321:0x019b, B:324:0x01a1, B:327:0x01ac, B:329:0x01b0, B:332:0x01bb), top: B:83:0x0136 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        RecyclerView recyclerView;
        boolean z5;
        boolean contains;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        boolean z6;
        boolean isRecycled;
        Bitmap createBitmap;
        Canvas canvas;
        Paint paint;
        int i6;
        int i7;
        int i8;
        Paint paint2;
        int i9;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        TextPaint textPaint;
        Paint.FontMetrics fontMetrics;
        RectF rectF;
        RectF rectF2;
        float f6;
        float f7;
        float max;
        float f8;
        int i10;
        Bitmap bitmap5;
        int max2;
        Paint paint6;
        RectF rectF3;
        Paint paint7;
        float f9;
        float f10;
        int i11;
        int d6;
        DailyResponse dailyResponse;
        List<Daily> list;
        Temp temp;
        switch (this.f591k) {
            case 0:
                R0.f fVar = (R0.f) this.f592l;
                u uVar = (u) this.f593m;
                fVar.getClass();
                try {
                    WidgetsContainerView widgetsContainerView = (WidgetsContainerView) fVar.f2873l;
                    if (widgetsContainerView.f19413h0 != null && (recyclerView = widgetsContainerView.f19409c0) != null) {
                        AbstractC2049D adapter = recyclerView.getAdapter();
                        WidgetsContainerView widgetsContainerView2 = (WidgetsContainerView) fVar.f2873l;
                        if (adapter == widgetsContainerView2.f19410d0) {
                            C2119h c2119h = widgetsContainerView2.f19413h0;
                            ArrayList arrayList = uVar.f594a;
                            HashMap hashMap = uVar.f595b;
                            synchronized (c2119h) {
                                c2119h.f24065b.clear();
                                c2119h.f24067d.clear();
                                c2119h.f24065b.addAll(arrayList);
                                c2119h.f24067d.putAll(hashMap);
                            }
                            WidgetsContainerView widgetsContainerView3 = (WidgetsContainerView) fVar.f2873l;
                            widgetsContainerView3.f19410d0.f642p = widgetsContainerView3.f19413h0;
                            if (!widgetsContainerView3.f19409c0.X()) {
                                ((WidgetsContainerView) fVar.f2873l).f19410d0.f();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 1:
                ((G.b) this.f592l).j((Typeface) this.f593m);
                return;
            case 2:
                ((O3.b) this.f592l).f2325t.remove((String) this.f593m);
                return;
            case 3:
                ((O3.e) this.f592l).f2359u.remove((String) this.f593m);
                return;
            case 4:
                AtomicBoolean atomicBoolean = P3.k.f2535d;
                try {
                    LinkedHashMap e = P3.k.e();
                    if (!e.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = e.entrySet().iterator();
                        boolean z7 = false;
                        while (true) {
                            boolean hasNext = it.hasNext();
                            ConcurrentHashMap concurrentHashMap = P3.k.f2533b;
                            if (hasNext) {
                                Map.Entry entry = (Map.Entry) it.next();
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                Locale locale = Locale.US;
                                if (!TextUtils.equals((String) P3.k.f2532a.put(str.toLowerCase(locale), str2), str2)) {
                                    z7 = true;
                                }
                                if (P3.k.g(str)) {
                                    ArrayList arrayList4 = P3.g.f2520a;
                                    if (TextUtils.isEmpty(str)) {
                                        contains = false;
                                    } else {
                                        contains = P3.g.f2521b.contains(str.trim().toLowerCase(locale));
                                    }
                                    if (!contains) {
                                        String str3 = "drive_" + str2;
                                        P3.l lVar = (P3.l) concurrentHashMap.get(str3);
                                        if (lVar != null) {
                                            arrayList3.add(lVar);
                                        } else {
                                            P3.l a6 = P3.i.a(str3, str, System.currentTimeMillis() + arrayList2.size());
                                            arrayList3.add(a6);
                                            arrayList2.add(new P3.j(str3, str2, str, a6.f2559z));
                                        }
                                    }
                                }
                            } else {
                                boolean f11 = P3.g.f(arrayList3);
                                Context context = (Context) this.f592l;
                                if (z7) {
                                    P3.k.j(context);
                                }
                                Runnable runnable = (Runnable) this.f593m;
                                if (z7 || f11) {
                                    runnable.run();
                                }
                                if (!arrayList2.isEmpty()) {
                                    boolean z8 = false;
                                    for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                                        P3.j jVar = (P3.j) arrayList2.get(i12);
                                        String str4 = jVar.f2528a;
                                        Bitmap c6 = P3.k.c(context, str4, jVar.f2529b, 360, Bitmap.Config.ARGB_8888);
                                        if (c6 != null && !c6.isRecycled()) {
                                            try {
                                                P3.l b2 = P3.i.b(str4, jVar.f2530c, c6, jVar.f2531d);
                                                concurrentHashMap.put(str4, b2);
                                                int i13 = 0;
                                                while (true) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = P3.g.f2522c;
                                                    if (i13 < copyOnWriteArrayList.size()) {
                                                        if (((P3.l) copyOnWriteArrayList.get(i13)).f2536a.equals(b2.f2536a)) {
                                                            copyOnWriteArrayList.set(i13, b2);
                                                        } else {
                                                            i13++;
                                                        }
                                                    } else {
                                                        copyOnWriteArrayList.add(0, b2);
                                                    }
                                                }
                                                z8 = true;
                                            } finally {
                                                if (!c6.isRecycled()) {
                                                    c6.recycle();
                                                }
                                            }
                                        }
                                    }
                                    if (z8) {
                                        P3.k.i(context);
                                        runnable.run();
                                    }
                                }
                            }
                        }
                    }
                    z5 = false;
                } catch (Throwable th2) {
                    try {
                        th2.getMessage();
                        z5 = false;
                    } catch (Throwable th3) {
                        atomicBoolean.set(false);
                        throw th3;
                    }
                }
                atomicBoolean.set(z5);
                return;
            case 5:
                G g = (G) this.f592l;
                int i14 = g.f5412p;
                View[] viewArr = (View[]) this.f593m;
                if (i14 != -1) {
                    for (View view : viewArr) {
                        view.setTag(g.f5412p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (g.f5413q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(g.f5413q, null);
                    }
                    return;
                }
                return;
            case 6:
                com.luutinhit.launcher6.appslibrary.e eVar = (com.luutinhit.launcher6.appslibrary.e) this.f592l;
                com.luutinhit.launcher6.appslibrary.d dVar = (com.luutinhit.launcher6.appslibrary.d) this.f593m;
                if (!eVar.f17702x && dVar.f17664a == eVar.f17699u) {
                    int i15 = 3;
                    while (dVar.f17667d / i15 > 2048) {
                        i15++;
                    }
                    float f12 = i15;
                    int max3 = Math.max(8, Math.round(dVar.f17666c / f12));
                    int max4 = Math.max(8, Math.round(dVar.f17667d / f12));
                    float f13 = max3 / dVar.f17666c;
                    float max5 = max4 / Math.max(1, dVar.f17667d);
                    try {
                        createBitmap = Bitmap.createBitmap(max3, max4, Bitmap.Config.ARGB_8888);
                        try {
                            canvas = new Canvas(createBitmap);
                            createBitmap.eraseColor(0);
                            canvas.scale(f13, max5);
                            paint = new Paint(1);
                            paint.setStyle(Paint.Style.FILL);
                            int i16 = P.f24692b.f24683j;
                            boolean z9 = dVar.f17671j;
                            if (z9 && i16 == 0) {
                                if (dVar.f17670i) {
                                    i11 = 572004382;
                                } else {
                                    i11 = 352321535;
                                }
                                O o5 = P.f24692b;
                                int i17 = o5.f24688o;
                                if (i17 > 0 && Launcher.isUseLiquidGlass && o5.f24683j == 0) {
                                    d6 = P.d(o5.f24687n, i17);
                                    if (d6 != 0) {
                                        i11 = H.a.g(d6, i11);
                                    }
                                    paint.setColor(i11);
                                }
                                d6 = 0;
                                if (d6 != 0) {
                                }
                                paint.setColor(i11);
                            } else if (!z9) {
                                if (dVar.f17670i) {
                                    i8 = -1726211044;
                                } else {
                                    i8 = -1713447202;
                                }
                                paint.setColor(i8);
                            } else if (i16 == 2) {
                                if (dVar.f17670i) {
                                    i7 = 941103134;
                                } else {
                                    i7 = 687865855;
                                }
                                paint.setColor(i7);
                            } else {
                                if (dVar.f17670i) {
                                    i6 = 1545346076;
                                } else {
                                    i6 = 1222565598;
                                }
                                paint.setColor(i6);
                            }
                            paint2 = new Paint(1);
                            paint2.setStyle(Paint.Style.STROKE);
                            paint2.setStrokeWidth(Math.max(1.5f, eVar.f17683c * 1.5f));
                            if (dVar.f17670i) {
                                i9 = 687865855;
                            } else {
                                i9 = 956301311;
                            }
                            paint2.setColor(i9);
                            paint3 = new Paint(3);
                            paint4 = new Paint(1);
                            paint5 = new Paint(1);
                            paint5.setColor(-651482322);
                            textPaint = new TextPaint(1);
                            textPaint.setTypeface(Typeface.DEFAULT);
                            textPaint.setTextSize(dVar.f17669h);
                            textPaint.setTextAlign(Paint.Align.CENTER);
                            textPaint.setColor(-335544321);
                            fontMetrics = textPaint.getFontMetrics();
                            rectF = new RectF();
                            rectF2 = new RectF();
                            float f14 = dVar.e;
                            f6 = f14 * 0.22f;
                            f7 = f14 * 0.5f;
                            max = Math.max(0.0f, (f7 - dVar.f17668f) * 0.5f);
                            f8 = dVar.f17668f * com.luutinhit.launcher6.ioslauncher.j.f18400c * 0.5f;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        bitmap = null;
                        bitmap2 = null;
                    }
                    try {
                        int max6 = Math.max(1, (int) (dVar.f17668f / 2.6f));
                        int max7 = Math.max(1, (int) ((dVar.f17668f * 0.6f) / 7.7999997f));
                        float f15 = max6;
                        float f16 = com.luutinhit.launcher6.ioslauncher.j.f18400c * 0.5f * f15;
                        Path path = new Path();
                        Matrix matrix = new Matrix();
                        float f17 = f15;
                        int i18 = 0;
                        while (i18 < dVar.f17673l.size()) {
                            try {
                                if (!eVar.f17702x) {
                                    int i19 = max7;
                                    if (dVar.f17664a == eVar.f17699u) {
                                        com.luutinhit.launcher6.appslibrary.c cVar = (com.luutinhit.launcher6.appslibrary.c) dVar.f17673l.get(i18);
                                        float f18 = cVar.f17659a;
                                        int i20 = i18;
                                        float f19 = cVar.f17660b;
                                        int i21 = max3;
                                        float f20 = dVar.e;
                                        com.luutinhit.launcher6.appslibrary.e eVar2 = eVar;
                                        rectF.set(f18, f19, f18 + f20, f19 + f20);
                                        canvas.drawRoundRect(rectF, f6, f6, paint);
                                        if (dVar.f17671j) {
                                            canvas.drawRoundRect(rectF, f6, f6, paint2);
                                        }
                                        if (cVar.f17662d) {
                                            int i22 = 0;
                                            for (int i23 = 4; i22 < i23; i23 = 4) {
                                                float f21 = ((i22 % 2) * f7) + cVar.f17659a + max;
                                                float f22 = ((i22 / 2) * f7) + cVar.f17660b + max;
                                                float f23 = dVar.f17668f;
                                                rectF2.set(f21, f22, f21 + f23, f23 + f22);
                                                canvas.drawRoundRect(rectF2, f8, f8, paint5);
                                                i22++;
                                                paint2 = paint2;
                                            }
                                            paint6 = paint2;
                                            f10 = f8;
                                            rectF3 = rectF2;
                                            paint7 = paint5;
                                            f9 = f16;
                                        } else {
                                            paint6 = paint2;
                                            int i24 = 0;
                                            while (i24 < 3) {
                                                float f24 = f8;
                                                RectF rectF4 = rectF2;
                                                com.luutinhit.launcher6.appslibrary.e.a(canvas, cVar.e[i24], ((i24 % 2) * f7) + cVar.f17659a + max, ((i24 / 2) * f7) + cVar.f17660b + max, dVar.f17668f, f24, paint3, paint4, rectF4, path, matrix);
                                                i24++;
                                                paint5 = paint5;
                                                f8 = f24;
                                                rectF2 = rectF4;
                                            }
                                            rectF3 = rectF2;
                                            float f25 = f8;
                                            paint7 = paint5;
                                            float f26 = cVar.f17659a + f7 + max;
                                            float f27 = cVar.f17660b + f7 + max;
                                            if (cVar.g) {
                                                int i25 = 0;
                                                while (i25 < 4) {
                                                    float f28 = f16;
                                                    float f29 = f17;
                                                    com.luutinhit.launcher6.appslibrary.e.a(canvas, cVar.f17663f[i25], ((i25 % 2) * max6) + f26 + (((i25 % 2) + 1) * i19), ((i25 / 2) * max6) + f27 + (((i25 / 2) + 1) * i19), f29, f28, paint3, paint4, rectF3, path, matrix);
                                                    f17 = f29;
                                                    i25++;
                                                    f16 = f28;
                                                }
                                                f9 = f16;
                                                f10 = f25;
                                            } else {
                                                f9 = f16;
                                                f10 = f25;
                                                com.luutinhit.launcher6.appslibrary.e.a(canvas, cVar.e[3], f26, f27, dVar.f17668f, f10, paint3, paint4, rectF3, path, matrix);
                                                if (TextUtils.isEmpty(cVar.f17661c)) {
                                                    canvas.drawText(cVar.f17661c, cVar.f17659a + f7, ((cVar.f17660b + dVar.e) + dVar.g) - fontMetrics.ascent, textPaint);
                                                }
                                                i18 = i20 + 1;
                                                paint5 = paint7;
                                                f16 = f9;
                                                f8 = f10;
                                                rectF2 = rectF3;
                                                max7 = i19;
                                                max3 = i21;
                                                eVar = eVar2;
                                                paint2 = paint6;
                                            }
                                        }
                                        if (TextUtils.isEmpty(cVar.f17661c)) {
                                        }
                                        i18 = i20 + 1;
                                        paint5 = paint7;
                                        f16 = f9;
                                        f8 = f10;
                                        rectF2 = rectF3;
                                        max7 = i19;
                                        max3 = i21;
                                        eVar = eVar2;
                                        paint2 = paint6;
                                    }
                                }
                                if (!createBitmap.isRecycled()) {
                                    createBitmap.recycle();
                                    return;
                                }
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                bitmap2 = createBitmap;
                                bitmap = null;
                                z6 = false;
                                bitmap3 = null;
                                bitmap4 = null;
                                try {
                                    th.getMessage();
                                } finally {
                                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                                        bitmap2.recycle();
                                    }
                                    if (bitmap != null && !bitmap.isRecycled()) {
                                        bitmap.recycle();
                                    }
                                    if (!z6) {
                                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                                            bitmap4.recycle();
                                        }
                                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                                            bitmap3.recycle();
                                        }
                                    }
                                }
                            }
                        }
                        i10 = max3;
                    } catch (Throwable th7) {
                        th = th7;
                        createBitmap = createBitmap;
                        bitmap2 = createBitmap;
                        bitmap = null;
                        z6 = false;
                        bitmap3 = null;
                        bitmap4 = null;
                        th.getMessage();
                    }
                    if (!eVar.f17702x && dVar.f17664a == eVar.f17699u) {
                        int max8 = Math.max(8, Math.round(dVar.f17666c / 8.0f));
                        int max9 = Math.max(8, Math.round(dVar.f17667d / 8.0f));
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap2 = Bitmap.createBitmap(max8, max9, config);
                        try {
                            bitmap5 = createBitmap;
                            try {
                                new Canvas(createBitmap2).drawBitmap(bitmap5, new Rect(0, 0, i10, max4), new Rect(0, 0, max8, max9), new Paint(2));
                                Bitmap createBitmap3 = Bitmap.createBitmap(max8, max9, config);
                                try {
                                    try {
                                        Toolkit.INSTANCE.blurInto(createBitmap2, createBitmap3, 6, null);
                                        createBitmap3.setPixel(0, 0, createBitmap3.getPixel(0, 0));
                                    } catch (Throwable th8) {
                                        th8.getMessage();
                                        Bitmap O5 = com.bumptech.glide.d.O(createBitmap2, max8, max9, 6.0f);
                                        if (O5 != null) {
                                            try {
                                                new Canvas(createBitmap3).drawBitmap(O5, 0.0f, 0.0f, (Paint) null);
                                                if (O5 != createBitmap3 && !O5.isRecycled()) {
                                                    O5.recycle();
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                bitmap = createBitmap2;
                                                bitmap3 = createBitmap3;
                                                bitmap2 = bitmap5;
                                                z6 = false;
                                                bitmap4 = null;
                                                th.getMessage();
                                            }
                                        }
                                    }
                                    Bitmap createBitmap4 = Bitmap.createBitmap(i10, max4, Bitmap.Config.ARGB_8888);
                                    try {
                                        float f30 = dVar.f17672k;
                                        if (f30 <= 0.5f) {
                                            max2 = 0;
                                        } else {
                                            max2 = Math.max(1, Math.min(12, Math.round(f30 / 3.0f)));
                                        }
                                        if (max2 <= 0) {
                                            try {
                                                new Canvas(createBitmap4).drawBitmap(bitmap5, 0.0f, 0.0f, (Paint) null);
                                            } catch (Throwable th10) {
                                                th = th10;
                                                bitmap = createBitmap2;
                                                bitmap3 = createBitmap3;
                                                bitmap4 = createBitmap4;
                                                bitmap2 = bitmap5;
                                                z6 = false;
                                                th.getMessage();
                                                if (!z6) {
                                                    if (bitmap3 != null) {
                                                        if (isRecycled) {
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            try {
                                                Toolkit.INSTANCE.blurInto(bitmap5, createBitmap4, max2, null);
                                                createBitmap4.setPixel(0, 0, createBitmap4.getPixel(0, 0));
                                            } catch (Throwable th11) {
                                                th11.getMessage();
                                                new Canvas(createBitmap4).drawBitmap(bitmap5, 0.0f, 0.0f, (Paint) null);
                                            }
                                        }
                                        if (!eVar.f17702x) {
                                            if (dVar.f17664a == eVar.f17699u) {
                                                try {
                                                    bitmap3 = createBitmap3;
                                                    try {
                                                        eVar.f17681a.post(new RunnableC1674z(eVar, dVar, createBitmap4, bitmap3, 2));
                                                        if (!bitmap5.isRecycled()) {
                                                            bitmap5.recycle();
                                                        }
                                                        if (createBitmap2 != null && !createBitmap2.isRecycled()) {
                                                            createBitmap2.recycle();
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        bitmap = createBitmap2;
                                                        bitmap4 = createBitmap4;
                                                        bitmap2 = bitmap5;
                                                        z6 = true;
                                                        th.getMessage();
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    bitmap3 = createBitmap3;
                                                }
                                            }
                                        }
                                        bitmap3 = createBitmap3;
                                        if (!bitmap5.isRecycled()) {
                                            bitmap5.recycle();
                                        }
                                        if (createBitmap2 != null && !createBitmap2.isRecycled()) {
                                            createBitmap2.recycle();
                                        }
                                        if (createBitmap4 != null && !createBitmap4.isRecycled()) {
                                            createBitmap4.recycle();
                                        }
                                        if (bitmap3 == null || bitmap3.isRecycled()) {
                                            return;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        bitmap3 = createBitmap3;
                                        bitmap = createBitmap2;
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    bitmap3 = createBitmap3;
                                    bitmap = createBitmap2;
                                    bitmap2 = bitmap5;
                                    z6 = false;
                                    bitmap4 = null;
                                    th.getMessage();
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                bitmap = createBitmap2;
                                bitmap2 = bitmap5;
                                z6 = false;
                                bitmap3 = null;
                                bitmap4 = null;
                                th.getMessage();
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            bitmap5 = createBitmap;
                        }
                        return;
                    }
                    if (!createBitmap.isRecycled()) {
                        createBitmap.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                AbstractC2185g.e((Context) this.f592l, (String) this.f593m);
                AppSuggestionsWidget.R0();
                return;
            case 8:
                BaseWeatherWidget baseWeatherWidget = (BaseWeatherWidget) this.f592l;
                if (baseWeatherWidget.f18514p1 && (dailyResponse = (DailyResponse) this.f593m) != null) {
                    baseWeatherWidget.f18513o1 = com.luutinhit.weather.network.n.f(baseWeatherWidget.f18503b1);
                    TextView textView = baseWeatherWidget.f18506e1;
                    if (textView != null && (list = dailyResponse.getList()) != null && !list.isEmpty() && list.get(0) != null && (temp = list.get(0).getTemp()) != null) {
                        textView.setText("H:" + temp.getMax() + "° L:" + temp.getMin() + (char) 176);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                c();
                return;
            case 12:
                d();
                return;
            case 13:
                e();
                return;
            case 14:
                f();
                return;
            case 15:
                g();
                return;
            case 16:
                h();
                return;
            case 17:
                i();
                return;
            case 18:
                j();
                return;
            case 19:
                k();
                return;
            case 20:
                l();
                return;
            case C0898l7.zzm /* 21 */:
                m();
                return;
            case 22:
                n();
                return;
            case 23:
                o();
                return;
            case 24:
                p();
                return;
            case 25:
                q();
                return;
            case 26:
                r();
                return;
            case 27:
                s();
                return;
            case 28:
                t();
                return;
            default:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) this.f592l;
                viewOnClickListenerC1988d.getClass();
                SlidingUpWidgetsList slidingUpWidgetsList = (SlidingUpWidgetsList) this.f593m;
                slidingUpWidgetsList.setVisibility(0);
                slidingUpWidgetsList.setPanelState(A3.e.f99k);
                viewOnClickListenerC1988d.w();
                viewOnClickListenerC1988d.A();
                return;
        }
    }

    public /* synthetic */ t(d4.m mVar, String str, Object obj, int i6) {
        this.f591k = i6;
        this.f592l = mVar;
        this.f593m = obj;
    }
}
