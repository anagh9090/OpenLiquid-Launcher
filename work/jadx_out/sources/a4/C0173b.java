package a4;

import I4.d;
import P2.e;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.view.View;
import java.util.ArrayList;

/* renamed from: a4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0173b extends View {

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f4692k;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        ArrayList arrayList = this.f4692k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C0172a c0172a = (C0172a) obj;
            int height = getHeight();
            int width = getWidth();
            c0172a.getClass();
            if (c0172a.f4686d) {
                int i7 = c0172a.f4685c - c0172a.f4689i;
                c0172a.f4685c = i7;
                if (i7 <= 60) {
                    c0172a.f4686d = false;
                    c0172a.f4685c = 60;
                }
            } else {
                int i8 = c0172a.f4685c + c0172a.f4689i;
                c0172a.f4685c = i8;
                if (i8 >= 255) {
                    c0172a.f4686d = true;
                    c0172a.f4685c = 255;
                }
            }
            Paint paint = C0172a.f4681m;
            d.b(paint);
            paint.setAlpha(c0172a.f4685c);
            Paint paint2 = C0172a.f4680l;
            d.b(paint2);
            paint2.setAlpha(c0172a.f4685c);
            float f6 = c0172a.f4683a - c0172a.f4687f;
            c0172a.f4683a = f6;
            float f7 = c0172a.f4684b;
            float f8 = c0172a.e;
            float f9 = 2;
            float f10 = f8 * f9;
            if (f7 > height + f10 || f6 < (-f8) * f9 || f6 > f10 + width) {
                c0172a.f4683a = width;
                c0172a.f4684b = e.g(height, f8);
            }
            RadialGradient radialGradient = c0172a.f4690j;
            if (radialGradient != null) {
                Matrix matrix = c0172a.f4691k;
                matrix.setTranslate(c0172a.f4683a, c0172a.f4684b);
                radialGradient.setLocalMatrix(matrix);
                Paint paint3 = C0172a.f4681m;
                d.b(paint3);
                paint3.setShader(radialGradient);
                float f11 = c0172a.f4683a;
                float f12 = c0172a.f4684b;
                float f13 = c0172a.e;
                Paint paint4 = C0172a.f4681m;
                d.b(paint4);
                canvas.drawCircle(f11, f12, f13, paint4);
            }
        }
        if (isAttachedToWindow() && getVisibility() == 0) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        ArrayList arrayList = this.f4692k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((C0172a) obj).a(getHeight(), getWidth());
        }
    }
}
