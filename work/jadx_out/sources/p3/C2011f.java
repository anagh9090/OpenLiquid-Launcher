package p3;

import D3.y;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.S1;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.DeleteCircleView;
import r0.e0;

/* renamed from: p3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2011f extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final DeleteCircleView f23448E;

    /* renamed from: F, reason: collision with root package name */
    public ObjectAnimator f23449F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ C2012g f23450G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2011f(C2012g c2012g, View view) {
        super(view);
        this.f23450G = c2012g;
        this.f23448E = (DeleteCircleView) view.findViewById(R.id.icon_delete_widget);
    }

    public static void G(View view) {
        if (view.isShown()) {
            if (view instanceof y) {
                ((y) view).k0();
            } else if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                if (liquidGlassView.B()) {
                    liquidGlassView.a0();
                }
            }
        }
    }

    public final void F() {
        DeleteCircleView deleteCircleView = this.f23448E;
        if (deleteCircleView != null) {
            deleteCircleView.b(8, true);
        }
        ObjectAnimator objectAnimator = this.f23449F;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = this.f23681k;
        view.setRotation(0.0f);
        view.setLayerType(0, null);
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            view.setPivotX(view.getWidth() / 2.0f);
            view.setPivotY(view.getHeight() / 2.0f);
        }
        G(view);
    }

    public final void H() {
        DeleteCircleView deleteCircleView = this.f23448E;
        if (deleteCircleView != null) {
            deleteCircleView.b(0, true);
        }
        ObjectAnimator objectAnimator = this.f23449F;
        View view = this.f23681k;
        if (objectAnimator == null) {
            ObjectAnimator c6 = S1.c(view, PropertyValuesHolder.ofFloat("rotation", ((float) (Math.random() * 0.10000000149011612d)) - 0.5235988f, ((float) (Math.random() * 0.10000000149011612d)) + 0.5235988f));
            this.f23449F = c6;
            c6.setDuration((long) ((Math.random() * 36.0d) + 113.0d));
            this.f23449F.setRepeatCount(-1);
            this.f23449F.setRepeatMode(2);
            this.f23449F.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f23449F.addUpdateListener(new D3.k(10, this));
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            view.setPivotX(((((float) Math.random()) * 0.3f) + 0.35f) * width);
            view.setPivotY(((((float) Math.random()) * 0.3f) + 0.35f) * height);
        } else {
            view.post(new B3.l(28, this));
        }
        ObjectAnimator objectAnimator2 = this.f23449F;
        if (objectAnimator2 != null && !objectAnimator2.isRunning()) {
            this.f23449F.start();
        }
    }
}
