package com.luutinhit.launcher6;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.g2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnLongClickListenerC1577g2 implements View.OnLongClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ViewOnClickListenerC1585i2 f18301k;

    public ViewOnLongClickListenerC1577g2(ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2) {
        this.f18301k = viewOnClickListenerC1585i2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2 = this.f18301k;
        viewOnClickListenerC1585i2.f18373k.showOverviewMode(true);
        viewOnClickListenerC1585i2.f18373k.getWorkspace().post(new RunnableC1573f2(viewOnClickListenerC1585i2, 1));
        return true;
    }
}
