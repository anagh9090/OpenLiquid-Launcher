package V3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.luutinhit.wallpaper.livewallpaper.d;

/* loaded from: classes.dex */
public final class a implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public d f3769a;

    /* renamed from: b, reason: collision with root package name */
    public SensorManager f3770b;

    /* renamed from: c, reason: collision with root package name */
    public Sensor f3771c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f3772d;
    public boolean e;

    public final void a() {
        if (this.e) {
            return;
        }
        this.f3770b.registerListener(this, this.f3771c, 16666);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        this.f3770b.unregisterListener(this);
        this.e = false;
        this.f3772d = null;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = new float[9];
        SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
        float[] fArr2 = this.f3772d;
        if (fArr2 == null) {
            this.f3772d = fArr;
            return;
        }
        float[] fArr3 = new float[3];
        SensorManager.getAngleChange(fArr3, fArr, fArr2);
        d dVar = this.f3769a;
        if (dVar.f20769v.getResources().getConfiguration().orientation == 2) {
            dVar.f20764q.setOrientationAngle(fArr3[1], fArr3[2]);
        } else {
            dVar.f20764q.setOrientationAngle(-fArr3[2], fArr3[1]);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i6) {
    }
}
