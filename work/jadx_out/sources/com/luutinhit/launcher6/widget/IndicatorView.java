package com.luutinhit.launcher6.widget;

import B3.a;
import E0.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.luutinhit.launcherios.g;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class IndicatorView extends View implements f {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f19371k;

    /* renamed from: l, reason: collision with root package name */
    public int f19372l;

    /* renamed from: m, reason: collision with root package name */
    public int f19373m;

    /* renamed from: n, reason: collision with root package name */
    public float f19374n;

    /* renamed from: o, reason: collision with root package name */
    public float f19375o;

    /* renamed from: p, reason: collision with root package name */
    public final float f19376p;

    /* renamed from: q, reason: collision with root package name */
    public int f19377q;

    /* renamed from: r, reason: collision with root package name */
    public int f19378r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f19379s;

    /* renamed from: t, reason: collision with root package name */
    public ViewPager f19380t;

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19379s = new ArrayList();
        this.f19380t = null;
        float f6 = context.getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20315n);
        this.f19372l = obtainStyledAttributes.getColor(0, -7829368);
        this.f19373m = obtainStyledAttributes.getColor(3, -1);
        this.f19374n = obtainStyledAttributes.getDimension(1, 4.0f * f6);
        this.f19375o = obtainStyledAttributes.getDimension(5, 2.0f * f6);
        this.f19376p = obtainStyledAttributes.getDimension(4, f6 * 5.0f);
        this.f19377q = obtainStyledAttributes.getInt(2, 0);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f19371k = paint;
        paint.setColor(this.f19372l);
        paint.setStyle(Paint.Style.FILL);
    }

    private void setCount(int i6) {
        this.f19378r = i6;
        requestLayout();
    }

    private void setSelectPosition(int i6) {
        this.f19377q = i6;
        invalidate();
    }

    @Override // E0.f
    public final void a(int i6) {
    }

    @Override // E0.f
    public final void b(int i6) {
        setSelectPosition(i6);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f19379s;
            if (i7 < arrayList.size()) {
                a aVar = (a) arrayList.get(i7);
                float f6 = aVar.f534a;
                float f7 = aVar.f535b;
                Paint paint = this.f19371k;
                if (i7 == this.f19377q) {
                    i6 = this.f19373m;
                } else {
                    i6 = this.f19372l;
                }
                paint.setColor(i6);
                canvas.drawCircle(f6, f7, this.f19374n, paint);
                i7++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, B3.a] */
    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        float f6 = (this.f19374n + this.f19375o) * 2.0f;
        int i8 = this.f19378r;
        float f7 = this.f19376p;
        setMeasuredDimension((int) (((i8 - 1) * f7) + (i8 * f6)), (int) f6);
        ArrayList arrayList = this.f19379s;
        arrayList.clear();
        float f8 = 0.0f;
        for (int i9 = 0; i9 < this.f19378r; i9++) {
            ?? obj = new Object();
            if (i9 == 0) {
                f8 = this.f19374n + this.f19375o;
            } else {
                f8 = ((this.f19374n + this.f19375o) * 2.0f) + f7 + f8;
            }
            obj.f534a = f8;
            obj.f535b = getMeasuredHeight() / 2.0f;
            arrayList.add(obj);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int i6 = 0;
            while (true) {
                ArrayList arrayList = this.f19379s;
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (x2 > (((a) arrayList.get(i6)).f534a - this.f19374n) - this.f19375o && x2 < ((a) arrayList.get(i6)).f534a + this.f19374n + this.f19375o && y5 > (((a) arrayList.get(i6)).f535b - this.f19374n) - this.f19375o && y5 < ((a) arrayList.get(i6)).f535b + this.f19374n + this.f19375o) {
                    this.f19380t.setCurrentItem(i6);
                }
                i6++;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIndicatorColor(int i6) {
        this.f19372l = i6;
        invalidate();
    }

    public void setRadius(float f6) {
        this.f19374n = f6;
        invalidate();
    }

    public void setSelectColor(int i6) {
        this.f19373m = i6;
        invalidate();
    }

    public void setStrokeWidth(float f6) {
        this.f19375o = f6;
        invalidate();
    }

    public void setUpWithViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f19380t;
        if (viewPager2 != null) {
            ArrayList arrayList = viewPager2.f6535d0;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            this.f19380t = null;
        }
        this.f19380t = viewPager;
        if (viewPager.f6535d0 == null) {
            viewPager.f6535d0 = new ArrayList();
        }
        viewPager.f6535d0.add(this);
        setCount(this.f19380t.getAdapter().c());
    }

    @Override // E0.f
    public final void c(int i6, float f6) {
    }
}
