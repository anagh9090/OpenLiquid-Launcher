package r0;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* renamed from: r0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2091z extends C2089x {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2046A f23880p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2091z(C2046A c2046a, Context context) {
        super(context);
        this.f23880p = c2046a;
    }

    @Override // r0.C2089x
    public final float b(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // r0.C2089x
    public final int c(int i6) {
        return Math.min(100, super.c(i6));
    }

    @Override // r0.C2089x
    public final void f(View view, Y y5) {
        C2046A c2046a = this.f23880p;
        int[] b2 = c2046a.b(c2046a.f23579a.getLayoutManager(), view);
        int i6 = b2[0];
        int i7 = b2[1];
        int ceil = (int) Math.ceil(c(Math.max(Math.abs(i6), Math.abs(i7))) / 0.3356d);
        if (ceil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f23872i;
            y5.f23630a = i6;
            y5.f23631b = i7;
            y5.f23632c = ceil;
            y5.e = decelerateInterpolator;
            y5.f23634f = true;
        }
    }
}
