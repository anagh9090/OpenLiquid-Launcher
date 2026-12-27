package com.bumptech.glide.manager;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: k, reason: collision with root package name */
    public final Set f6860k = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f6861l;

    @Override // com.bumptech.glide.manager.i
    public final void a(FragmentActivity fragmentActivity) {
        if (this.f6861l || !this.f6860k.add(fragmentActivity)) {
            return;
        }
        View decorView = fragmentActivity.getWindow().getDecorView();
        decorView.getViewTreeObserver().addOnDrawListener(new g(this, decorView));
    }
}
