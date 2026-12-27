package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* loaded from: classes.dex */
public final class Gl extends Ys {

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f8462a;

    /* renamed from: b, reason: collision with root package name */
    public final Sensor f8463b;

    /* renamed from: c, reason: collision with root package name */
    public float f8464c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public Float f8465d = Float.valueOf(0.0f);
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public int f8466f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f8467h;

    /* renamed from: i, reason: collision with root package name */
    public Pl f8468i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f8469j;

    public Gl(Context context) {
        A1.r.f67A.f75j.getClass();
        this.e = System.currentTimeMillis();
        this.f8466f = 0;
        this.g = false;
        this.f8467h = false;
        this.f8468i = null;
        this.f8469j = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f8462a = sensorManager;
        if (sensorManager != null) {
            this.f8463b = sensorManager.getDefaultSensor(4);
        } else {
            this.f8463b = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ys
    public final void a(SensorEvent sensorEvent) {
        C1161r7 c1161r7 = AbstractC1293u7.h8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            A1.r.f67A.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            long j6 = this.e;
            C1161r7 c1161r72 = AbstractC1293u7.j8;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (j6 + ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue() < currentTimeMillis) {
                this.f8466f = 0;
                this.e = currentTimeMillis;
                this.g = false;
                this.f8467h = false;
                this.f8464c = this.f8465d.floatValue();
            }
            float floatValue = this.f8465d.floatValue() + (sensorEvent.values[1] * 4.0f);
            this.f8465d = Float.valueOf(floatValue);
            float f6 = this.f8464c;
            C1161r7 c1161r73 = AbstractC1293u7.i8;
            if (floatValue > ((Float) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r73)).floatValue() + f6) {
                this.f8464c = this.f8465d.floatValue();
                this.f8467h = true;
            } else if (this.f8465d.floatValue() < this.f8464c - ((Float) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r73)).floatValue()) {
                this.f8464c = this.f8465d.floatValue();
                this.g = true;
            }
            if (this.f8465d.isInfinite()) {
                this.f8465d = Float.valueOf(0.0f);
                this.f8464c = 0.0f;
            }
            if (this.g && this.f8467h) {
                com.google.android.gms.ads.internal.util.E.k("Flick detected.");
                this.e = currentTimeMillis;
                int i6 = this.f8466f + 1;
                this.f8466f = i6;
                this.g = false;
                this.f8467h = false;
                Pl pl = this.f8468i;
                if (pl != null && i6 == ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.k8)).intValue()) {
                    pl.d(new Nl(1), Ol.f9636m);
                }
            }
        }
    }

    public final void b() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                if (this.f8469j && (sensorManager = this.f8462a) != null && (sensor = this.f8463b) != null) {
                    sensorManager.unregisterListener(this, sensor);
                    this.f8469j = false;
                    com.google.android.gms.ads.internal.util.E.k("Stopped listening for flick gestures.");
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
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.h8)).booleanValue()) {
                    return;
                }
                if (!this.f8469j && (sensorManager = this.f8462a) != null && (sensor = this.f8463b) != null) {
                    sensorManager.registerListener(this, sensor, 2);
                    this.f8469j = true;
                    com.google.android.gms.ads.internal.util.E.k("Listening for flick gestures.");
                }
                if (this.f8462a != null && this.f8463b != null) {
                    return;
                }
                E1.k.h("Flick detection failed to initialize. Failed to obtain gyroscope.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
