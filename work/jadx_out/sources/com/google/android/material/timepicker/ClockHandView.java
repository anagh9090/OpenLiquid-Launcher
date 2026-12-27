package com.google.android.material.timepicker;

import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import s2.AbstractC2111a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f16443k;

    /* renamed from: l, reason: collision with root package name */
    public final int f16444l;

    /* renamed from: m, reason: collision with root package name */
    public final float f16445m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f16446n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f16447o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16448p;

    /* renamed from: q, reason: collision with root package name */
    public float f16449q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16450r;

    /* renamed from: s, reason: collision with root package name */
    public double f16451s;

    /* renamed from: t, reason: collision with root package name */
    public int f16452t;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f16443k = new ArrayList();
        Paint paint = new Paint();
        this.f16446n = paint;
        this.f16447o = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f24010f, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f16452t = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f16444l = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f16448p = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f16445m = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = S.f2213a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    public final void a(float f6) {
        float f7 = f6 % 360.0f;
        this.f16449q = f7;
        this.f16451s = Math.toRadians(f7 - 90.0f);
        int height = getHeight() / 2;
        float cos = (this.f16452t * ((float) Math.cos(this.f16451s))) + (getWidth() / 2);
        float sin = (this.f16452t * ((float) Math.sin(this.f16451s))) + height;
        float f8 = this.f16444l;
        this.f16447o.set(cos - f8, sin - f8, cos + f8, sin + f8);
        ArrayList arrayList = this.f16443k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ClockFaceView clockFaceView = (ClockFaceView) ((d) obj);
            if (Math.abs(clockFaceView.f16442z - f7) > 0.001f) {
                clockFaceView.f16442z = f7;
                clockFaceView.x();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float cos = (this.f16452t * ((float) Math.cos(this.f16451s))) + width;
        float f6 = height;
        float sin = (this.f16452t * ((float) Math.sin(this.f16451s))) + f6;
        Paint paint = this.f16446n;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f16444l, paint);
        double sin2 = Math.sin(this.f16451s);
        double cos2 = Math.cos(this.f16451s);
        paint.setStrokeWidth(this.f16448p);
        canvas.drawLine(width, f6, r1 + ((int) (cos2 * r5)), height + ((int) (r5 * sin2)), paint);
        canvas.drawCircle(width, f6, this.f16445m, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        a(this.f16449q);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float y5 = motionEvent.getY();
        boolean z8 = false;
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 2) {
                z5 = false;
            } else {
                z5 = this.f16450r;
            }
            z6 = false;
        } else {
            this.f16450r = false;
            z5 = false;
            z6 = true;
        }
        boolean z9 = this.f16450r;
        int degrees = (int) Math.toDegrees(Math.atan2(y5 - (getHeight() / 2), x2 - (getWidth() / 2)));
        int i6 = degrees + 90;
        if (i6 < 0) {
            i6 = degrees + 450;
        }
        float f6 = i6;
        if (this.f16449q != f6) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z6 || !z7) {
            if (z7 || z5) {
                a(f6);
            }
            this.f16450r = z9 | z8;
            return true;
        }
        z8 = true;
        this.f16450r = z9 | z8;
        return true;
    }
}
