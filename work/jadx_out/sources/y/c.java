package y;

import android.view.View;

/* loaded from: classes.dex */
public final class c extends f {
    public float[] g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.constraintlayout.widget.a f25080h;

    @Override // y.f
    public final void d(androidx.constraintlayout.widget.a aVar) {
        this.f25080h = aVar;
    }

    @Override // y.f
    public final void e(View view, float f6) {
        float a6 = a(f6);
        float[] fArr = this.g;
        fArr[0] = a6;
        e5.b.N(this.f25080h, view, fArr);
    }
}
