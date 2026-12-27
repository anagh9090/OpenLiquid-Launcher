package com.bumptech.glide.module;

import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.f;
import com.bumptech.glide.j;
import com.luutinhit.launcherios.GlideAppModule;

/* loaded from: classes.dex */
public abstract class AppGlideModule {
    public void applyOptions(Context context, f fVar) {
    }

    public boolean isManifestParsingEnabled() {
        return !(this instanceof GlideAppModule);
    }

    public void registerComponents(Context context, c cVar, j jVar) {
    }
}
