package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.google.android.gms.internal.ads.Td, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0371Td extends Ys {

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f10310a;

    /* renamed from: c, reason: collision with root package name */
    public final Display f10312c;

    /* renamed from: f, reason: collision with root package name */
    public float[] f10314f;
    public Xs g;

    /* renamed from: h, reason: collision with root package name */
    public C0377Ud f10315h;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f10313d = new float[9];
    public final float[] e = new float[9];

    /* renamed from: b, reason: collision with root package name */
    public final Object f10311b = new Object();

    public C0371Td(Context context) {
        this.f10310a = (SensorManager) context.getSystemService("sensor");
        this.f10312c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @Override // com.google.android.gms.internal.ads.Ys
    public final void a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] != 0.0f || fArr[1] != 0.0f || fArr[2] != 0.0f) {
            synchronized (this.f10311b) {
                try {
                    if (this.f10314f == null) {
                        this.f10314f = new float[9];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            SensorManager.getRotationMatrixFromVector(this.f10313d, fArr);
            int rotation = this.f10312c.getRotation();
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        System.arraycopy(this.f10313d, 0, this.e, 0, 9);
                    } else {
                        SensorManager.remapCoordinateSystem(this.f10313d, 130, 1, this.e);
                    }
                } else {
                    SensorManager.remapCoordinateSystem(this.f10313d, 129, 130, this.e);
                }
            } else {
                SensorManager.remapCoordinateSystem(this.f10313d, 2, 129, this.e);
            }
            float[] fArr2 = this.e;
            float f6 = fArr2[1];
            fArr2[1] = fArr2[3];
            fArr2[3] = f6;
            float f7 = fArr2[2];
            fArr2[2] = fArr2[6];
            fArr2[6] = f7;
            float f8 = fArr2[5];
            fArr2[5] = fArr2[7];
            fArr2[7] = f8;
            synchronized (this.f10311b) {
                System.arraycopy(this.e, 0, this.f10314f, 0, 9);
            }
            C0377Ud c0377Ud = this.f10315h;
            if (c0377Ud != null) {
                c0377Ud.a();
            }
        }
    }

    public final void b() {
        if (this.g == null) {
            return;
        }
        this.f10310a.unregisterListener(this);
        this.g.post(new A4(2));
        this.g = null;
    }

    public final boolean c(float[] fArr) {
        synchronized (this.f10311b) {
            try {
                float[] fArr2 = this.f10314f;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
