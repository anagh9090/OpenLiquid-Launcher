package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class SearchDropTargetBar extends FrameLayout implements InterfaceC1559c0 {

    /* renamed from: t, reason: collision with root package name */
    public static final DecelerateInterpolator f17340t = new DecelerateInterpolator(0.6f);

    /* renamed from: u, reason: collision with root package name */
    public static final DecelerateInterpolator f17341u = new DecelerateInterpolator(1.5f);

    /* renamed from: v, reason: collision with root package name */
    public static final AccelerateInterpolator f17342v = new AccelerateInterpolator();

    /* renamed from: w, reason: collision with root package name */
    public static final int f17343w = 175;

    /* renamed from: k, reason: collision with root package name */
    public AnimatorSet f17344k;

    /* renamed from: l, reason: collision with root package name */
    public int f17345l;

    /* renamed from: m, reason: collision with root package name */
    public View f17346m;

    /* renamed from: n, reason: collision with root package name */
    public View f17347n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17348o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17349p;

    /* renamed from: q, reason: collision with root package name */
    public ButtonDropTarget f17350q;

    /* renamed from: r, reason: collision with root package name */
    public ButtonDropTarget f17351r;

    /* renamed from: s, reason: collision with root package name */
    public ButtonDropTarget f17352s;

    public SearchDropTargetBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f17345l = 3;
        this.f17348o = false;
        this.f17349p = false;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        if (!this.f17348o) {
            b(3, f17343w);
        } else {
            this.f17348o = false;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        b(4, f17343w);
    }

    public final void a(View view, float f6, TimeInterpolator timeInterpolator) {
        if (Float.compare(view.getAlpha(), f6) != 0) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f6);
            ofFloat.setInterpolator(timeInterpolator);
            ofFloat.addListener(new B0.k(this, view));
            this.f17344k.play(ofFloat);
        }
    }

    public final void b(int i6, int i7) {
        if (this.f17345l != i6) {
            this.f17345l = i6;
            this.f17349p = ((AccessibilityManager) getContext().getSystemService("accessibility")).isEnabled();
            AnimatorSet animatorSet = this.f17344k;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f17344k = null;
            }
            this.f17344k = null;
            TimeInterpolator timeInterpolator = f17342v;
            if (i7 > 0) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f17344k = animatorSet2;
                animatorSet2.setDuration(i7);
                a(this.f17347n, Up.b(this.f17345l), timeInterpolator);
            } else {
                this.f17347n.setAlpha(Up.b(this.f17345l));
                C1554b.a(this.f17347n, this.f17349p);
            }
            if (this.f17346m != null) {
                ((Launcher) getContext()).getDeviceProfile().getClass();
                int i8 = this.f17345l;
                float f6 = 0.0f;
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3 && i8 != 4) {
                            throw null;
                        }
                    } else {
                        f6 = -1.0f;
                    }
                }
                float measuredHeight = f6 * getMeasuredHeight();
                if (i7 > 0) {
                    int compare = Float.compare(this.f17346m.getTranslationY(), measuredHeight);
                    View view = this.f17346m;
                    float c6 = Up.c(this.f17345l);
                    if (compare != 0) {
                        if (compare < 0) {
                            timeInterpolator = f17340t;
                        } else {
                            timeInterpolator = f17341u;
                        }
                    }
                    a(view, c6, timeInterpolator);
                    if (compare != 0) {
                        this.f17344k.play(ObjectAnimator.ofFloat(this.f17346m, (Property<View, Float>) View.TRANSLATION_Y, measuredHeight));
                    }
                } else {
                    this.f17346m.setTranslationY(measuredHeight);
                    this.f17346m.setAlpha(Up.c(this.f17345l));
                    C1554b.a(this.f17346m, this.f17349p);
                }
            }
            if (i7 > 0) {
                this.f17344k.start();
            }
        }
    }

    public Rect getSearchBarBounds() {
        View view = this.f17346m;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            int i6 = iArr[0];
            rect.left = i6;
            rect.top = iArr[1];
            rect.right = this.f17346m.getWidth() + i6;
            rect.bottom = this.f17346m.getHeight() + iArr[1];
            return rect;
        }
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R.id.drag_target_bar);
        this.f17347n = findViewById;
        this.f17350q = (ButtonDropTarget) findViewById.findViewById(R.id.info_target_text);
        this.f17351r = (ButtonDropTarget) this.f17347n.findViewById(R.id.delete_target_text);
        this.f17352s = (ButtonDropTarget) this.f17347n.findViewById(R.id.uninstall_target_text);
        this.f17350q.setSearchDropTargetBar(this);
        this.f17351r.setSearchDropTargetBar(this);
        this.f17352s.setSearchDropTargetBar(this);
        this.f17347n.setAlpha(0.0f);
        C1554b.a(this.f17347n, this.f17349p);
    }

    public void setQsbSearchBar(View view) {
        this.f17346m = view;
    }
}
