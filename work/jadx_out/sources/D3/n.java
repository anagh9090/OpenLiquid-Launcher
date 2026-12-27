package D3;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Pair;
import android.view.View;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.visualcrossing.CurrentConditions;
import com.luutinhit.weather.model.visualcrossing.Day;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import com.luutinhit.weather.utils.WindCompassView;
import d1.C1708b;
import h5.C1807k;
import h5.InterfaceC1802f;
import h5.M;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import l3.C1893f;
import m2.C1949a;
import org.json.JSONObject;
import w3.k0;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f930k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f931l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f932m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f933n;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, int i6) {
        this.f930k = i6;
        this.f931l = obj;
        this.f932m = obj2;
        this.f933n = obj3;
    }

    private final void a() {
        com.luutinhit.weather.network.j jVar = (com.luutinhit.weather.network.j) this.f931l;
        Context context = (Context) this.f932m;
        C1949a c1949a = (C1949a) this.f933n;
        if (!jVar.f20931j.get()) {
            try {
                com.luutinhit.launcherios.activity.u uVar = new com.luutinhit.launcherios.activity.u(15);
                synchronized (jVar.f20932k) {
                    try {
                        if (jVar.f20931j.get()) {
                            return;
                        }
                        jVar.f20925b = uVar;
                        r2.l c6 = c1949a.c((C1708b) uVar.f20090l);
                        com.luutinhit.launcher6.appslibrary.m mVar = new com.luutinhit.launcher6.appslibrary.m(jVar, context);
                        c6.getClass();
                        c6.f23896b.h(new r2.i(r2.h.f23887a, mVar));
                        c6.l();
                        if (!jVar.e && !jVar.f20927d) {
                            return;
                        }
                        if (!jVar.f20931j.get()) {
                            com.luutinhit.weather.network.f fVar = jVar.f20929h;
                            if (fVar != null) {
                                jVar.f20928f.removeCallbacks(fVar);
                            }
                            com.luutinhit.weather.network.f fVar2 = new com.luutinhit.weather.network.f(jVar, true, 0);
                            jVar.f20929h = fVar2;
                            jVar.f20928f.postDelayed(fVar2, 2500L);
                        }
                    } finally {
                    }
                }
            } catch (SecurityException unused) {
                jVar.f20930i = com.luutinhit.weather.network.i.f20919k;
                jVar.i(context);
            } catch (Throwable th) {
                th.getMessage();
                jVar.i(context);
            }
        }
    }

    private final void b() {
        ((InterfaceC1802f) this.f932m).z((C1807k) ((g2.g) this.f931l).f21505m, (Throwable) this.f933n);
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0613 A[Catch: all -> 0x0608, TryCatch #5 {all -> 0x0608, blocks: (B:192:0x061b, B:257:0x05f5, B:259:0x05fb, B:261:0x0601, B:264:0x060c, B:255:0x0613, B:296:0x0625), top: B:256:0x05f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0738 A[Catch: all -> 0x072c, TRY_LEAVE, TryCatch #7 {all -> 0x072c, blocks: (B:355:0x0723, B:357:0x0727, B:358:0x0729, B:360:0x0738, B:364:0x072e, B:366:0x0732), top: B:354:0x0723 }] */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i6;
        Paint paint;
        com.luutinhit.launcher6.compat.q qVar;
        AbstractC1584i1 abstractC1584i1;
        ThemeStudioActivity themeStudioActivity;
        ThemeStudioActivity themeStudioActivity2;
        R0.f fVar;
        InputStream openInputStream;
        Throwable th;
        String byteArrayOutputStream;
        boolean z5;
        File[] listFiles;
        Day day;
        double d6;
        double d7;
        double d8;
        double d9;
        long j6;
        long j7;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        int i7;
        String str;
        double d17;
        String str2;
        double d18;
        int i8;
        boolean isRecycled;
        int i9 = -1;
        switch (this.f930k) {
            case 0:
                o oVar = (o) this.f931l;
                View view = (View) this.f932m;
                if (view != null) {
                    oVar.getClass();
                    i6 = 0;
                    paint = null;
                    view.setLayerType(0, null);
                } else {
                    i6 = 0;
                    paint = null;
                }
                LiquidGlassView liquidGlassView = oVar.f940q.f1008v;
                if (liquidGlassView != null) {
                    liquidGlassView.setLayerType(i6, paint);
                }
                View view2 = (View) this.f933n;
                if (view2 instanceof LiquidGlassView) {
                    LiquidGlassView liquidGlassView2 = (LiquidGlassView) view2;
                    if (liquidGlassView2.B()) {
                        liquidGlassView2.q();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                androidx.emoji2.text.j jVar = (androidx.emoji2.text.j) this.f931l;
                e2.e eVar = (e2.e) this.f932m;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f933n;
                jVar.getClass();
                try {
                    androidx.emoji2.text.o l2 = com.bumptech.glide.e.l(jVar.f5969l);
                    if (l2 != null) {
                        androidx.emoji2.text.n nVar = (androidx.emoji2.text.n) ((androidx.emoji2.text.g) l2.f5956b);
                        synchronized (nVar.f5984n) {
                            nVar.f5986p = threadPoolExecutor;
                        }
                        ((androidx.emoji2.text.g) l2.f5956b).b(new androidx.emoji2.text.i(eVar, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th2) {
                    eVar.F(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 2:
                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) this.f932m;
                Pair pair = (Pair) this.f933n;
                String str3 = Launcher.USER_HAS_MIGRATED;
                Launcher launcher = (Launcher) this.f931l;
                try {
                    if (abstractC1584i12 instanceof W2) {
                        abstractC1584i1 = (W2) abstractC1584i12;
                    } else if (abstractC1584i12 instanceof C1558c) {
                        abstractC1584i1 = (C1558c) abstractC1584i12;
                    } else {
                        qVar = null;
                        if (qVar == null) {
                            launcher.startApplicationUninstallActivity((ComponentName) pair.first, ((Integer) pair.second).intValue(), qVar);
                            return;
                        }
                        return;
                    }
                    qVar = abstractC1584i1.f18356A;
                    if (qVar == null) {
                    }
                } catch (Throwable th3) {
                    th3.getMessage();
                    return;
                }
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) this.f931l;
                y yVar = (y) this.f932m;
                CountDownLatch countDownLatch = (CountDownLatch) this.f933n;
                try {
                    bitmapArr[0] = f3.d(yVar);
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 4:
                Calendar calendar = Calendar.getInstance();
                int[] iArr = (int[]) this.f931l;
                calendar.set(iArr[0], iArr[1], iArr[2]);
                ((SmoothButton) this.f932m).setText(DateFormat.getMediumDateFormat((Context) this.f933n).format(calendar.getTime()));
                return;
            case 5:
                ThemeStudioActivity themeStudioActivity3 = (ThemeStudioActivity) this.f931l;
                String[] strArr = (String[]) this.f932m;
                Context context = (Context) this.f933n;
                if (!themeStudioActivity3.f20420N) {
                    Bitmap[] bitmapArr2 = new Bitmap[3];
                    for (int i10 = 0; i10 < 3; i10++) {
                        bitmapArr2[i10] = c2.a.L(context, strArr[i10], 128, 128, Bitmap.Config.RGB_565);
                    }
                    themeStudioActivity3.f20410H.post(new B3.t(18, themeStudioActivity3, bitmapArr2));
                    return;
                }
                return;
            case 6:
                ThemeStudioActivity themeStudioActivity4 = (ThemeStudioActivity) this.f931l;
                Context context2 = (Context) this.f932m;
                Uri uri = (Uri) this.f933n;
                if (!themeStudioActivity4.f20420N) {
                    Context applicationContext = context2.getApplicationContext();
                    try {
                        openInputStream = applicationContext.getContentResolver().openInputStream(uri);
                    } catch (Throwable th4) {
                        th = th4;
                        themeStudioActivity = themeStudioActivity4;
                    }
                    try {
                    } catch (Throwable th5) {
                        th = th5;
                        th.getMessage();
                        themeStudioActivity2 = themeStudioActivity;
                        fVar = null;
                        themeStudioActivity2.f20410H.post(new n(themeStudioActivity2, fVar, context2, 7));
                        return;
                    }
                    if (openInputStream == null) {
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        themeStudioActivity2 = themeStudioActivity4;
                        fVar = null;
                        themeStudioActivity2.f20410H.post(new n(themeStudioActivity2, fVar, context2, 7));
                        return;
                    }
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(openInputStream);
                        boolean z6 = false;
                        String str4 = null;
                        File file = null;
                        while (true) {
                            try {
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry != null) {
                                        String name = nextEntry.getName();
                                        if (nextEntry.isDirectory() || TextUtils.isEmpty(name) || name.contains("..") || name.startsWith("/") || name.contains("\\")) {
                                            themeStudioActivity = themeStudioActivity4;
                                            zipInputStream.closeEntry();
                                        } else {
                                            if ("config.json".equals(name)) {
                                                try {
                                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                    byte[] bArr = new byte[4096];
                                                    int i11 = 0;
                                                    while (true) {
                                                        int read = zipInputStream.read(bArr);
                                                        if (read != i9) {
                                                            i11 += read;
                                                            if (i11 > 524288) {
                                                                byteArrayOutputStream = null;
                                                            } else {
                                                                byteArrayOutputStream2.write(bArr, 0, read);
                                                            }
                                                        } else {
                                                            byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                                                        }
                                                    }
                                                    str4 = byteArrayOutputStream;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    themeStudioActivity = themeStudioActivity4;
                                                    try {
                                                        zipInputStream.close();
                                                        throw th;
                                                    } catch (Throwable th7) {
                                                        th.addSuppressed(th7);
                                                        throw th;
                                                    }
                                                }
                                            } else if ("wallpaper.jpg".equals(name)) {
                                                File filesDir = applicationContext.getFilesDir();
                                                if (filesDir != null && filesDir.isDirectory() && (listFiles = filesDir.listFiles()) != null) {
                                                    for (File file2 : listFiles) {
                                                        if (file2 != null && file2.getName().startsWith("theme_studio_restored_wp_")) {
                                                            file2.delete();
                                                        }
                                                    }
                                                }
                                                String str5 = "theme_studio_restored_wp_" + System.currentTimeMillis() + ".jpg";
                                                File file3 = new File(filesDir, str5);
                                                File file4 = new File(filesDir, str5 + ".tmp");
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                    try {
                                                        byte[] bArr2 = new byte[16384];
                                                        long j8 = 0;
                                                        while (true) {
                                                            int read2 = zipInputStream.read(bArr2);
                                                            if (read2 != i9) {
                                                                themeStudioActivity = themeStudioActivity4;
                                                                j8 += read2;
                                                                if (j8 > 16777216) {
                                                                    try {
                                                                        fileOutputStream.close();
                                                                    } catch (Throwable unused) {
                                                                        z5 = false;
                                                                        if (!z5) {
                                                                        }
                                                                        zipInputStream.closeEntry();
                                                                        themeStudioActivity4 = themeStudioActivity;
                                                                        i9 = -1;
                                                                    }
                                                                } else {
                                                                    try {
                                                                        fileOutputStream.write(bArr2, 0, read2);
                                                                        themeStudioActivity4 = themeStudioActivity;
                                                                        i9 = -1;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        Throwable th9 = th;
                                                                        try {
                                                                            fileOutputStream.close();
                                                                        } catch (Throwable th10) {
                                                                            th9.addSuppressed(th10);
                                                                        }
                                                                        throw th9;
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                themeStudioActivity = themeStudioActivity4;
                                                                fileOutputStream.flush();
                                                                if (j8 > 256) {
                                                                    z5 = true;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                fileOutputStream.close();
                                                            }
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        themeStudioActivity = themeStudioActivity4;
                                                    }
                                                } catch (Throwable unused2) {
                                                    themeStudioActivity = themeStudioActivity4;
                                                }
                                                z5 = false;
                                                if (!z5) {
                                                    try {
                                                        if (!file4.renameTo(file3) && (!file3.delete() || !file4.renameTo(file3))) {
                                                            file4.delete();
                                                        }
                                                        file = file3;
                                                        z6 = true;
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        th = th;
                                                        zipInputStream.close();
                                                        throw th;
                                                    }
                                                } else {
                                                    file4.delete();
                                                }
                                                zipInputStream.closeEntry();
                                            }
                                            themeStudioActivity = themeStudioActivity4;
                                            zipInputStream.closeEntry();
                                        }
                                        themeStudioActivity4 = themeStudioActivity;
                                        i9 = -1;
                                    } else {
                                        themeStudioActivity = themeStudioActivity4;
                                        zipInputStream.close();
                                        if (TextUtils.isEmpty(str4)) {
                                            openInputStream.close();
                                        } else {
                                            P3.n i12 = android.support.v4.media.session.i.i(new JSONObject(str4));
                                            if (z6 && file != null && file.exists()) {
                                                i12.f2567d = Uri.fromFile(file).toString();
                                                i12.e = true;
                                            }
                                            R0.f fVar2 = new R0.f(15, i12);
                                            openInputStream.close();
                                            fVar = fVar2;
                                            themeStudioActivity2 = themeStudioActivity;
                                        }
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    themeStudioActivity = themeStudioActivity4;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                Throwable th15 = th;
                                try {
                                    openInputStream.close();
                                    throw th15;
                                } catch (Throwable th16) {
                                    th15.addSuppressed(th16);
                                    throw th15;
                                }
                            }
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        themeStudioActivity = themeStudioActivity4;
                    }
                } else {
                    return;
                }
                break;
            case 7:
                ThemeStudioActivity themeStudioActivity5 = (ThemeStudioActivity) this.f931l;
                R0.f fVar3 = (R0.f) this.f932m;
                Context context3 = (Context) this.f933n;
                if (!themeStudioActivity5.f20420N) {
                    if (fVar3 == null) {
                        Toast.makeText(context3, R.string.theme_studio_restore_failed, 0).show();
                        return;
                    }
                    themeStudioActivity5.f20431Y = "";
                    themeStudioActivity5.f20430X = -1;
                    themeStudioActivity5.f20413I0 = -1;
                    P3.n nVar2 = themeStudioActivity5.f20416K;
                    P3.n nVar3 = (P3.n) fVar3.f2873l;
                    nVar2.getClass();
                    nVar2.f2565b = nVar3.f2565b;
                    nVar2.f2566c = nVar3.f2566c;
                    nVar2.f2567d = nVar3.f2567d;
                    nVar2.e = nVar3.e;
                    nVar2.f2568f = nVar3.f2568f;
                    nVar2.g = nVar3.g;
                    nVar2.f2569h = nVar3.f2569h;
                    nVar2.f2570i = nVar3.f2570i;
                    nVar2.f2571j = nVar3.f2571j;
                    nVar2.f2572k = nVar3.f2572k;
                    nVar2.f2573l = nVar3.f2573l;
                    nVar2.f2574m = nVar3.f2574m;
                    nVar2.f2575n = nVar3.f2575n;
                    nVar2.f2576o = nVar3.f2576o;
                    nVar2.f2577p = nVar3.f2577p;
                    nVar2.f2578q = nVar3.f2578q;
                    nVar2.f2579r = nVar3.f2579r;
                    nVar2.f2580s = nVar3.f2580s;
                    nVar2.f2581t = nVar3.f2581t;
                    nVar2.f2582u = nVar3.f2582u;
                    nVar2.f2583v = nVar3.f2583v;
                    nVar2.f2584w = nVar3.f2584w;
                    nVar2.f2585x = nVar3.f2585x;
                    nVar2.f2586y = nVar3.f2586y;
                    nVar2.f2587z = nVar3.f2587z;
                    nVar2.f2560A = nVar3.f2560A;
                    nVar2.f2561B = nVar3.f2561B;
                    nVar2.f2562C = nVar3.f2562C;
                    nVar2.f2563D = nVar3.f2563D;
                    nVar2.f(15);
                    themeStudioActivity5.O();
                    O3.b bVar = themeStudioActivity5.f20455x0;
                    if (bVar != null) {
                        bVar.u(themeStudioActivity5.f20416K.f2565b);
                    }
                    Toast.makeText(context3, R.string.theme_studio_restore_success, 1).show();
                    return;
                }
                return;
            case 8:
                String str6 = (String) this.f932m;
                J4.b bVar2 = WeatherFragment.f20814Y0;
                WeatherFragment weatherFragment = (WeatherFragment) this.f931l;
                if (weatherFragment.g0()) {
                    try {
                        boolean isEmpty = TextUtils.isEmpty(str6);
                        VisualCrossingWeatherResponse visualCrossingWeatherResponse = (VisualCrossingWeatherResponse) this.f933n;
                        if (isEmpty) {
                            str6 = visualCrossingWeatherResponse.timezone;
                        }
                        weatherFragment.f20841e0.setText(str6);
                        k0 k0Var = weatherFragment.f20820E0;
                        if (k0Var != null) {
                            k0Var.i("city", str6);
                        }
                        CurrentConditions currentConditions = visualCrossingWeatherResponse.currentConditions;
                        List<Day> list = visualCrossingWeatherResponse.days;
                        if (list != null && !list.isEmpty()) {
                            day = visualCrossingWeatherResponse.days.get(0);
                        } else {
                            day = null;
                        }
                        if (currentConditions != null) {
                            if (WeatherFragment.e0(currentConditions.windspeed)) {
                                d6 = currentConditions.windspeed.doubleValue();
                            } else {
                                d6 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.winddir)) {
                                d7 = currentConditions.winddir.doubleValue();
                            } else {
                                d7 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.temp)) {
                                d8 = currentConditions.temp.doubleValue();
                            } else {
                                d8 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.uvindex)) {
                                d9 = currentConditions.uvindex.doubleValue();
                            } else {
                                d9 = 0.0d;
                            }
                            Long l5 = currentConditions.sunriseEpoch;
                            if (l5 != null) {
                                j6 = l5.longValue();
                            } else {
                                j6 = 0;
                            }
                            Long l6 = currentConditions.sunsetEpoch;
                            if (l6 != null) {
                                j7 = l6.longValue();
                            } else {
                                j7 = 0;
                            }
                            if (WeatherFragment.e0(currentConditions.precip)) {
                                d10 = currentConditions.precip.doubleValue();
                            } else {
                                d10 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.feelslike)) {
                                d11 = currentConditions.feelslike.doubleValue();
                            } else {
                                d11 = d8;
                            }
                            if (WeatherFragment.e0(currentConditions.humidity)) {
                                d12 = currentConditions.humidity.doubleValue();
                            } else {
                                d12 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.dew)) {
                                d13 = currentConditions.dew.doubleValue();
                            } else {
                                d13 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.visibility)) {
                                d14 = currentConditions.visibility.doubleValue();
                            } else {
                                d14 = 0.0d;
                            }
                            if (WeatherFragment.e0(currentConditions.pressure)) {
                                d15 = currentConditions.pressure.doubleValue();
                            } else {
                                d15 = 0.0d;
                            }
                            if (weatherFragment.f20822G0) {
                                d16 = 3.6d;
                            } else {
                                d16 = 1.609344d;
                            }
                            int round = (int) Math.round(d6 * d16);
                            if (day != null) {
                                if (WeatherFragment.e0(day.tempmax)) {
                                    d17 = day.tempmax.doubleValue();
                                } else {
                                    d17 = d8;
                                }
                                if (WeatherFragment.e0(day.tempmin)) {
                                    str2 = "° L:";
                                    d18 = day.tempmin.doubleValue();
                                } else {
                                    str2 = "° L:";
                                    d18 = d8;
                                }
                                String str7 = str2;
                                weatherFragment.f0.setText(day.description);
                                k0 k0Var2 = weatherFragment.f20820E0;
                                if (k0Var2 != null) {
                                    i7 = round;
                                    k0Var2.i("weather_state", day.description);
                                } else {
                                    i7 = round;
                                }
                                weatherFragment.f20845j0.setText(d8 + String.valueOf((char) 176) + " | " + day.description);
                                weatherFragment.f20844i0.setText(weatherFragment.p().getString(R.string.weather_details, day.description, String.valueOf(d7), String.valueOf(i7), d17 + String.valueOf((char) 176), d18 + String.valueOf((char) 176)));
                                weatherFragment.f20843h0.setText("H:" + d17 + str7 + d18 + (char) 176);
                            } else {
                                i7 = round;
                            }
                            String str8 = d8 + String.valueOf((char) 176);
                            weatherFragment.f20842g0.setText(str8);
                            float max = (float) Math.max(0.0d, Math.min(12.0d, d9));
                            weatherFragment.f20846k0.setText(String.valueOf((int) max));
                            weatherFragment.f20847l0.setText(weatherFragment.d0(max));
                            weatherFragment.f20861z0.setProgress(Math.round(max));
                            weatherFragment.l0(j6, j7);
                            WindCompassView windCompassView = weatherFragment.f20859x0;
                            windCompassView.f21022C = i7;
                            windCompassView.f21023D = (int) d7;
                            windCompassView.invalidate();
                            weatherFragment.f20851p0.setText(d10 + "mm");
                            weatherFragment.f20852q0.setText(d11 + String.valueOf((char) 176));
                            TextViewCustomFont textViewCustomFont = weatherFragment.f20853r0;
                            StringBuilder sb = new StringBuilder();
                            double d19 = d12;
                            sb.append(d19);
                            sb.append("%");
                            textViewCustomFont.setText(sb.toString());
                            weatherFragment.f20854s0.setText(weatherFragment.p().getString(R.string.the_dew_point_is_right_now, String.valueOf(d13)));
                            weatherFragment.f20855t0.setText((d14 / 1000.0d) + " km");
                            weatherFragment.f20856u0.setText(d15 + " hPa");
                            k0 k0Var3 = weatherFragment.f20820E0;
                            if (k0Var3 != null) {
                                k0Var3.i("current_temp", str8);
                                weatherFragment.f20820E0.i("humidity", weatherFragment.f20839c0.getString(R.string.humidity_value, String.valueOf(d19)));
                                k0 k0Var4 = weatherFragment.f20820E0;
                                if (weatherFragment.f20822G0) {
                                    str = "C";
                                } else {
                                    str = "F";
                                }
                                k0Var4.i("weather_cache_unit", str);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th18) {
                        th18.getMessage();
                        return;
                    }
                }
                return;
            case 9:
                J4.b bVar3 = WeatherFragment.f20814Y0;
                ((WeatherFragment) this.f931l).V((String) this.f932m, (CurrentResponse) this.f933n);
                return;
            case 10:
                a();
                return;
            case 11:
                C1807k c1807k = (C1807k) ((g2.g) this.f931l).f21505m;
                boolean p5 = c1807k.f21781l.p();
                InterfaceC1802f interfaceC1802f = (InterfaceC1802f) this.f932m;
                if (p5) {
                    interfaceC1802f.z(c1807k, new IOException("Canceled"));
                    return;
                } else {
                    interfaceC1802f.k(c1807k, (M) this.f933n);
                    return;
                }
            case 12:
                b();
                return;
            default:
                String str9 = (String) this.f932m;
                Bitmap bitmap = (Bitmap) this.f933n;
                C1893f c1893f = (C1893f) this.f931l;
                c1893f.getClass();
                try {
                    if ("wallpaper".equals(str9)) {
                        i8 = 100;
                    } else {
                        i8 = 96;
                    }
                    C1893f.w(c1893f.f22311a, str9, bitmap, i8);
                    if (isRecycled) {
                        return;
                    }
                } catch (Throwable th19) {
                    try {
                        th19.getMessage();
                        if (bitmap.isRecycled()) {
                            return;
                        }
                    } finally {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    }
                }
                return;
        }
    }
}
