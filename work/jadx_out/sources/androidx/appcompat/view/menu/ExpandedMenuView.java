package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import g2.e;
import l.InterfaceC1883j;
import l.MenuC1884k;
import l.m;
import l.y;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC1883j, y, AdapterView.OnItemClickListener {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f5027l = {R.attr.background, R.attr.divider};

    /* renamed from: k, reason: collision with root package name */
    public MenuC1884k f5028k;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        e E5 = e.E(context, attributeSet, f5027l, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(E5.t(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(E5.t(1));
        }
        E5.G();
    }

    @Override // l.InterfaceC1883j
    public final boolean b(m mVar) {
        return this.f5028k.q(mVar, null, 0);
    }

    @Override // l.y
    public final void c(MenuC1884k menuC1884k) {
        this.f5028k = menuC1884k;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        b((m) getAdapter().getItem(i6));
    }
}
