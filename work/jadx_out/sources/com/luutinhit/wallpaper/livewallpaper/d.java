package com.luutinhit.wallpaper.livewallpaper;

import D3.k;
import U3.f;
import U3.g;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.PowerManager;
import android.view.SurfaceHolder;
import android.view.animation.DecelerateInterpolator;
import android.widget.Toast;
import androidx.appcompat.app.p;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import f5.j;

/* loaded from: classes.dex */
public final class d extends g implements c, SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: p, reason: collision with root package name */
    public SharedPreferences f20763p;

    /* renamed from: q, reason: collision with root package name */
    public LiveWallpaperRenderer f20764q;

    /* renamed from: r, reason: collision with root package name */
    public V3.a f20765r;

    /* renamed from: s, reason: collision with root package name */
    public BroadcastReceiver f20766s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f20767t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f20768u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ LiveWallpaperService f20769v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LiveWallpaperService liveWallpaperService) {
        super(liveWallpaperService);
        this.f20769v = liveWallpaperService;
        this.f20767t = false;
        this.f20768u = false;
    }

    public final void b() {
        f fVar = this.f3579k;
        synchronized (fVar.f3563k) {
            fVar.f3578z = true;
            fVar.f3563k.notifyAll();
        }
    }

    public final void c(boolean z5) {
        if (this.f20767t != z5) {
            this.f20767t = z5;
            LiveWallpaperService liveWallpaperService = this.f20769v;
            final PowerManager powerManager = (PowerManager) liveWallpaperService.getSystemService("power");
            if (this.f20767t) {
                this.f20766s = new BroadcastReceiver() { // from class: com.luutinhit.wallpaper.livewallpaper.LiveWallpaperService$MyEngine$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean isPowerSaveMode = powerManager.isPowerSaveMode();
                        d dVar = d.this;
                        dVar.f20768u = isPowerSaveMode;
                        if (dVar.f20768u && dVar.isVisible()) {
                            dVar.f20765r.b();
                            dVar.f20764q.setOrientationAngle(0.0f, 0.0f);
                        } else if (!dVar.f20768u && dVar.isVisible()) {
                            dVar.f20765r.a();
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                if (f3.f18256i) {
                    p.u(liveWallpaperService, this.f20766s, intentFilter);
                } else {
                    liveWallpaperService.registerReceiver(this.f20766s, intentFilter);
                }
                boolean isPowerSaveMode = powerManager.isPowerSaveMode();
                this.f20768u = isPowerSaveMode;
                if (isPowerSaveMode && isVisible()) {
                    this.f20765r.b();
                    this.f20764q.setOrientationAngle(0.0f, 0.0f);
                    return;
                }
                return;
            }
            liveWallpaperService.unregisterReceiver(this.f20766s);
            boolean isPowerSaveMode2 = powerManager.isPowerSaveMode();
            this.f20768u = isPowerSaveMode2;
            if (isPowerSaveMode2 && isVisible()) {
                this.f20765r.a();
            }
        }
    }

    @j
    public void handleSomethingElse(String str) {
        int i6;
        boolean equalsIgnoreCase = str.equalsIgnoreCase("OPEN_ANIM");
        int i7 = this.f20769v.f20753k;
        int i8 = 20;
        if (equalsIgnoreCase) {
            i6 = 0;
        } else {
            i6 = 20;
        }
        int i9 = i6 + i7;
        if (!equalsIgnoreCase) {
            i8 = 0;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i9, i7 + i8);
        ofInt.setDuration(368L);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new k(6, this));
        ofInt.start();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [U3.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [U3.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10, types: [V3.a, java.lang.Object] */
    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onCreate(SurfaceHolder surfaceHolder) {
        boolean z5;
        super.onCreate(surfaceHolder);
        f5.d.b().i(this);
        if (this.f3579k == null) {
            this.f3583o = 2;
            U3.a aVar = new U3.a(8, 8, 8, 0, 2);
            if (this.f3579k == null) {
                this.f3580l = aVar;
                LiveWallpaperRenderer liveWallpaperRenderer = new LiveWallpaperRenderer(this.f20769v.getApplicationContext(), this);
                this.f20764q = liveWallpaperRenderer;
                if (this.f3579k == null) {
                    if (this.f3580l == null) {
                        U3.a aVar2 = new U3.a(4, 4, 4, 16, this.f3583o);
                        aVar2.f3550b = 5;
                        aVar2.f3551c = 6;
                        aVar2.f3552d = 5;
                        this.f3580l = aVar2;
                    }
                    if (this.f3581m == null) {
                        int i6 = this.f3583o;
                        ?? obj = new Object();
                        obj.f3554a = i6;
                        this.f3581m = obj;
                    }
                    if (this.f3582n == null) {
                        this.f3582n = new Object();
                    }
                    f fVar = new f(liveWallpaperRenderer, this.f3580l, this.f3581m, this.f3582n);
                    this.f3579k = fVar;
                    fVar.start();
                    f fVar2 = this.f3579k;
                    fVar2.getClass();
                    synchronized (fVar2.f3563k) {
                        z5 = false;
                        fVar2.f3577y = 0;
                    }
                    Context applicationContext = this.f20769v.getApplicationContext();
                    ?? obj2 = new Object();
                    obj2.e = false;
                    obj2.f3769a = this;
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    obj2.f3770b = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(11);
                    obj2.f3771c = defaultSensor;
                    if (defaultSensor == null) {
                        Toast.makeText(applicationContext, applicationContext.getText(R.string.toast_sensor_error), 1).show();
                    }
                    this.f20765r = obj2;
                    SharedPreferences x2 = e5.b.x(this.f20769v);
                    this.f20763p = x2;
                    x2.registerOnSharedPreferenceChangeListener(this);
                    this.f20769v.f20753k = this.f20763p.getInt("range", 10);
                    this.f20764q.setBiasRange(this.f20769v.f20753k);
                    this.f20764q.setDelay(21 - this.f20763p.getInt("deny", 10));
                    this.f20764q.setScrollMode(this.f20763p.getBoolean("scroll", false));
                    LiveWallpaperRenderer liveWallpaperRenderer2 = this.f20764q;
                    if (this.f20763p.getInt("default_picture", 0) == 0) {
                        z5 = true;
                    }
                    liveWallpaperRenderer2.setIsDefaultWallpaper(z5);
                    c(this.f20763p.getBoolean("power_saver", true));
                    return;
                }
                throw new IllegalStateException("setRenderer has already been called for this instance.");
            }
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    @Override // U3.g, android.service.wallpaper.WallpaperService.Engine
    public final void onDestroy() {
        try {
            f5.d.b().k(this);
            try {
                SharedPreferences sharedPreferences = this.f20763p;
                if (sharedPreferences != null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("parallax_zoom_animations", false);
                    edit.apply();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            try {
                V3.a aVar = this.f20765r;
                if (aVar != null) {
                    aVar.b();
                }
                BroadcastReceiver broadcastReceiver = this.f20766s;
                if (broadcastReceiver != null) {
                    this.f20769v.unregisterReceiver(broadcastReceiver);
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
            this.f20763p.unregisterOnSharedPreferenceChangeListener(this);
            LiveWallpaperRenderer liveWallpaperRenderer = this.f20764q;
            if (liveWallpaperRenderer != null) {
                liveWallpaperRenderer.release();
            }
            super.onDestroy();
        } catch (Throwable th3) {
            th3.getMessage();
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onOffsetsChanged(float f6, float f7, float f8, float f9, int i6, int i7) {
        if (!isPreview()) {
            this.f20764q.setOffset(f6, f7);
            this.f20764q.setOffsetStep(f8, f9);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        str.getClass();
        boolean z5 = true;
        char c6 = 65535;
        switch (str.hashCode()) {
            case -907680051:
                if (str.equals("scroll")) {
                    c6 = 0;
                    break;
                }
                break;
            case -581039872:
                if (str.equals("default_picture")) {
                    c6 = 1;
                    break;
                }
                break;
            case 95467907:
                if (str.equals("delay")) {
                    c6 = 2;
                    break;
                }
                break;
            case 108280125:
                if (str.equals("range")) {
                    c6 = 3;
                    break;
                }
                break;
            case 783401691:
                if (str.equals("power_saver")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                this.f20764q.setScrollMode(sharedPreferences.getBoolean(str, false));
                return;
            case 1:
                LiveWallpaperRenderer liveWallpaperRenderer = this.f20764q;
                if (sharedPreferences.getInt(str, 0) != 0) {
                    z5 = false;
                }
                liveWallpaperRenderer.setIsDefaultWallpaper(z5);
                return;
            case 2:
                this.f20764q.setDelay(21 - sharedPreferences.getInt(str, 10));
                return;
            case 3:
                int i6 = sharedPreferences.getInt(str, 10);
                LiveWallpaperService liveWallpaperService = this.f20769v;
                liveWallpaperService.f20753k = i6;
                this.f20764q.setBiasRange(liveWallpaperService.f20753k);
                return;
            case 4:
                c(sharedPreferences.getBoolean(str, true));
                return;
            default:
                return;
        }
    }

    @Override // U3.g, android.service.wallpaper.WallpaperService.Engine
    public final void onVisibilityChanged(boolean z5) {
        if (this.f20767t && this.f20768u) {
            if (z5) {
                this.f20764q.startTransition();
                return;
            } else {
                this.f20764q.stopTransition();
                return;
            }
        }
        if (z5) {
            this.f20765r.a();
            this.f20764q.startTransition();
        } else {
            this.f20765r.b();
            this.f20764q.stopTransition();
        }
    }
}
