package com.luutinhit.launcher6;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.luutinhit.launcher6.leftpage.widgets.BaseWeatherWidget;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Weather;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: com.luutinhit.launcher6.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1674z implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19634k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f19635l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f19636m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f19637n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f19638o;

    public /* synthetic */ RunnableC1674z(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f19634k = i6;
        this.f19635l = obj;
        this.f19636m = obj2;
        this.f19637n = obj3;
        this.f19638o = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x011f, code lost:
    
        if (r7.isRecycled() == false) goto L41;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Weather weather;
        boolean z5;
        switch (this.f19634k) {
            case 0:
                BlurScreenLayout.c((BlurScreenLayout) this.f19635l, (FrameLayout) this.f19636m, (C1592k1) this.f19637n, (View) this.f19638o);
                return;
            case 1:
                Launcher.s((Context) this.f19635l, (String) this.f19636m, (X0) this.f19637n, (WeakReference) this.f19638o);
                return;
            case 2:
                com.luutinhit.launcher6.appslibrary.e eVar = (com.luutinhit.launcher6.appslibrary.e) this.f19635l;
                com.luutinhit.launcher6.appslibrary.d dVar = (com.luutinhit.launcher6.appslibrary.d) this.f19636m;
                Bitmap bitmap = (Bitmap) this.f19637n;
                Bitmap bitmap2 = (Bitmap) this.f19638o;
                if (!eVar.f17702x && dVar.f17664a == eVar.f17699u) {
                    Bitmap bitmap3 = eVar.f17698t;
                    if (com.luutinhit.launcher6.appslibrary.e.f17674F) {
                        eVar.f17697s = bitmap;
                    } else {
                        m3.x xVar = eVar.f17682b;
                        if (xVar != null) {
                            xVar.e(bitmap);
                        }
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    }
                    if (bitmap2 == null || bitmap2.isRecycled()) {
                        bitmap2 = null;
                    }
                    eVar.f17698t = bitmap2;
                    int i6 = dVar.f17666c;
                    eVar.f17694p = i6;
                    eVar.f17695q = dVar.f17667d;
                    eVar.f17696r++;
                    eVar.f17700v = false;
                    eVar.f17703y = dVar.f17670i;
                    eVar.f17704z = dVar.f17671j;
                    eVar.f17676A = dVar.f17665b;
                    eVar.f17677B = i6;
                    eVar.f17679D = dVar.f17672k;
                    com.luutinhit.launcher6.appslibrary.j jVar = (com.luutinhit.launcher6.appslibrary.j) eVar.e.get();
                    if (jVar != null) {
                        com.luutinhit.launcher6.appslibrary.n nVar = jVar.f17712a;
                        nVar.I(eVar);
                        nVar.b0();
                    }
                    if (Build.VERSION.SDK_INT < 31 && bitmap3 != null && bitmap3 != eVar.f17698t && !bitmap3.isRecycled()) {
                        bitmap3.recycle();
                        return;
                    }
                    return;
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    return;
                }
                return;
            case 3:
                BaseWeatherWidget baseWeatherWidget = (BaseWeatherWidget) this.f19635l;
                if (baseWeatherWidget.f18514p1) {
                    CurrentResponse currentResponse = (CurrentResponse) this.f19636m;
                    if (currentResponse != null && ((Throwable) this.f19637n) == null) {
                        baseWeatherWidget.f18511l1 = true;
                        baseWeatherWidget.f18513o1 = com.luutinhit.weather.network.n.f(baseWeatherWidget.f18503b1);
                        TextView textView = baseWeatherWidget.f18507f1;
                        TextView textView2 = baseWeatherWidget.f18508g1;
                        ImageView imageView = baseWeatherWidget.h1;
                        TextView textView3 = baseWeatherWidget.f18505d1;
                        String str = (String) this.f19638o;
                        if (TextUtils.isEmpty(str)) {
                            str = currentResponse.getName();
                        }
                        if (!TextUtils.isEmpty(str) && textView != null) {
                            textView.setText(str);
                        }
                        List<Weather> weather2 = currentResponse.getWeather();
                        if (weather2 != null && !weather2.isEmpty() && (weather = weather2.get(0)) != null) {
                            if (textView2 != null) {
                                textView2.setText(weather.getDescription());
                            }
                            if (imageView != null) {
                                imageView.setImageResource(com.luutinhit.weather.network.n.q(weather.getId(), weather.getIcon()));
                            }
                        }
                        Main main = currentResponse.getMain();
                        if (main != null && textView3 != null) {
                            textView3.setText(main.getTemp() + String.valueOf((char) 176));
                            return;
                        }
                        return;
                    }
                    baseWeatherWidget.K0();
                    return;
                }
                return;
            case 4:
                ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f19635l;
                Context context = (Context) this.f19636m;
                P3.n nVar2 = (P3.n) this.f19637n;
                Uri uri = (Uri) this.f19638o;
                if (!themeStudioActivity.f20420N) {
                    Context applicationContext = context.getApplicationContext();
                    ContentResolver contentResolver = applicationContext.getContentResolver();
                    boolean z6 = false;
                    Bitmap bitmap4 = null;
                    try {
                        if (!TextUtils.isEmpty(nVar2.f2567d)) {
                            bitmap4 = c2.a.J(applicationContext, Uri.parse(nVar2.f2567d), 2160);
                        } else if (nVar2.e) {
                            bitmap4 = c2.a.K(applicationContext, nVar2.f2566c);
                        }
                        if (bitmap4 == null || bitmap4.isRecycled()) {
                            bitmap4 = c2.a.I(applicationContext, 2160);
                        }
                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        byte[] bytes = android.support.v4.media.session.i.F(nVar2, z5).toString(2).getBytes(StandardCharsets.UTF_8);
                        OutputStream openOutputStream = contentResolver.openOutputStream(uri, "w");
                        if (openOutputStream == null) {
                            if (openOutputStream != null) {
                                openOutputStream.close();
                            }
                            if (bitmap4 != null) {
                                break;
                            }
                        } else {
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(openOutputStream);
                                try {
                                    zipOutputStream.putNextEntry(new ZipEntry("config.json"));
                                    zipOutputStream.write(bytes);
                                    zipOutputStream.closeEntry();
                                    if (z5) {
                                        zipOutputStream.putNextEntry(new ZipEntry("wallpaper.jpg"));
                                        bitmap4.compress(Bitmap.CompressFormat.JPEG, 94, zipOutputStream);
                                        zipOutputStream.closeEntry();
                                    }
                                    zipOutputStream.finish();
                                    zipOutputStream.flush();
                                    zipOutputStream.close();
                                    openOutputStream.close();
                                    if (bitmap4 != null && !bitmap4.isRecycled()) {
                                        bitmap4.recycle();
                                    }
                                    z6 = true;
                                } finally {
                                }
                            } catch (Throwable th) {
                                try {
                                    openOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            th3.getMessage();
                            if (bitmap4 != null) {
                                break;
                            }
                        } finally {
                            if (bitmap4 != null && !bitmap4.isRecycled()) {
                                bitmap4.recycle();
                            }
                        }
                    }
                    themeStudioActivity.f20410H.post(new com.luutinhit.launcherios.themestudio.n(themeStudioActivity, context, z6, 0));
                    return;
                }
                return;
            default:
                CopyOnWriteArrayList copyOnWriteArrayList = ((d4.m) this.f19635l).f21197c;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    com.luutinhit.weather.network.o oVar = (com.luutinhit.weather.network.o) weakReference.get();
                    if (oVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        oVar.f((String) this.f19636m, (CurrentResponse) this.f19637n, (Throwable) this.f19638o);
                    }
                }
                return;
        }
    }
}
