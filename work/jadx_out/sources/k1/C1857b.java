package k1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* renamed from: k1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1857b extends Drawable implements InterfaceC1860e, Animatable {

    /* renamed from: k, reason: collision with root package name */
    public final C0.d f21962k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21963l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f21964m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f21965n;

    /* renamed from: p, reason: collision with root package name */
    public int f21967p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21969r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f21970s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f21971t;

    /* renamed from: o, reason: collision with root package name */
    public boolean f21966o = true;

    /* renamed from: q, reason: collision with root package name */
    public final int f21968q = -1;

    public C1857b(C0.d dVar) {
        this.f21962k = dVar;
    }

    public final void a() {
        s1.f.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f21965n);
        C1861f c1861f = (C1861f) this.f21962k.f671b;
        if (c1861f.f21977a.f3806l.f3786c == 1) {
            invalidateSelf();
            return;
        }
        if (!this.f21963l) {
            this.f21963l = true;
            if (!c1861f.f21984j) {
                ArrayList arrayList = c1861f.f21979c;
                if (!arrayList.contains(this)) {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList.add(this);
                    if (isEmpty && !c1861f.f21981f) {
                        c1861f.f21981f = true;
                        c1861f.f21984j = false;
                        c1861f.a();
                    }
                    invalidateSelf();
                    return;
                }
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (this.f21965n) {
            return;
        }
        if (this.f21969r) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f21971t == null) {
                this.f21971t = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f21971t);
            this.f21969r = false;
        }
        C1861f c1861f = (C1861f) this.f21962k.f671b;
        C1859d c1859d = c1861f.f21983i;
        if (c1859d != null) {
            bitmap = c1859d.f21976q;
        } else {
            bitmap = c1861f.f21986l;
        }
        if (this.f21971t == null) {
            this.f21971t = new Rect();
        }
        Rect rect = this.f21971t;
        if (this.f21970s == null) {
            this.f21970s = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f21970s);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f21962k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((C1861f) this.f21962k.f671b).f21990p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((C1861f) this.f21962k.f671b).f21989o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f21963l;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f21969r = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        if (this.f21970s == null) {
            this.f21970s = new Paint(2);
        }
        this.f21970s.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f21970s == null) {
            this.f21970s = new Paint(2);
        }
        this.f21970s.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        s1.f.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f21965n);
        this.f21966o = z5;
        if (!z5) {
            this.f21963l = false;
            C1861f c1861f = (C1861f) this.f21962k.f671b;
            ArrayList arrayList = c1861f.f21979c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                c1861f.f21981f = false;
            }
        } else if (this.f21964m) {
            a();
        }
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f21964m = true;
        this.f21967p = 0;
        if (this.f21966o) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f21964m = false;
        this.f21963l = false;
        C1861f c1861f = (C1861f) this.f21962k.f671b;
        ArrayList arrayList = c1861f.f21979c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            c1861f.f21981f = false;
        }
    }
}
