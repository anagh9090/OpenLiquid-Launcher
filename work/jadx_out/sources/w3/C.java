package w3;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class C implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f24550a;

    /* renamed from: b, reason: collision with root package name */
    public final Sensor f24551b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24552c;

    /* renamed from: d, reason: collision with root package name */
    public final B f24553d;
    public final float[] e = new float[9];

    /* renamed from: f, reason: collision with root package name */
    public boolean f24554f = false;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public float f24555h = 45.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f24556i = -999.0f;

    /* renamed from: j, reason: collision with root package name */
    public long f24557j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f24558k = 0;

    public C(Context context, B b2) {
        SensorManager sensorManager;
        int i6;
        this.f24553d = b2;
        try {
            sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        } catch (Throwable unused) {
            sensorManager = null;
        }
        this.f24550a = sensorManager;
        Sensor d6 = d(sensorManager);
        this.f24551b = d6;
        if (d6 != null) {
            i6 = d6.getType();
        } else {
            i6 = -1;
        }
        this.f24552c = i6;
    }

    public static float a(float f6, float f7) {
        if ((f7 * f7) + (f6 * f6) < 0.0072250003f) {
            return -1.0f;
        }
        return c((float) Math.toDegrees(Math.atan2(f7, -f6)));
    }

    public static boolean b(Activity activity) {
        try {
            if (d((SensorManager) activity.getApplicationContext().getSystemService("sensor")) != null) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static float c(float f6) {
        float f7 = f6 % 360.0f;
        if (f7 < 0.0f) {
            return f7 + 360.0f;
        }
        return f7;
    }

    public static Sensor d(SensorManager sensorManager) {
        if (sensorManager == null) {
            return null;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        if (defaultSensor != null) {
            return defaultSensor;
        }
        Sensor defaultSensor2 = sensorManager.getDefaultSensor(11);
        if (defaultSensor2 != null) {
            return defaultSensor2;
        }
        Sensor defaultSensor3 = sensorManager.getDefaultSensor(9);
        if (defaultSensor3 != null) {
            return defaultSensor3;
        }
        return sensorManager.getDefaultSensor(4);
    }

    public final void e() {
        SensorManager sensorManager;
        Sensor sensor;
        if (!this.f24554f && (sensorManager = this.f24550a) != null && (sensor = this.f24551b) != null) {
            try {
                this.f24558k = 0L;
                this.f24557j = 0L;
                this.f24554f = sensorManager.registerListener(this, sensor, 2);
            } catch (Throwable unused) {
                this.f24554f = false;
            }
        }
    }

    public final void f() {
        if (this.f24554f) {
            this.f24554f = false;
            this.f24558k = 0L;
            SensorManager sensorManager = this.f24550a;
            if (sensorManager != null) {
                try {
                    sensorManager.unregisterListener(this);
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        float a6;
        if (this.f24554f && sensorEvent != null && (fArr = sensorEvent.values) != null) {
            int i6 = this.f24552c;
            if (i6 != 15 && i6 != 11) {
                if (i6 == 9) {
                    if (fArr.length >= 3) {
                        float f6 = fArr[0];
                        float f7 = fArr[1];
                        float f8 = fArr[2];
                        float sqrt = (float) Math.sqrt((f8 * f8) + (f7 * f7) + (f6 * f6));
                        if (sqrt >= 0.001f) {
                            a6 = a(f6 / sqrt, f7 / sqrt);
                            if (a6 < 0.0f) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (i6 == 4 && fArr.length >= 3) {
                    long j6 = this.f24558k;
                    if (j6 == 0) {
                        this.f24558k = sensorEvent.timestamp;
                        return;
                    }
                    long j7 = sensorEvent.timestamp;
                    float f9 = ((float) (j7 - j6)) * 1.0E-9f;
                    this.f24558k = j7;
                    if (f9 > 0.0f && f9 <= 0.2f) {
                        float f10 = ((fArr[0] * 65.0f) + (fArr[1] * 95.0f)) * f9;
                        if (Math.abs(f10) >= 0.05f) {
                            a6 = c(this.f24555h + f10);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (fArr.length >= 3) {
                float[] fArr2 = this.e;
                SensorManager.getRotationMatrixFromVector(fArr2, fArr);
                a6 = a(fArr2[6], fArr2[7]);
                if (a6 < 0.0f) {
                    return;
                }
            } else {
                return;
            }
            if (!this.g) {
                this.f24555h = a6;
                this.g = true;
            } else {
                float f11 = this.f24555h;
                float f12 = (((a6 - f11) + 540.0f) % 360.0f) - 180.0f;
                if (f12 < -180.0f) {
                    f12 += 360.0f;
                }
                this.f24555h = c((f12 * 0.22f) + f11);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - this.f24557j >= 33) {
                float f13 = this.f24556i;
                if (f13 >= 0.0f) {
                    float f14 = (((this.f24555h - f13) + 540.0f) % 360.0f) - 180.0f;
                    if (f14 < -180.0f) {
                        f14 += 360.0f;
                    }
                    if (Math.abs(f14) < 1.8f) {
                        return;
                    }
                }
                this.f24557j = uptimeMillis;
                float f15 = this.f24555h;
                this.f24556i = f15;
                this.f24553d.a(f15);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i6) {
    }
}
