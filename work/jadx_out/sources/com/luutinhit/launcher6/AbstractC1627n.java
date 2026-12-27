package com.luutinhit.launcher6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;
import h3.C1787b;
import h3.RunnableC1786a;
import r0.InterfaceC2061P;

/* renamed from: com.luutinhit.launcher6.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1627n extends RecyclerView implements InterfaceC2061P {
    public int U0;

    /* renamed from: V0, reason: collision with root package name */
    public float f19006V0;

    /* renamed from: W0, reason: collision with root package name */
    public BaseRecyclerViewFastScrollBar f19007W0;

    /* renamed from: X0, reason: collision with root package name */
    public int f19008X0;

    /* renamed from: Y0, reason: collision with root package name */
    public int f19009Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public int f19010Z0;

    /* renamed from: a1, reason: collision with root package name */
    public Rect f19011a1;

    public abstract void A0(int i6);

    @Override // r0.InterfaceC2061P
    public final void b(MotionEvent motionEvent) {
        z0(motionEvent);
    }

    @Override // r0.InterfaceC2061P
    public final boolean d(MotionEvent motionEvent) {
        return z0(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        A0(0);
        BaseRecyclerViewFastScrollBar baseRecyclerViewFastScrollBar = this.f19007W0;
        Point point = baseRecyclerViewFastScrollBar.f16495f;
        if (point.x >= 0 && point.y >= 0) {
            Paint paint = baseRecyclerViewFastScrollBar.f16502n;
            if (paint.getAlpha() > 0) {
                canvas2 = canvas;
                canvas2.drawRect(point.x, 0.0f, r2 + baseRecyclerViewFastScrollBar.f16498j, baseRecyclerViewFastScrollBar.f16491a.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawPath(baseRecyclerViewFastScrollBar.f16501m, baseRecyclerViewFastScrollBar.g);
            BaseRecyclerViewFastScrollPopup baseRecyclerViewFastScrollPopup = baseRecyclerViewFastScrollBar.f16492b;
            if (baseRecyclerViewFastScrollPopup.f16521k > 0.0f && baseRecyclerViewFastScrollPopup.f16518h != null) {
                int save = canvas2.save();
                Rect rect = baseRecyclerViewFastScrollPopup.f16516d;
                canvas2.translate(rect.left, rect.top);
                Rect rect2 = baseRecyclerViewFastScrollPopup.g;
                rect2.set(rect);
                rect2.offsetTo(0, 0);
                Drawable drawable = baseRecyclerViewFastScrollPopup.f16515c;
                drawable.setBounds(rect2);
                drawable.setAlpha((int) (baseRecyclerViewFastScrollPopup.f16521k * 255.0f));
                drawable.draw(canvas2);
                Paint paint2 = baseRecyclerViewFastScrollPopup.f16519i;
                paint2.setAlpha((int) (baseRecyclerViewFastScrollPopup.f16521k * 255.0f));
                String str = baseRecyclerViewFastScrollPopup.f16518h;
                int width = rect.width();
                Rect rect3 = baseRecyclerViewFastScrollPopup.f16520j;
                canvas2.drawText(str, (width - rect3.width()) / 2.0f, rect.height() - ((rect.height() - rect3.height()) / 2.0f), paint2);
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override // r0.InterfaceC2061P
    public final void e(boolean z5) {
    }

    public int getAvailableScrollBarHeight() {
        return getVisibleHeight() - this.f19007W0.f16499k;
    }

    public Rect getBackgroundPadding() {
        return this.f19011a1;
    }

    public int getMaxScrollbarWidth() {
        return this.f19007W0.f16497i;
    }

    public BaseRecyclerViewFastScrollBar getScrollBar() {
        return this.f19007W0;
    }

    public int getVisibleHeight() {
        int height = getHeight();
        Rect rect = this.f19011a1;
        return (height - rect.top) - rect.bottom;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f6401A.add(this);
    }

    public final int x0(int i6) {
        return (getPaddingBottom() + (y0(i6) + getPaddingTop())) - getVisibleHeight();
    }

    public abstract int y0(int i6);

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r0 != 3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        BaseRecyclerViewFastScrollBar baseRecyclerViewFastScrollBar = this.f19007W0;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.f19010Z0 = y5;
                    baseRecyclerViewFastScrollBar.a(this.f19008X0, this.f19009Y0, y5, motionEvent);
                }
            }
            C1787b c1787b = ((AllAppsRecyclerView) this).f17605c1;
            RunnableC1786a runnableC1786a = c1787b.f21633k;
            AllAppsRecyclerView allAppsRecyclerView = c1787b.f21625a;
            allAppsRecyclerView.removeCallbacks(runnableC1786a);
            allAppsRecyclerView.removeCallbacks(c1787b.f21634l);
            c1787b.f21629f = false;
            c1787b.g = false;
            c1787b.f21628d = null;
            c1787b.e = null;
            c1787b.f21627c = -1;
            c1787b.a();
            c1787b.f21630h.clear();
            baseRecyclerViewFastScrollBar.a(this.f19008X0, this.f19009Y0, this.f19010Z0, motionEvent);
        } else {
            this.f19008X0 = x2;
            this.f19010Z0 = y5;
            this.f19009Y0 = y5;
            if (motionEvent.getAction() == 0 && Math.abs(this.U0) < this.f19006V0 && getScrollState() != 0) {
                w0();
            }
            baseRecyclerViewFastScrollBar.a(this.f19008X0, this.f19009Y0, this.f19010Z0, motionEvent);
        }
        return baseRecyclerViewFastScrollBar.f16506r;
    }
}
