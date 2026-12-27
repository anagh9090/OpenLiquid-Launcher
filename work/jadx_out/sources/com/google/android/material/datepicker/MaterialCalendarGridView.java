package com.google.android.material.datepicker;

import O.S;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;

/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f16162k;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        y.c(null);
        if (o.X(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.google.android.renderscript.R.id.cancel_button);
            setNextFocusRightId(com.google.android.renderscript.R.id.confirm_button);
        }
        this.f16162k = o.X(getContext(), com.google.android.renderscript.R.attr.nestedScrollable);
        S.p(this, new R.f(2));
    }

    public final r a() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((r) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        r rVar = (r) super.getAdapter();
        rVar.getClass();
        int max = Math.max(rVar.f16232k.e(), getFirstVisiblePosition());
        int min = Math.min(rVar.b(), getLastVisiblePosition());
        rVar.getItem(max);
        rVar.getItem(min);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z5, int i6, Rect rect) {
        if (z5) {
            if (i6 == 33) {
                setSelection(((r) super.getAdapter()).b());
                return;
            } else if (i6 == 130) {
                setSelection(((r) super.getAdapter()).f16232k.e());
                return;
            } else {
                super.onFocusChanged(true, i6, rect);
                return;
            }
        }
        super.onFocusChanged(false, i6, rect);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!super.onKeyDown(i6, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((r) super.getAdapter()).f16232k.e()) {
            return true;
        }
        if (19 != i6) {
            return false;
        }
        setSelection(((r) super.getAdapter()).f16232k.e());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i6, int i7) {
        if (this.f16162k) {
            super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i6) {
        if (i6 < ((r) super.getAdapter()).f16232k.e()) {
            super.setSelection(((r) super.getAdapter()).f16232k.e());
        } else {
            super.setSelection(i6);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: getAdapter, reason: avoid collision after fix types in other method */
    public final ListAdapter getAdapter2() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof r) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), r.class.getCanonicalName()));
    }
}
