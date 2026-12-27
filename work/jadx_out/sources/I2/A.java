package I2;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: c, reason: collision with root package name */
    public float f1545c;
    public final WeakReference e;

    /* renamed from: f, reason: collision with root package name */
    public M2.d f1547f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f1543a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final B2.b f1544b = new B2.b(1, this);

    /* renamed from: d, reason: collision with root package name */
    public boolean f1546d = true;

    public A(z zVar) {
        this.e = new WeakReference(null);
        this.e = new WeakReference(zVar);
    }

    public final float a(String str) {
        float measureText;
        if (!this.f1546d) {
            return this.f1545c;
        }
        if (str == null) {
            measureText = 0.0f;
        } else {
            measureText = this.f1543a.measureText((CharSequence) str, 0, str.length());
        }
        this.f1545c = measureText;
        this.f1546d = false;
        return measureText;
    }

    public final void b(M2.d dVar, Context context) {
        if (this.f1547f != dVar) {
            this.f1547f = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f1543a;
                B2.b bVar = this.f1544b;
                dVar.f(context, textPaint, bVar);
                z zVar = (z) this.e.get();
                if (zVar != null) {
                    textPaint.drawableState = zVar.getState();
                }
                dVar.e(context, textPaint, bVar);
                this.f1546d = true;
            }
            z zVar2 = (z) this.e.get();
            if (zVar2 != null) {
                zVar2.a();
                zVar2.onStateChange(zVar2.getState());
            }
        }
    }
}
