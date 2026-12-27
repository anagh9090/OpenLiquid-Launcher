package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;
import o3.ViewOnClickListenerC1988d;
import p3.C2012g;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnLongClickListenerC1604g implements View.OnLongClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18864k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f18865l;

    public /* synthetic */ ViewOnLongClickListenerC1604g(int i6, Object obj) {
        this.f18864k = i6;
        this.f18865l = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f18864k) {
            case 0:
                return ((C1606i) this.f18865l).f18878n.performLongClick();
            default:
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = ((C2012g) this.f18865l).f23454q;
                if (viewOnClickListenerC1988d != null && !viewOnClickListenerC1988d.f23322C) {
                    viewOnClickListenerC1988d.f23332q.setVisibility(0);
                    viewOnClickListenerC1988d.f23331p.setVisibility(0);
                    viewOnClickListenerC1988d.G();
                    return true;
                }
                return true;
        }
    }
}
