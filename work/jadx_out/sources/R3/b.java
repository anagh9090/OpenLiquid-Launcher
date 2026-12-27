package R3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.i;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import w3.a0;

/* loaded from: classes.dex */
public final class b extends View {

    /* renamed from: A, reason: collision with root package name */
    public final float f2912A;

    /* renamed from: B, reason: collision with root package name */
    public final float f2913B;

    /* renamed from: C, reason: collision with root package name */
    public int f2914C;

    /* renamed from: D, reason: collision with root package name */
    public int f2915D;

    /* renamed from: E, reason: collision with root package name */
    public int f2916E;

    /* renamed from: F, reason: collision with root package name */
    public String f2917F;

    /* renamed from: G, reason: collision with root package name */
    public String f2918G;

    /* renamed from: H, reason: collision with root package name */
    public final float f2919H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f2920I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2921J;

    /* renamed from: K, reason: collision with root package name */
    public TextView f2922K;

    /* renamed from: L, reason: collision with root package name */
    public float f2923L;

    /* renamed from: M, reason: collision with root package name */
    public float f2924M;

    /* renamed from: N, reason: collision with root package name */
    public float f2925N;

    /* renamed from: O, reason: collision with root package name */
    public a f2926O;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f2927k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f2928l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f2929m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f2930n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f2931o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f2932p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f2933q;

    /* renamed from: r, reason: collision with root package name */
    public final RectF f2934r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f2935s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f2936t;

    /* renamed from: u, reason: collision with root package name */
    public final int f2937u;

    /* renamed from: v, reason: collision with root package name */
    public final int f2938v;

    /* renamed from: w, reason: collision with root package name */
    public final float f2939w;

    /* renamed from: x, reason: collision with root package name */
    public final float f2940x;

    /* renamed from: y, reason: collision with root package name */
    public final float f2941y;

    /* renamed from: z, reason: collision with root package name */
    public final float f2942z;

    public b(ThemeStudioActivity themeStudioActivity) {
        super(themeStudioActivity, null, 0);
        Paint paint = new Paint(1);
        this.f2927k = paint;
        Paint paint2 = new Paint(1);
        this.f2928l = paint2;
        Paint paint3 = new Paint(1);
        this.f2929m = paint3;
        Paint paint4 = new Paint(1);
        this.f2930n = paint4;
        Paint paint5 = new Paint(1);
        this.f2931o = paint5;
        Paint paint6 = new Paint(1);
        this.f2932p = paint6;
        Paint paint7 = new Paint(1);
        this.f2933q = paint7;
        this.f2934r = new RectF();
        this.f2935s = new RectF();
        this.f2936t = new RectF();
        this.f2914C = 0;
        this.f2915D = 100;
        this.f2916E = 70;
        this.f2917F = "%";
        this.f2918G = "70%";
        this.f2919H = 0.0f;
        this.f2920I = false;
        this.f2921J = false;
        float f6 = themeStudioActivity.getResources().getDisplayMetrics().density;
        this.f2939w = f6;
        this.f2940x = 5.5f * f6;
        this.f2941y = 9.5f * f6;
        this.f2942z = 44.0f * f6;
        this.f2912A = 24.0f * f6;
        this.f2913B = 9.0f * f6;
        this.f2937u = i.l(themeStudioActivity, R.color.ts_slider_active_start);
        this.f2938v = i.l(themeStudioActivity, R.color.ts_slider_active_end);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(i.l(themeStudioActivity, R.color.ts_slider_track_bg));
        paint2.setStyle(style);
        paint3.setStyle(style);
        paint3.setColor(i.l(themeStudioActivity, R.color.ts_slider_thumb));
        paint4.setStyle(style);
        paint4.setColor(905969664);
        paint5.setStyle(style);
        paint5.setColor(1040187391);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeWidth(Math.max(1.0f, f6 * 0.85f));
        paint6.setColor(1811939327);
        paint7.setColor(-1);
        paint7.setTextAlign(Paint.Align.CENTER);
        paint7.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint7.setTextSize(TypedValue.applyDimension(2, 10.5f, themeStudioActivity.getResources().getDisplayMetrics()));
        Paint.FontMetrics fontMetrics = paint7.getFontMetrics();
        this.f2919H = (-(fontMetrics.ascent + fontMetrics.descent)) * 0.5f;
    }

    private float getFraction() {
        int i6 = this.f2916E;
        int i7 = this.f2914C;
        return (i6 - i7) / Math.max(1, this.f2915D - i7);
    }

    public final void a(TextView textView) {
        this.f2922K = textView;
        textView.setText(this.f2918G);
    }

    public final void b(int i6) {
        this.f2916E = Math.max(this.f2914C, Math.min(this.f2915D, i6));
        String str = this.f2916E + this.f2917F;
        this.f2918G = str;
        TextView textView = this.f2922K;
        if (textView != null) {
            textView.setText(str);
        }
        c();
        invalidate();
    }

    public final void c() {
        if (this.f2924M <= this.f2923L) {
            return;
        }
        Paint paint = this.f2928l;
        float f6 = this.f2923L;
        float f7 = this.f2925N;
        paint.setShader(new LinearGradient(f6, f7, this.f2924M, f7, this.f2937u, this.f2938v, Shader.TileMode.CLAMP));
    }

    public final void d(int i6, int i7) {
        float f6;
        if (i6 > 0 && i7 > 0) {
            this.f2925N = i7 * 0.5f;
            float f7 = this.f2941y;
            float f8 = this.f2939w;
            float f9 = f7 + f8;
            boolean z5 = this.f2921J;
            float f10 = this.f2942z;
            if (z5) {
                f6 = this.f2913B + f10 + f8;
            } else {
                f6 = f7 + f8;
            }
            this.f2923L = f9;
            float f11 = i6;
            float max = Math.max(f9 + 10.0f, (f11 - f6) - (0.25f * f7));
            this.f2924M = max;
            RectF rectF = this.f2934r;
            float f12 = this.f2923L - (f7 * 0.2f);
            float f13 = this.f2925N;
            float f14 = this.f2940x;
            rectF.set(f12, f13 - (f14 * 0.5f), (f7 * 0.2f) + max, (f14 * 0.5f) + f13);
            float f15 = f11 - f8;
            RectF rectF2 = this.f2936t;
            float f16 = this.f2925N;
            float f17 = this.f2912A;
            rectF2.set(f15 - f10, f16 - (f17 * 0.5f), f15, (f17 * 0.5f) + f16);
            c();
        }
    }

    public final void e(float f6) {
        float max = Math.max(0.0f, Math.min(1.0f, (f6 - this.f2923L) / Math.max(1.0f, this.f2924M - this.f2923L)));
        int round = Math.round(max * (this.f2915D - r0)) + this.f2914C;
        if (round != this.f2916E) {
            this.f2916E = round;
            String str = this.f2916E + this.f2917F;
            this.f2918G = str;
            TextView textView = this.f2922K;
            if (textView != null) {
                textView.setText(str);
            }
            performHapticFeedback(4);
            a aVar = this.f2926O;
            if (aVar != null) {
                aVar.b(this.f2916E, true);
            }
        }
        invalidate();
    }

    public int getValue() {
        return this.f2916E;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getWidth() > 0 && getHeight() > 0) {
            float f6 = this.f2940x * 0.5f;
            RectF rectF = this.f2934r;
            canvas.drawRoundRect(rectF, f6, f6, this.f2927k);
            float fraction = getFraction();
            float f7 = this.f2923L;
            float a6 = a0.a(this.f2924M, f7, fraction, f7);
            RectF rectF2 = this.f2935s;
            float f8 = rectF.left;
            rectF2.set(f8, rectF.top, Math.max((2.0f * f6) + f8, a6), rectF.bottom);
            canvas.drawRoundRect(rectF2, f6, f6, this.f2928l);
            boolean z5 = this.f2920I;
            float f9 = this.f2941y;
            if (z5) {
                f9 *= 1.09f;
            }
            float f10 = this.f2925N;
            float f11 = this.f2939w;
            canvas.drawCircle(a6, (1.2f * f11) + f10, (f11 * 0.6f) + f9, this.f2930n);
            canvas.drawCircle(a6, this.f2925N, f9, this.f2929m);
            if (this.f2921J) {
                float f12 = this.f2912A * 0.5f;
                RectF rectF3 = this.f2936t;
                canvas.drawRoundRect(rectF3, f12, f12, this.f2931o);
                canvas.drawRoundRect(rectF3, f12, f12, this.f2932p);
                canvas.drawText(this.f2918G, rectF3.centerX(), rectF3.centerY() + this.f2919H, this.f2933q);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        d(i6, i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        if (r0 != 3) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2920I) {
                        e(motionEvent.getX());
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            this.f2920I = false;
            invalidate();
            super.performClick();
            return true;
        }
        this.f2920I = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        e(motionEvent.getX());
        return true;
    }

    public void setOnValueChangedListener(a aVar) {
        this.f2926O = aVar;
    }

    public void setShowBadge(boolean z5) {
        if (this.f2921J != z5) {
            this.f2921J = z5;
            d(getWidth(), getHeight());
            invalidate();
        }
    }
}
