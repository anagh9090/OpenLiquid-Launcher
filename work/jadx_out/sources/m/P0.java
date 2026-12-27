package m;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class P0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: t, reason: collision with root package name */
    public static P0 f22448t;

    /* renamed from: u, reason: collision with root package name */
    public static P0 f22449u;

    /* renamed from: k, reason: collision with root package name */
    public final View f22450k;

    /* renamed from: l, reason: collision with root package name */
    public final CharSequence f22451l;

    /* renamed from: m, reason: collision with root package name */
    public final int f22452m;

    /* renamed from: n, reason: collision with root package name */
    public final O0 f22453n = new O0(this, 0);

    /* renamed from: o, reason: collision with root package name */
    public final O0 f22454o = new O0(this, 1);

    /* renamed from: p, reason: collision with root package name */
    public int f22455p;

    /* renamed from: q, reason: collision with root package name */
    public int f22456q;

    /* renamed from: r, reason: collision with root package name */
    public Q0 f22457r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f22458s;

    public P0(View view, CharSequence charSequence) {
        int scaledTouchSlop;
        this.f22450k = view;
        this.f22451l = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = O.T.f2218a;
        if (Build.VERSION.SDK_INT >= 28) {
            scaledTouchSlop = D.x.j(viewConfiguration);
        } else {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f22452m = scaledTouchSlop;
        this.f22455p = Integer.MAX_VALUE;
        this.f22456q = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(P0 p02) {
        P0 p03 = f22448t;
        if (p03 != null) {
            p03.f22450k.removeCallbacks(p03.f22453n);
        }
        f22448t = p02;
        if (p02 != null) {
            p02.f22450k.postDelayed(p02.f22453n, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        P0 p02 = f22449u;
        View view = this.f22450k;
        if (p02 == this) {
            f22449u = null;
            Q0 q02 = this.f22457r;
            if (q02 != null) {
                View view2 = (View) q02.f22460b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) q02.f22459a).getSystemService("window")).removeView(view2);
                }
                this.f22457r = null;
                this.f22455p = Integer.MAX_VALUE;
                this.f22456q = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            }
        }
        if (f22448t == this) {
            b(null);
        }
        view.removeCallbacks(this.f22454o);
    }

    public final void c(boolean z5) {
        int height;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char c6;
        int i11;
        long longPressTimeout;
        long j6;
        long j7;
        WeakHashMap weakHashMap = O.S.f2213a;
        View view = this.f22450k;
        if (!view.isAttachedToWindow()) {
            return;
        }
        b(null);
        P0 p02 = f22449u;
        if (p02 != null) {
            p02.a();
        }
        f22449u = this;
        this.f22458s = z5;
        Q0 q02 = new Q0(view.getContext());
        this.f22457r = q02;
        int i12 = this.f22455p;
        int i13 = this.f22456q;
        boolean z6 = this.f22458s;
        View view2 = (View) q02.f22460b;
        ViewParent parent = view2.getParent();
        Context context = (Context) q02.f22459a;
        if (parent != null && view2.getParent() != null) {
            ((WindowManager) context.getSystemService("window")).removeView(view2);
        }
        ((TextView) q02.f22461c).setText(this.f22451l);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) q02.f22462d;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i12 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
            height = i13 + dimensionPixelOffset2;
            i6 = i13 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i6 = 0;
        }
        layoutParams.gravity = 49;
        Resources resources = context.getResources();
        if (z6) {
            i7 = R.dimen.tooltip_y_offset_touch;
        } else {
            i7 = R.dimen.tooltip_y_offset_non_touch;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i7);
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
            Context context2 = view.getContext();
            while (true) {
                if (!(context2 instanceof ContextWrapper)) {
                    break;
                }
                if (context2 instanceof Activity) {
                    rootView = ((Activity) context2).getWindow().getDecorView();
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
        }
        if (rootView != null) {
            Rect rect = (Rect) q02.e;
            rootView.getWindowVisibleDisplayFrame(rect);
            if (rect.left < 0 && rect.top < 0) {
                Resources resources2 = context.getResources();
                c6 = 1;
                i8 = i12;
                i9 = i6;
                int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                if (identifier != 0) {
                    i11 = resources2.getDimensionPixelSize(identifier);
                } else {
                    i11 = 0;
                }
                DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                i10 = 0;
                rect.set(0, i11, displayMetrics.widthPixels, displayMetrics.heightPixels);
            } else {
                i8 = i12;
                i9 = i6;
                i10 = 0;
                c6 = 1;
            }
            int[] iArr = (int[]) q02.g;
            rootView.getLocationOnScreen(iArr);
            int[] iArr2 = (int[]) q02.f22463f;
            view.getLocationOnScreen(iArr2);
            int i14 = iArr2[i10] - iArr[i10];
            iArr2[i10] = i14;
            iArr2[c6] = iArr2[c6] - iArr[c6];
            layoutParams.x = (i14 + i8) - (rootView.getWidth() / 2);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, i10);
            view2.measure(makeMeasureSpec, makeMeasureSpec);
            int measuredHeight = view2.getMeasuredHeight();
            int i15 = iArr2[c6];
            int i16 = ((i15 + i9) - dimensionPixelOffset3) - measuredHeight;
            int i17 = i15 + height + dimensionPixelOffset3;
            if (z6) {
                if (i16 >= 0) {
                    layoutParams.y = i16;
                } else {
                    layoutParams.y = i17;
                }
            } else if (measuredHeight + i17 <= rect.height()) {
                layoutParams.y = i17;
            } else {
                layoutParams.y = i16;
            }
        }
        ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
        view.addOnAttachStateChangeListener(this);
        if (this.f22458s) {
            j7 = 2500;
        } else {
            if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j6 = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j6 = 15000;
            }
            j7 = j6 - longPressTimeout;
        }
        O0 o02 = this.f22454o;
        view.removeCallbacks(o02);
        view.postDelayed(o02, j7);
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f22457r == null || !this.f22458s) {
            View view2 = this.f22450k;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f22455p = Integer.MAX_VALUE;
                        this.f22456q = Integer.MAX_VALUE;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f22457r == null) {
                    int x2 = (int) motionEvent.getX();
                    int y5 = (int) motionEvent.getY();
                    int abs = Math.abs(x2 - this.f22455p);
                    int i6 = this.f22452m;
                    if (abs > i6 || Math.abs(y5 - this.f22456q) > i6) {
                        this.f22455p = x2;
                        this.f22456q = y5;
                        b(this);
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f22455p = view.getWidth() / 2;
        this.f22456q = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
