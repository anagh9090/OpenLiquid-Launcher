package Z3;

import I4.d;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.luutinhit.weather.WeatherActivity;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes.dex */
public final class b extends View {

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f4390k;

    /* renamed from: l, reason: collision with root package name */
    public int f4391l;

    /* renamed from: m, reason: collision with root package name */
    public final Random f4392m;

    public b(WeatherActivity weatherActivity) {
        super(weatherActivity);
        this.f4390k = new ArrayList();
        this.f4391l = 100;
        this.f4392m = new Random();
        a();
    }

    public final void a() {
        this.f4390k = new ArrayList();
        int i6 = this.f4391l;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f4390k.add(new a(getHeight(), this.f4392m.nextFloat(), getWidth()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        ArrayList arrayList = this.f4390k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            a aVar = (a) obj;
            int height = getHeight();
            int width = getWidth();
            aVar.getClass();
            aVar.f4387c += (float) (Math.cos(aVar.g) * aVar.f4389f);
            float abs = aVar.f4388d + ((float) (Math.abs(Math.sin(aVar.g)) * aVar.f4389f * 3.0d));
            aVar.f4388d = abs;
            aVar.g += aVar.f4386b;
            float f6 = aVar.e;
            float f7 = 2;
            float f8 = f6 * f7;
            if (abs <= height + f8) {
                float f9 = aVar.f4387c;
                if (f9 >= (-f6) * f7 && f9 <= f8 + width) {
                    float f10 = aVar.f4387c;
                    float f11 = aVar.f4388d;
                    float f12 = aVar.e;
                    Paint paint = a.f4383h;
                    d.b(paint);
                    canvas.drawCircle(f10, f11, f12, paint);
                }
            }
            aVar.g = (float) (Math.random() * 2.0d * 3.141592653589793d);
            aVar.f4387c = width * ((float) Math.random());
            aVar.f4388d = (-aVar.e) * f7;
            float f102 = aVar.f4387c;
            float f112 = aVar.f4388d;
            float f122 = aVar.e;
            Paint paint2 = a.f4383h;
            d.b(paint2);
            canvas.drawCircle(f102, f112, f122, paint2);
        }
        if (isAttachedToWindow() && getVisibility() == 0) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        ArrayList arrayList = this.f4390k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((a) obj).a(getHeight(), getWidth());
        }
    }

    public final void setSnowCount(int i6) {
        this.f4391l = i6;
        a();
    }
}
