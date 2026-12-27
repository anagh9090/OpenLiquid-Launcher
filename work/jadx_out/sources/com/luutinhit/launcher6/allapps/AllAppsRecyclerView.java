package com.luutinhit.launcher6.allapps;

import B3.p;
import O.C0083p;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1627n;
import com.luutinhit.launcher6.BaseRecyclerViewFastScrollBar;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.X2;
import com.luutinhit.launcher6.f3;
import h3.C1787b;
import h3.C1791f;
import h3.C1793h;
import h3.l;
import h3.o;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.AbstractC2057L;

/* loaded from: classes.dex */
public class AllAppsRecyclerView extends AbstractC1627n implements X2 {

    /* renamed from: b1, reason: collision with root package name */
    public l f17604b1;

    /* renamed from: c1, reason: collision with root package name */
    public C1787b f17605c1;

    /* renamed from: d1, reason: collision with root package name */
    public final C0083p f17606d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f17607e1;

    /* renamed from: f1, reason: collision with root package name */
    public int f17608f1;

    /* renamed from: g1, reason: collision with root package name */
    public int f17609g1;

    /* JADX WARN: Type inference failed for: r1v4, types: [com.luutinhit.launcher6.BaseRecyclerViewFastScrollPopup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.luutinhit.launcher6.BaseRecyclerViewFastScrollBar, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [O.p, java.lang.Object] */
    public AllAppsRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.U0 = 0;
        this.f19011a1 = new Rect();
        this.f19006V0 = getResources().getDisplayMetrics().density * 4.0f;
        Resources resources = getResources();
        ?? obj = new Object();
        obj.f16495f = new Point(-1, -1);
        obj.f16501m = new Path();
        obj.f16511w = new Rect();
        obj.f16512x = new Rect();
        obj.f16491a = this;
        ?? obj2 = new Object();
        obj2.f16516d = new Rect();
        obj2.f16517f = new Rect();
        obj2.g = new Rect();
        obj2.f16520j = new Rect();
        obj2.f16513a = resources;
        obj2.f16514b = this;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.container_fastscroll_popup_size);
        obj2.e = dimensionPixelSize;
        Drawable drawable = getContext().getDrawable(R.drawable.container_fastscroll_popup_bg);
        obj2.f16515c = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        }
        Paint paint = new Paint();
        obj2.f16519i = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setTextSize(resources.getDimensionPixelSize(R.dimen.container_fastscroll_popup_text_size));
        obj.f16492b = obj2;
        Paint paint2 = new Paint();
        obj.f16502n = paint2;
        paint2.setColor(-16777216);
        paint2.setAlpha(30);
        int color = resources.getColor(R.color.container_fastscroll_thumb_inactive_color);
        obj.f16494d = color;
        obj.e = resources.getColor(R.color.container_fastscroll_thumb_active_color);
        Paint paint3 = new Paint();
        obj.g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(color);
        paint3.setStyle(Paint.Style.FILL);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.container_fastscroll_thumb_min_width);
        obj.f16496h = dimensionPixelSize2;
        obj.f16498j = dimensionPixelSize2;
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.container_fastscroll_thumb_max_width);
        obj.f16497i = dimensionPixelSize3;
        obj.f16499k = resources.getDimensionPixelSize(R.dimen.container_fastscroll_thumb_height);
        obj.f16500l = dimensionPixelSize3 - dimensionPixelSize2;
        obj.f16505q = resources.getDimensionPixelSize(R.dimen.container_fastscroll_thumb_touch_inset);
        this.f19007W0 = obj;
        m(new p(1, this));
        this.f17606d1 = new Object();
        Resources resources2 = getResources();
        this.f6401A.add(this);
        obj.f16508t = true;
        resources2.getDimensionPixelSize(R.dimen.all_apps_empty_search_bg_top_offset);
    }

    @Override // com.luutinhit.launcher6.AbstractC1627n
    public final void A0(int i6) {
        int width;
        int width2;
        int min;
        boolean isEmpty = this.f17604b1.e.isEmpty();
        BaseRecyclerViewFastScrollBar baseRecyclerViewFastScrollBar = this.f19007W0;
        if (!isEmpty && this.f17607e1 != 0) {
            l lVar = this.f17604b1;
            int i7 = lVar.f21683q;
            C0083p c0083p = this.f17606d1;
            c0083p.f2280a = -1;
            c0083p.f2281b = -1;
            ArrayList arrayList = lVar.e;
            if (!arrayList.isEmpty() && this.f17607e1 != 0) {
                int childCount = getChildCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i8);
                    int Q5 = RecyclerView.Q(childAt);
                    if (Q5 != -1) {
                        C1793h c1793h = (C1793h) arrayList.get(Q5);
                        if (c1793h.f21659b != 0) {
                            c0083p.f2280a = c1793h.f21662f;
                            getLayoutManager().getClass();
                            c0083p.f2281b = AbstractC2057L.C(childAt);
                            break;
                        }
                    }
                    i8++;
                }
            }
            if (c0083p.f2280a < 0) {
                baseRecyclerViewFastScrollBar.b(-1, -1);
                return;
            }
            int availableScrollBarHeight = getAvailableScrollBarHeight();
            int x02 = x0(this.f17604b1.f21683q);
            if (x02 <= 0) {
                baseRecyclerViewFastScrollBar.b(-1, -1);
                return;
            }
            int y02 = (y0(c0083p.f2280a) + getPaddingTop()) - c0083p.f2281b;
            Rect rect = this.f19011a1;
            int i9 = rect.top + ((int) ((y02 / x02) * availableScrollBarHeight));
            if (baseRecyclerViewFastScrollBar.f16507s) {
                if (f3.z(getResources())) {
                    width2 = rect.left;
                } else {
                    width2 = (getWidth() - rect.right) - baseRecyclerViewFastScrollBar.getThumbWidth();
                }
                if (baseRecyclerViewFastScrollBar.f16506r) {
                    baseRecyclerViewFastScrollBar.b(width2, (int) baseRecyclerViewFastScrollBar.f16504p);
                    return;
                }
                int i10 = baseRecyclerViewFastScrollBar.f16495f.y;
                int i11 = i9 - i10;
                if (i11 * i6 > 0.0f) {
                    if (i6 < 0) {
                        min = Math.max((int) ((i6 * i10) / i9), i11);
                    } else {
                        min = Math.min((int) (((availableScrollBarHeight - i10) * i6) / (availableScrollBarHeight - i9)), i11);
                    }
                    int max = Math.max(0, Math.min(availableScrollBarHeight, min + i10));
                    baseRecyclerViewFastScrollBar.b(width2, max);
                    if (i9 == max) {
                        baseRecyclerViewFastScrollBar.f16507s = false;
                        return;
                    }
                    return;
                }
                baseRecyclerViewFastScrollBar.b(width2, i10);
                return;
            }
            int availableScrollBarHeight2 = getAvailableScrollBarHeight();
            int x03 = x0(i7);
            if (x03 <= 0) {
                baseRecyclerViewFastScrollBar.b(-1, -1);
                return;
            }
            int y03 = rect.top + ((int) ((((y0(c0083p.f2280a) + getPaddingTop()) - c0083p.f2281b) / x03) * availableScrollBarHeight2));
            if (f3.z(getResources())) {
                width = rect.left;
            } else {
                width = (getWidth() - rect.right) - baseRecyclerViewFastScrollBar.getThumbWidth();
            }
            baseRecyclerViewFastScrollBar.b(width, y03);
            return;
        }
        baseRecyclerViewFastScrollBar.b(-1, -1);
    }

    @Override // com.luutinhit.launcher6.X2
    public final void D(View view, Bundle bundle) {
        int Q5;
        bundle.putString("container", "all_apps");
        this.f17604b1.getClass();
        if ((view instanceof BubbleTextView) && (Q5 = RecyclerView.Q((BubbleTextView) view)) != -1 && ((C1793h) this.f17604b1.e.get(Q5)).f21659b == 2) {
            bundle.putString("sub_container", "prediction");
        } else {
            bundle.putString("sub_container", "a-z");
        }
    }

    @Override // com.luutinhit.launcher6.AbstractC1627n, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        synchronized (canvas) {
            Rect rect = this.f19011a1;
            canvas.clipRect(rect.left, rect.top, getWidth() - this.f19011a1.right, getHeight() - this.f19011a1.bottom);
        }
        super.dispatchDraw(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(AbstractC2049D abstractC2049D) {
        super.setAdapter(abstractC2049D);
        C1787b c1787b = this.f17605c1;
        c1787b.getClass();
        ((C1791f) abstractC2049D).f21643D = c1787b;
    }

    public void setApps(l lVar) {
        this.f17604b1 = lVar;
        this.f17605c1 = new C1787b(this, lVar);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != null && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.AbstractC1627n
    public final int y0(int i6) {
        if (getChildCount() != 0 && i6 > 0) {
            return ((i6 - 1) * this.f17609g1) + this.f17608f1;
        }
        return 0;
    }

    public void setElevationController(o oVar) {
    }
}
