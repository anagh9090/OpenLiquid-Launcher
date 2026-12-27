package r0;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;

/* renamed from: r0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2082q {

    /* renamed from: b, reason: collision with root package name */
    public static final A3.g f23809b = new A3.g(5);

    /* renamed from: c, reason: collision with root package name */
    public static final A3.g f23810c = new A3.g(6);

    /* renamed from: a, reason: collision with root package name */
    public int f23811a = -1;

    public static int b(int i6, int i7) {
        int i8;
        int i9 = i6 & 3158064;
        if (i9 == 0) {
            return i6;
        }
        int i10 = i6 & (~i9);
        if (i7 == 0) {
            i8 = i9 >> 2;
        } else {
            int i11 = i9 >> 1;
            i10 |= (-3158065) & i11;
            i8 = (i11 & 3158064) >> 2;
        }
        return i10 | i8;
    }

    public static int c(int i6, int i7) {
        int i8;
        int i9 = i6 & 789516;
        if (i9 == 0) {
            return i6;
        }
        int i10 = i6 & (~i9);
        if (i7 == 0) {
            i8 = i9 << 2;
        } else {
            int i11 = i9 << 1;
            i10 |= (-789517) & i11;
            i8 = (i11 & 789516) << 2;
        }
        return i10 | i8;
    }

    public static int k(int i6, int i7) {
        int i8 = i7 | i6;
        return (i6 << 16) | (i7 << 8) | i8;
    }

    public void a(RecyclerView recyclerView, e0 e0Var) {
        View view = e0Var.f23681k;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = O.S.f2213a;
            O.I.l(view, floatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public long d(RecyclerView recyclerView, int i6) {
        AbstractC2054I itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator == null) {
            if (i6 == 8) {
                return 200L;
            }
            return 250L;
        }
        if (i6 == 8) {
            return itemAnimator.e;
        }
        return itemAnimator.f23592d;
    }

    public float e() {
        return 0.5f;
    }

    public abstract int f(RecyclerView recyclerView, e0 e0Var);

    public float g() {
        return 0.5f;
    }

    public final int h(RecyclerView recyclerView, int i6, int i7, long j6) {
        if (this.f23811a == -1) {
            this.f23811a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int i8 = this.f23811a;
        int abs = Math.abs(i7);
        int signum = (int) Math.signum(i7);
        float f6 = 1.0f;
        int interpolation = (int) (f23810c.getInterpolation(Math.min(1.0f, (abs * 1.0f) / i6)) * signum * i8);
        if (j6 <= 2000) {
            f6 = ((float) j6) / 2000.0f;
        }
        int interpolation2 = (int) (f23809b.getInterpolation(f6) * interpolation);
        if (interpolation2 == 0) {
            if (i7 <= 0) {
                return -1;
            }
            return 1;
        }
        return interpolation2;
    }

    public abstract boolean i();

    public abstract boolean j();

    public void l(Canvas canvas, RecyclerView recyclerView, e0 e0Var, float f6, float f7, int i6, boolean z5) {
        View view = e0Var.f23681k;
        if (z5 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = O.S.f2213a;
            Float valueOf = Float.valueOf(O.I.e(view));
            int childCount = recyclerView.getChildCount();
            float f8 = 0.0f;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = recyclerView.getChildAt(i7);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = O.S.f2213a;
                    float e = O.I.e(childAt);
                    if (e > f8) {
                        f8 = e;
                    }
                }
            }
            O.I.l(view, f8 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, valueOf);
        }
        view.setTranslationX(f6);
        view.setTranslationY(f7);
    }

    public void m(e0 e0Var) {
        View view = e0Var.f23681k;
    }

    public abstract boolean n(RecyclerView recyclerView, e0 e0Var, e0 e0Var2);

    public abstract void o(e0 e0Var, int i6);

    public abstract void p(e0 e0Var, int i6);
}
