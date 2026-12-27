package com.luutinhit.launcher6;

import com.google.android.renderscript.R;

/* renamed from: com.luutinhit.launcher6.f2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1573f2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18248k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewOnClickListenerC1585i2 f18249l;

    public /* synthetic */ RunnableC1573f2(ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2, int i6) {
        this.f18248k = i6;
        this.f18249l = viewOnClickListenerC1585i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18248k) {
            case 0:
                RunnableC1562d runnableC1562d = new RunnableC1562d(7, this);
                ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2 = this.f18249l;
                viewOnClickListenerC1585i2.a(viewOnClickListenerC1585i2.f18373k.findViewById(R.id.migration_cling), runnableC1562d, "cling_gel.migration.dismissed");
                return;
            default:
                ViewOnClickListenerC1585i2 viewOnClickListenerC1585i22 = this.f18249l;
                viewOnClickListenerC1585i22.a(viewOnClickListenerC1585i22.f18373k.findViewById(R.id.longpress_cling), null, "cling_gel.workspace.dismissed");
                return;
        }
    }
}
