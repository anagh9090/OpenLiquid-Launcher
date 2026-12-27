package S2;

import I2.C;
import O.S;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class g extends LinearLayout {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3057p = 0;

    /* renamed from: k, reason: collision with root package name */
    public ValueAnimator f3058k;

    /* renamed from: l, reason: collision with root package name */
    public int f3059l;

    /* renamed from: m, reason: collision with root package name */
    public float f3060m;

    /* renamed from: n, reason: collision with root package name */
    public int f3061n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TabLayout f3062o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TabLayout tabLayout, Context context) {
        super(context);
        this.f3062o = tabLayout;
        this.f3059l = -1;
        this.f3061n = -1;
        setWillNotDraw(false);
    }

    public final void a() {
        View childAt = getChildAt(this.f3059l);
        TabLayout tabLayout = this.f3062o;
        T1.j jVar = tabLayout.f16315P;
        Drawable drawable = tabLayout.f16338v;
        jVar.getClass();
        RectF l2 = T1.j.l(tabLayout, childAt);
        drawable.setBounds((int) l2.left, drawable.getBounds().top, (int) l2.right, drawable.getBounds().bottom);
    }

    public final void b(int i6) {
        TabLayout tabLayout = this.f3062o;
        Rect bounds = tabLayout.f16338v.getBounds();
        tabLayout.f16338v.setBounds(bounds.left, 0, bounds.right, i6);
        requestLayout();
    }

    public final void c(View view, View view2, float f6) {
        TabLayout tabLayout = this.f3062o;
        if (view != null && view.getWidth() > 0) {
            tabLayout.f16315P.r(tabLayout, view, view2, f6, tabLayout.f16338v);
        } else {
            Drawable drawable = tabLayout.f16338v;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f16338v.getBounds().bottom);
        }
        WeakHashMap weakHashMap = S.f2213a;
        postInvalidateOnAnimation();
    }

    public final void d(int i6, int i7, boolean z5) {
        View childAt = getChildAt(this.f3059l);
        View childAt2 = getChildAt(i6);
        if (childAt2 == null) {
            a();
            return;
        }
        e eVar = new e(this, childAt, childAt2);
        if (z5) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f3058k = valueAnimator;
            valueAnimator.setInterpolator(AbstractC2127a.f24108b);
            valueAnimator.setDuration(i7);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(eVar);
            valueAnimator.addListener(new f(this, i6));
            valueAnimator.start();
            return;
        }
        this.f3058k.removeAllUpdateListeners();
        this.f3058k.addUpdateListener(eVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f3062o;
        int height2 = tabLayout.f16338v.getBounds().height();
        if (height2 < 0) {
            height2 = tabLayout.f16338v.getIntrinsicHeight();
        }
        int i6 = tabLayout.f16308I;
        if (i6 != 0) {
            if (i6 != 1) {
                height = 0;
                if (i6 != 2) {
                    if (i6 != 3) {
                        height2 = 0;
                    } else {
                        height2 = getHeight();
                    }
                }
            } else {
                height = (getHeight() - height2) / 2;
                height2 = (getHeight() + height2) / 2;
            }
        } else {
            height = getHeight() - height2;
            height2 = getHeight();
        }
        if (tabLayout.f16338v.getBounds().width() > 0) {
            Rect bounds = tabLayout.f16338v.getBounds();
            tabLayout.f16338v.setBounds(bounds.left, height, bounds.right, height2);
            Drawable drawable = tabLayout.f16338v;
            if (tabLayout.f16339w != 0) {
                drawable = android.support.v4.media.session.i.R(drawable);
                if (Build.VERSION.SDK_INT == 21) {
                    drawable.setColorFilter(tabLayout.f16339w, PorterDuff.Mode.SRC_IN);
                } else {
                    drawable.setTint(tabLayout.f16339w);
                }
            } else if (Build.VERSION.SDK_INT == 21) {
                drawable.setColorFilter(null);
            } else {
                drawable.setTintList(null);
            }
            drawable.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        ValueAnimator valueAnimator = this.f3058k;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(this.f3059l, -1, false);
        } else {
            a();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            TabLayout tabLayout = this.f3062o;
            boolean z5 = true;
            if (tabLayout.f16306G == 1 || tabLayout.f16309J == 2) {
                int childCount = getChildCount();
                int i8 = 0;
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt.getVisibility() == 0) {
                        i8 = Math.max(i8, childAt.getMeasuredWidth());
                    }
                }
                if (i8 > 0) {
                    if (i8 * childCount <= getMeasuredWidth() - (((int) C.d(getContext(), 16)) * 2)) {
                        boolean z6 = false;
                        for (int i10 = 0; i10 < childCount; i10++) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i10).getLayoutParams();
                            if (layoutParams.width != i8 || layoutParams.weight != 0.0f) {
                                layoutParams.width = i8;
                                layoutParams.weight = 0.0f;
                                z6 = true;
                            }
                        }
                        z5 = z6;
                    } else {
                        tabLayout.f16306G = 0;
                        tabLayout.n(false);
                    }
                    if (z5) {
                        super.onMeasure(i6, i7);
                    }
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (Build.VERSION.SDK_INT < 23 && this.f3061n != i6) {
            requestLayout();
            this.f3061n = i6;
        }
    }
}
