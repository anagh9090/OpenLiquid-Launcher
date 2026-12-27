package com.luutinhit.launcher6.appslibrary;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import i3.C1835i;
import j3.C1842a;
import java.util.ArrayList;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class z extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public final C1835i f17765k;

    /* renamed from: l, reason: collision with root package name */
    public int f17766l;

    public z(C1835i c1835i) {
        this.f17765k = c1835i;
    }

    @Override // r0.AbstractC2055J
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        View view;
        int i6;
        int bottom;
        View childAt = recyclerView.getChildAt(0);
        if (childAt != null) {
            int Q5 = RecyclerView.Q(childAt);
            int i7 = -1;
            if (Q5 != -1) {
                C1835i c1835i = this.f17765k;
                while (true) {
                    if (((C1842a) c1835i.f21856o.get(Q5)).b() == 0) {
                        i7 = Q5;
                        break;
                    } else {
                        Q5--;
                        if (Q5 < 0) {
                            break;
                        }
                    }
                }
                if (i7 >= 0) {
                    c1835i.getClass();
                    View inflate = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.item_header_apps_library_search_view, (ViewGroup) recyclerView, false);
                    ArrayList arrayList = c1835i.f21856o;
                    ((TextViewCustomFont) inflate).setText(((C1842a) arrayList.get(i7)).a());
                    inflate.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingRight() + recyclerView.getPaddingLeft(), inflate.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingBottom() + recyclerView.getPaddingTop(), inflate.getLayoutParams().height));
                    int measuredWidth = inflate.getMeasuredWidth();
                    int measuredHeight = inflate.getMeasuredHeight();
                    this.f17766l = measuredHeight;
                    inflate.layout(0, 0, measuredWidth, measuredHeight);
                    recyclerView.getPaddingLeft();
                    recyclerView.getPaddingTop();
                    recyclerView.getPaddingRight();
                    recyclerView.getPaddingBottom();
                    int bottom2 = inflate.getBottom();
                    int i8 = 0;
                    while (true) {
                        if (i8 < recyclerView.getChildCount()) {
                            view = recyclerView.getChildAt(i8);
                            if (i7 != i8 && ((C1842a) arrayList.get(RecyclerView.Q(view))).b() == 0) {
                                i6 = this.f17766l - view.getHeight();
                            } else {
                                i6 = 0;
                            }
                            if (view.getTop() > 0) {
                                bottom = view.getBottom() + i6;
                            } else {
                                bottom = view.getBottom();
                            }
                            if (bottom > bottom2 && view.getTop() <= bottom2) {
                                break;
                            } else {
                                i8++;
                            }
                        } else {
                            view = null;
                            break;
                        }
                    }
                    if (view != null && ((C1842a) arrayList.get(RecyclerView.Q(view))).b() == 0) {
                        int paddingLeft = recyclerView.getPaddingLeft();
                        int paddingTop = recyclerView.getPaddingTop();
                        canvas.save();
                        canvas.translate(paddingLeft, (view.getTop() + paddingTop) - inflate.getHeight());
                        inflate.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    int paddingLeft2 = recyclerView.getPaddingLeft();
                    int paddingTop2 = recyclerView.getPaddingTop();
                    canvas.save();
                    canvas.translate(paddingLeft2, paddingTop2);
                    inflate.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
