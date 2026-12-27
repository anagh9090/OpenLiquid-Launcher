package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public class IndexBarView extends View {

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f17636w = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};

    /* renamed from: k, reason: collision with root package name */
    public String[] f17637k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f17638l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint.FontMetrics f17639m;

    /* renamed from: n, reason: collision with root package name */
    public final float f17640n;

    /* renamed from: o, reason: collision with root package name */
    public final float f17641o;

    /* renamed from: p, reason: collision with root package name */
    public float f17642p;

    /* renamed from: q, reason: collision with root package name */
    public float f17643q;

    /* renamed from: r, reason: collision with root package name */
    public float f17644r;

    /* renamed from: s, reason: collision with root package name */
    public float f17645s;

    /* renamed from: t, reason: collision with root package name */
    public final float f17646t;

    /* renamed from: u, reason: collision with root package name */
    public int f17647u;

    /* renamed from: v, reason: collision with root package name */
    public u f17648v;

    public IndexBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17637k = f17636w;
        this.f17647u = -1;
        Paint paint = new Paint(1);
        this.f17638l = paint;
        paint.setColor(-1);
        this.f17638l.setTextSize(TypedValue.applyDimension(2, 11.0f, context.getResources().getDisplayMetrics()));
        this.f17638l.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = this.f17638l.getFontMetrics();
        this.f17639m = fontMetrics;
        this.f17640n = fontMetrics.descent - fontMetrics.ascent;
        this.f17641o = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.f17646t = this.f17638l.measureText("W");
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String[] strArr = this.f17637k;
        if (strArr != null && strArr.length != 0) {
            for (int i6 = 0; i6 < this.f17637k.length; i6++) {
                float f6 = ((i6 * this.f17643q) + this.f17642p) - this.f17639m.ascent;
                if (i6 == this.f17647u) {
                    this.f17638l.setColor(-8947849);
                    this.f17638l.setFakeBoldText(true);
                } else {
                    this.f17638l.setColor(-1);
                    this.f17638l.setFakeBoldText(false);
                }
                canvas.drawText(this.f17637k[i6], this.f17645s, f6, this.f17638l);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        String[] strArr = this.f17637k;
        setMeasuredDimension(View.resolveSize((int) (this.f17646t * 2.0f), i6), View.resolveSize((int) Math.ceil(((strArr.length - 1) * this.f17641o) + (strArr.length * this.f17640n)), i7));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float length = this.f17637k.length;
        float f6 = this.f17640n;
        float f7 = this.f17641o;
        float f8 = i7;
        this.f17642p = (f8 - (((r5.length - 1) * f7) + (length * f6))) / 2.0f;
        this.f17645s = i6 / 2.0f;
        float f9 = f6 + f7;
        this.f17643q = f9;
        this.f17644r = 1.0f / f9;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String[] strArr = this.f17637k;
        int i6 = 0;
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        int y5 = (int) ((motionEvent.getY() - this.f17642p) * this.f17644r);
        if (y5 >= 0) {
            i6 = y5;
        }
        String[] strArr2 = this.f17637k;
        if (i6 >= strArr2.length) {
            i6 = strArr2.length - 1;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                }
            }
            this.f17647u = -1;
            invalidate();
            return true;
        }
        if (i6 != this.f17647u) {
            this.f17647u = i6;
            u uVar = this.f17648v;
            if (uVar != null) {
                String str = this.f17637k[i6];
                m mVar = (m) uVar;
                l lVar = (l) mVar.f17716k;
                lVar.getClass();
                if (i6 >= 0) {
                    int[] iArr = (int[]) mVar.f17717l;
                    if (i6 < iArr.length) {
                        lVar.f17715k.f17736m.s0(iArr[i6]);
                    }
                }
            }
            invalidate();
        }
        return true;
    }

    public void setLetters(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f17637k = strArr;
            requestLayout();
            invalidate();
        }
    }

    public void setOnLetterChangeListener(u uVar) {
        this.f17648v = uVar;
    }
}
