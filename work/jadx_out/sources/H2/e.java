package H2;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f1456k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f1457l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f1458m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f1459n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f1460o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f1461p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f1462q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Matrix f1463r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i f1464s;

    public e(i iVar, float f6, float f7, float f8, float f9, float f10, float f11, float f12, Matrix matrix) {
        this.f1464s = iVar;
        this.f1456k = f6;
        this.f1457l = f7;
        this.f1458m = f8;
        this.f1459n = f9;
        this.f1460o = f10;
        this.f1461p = f11;
        this.f1462q = f12;
        this.f1463r = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        i iVar = this.f1464s;
        iVar.f1494s.setAlpha(AbstractC2127a.b(this.f1456k, this.f1457l, 0.0f, 0.2f, floatValue));
        FloatingActionButton floatingActionButton = iVar.f1494s;
        float f6 = this.f1458m;
        float f7 = this.f1459n;
        floatingActionButton.setScaleX(AbstractC2127a.a(f6, f7, floatValue));
        iVar.f1494s.setScaleY(AbstractC2127a.a(this.f1460o, f7, floatValue));
        float f8 = this.f1461p;
        float f9 = this.f1462q;
        iVar.f1491p = AbstractC2127a.a(f8, f9, floatValue);
        float a6 = AbstractC2127a.a(f8, f9, floatValue);
        Matrix matrix = this.f1463r;
        iVar.a(a6, matrix);
        iVar.f1494s.setImageMatrix(matrix);
    }
}
