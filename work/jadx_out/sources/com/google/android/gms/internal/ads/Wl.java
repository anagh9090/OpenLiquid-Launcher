package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* loaded from: classes.dex */
public final class Wl extends Ys {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10850a;

    /* renamed from: b, reason: collision with root package name */
    public SensorManager f10851b;

    /* renamed from: c, reason: collision with root package name */
    public Sensor f10852c;

    /* renamed from: d, reason: collision with root package name */
    public long f10853d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public Pl f10854f;
    public boolean g;

    public Wl(Context context) {
        this.f10850a = context;
    }

    @Override // com.google.android.gms.internal.ads.Ys
    public final void a(SensorEvent sensorEvent) {
        C1161r7 c1161r7 = AbstractC1293u7.c8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f6 = fArr[0] / 9.80665f;
            float f7 = fArr[1] / 9.80665f;
            float f8 = fArr[2] / 9.80665f;
            float f9 = f8 * f8;
            float sqrt = (float) Math.sqrt(f9 + (f7 * f7) + (f6 * f6));
            C1161r7 c1161r72 = AbstractC1293u7.d8;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (sqrt >= ((Float) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).floatValue()) {
                A1.r.f67A.f75j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (this.f10853d + ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.e8)).intValue() <= currentTimeMillis) {
                    if (this.f10853d + ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f8)).intValue() < currentTimeMillis) {
                        this.e = 0;
                    }
                    com.google.android.gms.ads.internal.util.E.k("Shake detected.");
                    this.f10853d = currentTimeMillis;
                    int i6 = this.e + 1;
                    this.e = i6;
                    Pl pl = this.f10854f;
                    if (pl != null && i6 == ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.g8)).intValue()) {
                        pl.d(new Nl(0), Ol.f9636m);
                    }
                }
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                if (this.g) {
                    SensorManager sensorManager = this.f10851b;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(this, this.f10852c);
                        com.google.android.gms.ads.internal.util.E.k("Stopped listening for shake gestures.");
                    }
                    this.g = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c8)).booleanValue()) {
                    return;
                }
                if (this.f10851b == null) {
                    SensorManager sensorManager2 = (SensorManager) this.f10850a.getSystemService("sensor");
                    this.f10851b = sensorManager2;
                    if (sensorManager2 == null) {
                        E1.k.h("Shake detection failed to initialize. Failed to obtain accelerometer.");
                        return;
                    }
                    this.f10852c = sensorManager2.getDefaultSensor(1);
                }
                if (!this.g && (sensorManager = this.f10851b) != null && (sensor = this.f10852c) != null) {
                    sensorManager.registerListener(this, sensor, 2);
                    A1.r.f67A.f75j.getClass();
                    this.f10853d = System.currentTimeMillis() - ((Integer) r1.f444c.a(AbstractC1293u7.e8)).intValue();
                    this.g = true;
                    com.google.android.gms.ads.internal.util.E.k("Listening for shake gestures.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
