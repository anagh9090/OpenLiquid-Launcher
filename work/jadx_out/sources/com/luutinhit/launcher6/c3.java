package com.luutinhit.launcher6;

import android.graphics.RenderEffect;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract /* synthetic */ class c3 {
    public static /* bridge */ /* synthetic */ int a() {
        return Build.VERSION.MEDIA_PERFORMANCE_CLASS;
    }

    public static /* bridge */ /* synthetic */ RenderEffect g(Object obj) {
        return (RenderEffect) obj;
    }

    public static /* bridge */ /* synthetic */ void j(View view) {
        view.setRenderEffect(null);
    }

    public static /* bridge */ /* synthetic */ void k(View view, RenderEffect renderEffect) {
        view.setRenderEffect(renderEffect);
    }
}
