package com.luutinhit.launcher6;

import android.graphics.drawable.Drawable;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class g3 implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Drawable f18302k;

    public g3(Drawable drawable) {
        this.f18302k = drawable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f18302k.mutate();
    }
}
