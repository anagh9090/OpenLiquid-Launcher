package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.RectF;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;

/* renamed from: com.luutinhit.launcher6.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1566e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18012k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f18013l;

    public /* synthetic */ C1566e(int i6, Object obj) {
        this.f18012k = i6;
        this.f18013l = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f6;
        Object obj = this.f18013l;
        switch (this.f18012k) {
            case 0:
                ((ViewOnKeyListenerC1570f) obj).requestLayout();
                return;
            case 1:
                BaseRecyclerViewFastScrollBar baseRecyclerViewFastScrollBar = (BaseRecyclerViewFastScrollBar) obj;
                baseRecyclerViewFastScrollBar.g.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                AllAppsRecyclerView allAppsRecyclerView = baseRecyclerViewFastScrollBar.f16491a;
                Point point = baseRecyclerViewFastScrollBar.f16495f;
                int i6 = point.x;
                int i7 = point.y;
                allAppsRecyclerView.invalidate(i6, i7, baseRecyclerViewFastScrollBar.f16498j + i6, baseRecyclerViewFastScrollBar.f16499k + i7);
                return;
            case 2:
                ButtonDropTarget buttonDropTarget = (ButtonDropTarget) obj;
                buttonDropTarget.f16609s.setColorFilter(new ColorMatrixColorFilter(buttonDropTarget.f16613w));
                buttonDropTarget.invalidate();
                return;
            case 3:
                M m5 = (M) obj;
                try {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (m5.f17163h == 0 && m5.f17164i) {
                        f6 = 1.0f;
                    } else {
                        f6 = floatValue;
                    }
                    float f7 = 1.0f - f6;
                    float f8 = (m5.f17159b * f6) + (m5.f17161d * f7);
                    float f9 = (f6 * m5.f17160c) + (f7 * m5.e);
                    m5.f17158a.setTranslationX(f8);
                    m5.f17158a.setTranslationY(f9);
                    float f10 = (m5.f17162f * floatValue) + ((1.0f - floatValue) * m5.g);
                    m5.f17158a.setScaleX(f10);
                    m5.f17158a.setScaleY(f10);
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 4:
                C1632o0 c1632o0 = (C1632o0) obj;
                c1632o0.f19033l.setColorFilter(new ColorMatrixColorFilter(c1632o0.f19045x));
                c1632o0.invalidate();
                return;
            case 5:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = M0.f17167h;
                M0 m02 = (M0) obj;
                m02.f17176d = ((floatValue2 * 0.2f) + 1.0f) * M0.f17170k;
                CellLayout cellLayout = m02.f17175c;
                if (cellLayout != null) {
                    cellLayout.invalidate();
                    return;
                }
                return;
            default:
                ((DragLayer) obj).setBackgroundAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
