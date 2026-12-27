package w3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* loaded from: classes.dex */
public final class i0 extends ShapeDrawable {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f24782f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f24783a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24784b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24785c;

    /* renamed from: d, reason: collision with root package name */
    public final int f24786d;
    public final int e;

    public i0(D1.g gVar) {
        super((RectShape) gVar.e);
        this.f24785c = -1;
        this.f24786d = -1;
        this.f24784b = (String) gVar.f862c;
        this.e = gVar.f861b;
        Paint paint = new Paint();
        this.f24783a = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setFakeBoldText(false);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface((Typeface) gVar.f863d);
        paint.setTextAlign(Paint.Align.CENTER);
        float f6 = 0;
        paint.setStrokeWidth(f6);
        Paint paint2 = new Paint();
        paint2.setColor(Color.rgb((int) (Color.red(-7829368) * 0.9f), (int) (Color.green(-7829368) * 0.9f), (int) (Color.blue(-7829368) * 0.9f)));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f6);
        getPaint().setColor(-7829368);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int i6 = this.f24786d;
        if (i6 < 0) {
            i6 = bounds.width();
        }
        int i7 = this.f24785c;
        if (i7 < 0) {
            i7 = bounds.height();
        }
        int i8 = this.e;
        if (i8 < 0) {
            i8 = Math.min(i6, i7) / 2;
        }
        Paint paint = this.f24783a;
        paint.setTextSize(i8);
        canvas.drawText(this.f24784b, i6 / 2, (i7 / 2) - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f24785c;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f24786d;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f24783a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24783a.setColorFilter(colorFilter);
    }
}
