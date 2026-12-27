package R3;

import D3.k;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.v4.media.session.i;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;

/* loaded from: classes.dex */
public final class f extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f2943k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f2944l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f2945m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f2946n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f2947o;

    /* renamed from: p, reason: collision with root package name */
    public final RectF f2948p;

    /* renamed from: q, reason: collision with root package name */
    public final float f2949q;

    /* renamed from: r, reason: collision with root package name */
    public final float f2950r;

    /* renamed from: s, reason: collision with root package name */
    public int f2951s;

    /* renamed from: t, reason: collision with root package name */
    public final int f2952t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2953u;

    /* renamed from: v, reason: collision with root package name */
    public float f2954v;

    /* renamed from: w, reason: collision with root package name */
    public ValueAnimator f2955w;

    /* renamed from: x, reason: collision with root package name */
    public e f2956x;

    public f(ThemeStudioActivity themeStudioActivity) {
        super(themeStudioActivity, null, 0);
        Paint paint = new Paint(1);
        this.f2943k = paint;
        Paint paint2 = new Paint(1);
        this.f2944l = paint2;
        Paint paint3 = new Paint(1);
        this.f2945m = paint3;
        Paint paint4 = new Paint(1);
        this.f2946n = paint4;
        this.f2947o = new RectF();
        this.f2948p = new RectF();
        this.f2953u = true;
        this.f2954v = 1.0f;
        float f6 = themeStudioActivity.getResources().getDisplayMetrics().density;
        this.f2949q = f6;
        float max = Math.max(1.0f, f6);
        this.f2950r = max;
        this.f2951s = i.l(themeStudioActivity, R.color.ts_toggle_on_blue);
        this.f2952t = i.l(themeStudioActivity, R.color.ts_toggle_off_track);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(max);
        paint2.setColor(-1996488705);
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint4.setStyle(style);
        paint4.setColor(905969664);
        setClickable(true);
    }

    public final void a(boolean z5, boolean z6) {
        float f6 = 0.0f;
        if (this.f2953u == z5 && !z6) {
            if (z5) {
                f6 = 1.0f;
            }
            this.f2954v = f6;
            invalidate();
            return;
        }
        this.f2953u = z5;
        ValueAnimator valueAnimator = this.f2955w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f2955w = null;
        }
        if (z5) {
            f6 = 1.0f;
        }
        if (!z6) {
            this.f2954v = f6;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f2954v, f6);
        ofFloat.setDuration(190L);
        ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
        ofFloat.addUpdateListener(new k(2, this));
        this.f2955w = ofFloat;
        ofFloat.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f2955w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f2955w = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width > 0.0f && height > 0.0f) {
            float f6 = height * 0.5f;
            Paint paint = this.f2943k;
            paint.setColor(H.a.c(this.f2952t, this.f2954v, this.f2951s));
            canvas.drawRoundRect(this.f2947o, f6, f6, paint);
            RectF rectF = this.f2948p;
            float f7 = this.f2950r;
            canvas.drawRoundRect(rectF, f6 - (f7 * 0.5f), f6 - (f7 * 0.5f), this.f2944l);
            float f8 = this.f2949q;
            float f9 = f6 - (2.6f * f8);
            float f10 = (((width - f6) - f6) * this.f2954v) + f6;
            canvas.drawCircle(f10, (1.1f * f8) + f6, (f8 * 0.4f) + f9, this.f2946n);
            canvas.drawCircle(f10, f6, f9, this.f2945m);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(View.resolveSize(getResources().getDimensionPixelSize(R.dimen.ts_toggle_width), i6), View.resolveSize(getResources().getDimensionPixelSize(R.dimen.ts_toggle_height), i7));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6;
        float f7 = i7;
        this.f2947o.set(0.0f, 0.0f, f6, f7);
        float f8 = this.f2950r * 0.5f;
        this.f2948p.set(f8, f8, Math.max(f8, f6 - f8), Math.max(f8, f7 - f8));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1) {
            performClick();
            return true;
        }
        if (motionEvent.getActionMasked() != 0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        boolean z5 = !this.f2953u;
        a(z5, true);
        performHapticFeedback(4);
        e eVar = this.f2956x;
        if (eVar != null) {
            eVar.a(z5);
        }
        return true;
    }

    public void setAccentColor(int i6) {
        this.f2951s = i6;
        invalidate();
    }

    public void setOnCheckedChangeListener(e eVar) {
        this.f2956x = eVar;
    }
}
